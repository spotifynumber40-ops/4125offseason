package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import frc.robot.subsystems.Swerve;
import frc.robot.subsystems.LimelightSubsytem;

public class StopAndMoveToTX extends SequentialCommandGroup {

    public StopAndMoveToTX(Swerve swerveDrive, LimelightSubsytem limelightSubsystem, double targetTX, double moveSpeed) {
        addCommands(
           // new DriveToAprilTagArea(swerveDrive, limelightSubsystem),
           // new MoveToTXValue(swerveDrive, limelightSubsystem, targetTX, moveSpeed)
        );
    }
}