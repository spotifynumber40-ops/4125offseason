package frc.robot.commands;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.NeutralModeValue;
import com.ctre.phoenix6.controls.MotionMagicVoltage;
import com.ctre.phoenix6.configs.TalonFXConfiguration;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Constants;

public class AlgaePosition extends Command {
    private final TalonFX motor;
    private final double targetRotations; // Make it a member variable
    private final MotionMagicVoltage motionMagic;
    private double startTime;

    public AlgaePosition(TalonFX motor, double targetRotations) { // Add targetRotations as a parameter
        this.motor = motor;
        this.targetRotations = targetRotations; // Assign the parameter to the member variable
        this.motionMagic = new MotionMagicVoltage(0);
        addRequirements();
    }

    @Override
    public void initialize() {
        motor.setNeutralMode(NeutralModeValue.Brake);

        double targetTicks = targetRotations * Constants.TICKS_PER_ROTATION;

        motionMagic.Position = targetTicks;
        motor.setControl(motionMagic);

        SmartDashboard.putNumber("TargetTicks", targetTicks);
        SmartDashboard.putNumber("motionMagic", motionMagic.Position);
        System.out.println("Moving motor " + motor.getDeviceID() + " to " + targetRotations + " rotations.");
        startTime = System.currentTimeMillis();
    }

    @Override
    public boolean isFinished() {
        double targetTicks = targetRotations * Constants.TICKS_PER_ROTATION;
        if (Math.abs(motor.getPosition().getValueAsDouble() - targetTicks) > Constants.POSITION_TOLERANCE || (System.currentTimeMillis() - startTime > 5000)) {
            return false;
        }
        return true;
    }

    @Override
    public void end(boolean interrupted) {
        motor.set(0);
        System.out.println("Motor " + motor.getDeviceID() + " reached target. Stopping.");
    }
    
}
