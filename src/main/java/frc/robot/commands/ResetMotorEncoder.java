package frc.robot.commands;

import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj.motorcontrol.Talon;
import edu.wpi.first.wpilibj2.command.InstantCommand;

public class ResetMotorEncoder extends InstantCommand {
    private final TalonFX motor1;
    private final TalonFX motor2;
    private final TalonFX motor4;



    public ResetMotorEncoder(TalonFX motor1, TalonFX motor2, TalonFX motor4) {
        this.motor1 = motor1;
        this.motor2 = motor2;
        this.motor4 = motor4;
    }

    @Override
    public void initialize(){
        motor1.setPosition(0);
        motor2.setPosition(0);
        motor4.setPosition(0);
        System.out.println("encoder 0!!!");
    }

}
