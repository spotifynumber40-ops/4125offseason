package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class IntakeSubsystem extends SubsystemBase {
    private TalonFX indefectorLeft = new TalonFX(Constants.indefectorL);
    private TalonFX indefectorRight = new TalonFX(Constants.indefectorR);
    private TalonFX roller = new TalonFX(Constants.shelfRoller);
    private TalonFX algeaRoller = new TalonFX(Constants.algeaRoller);
    private TalonFX algeaArm = new TalonFX(Constants.algeaArm);
    private TalonFX climb = new TalonFX(Constants.climber);

    public void climbIn() {
        climb.set(0.5);
    }

    public void climbOut() {
        climb.set(-0.75);
    }

    public void intakeAuto() {
        indefectorLeft.set(0.1);
        indefectorRight.set(-0.1);
    }

    public void intakeIn() {
        indefectorLeft.set(0.1);
        indefectorRight.set(-0.1);
    }

    public void runIntake() {
        indefectorLeft.set(0.1);
        indefectorRight.set(-0.1);
    }

    public void algeaRollerIn() {
        algeaRoller.set(1);
    }

    public void algeaRollerOut() {
        algeaRoller.set(-1);
    }

    public void algeaUp() {
        algeaArm.set(-0.5);
    }

    public void algeaDown() {
        algeaArm.set(0.1);
    }

    // Modified intakeOut to accept a speed parameter
    public void intakeOut(double speed) {
        indefectorLeft.set(-speed);
        indefectorRight.set(speed);
    }

    // Overloaded intakeOut method to maintain existing functionality
    public void intakeOut() {
        intakeOut(0.01); // Default speed if no parameter is provided
    }

    public void stop() {
        indefectorLeft.set(0);
        indefectorRight.set(0);
        roller.set(0);
        algeaRoller.set(0);
        algeaArm.set(0);
        climb.set(0);
    }
}