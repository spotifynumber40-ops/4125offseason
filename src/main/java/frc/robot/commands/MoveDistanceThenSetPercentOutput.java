package frc.robot.commands;

import com.ctre.phoenix6.hardware.TalonFX;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import java.util.List;

public class MoveDistanceThenSetPercentOutput extends SequentialCommandGroup {
    public MoveDistanceThenSetPercentOutput(List<TalonFX> motors, double rotations) {
        addCommands(
            new MoveMotorDistance(motors, rotations),
            new SetMotorPercentOutput(motors, 0.05) // 0.04 percent output
        );
    }
}