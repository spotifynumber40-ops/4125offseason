package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import frc.robot.subsystems.Swerve;
import frc.robot.subsystems.LimelightSubsytem;

public class AlignToAprilTag extends SequentialCommandGroup {

public AlignToAprilTag(Swerve swerveDrive, LimelightSubsytem limelightSubsystem, double targetTX) {
addCommands(
new DriveToAprilTagArea(swerveDrive, limelightSubsystem),
new MoveToTXValue(swerveDrive, limelightSubsystem, targetTX)
);
}
}