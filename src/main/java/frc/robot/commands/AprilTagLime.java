package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import frc.robot.subsystems.Swerve;
import frc.robot.subsystems.LimelightSubsytem;
import frc.robot.Constants;

/**
 * Command to align and square the robot to an AprilTag using Limelight
 * - Rotates to center the target (tx = 0)
 * - Drives forward/backward to reach target distance (ta)
 */
public class AprilTagLime extends Command {
    private final Swerve swerve;
    private final LimelightSubsytem limelight;
    
    // PID Controllers
    private final PIDController rotationPID;
    private final PIDController forwardPID;
    
    // Target values
    private static final double TARGET_TX = 0.0; // Center the target horizontally
    private static final double TARGET_AREA = 4.2; // Target area (adjust based on desired distance)
    
    // Tolerances
    private static final double TX_TOLERANCE = 2.0; // degrees
    private static final double AREA_TOLERANCE = .5; // area units
    
    // Speed limits
    private static final double MAX_ROTATION_SPEED = 2.0; // rad/s
    private static final double MAX_FORWARD_SPEED = 3.0; // m/s
    
    // Timeout
    private static final double TIMEOUT_SECONDS = 5.0;
    private static final double SETTLE_TIME = 0.3; // How long to stay aligned before finishing (seconds)
    private double startTime;
    private double alignedStartTime = 0.0;
    
    private boolean aligned = false;

    public AprilTagLime(Swerve swerve, LimelightSubsytem limelight) {
        this.swerve = swerve;
        this.limelight = limelight;
        
        // Initialize PID controllers
        // Rotation PID: Centers the target (tx -> 0)
        rotationPID = new PIDController(0.08, 0.0, 0.005);
        rotationPID.setTolerance(TX_TOLERANCE);
        rotationPID.setSetpoint(TARGET_TX);
        
        // Forward PID: Moves to target distance (area -> TARGET_AREA)
        forwardPID = new PIDController(0.15, 0.0, 0.01);
        forwardPID.setTolerance(AREA_TOLERANCE);
        forwardPID.setSetpoint(TARGET_AREA);
        
        addRequirements(swerve, limelight);
    }
    
    /**
     * Constructor with custom target area (distance)
     */ 
    public AprilTagLime(Swerve swerve, LimelightSubsytem limelight, double targetArea) {
        this(swerve, limelight);
        forwardPID.setSetpoint(targetArea);
    }

    @Override
    public void initialize() {
        startTime = System.currentTimeMillis() / 1000.0;
        alignedStartTime = 0.0;
        aligned = false;
        rotationPID.reset();
        forwardPID.reset();
        
        System.out.println("Starting AprilTag alignment...");
    }

    @Override
    public void execute() {
        // Check if target is visible
        if (!limelight.isTargetVisible()) {
            // No target visible - stop the robot
            swerve.drive(new Translation2d(0, 0), 0, false, true);
            SmartDashboard.putString("Alignment Status", "No Target Visible");
            return;
        }
        
        // Get current Limelight values
        double tx = limelight.getTargetOffsetX(); // Horizontal offset
        double ta = limelight.getTargetArea();     // Target area
        
        // Calculate rotation speed to center the target
        // FIXED: Removed the negative sign that was causing it to turn away
        double rotationSpeed = rotationPID.calculate(tx);
        rotationSpeed = Math.max(-MAX_ROTATION_SPEED, Math.min(MAX_ROTATION_SPEED, rotationSpeed));
        
        // Calculate forward speed to reach target distance
        double forwardSpeed = forwardPID.calculate(ta);
        forwardSpeed = Math.max(-MAX_FORWARD_SPEED, Math.min(MAX_FORWARD_SPEED, forwardSpeed));
        
        // Check if aligned
        boolean rotationAligned = Math.abs(tx - TARGET_TX) < TX_TOLERANCE;
        boolean distanceAligned = Math.abs(ta - forwardPID.getSetpoint()) < AREA_TOLERANCE;
        boolean currentlyAligned = rotationAligned && distanceAligned;
        
        // Start settle timer when first aligned
        double currentTime = System.currentTimeMillis() / 1000.0;
        if (currentlyAligned && alignedStartTime == 0.0) {
            alignedStartTime = currentTime;
            System.out.println("Alignment achieved, settling...");
        } else if (!currentlyAligned) {
            alignedStartTime = 0.0; // Reset timer if we lose alignment
        }
        
        // Check if we've been aligned long enough
        aligned = currentlyAligned && (currentTime - alignedStartTime) >= SETTLE_TIME;
        
        // Drive the robot
        swerve.drive(
            new Translation2d(forwardSpeed, 0), // Forward/backward movement (X-axis)
            rotationSpeed,                       // Rotation
            false,                               // Robot-centric
            true                                 // Open loop
        );
        
        // Update SmartDashboard
        SmartDashboard.putNumber("AprilTag TX", tx);
        SmartDashboard.putNumber("AprilTag TA", ta);
        SmartDashboard.putNumber("Rotation Speed", rotationSpeed);
        SmartDashboard.putNumber("Forward Speed", forwardSpeed);
        SmartDashboard.putBoolean("Rotation Aligned", rotationAligned);
        SmartDashboard.putBoolean("Distance Aligned", distanceAligned);
        SmartDashboard.putNumber("Settle Timer", alignedStartTime > 0 ? (currentTime - alignedStartTime) : 0.0);
        SmartDashboard.putString("Alignment Status", 
            aligned ? "ALIGNED" : (alignedStartTime > 0 ? "SETTLING..." : "Aligning..."));
    }

    @Override
    public boolean isFinished() {
        // Finish if aligned or timeout reached
        double currentTime = System.currentTimeMillis() / 1000.0;
        boolean timedOut = (currentTime - startTime) > TIMEOUT_SECONDS;
        
        if (timedOut) {
            System.out.println("AprilTag alignment timed out");
        }
        
        return aligned || timedOut || !limelight.isTargetVisible();
    }

    @Override
    public void end(boolean interrupted) {
        // Stop the robot
        swerve.drive(new Translation2d(0, 0), 0, false, true);
        
        if (interrupted) {
            System.out.println("AprilTag alignment interrupted");
        } else if (aligned) {
            System.out.println("AprilTag alignment complete!");
        } else {
            System.out.println("AprilTag alignment ended without completion");
        }
        
        SmartDashboard.putString("Alignment Status", 
            aligned ? "COMPLETE" : "INCOMPLETE");
    }
}