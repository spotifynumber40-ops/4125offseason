package frc.robot.commands;

import frc.robot.subsystems.IntakeSubsystem;
import frc.robot.subsystems.RangeSensor;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj.Timer;

public class MonitorDistanceCommand extends Command {
    private final RangeSensor rangeSensor;
    private final IntakeSubsystem intake1;
    private final double minThreshold = 0.043; // 0.6 inches converted to feet
    private final double maxThreshold = 0.1; // 4 inches converted to feet
    private final Timer timer = new Timer();
    private boolean runningBackward = false;
    private final double backwardSpeed = 0.07; // Reduced speed for backward motion

    public MonitorDistanceCommand(RangeSensor rangeSensor, IntakeSubsystem indefector) {
        this.rangeSensor = rangeSensor;
        this.intake1 = indefector;
        addRequirements(rangeSensor, indefector);
    }

    @Override
    public void execute() {
        double currentDistance = rangeSensor.getDistanceInFeet();

        if (currentDistance > minThreshold && currentDistance <= maxThreshold && !runningBackward) {
            intake1.intakeAuto();
            runningBackward = false;
        } else if (!runningBackward) {
            // Start running backward with reduced speed
            intake1.intakeOut(backwardSpeed); // Use the new backward speed
            timer.reset();
            timer.start();
            runningBackward = true;
        }

        // Stop after 0.3 seconds
        if (runningBackward && timer.hasElapsed(0.3)) {
            intake1.stop();
            timer.stop();
            runningBackward = false;
            this.cancel();
        }
    }

    @Override
    public boolean isFinished() {
        return false;
    }

    @Override
    public void end(boolean interrupted) {
        intake1.stop();
    }
}