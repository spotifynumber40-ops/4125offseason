package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class AlgaeMotorSubsystem extends SubsystemBase {

    private final TalonFX algaeMotor;

    public AlgaeMotorSubsystem(TalonFX motor) {
        this.algaeMotor = motor;
    }

    public void setAlgaeMotorPower(double power) {
        algaeMotor.set(power);
    }

    @Override
    public void periodic() {
        // Put code here to be run every loop
    }
}