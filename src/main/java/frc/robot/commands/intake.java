package frc.robot.commands;

import com.ctre.phoenix6.hardware.TalonFX;
import com.fasterxml.jackson.databind.ser.std.NumberSerializers.IntLikeSerializer;

import edu.wpi.first.units.measure.Time;
import edu.wpi.first.wpilibj.Timer;
import frc.robot.Constants;

public class intake {
    //private TalonFX intakeLeftcoral = new TalonFX(Constants.intakecoralLeft);
    private TalonFX indefectorLeft = new TalonFX(Constants.indefectorL);
    private TalonFX indefectorRight = new TalonFX(Constants.indefectorR);
    private TalonFX roller = new TalonFX(Constants.shelfRoller);
    private TalonFX algeaRoller = new TalonFX(Constants.algeaRoller);
    private TalonFX algeaArm = new TalonFX(Constants.algeaArm);
    private TalonFX climb = new TalonFX(Constants.climber);
    private TalonFX elevator = new TalonFX(Constants.elevatorL);

  
    public void climbIn(){
        climb.set(.5);
    }

    public void climbOut(){
        climb.set(-.75);
    }

    
    public void intakeIn(){
       // intakeLeftcoral.set(.9);// to go up
        indefectorLeft.set(-1);
        indefectorRight.set(-1
        );
    }
    public void algeaRollerIn(){
        algeaRoller.set(1);
     }

    public void algeaRollerOut(){
        algeaRoller.set(-1);
     }

     public void algeaUp(){
        algeaArm.set(-.2);
     }

     public void algeaDown(){
        algeaArm.set(.2);
     }

     public void oneElevator(){
        indefectorLeft.set(.2);
        indefectorRight.set(-.06);
     }


    public void intakeOut(){
        indefectorLeft.set(.15);
        indefectorRight.set(-.15);
        algeaRoller.set(-1);
    }
    
    public void stop(){
        indefectorLeft.set(0);
        indefectorRight.set(0);
        roller.set(0);
        algeaRoller.set(0);
        algeaArm.set(0);
        climb.set(0);
        elevator.set(0);
    }

    
}
