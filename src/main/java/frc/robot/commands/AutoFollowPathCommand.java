package frc.robot.commands;

import com.pathplanner.lib.commands.PathPlannerAuto;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
//import frc.robot.subsystems.PathPlannerSubsystem;
import frc.robot.subsystems.IntakeSubsystem;
import com.ctre.phoenix6.hardware.TalonFX;
import java.util.List;

/*public class AutoFollowPathCommandPath extends SequentialCommandGroup {
    public AutoFollowPathCommandPath(
            PathPlannerSubsystem pathSubsystem,
            String path1,
            String path2,
            IntakeSubsystem intake,
            List<TalonFX> motors,
            double rotations) {
        
        PathPlannerAuto followFirstPath = new PathPlannerAuto(path1);
        MoveMotorDistance moveMotors = new MoveMotorDistance(motors, rotations);
        PathPlannerAuto followSecondPath = new PathPlannerAuto(path2);

        addCommands(
            followFirstPath,  // ✅ Follow first path
            moveMotors,       // ✅ Move motors (or any other command)
            followSecondPath  // ✅ Follow second path
        );
    }
}
*/