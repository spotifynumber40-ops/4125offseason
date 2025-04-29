package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.CANrange;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class RangeSensor extends SubsystemBase {
    private final CANrange rangeSensor;

    public RangeSensor(int canID) {
        rangeSensor = new CANrange(canID); // ✅ Initialize the CANrange sensor
    }

    public double getDistanceInFeet() {
        return rangeSensor.getDistance().getValueAsDouble(); // ✅ Get distance from the sensor
    }

    @Override
    public void periodic() {
        double distance = getDistanceInFeet(); // ✅ Read distance

        // ✅ Update Shuffleboard continuously
        SmartDashboard.putNumber("CANrange Distance (Feet)", distance);
    }
}
