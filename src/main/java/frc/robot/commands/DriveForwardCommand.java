package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Swerve;
import edu.wpi.first.math.geometry.Translation2d;

public class DriveForwardCommand extends Command {
    private final Swerve swerve;
    private final double distanceMeters;
    private final double speed;
    private double initialPose;

    public DriveForwardCommand(Swerve swerve, double distanceMeters, double speed) {
        this.swerve = swerve;
        this.distanceMeters = distanceMeters;
        this.speed = speed;
        addRequirements(swerve);
    }

    @Override
    public void initialize() {
        initialPose = swerve.getPose().getX(); // Get initial X position
    }

    @Override
    public void execute() {
        swerve.drive(new Translation2d(speed, 0), 0, false, false); // Move forward
    }

    @Override
    public boolean isFinished() {
        return (swerve.getPose().getX() - initialPose) >= distanceMeters; // Stop when moved desired distance
    }

    @Override
    public void end(boolean interrupted) {
        swerve.stop(); // Stop the robot
    }
}
