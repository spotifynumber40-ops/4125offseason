package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Swerve;
import frc.robot.subsystems.LimelightSubsytem;
import edu.wpi.first.math.geometry.Translation2d;

public class DriveToAprilTagArea extends Command {

private final Swerve swerveDrive;
private final LimelightSubsytem limelightSubsystem;
private static final double TA_THRESHOLD = 3.0; // Target area threshold

public DriveToAprilTagArea(Swerve swerveDrive, LimelightSubsytem limelightSubsystem) {
this.swerveDrive = swerveDrive;
this.limelightSubsystem = limelightSubsystem;
addRequirements(swerveDrive, limelightSubsystem);
}

@Override
public void execute() {
if (limelightSubsystem.isTargetVisible() && limelightSubsystem.getTargetArea() < TA_THRESHOLD) {
swerveDrive.drive(new Translation2d(0.2, 0), 0, false, false); // Move forward
} else {
swerveDrive.drive(new Translation2d(0, 0), 0, false, false); // Stop if no target or ta >= threshold
}
}

@Override
public boolean isFinished() {
return !limelightSubsystem.isTargetVisible() || limelightSubsystem.getTargetArea() >= TA_THRESHOLD;
}

@Override
public void end(boolean interrupted) {
swerveDrive.drive(new Translation2d(0, 0), 0, true, false); // Stop the robot
}
}