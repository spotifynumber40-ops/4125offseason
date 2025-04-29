package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.ElevatorSubsystem;

public class ElevatorCommand extends Command {
    private final ElevatorSubsystem elevator;

    public ElevatorCommand(ElevatorSubsystem elevator) {
        this.elevator = elevator;
        addRequirements(elevator);
    }

    @Override
    public void initialize() {
        elevator.moveUp();
    }

    @Override
    public void execute() {
        if (elevator.hasReachedTarget()) {
            elevator.stop();
        }
    }

    @Override
    public boolean isFinished() {
        return elevator.hasReachedTarget();
    }

    @Override
    public void end(boolean interrupted) {
        elevator.stop();
    }
}
