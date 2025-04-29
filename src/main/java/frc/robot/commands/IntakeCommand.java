package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.IntakeSubsystem;
import edu.wpi.first.wpilibj.Timer;

public class IntakeCommand extends Command {
    private final IntakeSubsystem intake;
    private final Timer timer = new Timer();
    private static final double RUN_TIME = 3.0; // Run intake for 3 seconds

    public IntakeCommand(IntakeSubsystem intake) {
        this.intake = intake;
        addRequirements(intake);
    }

    @Override
    public void initialize() {
        timer.reset();
        timer.start();
        intake.runIntake();
    }

    @Override
    public boolean isFinished() {
        return timer.get() >= RUN_TIME;
    }

    @Override
    public void end(boolean interrupted) {
        intake.stop();
    }
}
