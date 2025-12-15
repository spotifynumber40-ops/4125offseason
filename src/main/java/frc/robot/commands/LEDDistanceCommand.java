package frc.robot.commands;

import frc.robot.subsystems.LEDSubsystem;
import frc.robot.subsystems.RangeSensor;
import edu.wpi.first.wpilibj2.command.Command;

public class LEDDistanceCommand extends Command {
    private final RangeSensor rangeSensor;
    private final LEDSubsystem ledSubsystem;
    
    // Distance thresholds in feet
    private static final double CLOSE_THRESHOLD = 0.5; // Turn red when closer than 0.5 feet
    private static final double MEDIUM_THRESHOLD = 1.0; // Turn yellow between 0.5-1.0 feet
    
    public LEDDistanceCommand(RangeSensor rangeSensor, LEDSubsystem ledSubsystem) {
        this.rangeSensor = rangeSensor;
        this.ledSubsystem = ledSubsystem;
        addRequirements(rangeSensor, ledSubsystem);
    }
    
    @Override
    public void execute() {
        double distance = rangeSensor.getDistanceInFeet();
        
        // Set LED color based on distance
        if (distance < CLOSE_THRESHOLD) {
            // Very close - blinking red
            ledSubsystem.setBlinkingRed();
        } else if (distance < MEDIUM_THRESHOLD) {
            // Medium distance - solid yellow
            ledSubsystem.setColor(LEDSubsystem.LEDColors.YELLOW);
            ledSubsystem.setMode(LEDSubsystem.LEDModes.SOLID);
        } else {
            // Far away - green or off
            ledSubsystem.setGreen();
        }
    }
    
    @Override
    public boolean isFinished() {
        // This command never finishes on its own
        return false;
    }
    
    @Override
    public void end(boolean interrupted) {
        // Turn off LEDs when command ends
        ledSubsystem.turnOff();
    }
}