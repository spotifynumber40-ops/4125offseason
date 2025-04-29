package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.Swerve;
import frc.robot.subsystems.LimelightSubsytem;
import edu.wpi.first.math.geometry.Translation2d;

public class MoveToTXValue extends Command {

private final Swerve swerveDrive;
private final LimelightSubsytem limelightSubsystem;
private final double txTarget; // Instance variable for the target TX value
private static final double MOVE_SPEED = 0.2; // Adjust as needed

public MoveToTXValue(Swerve swerveDrive, LimelightSubsytem limelightSubsystem, double targetTX) {
this.swerveDrive = swerveDrive;
this.limelightSubsystem = limelightSubsystem;
this.txTarget = targetTX; // Store the passed-in target value
addRequirements(swerveDrive, limelightSubsystem);
}

@Override
public void execute() {
double currentTX = limelightSubsystem.getTargetOffsetX();
System.out.println("Current TX: " + currentTX); // Print tx value for debugging

if (limelightSubsystem.isTargetVisible() && currentTX >= txTarget) {
swerveDrive.drive(new Translation2d(0, MOVE_SPEED), 0, false, false); // Move in the Y direction
} else {
swerveDrive.drive(new Translation2d(0, 0), 0, false, false); // Stop if no target or tx < target
}
}

@Override
public boolean isFinished() {
double currentTX = limelightSubsystem.getTargetOffsetX();
return !limelightSubsystem.isTargetVisible() || currentTX < txTarget;
}

@Override
public void end(boolean interrupted) {
swerveDrive.drive(new Translation2d(0, 0), 0, true, false); // Stop the robot
}
}