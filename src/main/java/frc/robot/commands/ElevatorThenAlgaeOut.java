package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import edu.wpi.first.wpilibj2.command.WaitCommand;
import com.ctre.phoenix6.hardware.TalonFX;
import java.util.List;
import frc.robot.commands.intake; //Assuming your intake class is in the commands package.

public class ElevatorThenAlgaeOut extends SequentialCommandGroup {
    public ElevatorThenAlgaeOut(List<TalonFX> elevatorMotors, TalonFX algaeMotor, double elevatorRotations) {

        //Create an instance of the intake class.
        intake myIntake = new intake();

        addCommands(
            new MoveMotorDistance(elevatorMotors, elevatorRotations),
            new SetMotorPercentOutput(elevatorMotors, 0.07), // 0.04 percent output
            new WaitCommand(0.2),
            new InstantCommand(() -> myIntake.algeaUp()),
            new WaitCommand(.2),
            new InstantCommand(() -> myIntake.stop())
        );
    }
}