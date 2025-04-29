package frc.robot.commands;

import frc.robot.subsystems.AlgaeMotorSubsystem;
import edu.wpi.first.wpilibj2.command.Command;

public class RunAlgaeMotorConstantly extends Command {

    private final AlgaeMotorSubsystem algaeMotorSubsystem;

    public RunAlgaeMotorConstantly(AlgaeMotorSubsystem subsystem) {
        this.algaeMotorSubsystem = subsystem;
        addRequirements(subsystem);
    }

    @Override
    public void initialize() {
        algaeMotorSubsystem.setAlgaeMotorPower(0.01);
    }

    @Override
    public void execute() {
        // Keep setting power to 0.04 continuously
        algaeMotorSubsystem.setAlgaeMotorPower(0.01);
    }

    @Override
    public boolean isFinished() {
        return false; // Never finish, run indefinitely
    }

    @Override
    public void end(boolean interrupted) {
        // Optional: Stop the motor when interrupted
        if (interrupted) {
            algaeMotorSubsystem.setAlgaeMotorPower(0);
        }
    }
}