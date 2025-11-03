
package frc.robot.commands;

import com.ctre.phoenix6.hardware.TalonFX;
import edu.wpi.first.wpilibj2.command.Command;
import java.util.List;

public class SetMotorPercentOutput extends Command {
    private final List<TalonFX> motors;
    private final double percentOutput;

    public SetMotorPercentOutput(List<TalonFX> motors, double percentOutput) {
        this.motors = motors;
        this.percentOutput = percentOutput;
        addRequirements(); // No subsystem required
    }

    @Override
    public void initialize() {
        for (TalonFX motor : motors) {
            motor.set(percentOutput);
        }
    }

    @Override
    public boolean isFinished() {
        return true; // Command finishes immediately
    }

    @Override
    public void end(boolean interrupted) {
        // Optionally, you could set the motors to 0 here if needed.
    }
}