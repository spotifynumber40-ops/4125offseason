package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class ElevatorSubsystem extends SubsystemBase {
    private final TalonFX elevatorMotorL = new TalonFX(Constants.elevatorL);
    private final TalonFX elevatorMotorR = new TalonFX(Constants.elevatorR);
    //private final TalonFX intakeL = new TalonFX(Constants.intakecoralLeft);
    private final TalonFX intakeR = new TalonFX(Constants.intakecoralRight);



    private static final double TICKS_PER_ROTATION = 1.0; // Standard TalonFX encoder resolution
    private static final double TARGET_ROTATIONS = 20.0; // Stop at 20 rotations

    public ElevatorSubsystem() {}

    /** Moves the elevator up */
    public void moveUp() {
      //  intakeL.set(-0.5);
        intakeR.set(-0.5);
    }

    /** Moves the elevator down */
    public void moveDown() {
      //  intakeL.set(0.5);
        intakeR.set(0.5);
    }
    /** Stops the elevator */
    public void stop() {
      //  intakeL.set(0);
        intakeR.set(0);
    }

    /** Returns true if both motors have reached 20 rotations */
    public boolean hasReachedTarget() {
       // double positionL = intakeL.getPosition().getValueAsDouble();
        double positionR = intakeR.getPosition().getValueAsDouble();

        return  
               (positionR >= TARGET_ROTATIONS * TICKS_PER_ROTATION);
    }
}
