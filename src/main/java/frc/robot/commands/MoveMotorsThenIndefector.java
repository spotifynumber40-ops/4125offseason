package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import edu.wpi.first.wpilibj2.command.WaitCommand;
//import frc.robot.subsystems.IndefectorSubsystem;
import frc.robot.subsystems.Swerve;
import com.ctre.phoenix6.hardware.TalonFX;
import java.util.List;

public class MoveMotorsThenIndefector extends SequentialCommandGroup {
    public MoveMotorsThenIndefector(List<TalonFX> motors, double rotations, Swerve swerve) {
        addCommands(
          //  new DriveForwardCommand(swerve, 0.01, 0.2),
            //new InstantCommand(() -> swerve.stop()),
            new MoveMotorDistance(motors, rotations),  
            new WaitCommand(0.2)
           // new 
        );
    }
}
