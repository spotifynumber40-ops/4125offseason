package frc.robot.commands;

import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.units.measure.Time;
import edu.wpi.first.wpilibj.Timer;
import frc.robot.Constants;

public class elevatorTest {
    private TalonFX EL = new TalonFX(Constants.elevatorL);
    private TalonFX ER = new TalonFX(Constants.elevatorR);

    
    
    private Timer intakeTimer;
    
    public void elevatorDown(){
       // intakemoveLeft.set(-.15);
       EL.set(-.2);
       ER.set(-.2);
    }

    public void elevatorUp(){
        EL.set(.1);
        ER.set(.1);    
    }
    public void elevatorHold(){
        EL.set(.04);
        ER.set(.04);    
    }

    
    
    public void stop(){
        EL.set(.00);
        ER.set(.00);
    }

 

}