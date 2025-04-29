package frc.robot.autos;

import frc.robot.Constants;
import frc.robot.commands.MoveMotorDistance;
import frc.robot.commands.MoveMotorsThenIndefector;
import frc.robot.commands.StopAndMoveToTX;
import frc.robot.commands.intake;
import frc.robot.subsystems.LimelightSubsytem;
import frc.robot.subsystems.Swerve;

import java.util.List;

import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.math.controller.ProfiledPIDController;
import edu.wpi.first.math.controller.RamseteController;
import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.math.kinematics.ChassisSpeeds;
import edu.wpi.first.math.trajectory.Trajectory;
import edu.wpi.first.math.trajectory.TrajectoryConfig;
import edu.wpi.first.math.trajectory.TrajectoryGenerator;
import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import edu.wpi.first.wpilibj2.command.SwerveControllerCommand;
import edu.wpi.first.wpilibj2.command.WaitCommand;

public class newAuto extends SequentialCommandGroup {

    //Subsystem
    private final intake intake = new intake();
    double setTime = 3;
    private final TalonFX motor1 = new TalonFX(21);
    private final TalonFX motor2 = new TalonFX(22);
    private final LimelightSubsytem limelightSubsytem = new LimelightSubsytem();

    

    public newAuto(Swerve s_Swerve){
        TrajectoryConfig config =
            new TrajectoryConfig(
                    Constants.AutoConstants.kMaxSpeedMetersPerSecond,
                    Constants.AutoConstants.kMaxAccelerationMetersPerSecondSquared)
                .setKinematics(Constants.Swerve.swerveKinematics);

        // An example trajectory to follow.  All units in meters.
        Trajectory TrajectoryOne =
            TrajectoryGenerator.generateTrajectory(
                // Start at the origin facing the +X direction
                new Pose2d(0, 0, new Rotation2d(0)),
                // Pass through these two interior waypoints, making an 's' curve path
                List.of(new Translation2d(1, 0)),
                // End 3 meters straight ahead of where we started, facing forward
                new Pose2d(1.5, 0.0, new Rotation2d(0)),
                config);

          
                        var thetaController =
            new ProfiledPIDController(
                Constants.AutoConstants.kPThetaController, 0, 0, Constants.AutoConstants.kThetaControllerConstraints);
        thetaController.enableContinuousInput(-Math.PI, Math.PI);

        SwerveControllerCommand swerveControllerCommand =
            new SwerveControllerCommand(
                TrajectoryOne,
                s_Swerve::getPose,
                Constants.Swerve.swerveKinematics,
                new PIDController(Constants.AutoConstants.kPXController, 0, 0),
                new PIDController(Constants.AutoConstants.kPYController, 0, 0),
                thetaController,
                s_Swerve::setModuleStates,
                s_Swerve);
          
        addCommands(
            new InstantCommand(() -> s_Swerve.setPose(TrajectoryOne.getInitialPose())),
            swerveControllerCommand,
            new InstantCommand(() -> s_Swerve.stop()),
            new WaitCommand(1),
            new MoveMotorDistance(List.of(motor1,motor2),5.5),
            new InstantCommand(() -> intake.oneElevator()),
            new WaitCommand(.5),
            new InstantCommand(() -> intake.stop()),
            new WaitCommand(1)
           );
    }
}
