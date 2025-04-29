package frc.robot.commands;

import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.NeutralModeValue;

import edu.wpi.first.units.measure.Time;
import edu.wpi.first.wpilibj.Timer;
import frc.robot.Constants;

public class IntakeMove {
    private TalonFX intakemoveLeft = new TalonFX(Constants.intakeleftMove);
   // private TalonFX intakemoveRight = new TalonFX(Constants.intakerightMove);

     public IntakeMove() {
        configureMotors();
    }

    private void configureMotors() {
        // ✅ Set both intake motors to Brake mode
       intakemoveLeft.setNeutralMode(NeutralModeValue.Brake);
      //  intakemoveRight.setNeutralMode(NeutralModeValue.Brake);

    }
    
      
    
    private Timer intakeTimer;
    
    public void intakeleftDown(){
       intakemoveLeft.set(-.15);
    }

    public void intakeleftUp(){
        intakemoveLeft.set(.15);
    }

   
    public void stop(){
       intakemoveLeft.set(0);
    }

    
}
