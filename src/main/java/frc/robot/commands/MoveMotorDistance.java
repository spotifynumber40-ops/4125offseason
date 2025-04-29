package frc.robot.commands;

import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.NeutralModeValue;
import com.ctre.phoenix6.controls.MotionMagicVoltage;
import com.ctre.phoenix6.configs.TalonFXConfiguration;

import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Constants;

import java.util.List;

public class MoveMotorDistance extends Command {
    private final List<TalonFX> motors;  // List of motors to control
    private final double targetRotations; 
    private static final double TICKS_PER_ROTATION = 3.5; // TalonFX encoder ticks per rotation
    private final MotionMagicVoltage motionMagic;

    public MoveMotorDistance(List<TalonFX> motors, double targetRotations) {
        this.motors = motors;
        this.targetRotations = targetRotations;
        this.motionMagic = new MotionMagicVoltage(0); // Placeholder, updated per motor
        addRequirements(); // No subsystem required
        
    }

    @Override
    public void initialize() {
        for (TalonFX motor : motors) {
    
            motor.setNeutralMode(NeutralModeValue.Brake);
           
    
            // ✅ Apply configuration immediately after setting Brake mode
            TalonFXConfiguration configs = new TalonFXConfiguration();
            configs.MotorOutput.NeutralMode = NeutralModeValue.Brake; // Explicitly set Brake mode in config
    
            motor.getConfigurator().apply(configs); // 🔹 Apply Brake Mode config
    
            double targetTicks = targetRotations * TICKS_PER_ROTATION; // Convert rotations to encoder ticks
            motor.setPosition(0);
            

            // Motion Magic Configs
            configs.Feedback.SensorToMechanismRatio = 1.0;
            configs.Slot0.kP = 0.2;
            configs.Slot0.kI = 0.0;
            configs.Slot0.kD = 0.05;
            configs.MotionMagic.MotionMagicCruiseVelocity = 80;
            configs.MotionMagic.MotionMagicAcceleration = 20;
    
            motor.getConfigurator().apply(configs); // 🔹 Apply Motion Magic Config
    
            // 🛠️ Set Motion Magic target position (DO NOT RESET ENCODER)
            motionMagic.Position = targetTicks;
            motor.setControl(motionMagic);

            SmartDashboard.putNumber("TargetTicks", targetTicks);
            SmartDashboard.putNumber("motionMagic", motionMagic.Position);
            System.out.println("Moving motor " + motor.getDeviceID() + " to " + targetRotations + " rotations.");
        }
    }
    

    @Override
    public boolean isFinished() {
        for (TalonFX motor : motors) {
            double targetTicks = targetRotations * TICKS_PER_ROTATION;
            if (Math.abs(motor.getPosition().getValueAsDouble() - targetTicks) > 15) {
                return false; // If any motor hasn't reached the target, command is not finished
            }
        
        }
        return true; // All motors reached their targets
    }

    @Override
    public void end(boolean interrupted) {
        for (TalonFX motor : motors) {
            motor.set(0); // Stop all motors
            System.out.println("Motor " + motor.getDeviceID() + " reached target. Stopping.");
        }
    }

    public void resetMotorPosition(){
        for (TalonFX motor : motors) {
            motor.setPosition(0);
        }
        System.out.println("reached target!");
    }


}
