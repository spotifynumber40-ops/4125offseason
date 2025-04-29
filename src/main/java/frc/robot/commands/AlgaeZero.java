package frc.robot.commands;

import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj.motorcontrol.Talon;
import edu.wpi.first.wpilibj2.command.InstantCommand;

public class AlgaeZero extends InstantCommand {
    private final TalonFX motor4;
    


    public AlgaeZero(TalonFX motor4) {
        this.motor4 = motor4;
    }

    @Override
    public void initialize(){
        motor4.setPosition(0);
        System.out.println("encoder 0!!!");
    }

}
