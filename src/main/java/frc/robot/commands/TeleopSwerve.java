package frc.robot.commands;

import frc.robot.Constants;
import frc.robot.subsystems.Swerve;
import java.util.function.BooleanSupplier;
import java.util.function.DoubleSupplier;
import edu.wpi.first.math.MathUtil;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.wpilibj2.command.Command;

public class TeleopSwerve extends Command {    
    private final Swerve s_Swerve;    
    private final DoubleSupplier translationSup;
    private final DoubleSupplier strafeSup;
    private final DoubleSupplier rotationSup;
    private final BooleanSupplier robotCentricSup;
    private final BooleanSupplier leftBumperSup;
    private final BooleanSupplier rightBumperSup;
    private final BooleanSupplier forwardButtonSup;

    private static final double BUMPER_STRAFE_SPEED = 0.05; // Adjust if needed    private static final double BUMPER_STRAFE_SPEED = 0.05; // Adjust if needed
    private static final double FORWARD_SPEED = 0.05; // Adjust if needed


    public TeleopSwerve(Swerve s_Swerve, DoubleSupplier translationSup, DoubleSupplier strafeSup, 
                        DoubleSupplier rotationSup, BooleanSupplier robotCentricSup,
                        BooleanSupplier leftBumperSup, BooleanSupplier rightBumperSup, BooleanSupplier forwardButtonSup) { 
        this.s_Swerve = s_Swerve;
        addRequirements(s_Swerve);

        this.translationSup = translationSup;
        this.strafeSup = strafeSup;
        this.rotationSup = rotationSup;
        this.robotCentricSup = robotCentricSup;
        this.leftBumperSup = leftBumperSup;
        this.rightBumperSup = rightBumperSup;
        this.forwardButtonSup = forwardButtonSup;
    }

    @Override
    public void execute() {
        /* Get Values, Apply Deadband */
        double translationVal = MathUtil.applyDeadband(translationSup.getAsDouble(), Constants.stickDeadband);
        double strafeVal = MathUtil.applyDeadband(strafeSup.getAsDouble(), Constants.stickDeadband);
        double rotationVal = MathUtil.applyDeadband(rotationSup.getAsDouble(), Constants.stickDeadband);

        if (forwardButtonSup.getAsBoolean()) {
            translationVal = FORWARD_SPEED;
        }

        /* Only Override Joystick Strafe When a Bumper is Pressed */
        if (leftBumperSup.getAsBoolean()) {
            strafeVal = BUMPER_STRAFE_SPEED; // Strafe left
        } else if (rightBumperSup.getAsBoolean()) {
            strafeVal = -BUMPER_STRAFE_SPEED; // Strafe right
        } 
        // ✅ If no bumper is pressed, keep joystick strafe value

        /* Drive */
        s_Swerve.drive(
            new Translation2d(translationVal, strafeVal).times(Constants.Swerve.maxSpeed), 
            rotationVal * Constants.Swerve.maxAngularVelocity, 
            !robotCentricSup.getAsBoolean(), 
            true
        );
    }
}
