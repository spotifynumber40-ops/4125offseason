package frc.robot.subsystems;

import edu.wpi.first.networktables.NetworkTable;
import edu.wpi.first.networktables.NetworkTableEntry;
import edu.wpi.first.networktables.NetworkTableInstance;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class LEDSubsystem extends SubsystemBase {
    private final NetworkTable ledTable;
    private final NetworkTableEntry colorEntry;
    private final NetworkTableEntry modeEntry;
    
    // LED Color Constants
    public static class LEDColors {
        public static final String RED = "255,0,0";
        public static final String GREEN = "0,255,0";
        public static final String BLUE = "0,0,255";
        public static final String YELLOW = "255,255,0";
        public static final String PURPLE = "128,0,128";
        public static final String WHITE = "255,255,255";
        public static final String OFF = "0,0,0";
    }
    
    // LED Mode Constants
    public static class LEDModes {
        public static final String SOLID = "solid";
        public static final String BLINK = "blink";
        public static final String BREATHE = "breathe";
        public static final String RAINBOW = "rainbow";
        public static final String CHASE = "chase";
    }
    
    public LEDSubsystem() {
        // Get NetworkTables instance and create a table for LED control
        ledTable = NetworkTableInstance.getDefault().getTable("leds");
        
        // Create entries for color and mode
        colorEntry = ledTable.getEntry("color");
        modeEntry = ledTable.getEntry("mode");
        
        // Set default values
        setColor(LEDColors.OFF);
        setMode(LEDModes.SOLID);
    }
    
    /**
     * Sets the LED color using RGB values (0-255)
     * @param r Red value (0-255)
     * @param g Green value (0-255)
     * @param b Blue value (0-255)
     */
    public void setColor(int r, int g, int b) {
        String colorString = r + "," + g + "," + b;
        colorEntry.setString(colorString);
    }
    
    /**
     * Sets the LED color using a predefined color string
     * @param color Color string in format "R,G,B"
     */
    public void setColor(String color) {
        colorEntry.setString(color);
    }
    
    /**
     * Sets the LED animation mode
     * @param mode Mode string (solid, blink, breathe, rainbow, chase)
     */
    public void setMode(String mode) {
        modeEntry.setString(mode);
    }
    
    /**
     * Convenience method to set LEDs to red
     */
    public void setRed() {
        setColor(LEDColors.RED);
        setMode(LEDModes.SOLID);
    }
    
    /**
     * Convenience method to set LEDs to green
     */
    public void setGreen() {
        setColor(LEDColors.GREEN);
        setMode(LEDModes.SOLID);
    }
    
    /**
     * Convenience method to set LEDs to blinking red
     */
    public void setBlinkingRed() {
        setColor(LEDColors.RED);
        setMode(LEDModes.BLINK);
    }
    
    /**
     * Convenience method to turn off LEDs
     */
    public void turnOff() {
        setColor(LEDColors.OFF);
        setMode(LEDModes.SOLID);
    }
    
    @Override
    public void periodic() {
        // This method will be called once per scheduler run
    }
}