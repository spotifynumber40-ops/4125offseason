package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import edu.wpi.first.wpilibj2.command.WaitCommand;
import edu.wpi.first.wpilibj2.command.InstantCommand;
import com.ctre.phoenix6.hardware.TalonFX;
import java.util.List;

public class ElevatorThenAlgaeUp extends SequentialCommandGroup {

    public ElevatorThenAlgaeUp(List<TalonFX> elevatorMotors, List<TalonFX> motors, double elevatorRotations) {

        intake myIntake = new intake(); // Create an instance of the intake class

        addCommands(
            new MoveMotorDistance(elevatorMotors, elevatorRotations),
            new SetMotorPercentOutput(motors, 0.16),
            new WaitCommand(.3), 
            new InstantCommand(() -> myIntake.algeaDown()),
            new WaitCommand(.3), 
            new InstantCommand(() -> myIntake.stop()) // Call the algeaUp function
        );
    }
}