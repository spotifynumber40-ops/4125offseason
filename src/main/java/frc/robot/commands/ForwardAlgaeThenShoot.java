package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import edu.wpi.first.wpilibj2.command.WaitCommand;
//import frc.robot.subsystems.IndefectorSubsystem;
import frc.robot.subsystems.Swerve;
import com.ctre.phoenix6.hardware.TalonFX;
import java.util.List;
import frc.robot.subsystems.IntakeSubsystem;
import frc.robot.commands.intake;
//
//
//      I CHANGED THIS LAST NIGHT
//
//
//
//
public class ForwardAlgaeThenShoot extends SequentialCommandGroup {
    public ForwardAlgaeThenShoot(IntakeSubsystem intake) {
        addCommands(
            new InstantCommand(() -> intake.algeaUp()),
            new WaitCommand(.05),
            new InstantCommand(() -> intake.algeaRollerOut()),
            new WaitCommand(.3),
            new InstantCommand(() -> intake.stop())
        );
    }
}
