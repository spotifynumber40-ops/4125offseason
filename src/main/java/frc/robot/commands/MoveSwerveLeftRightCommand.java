package frc.robot.commands;

import edu.wpi.first.math.kinematics.ChassisSpeeds;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Swerve;

public class MoveSwerveLeftRightCommand extends Command {
    private final Swerve swerveDrive;
    private final double targetMeters;
    private final boolean moveLeft;
    private double initialPosition;

    private static final double WHEEL_CIRCUMFERENCE = 0.319; // Example: 12.56 inches (converted to meters)
    private static final double GEAR_RATIO = 6.75; // Your swerve drive's gear ratio
    private static final double METERS_PER_ROTATION = WHEEL_CIRCUMFERENCE / GEAR_RATIO; 

    public MoveSwerveLeftRightCommand(Swerve swerveDrive, boolean moveLeft) {
        this.swerveDrive = swerveDrive;
        this.moveLeft = moveLeft;
        this.targetMeters = 5 * METERS_PER_ROTATION; // Convert rotations to meters
        addRequirements(swerveDrive);
    }

    @Override
    public void initialize() {
        initialPosition = swerveDrive.getAverageEncoderPosition(); // Get initial position
        System.out.println("Starting MoveSwerveLeftRightCommand: Moving " + (moveLeft ? "Left" : "Right"));
    }

    @Override
    public void execute() {
        double speed = moveLeft ? -0.5 : 0.5; // Negative for left, positive for right
        swerveDrive.drive(new ChassisSpeeds(0, speed, 0)); // Strafe left or right
    }

    @Override
    public boolean isFinished() {
        double currentPosition = swerveDrive.getAverageEncoderPosition();
        double distanceTraveled = Math.abs(currentPosition - initialPosition);
        System.out.println("Traveled: " + distanceTraveled + "m, Target: " + targetMeters + "m");

        return distanceTraveled >= targetMeters;
    }

    @Override
    public void end(boolean interrupted) {
        swerveDrive.stop();
        System.out.println("MoveSwerveLeftRightCommand Ended");
    }
}
