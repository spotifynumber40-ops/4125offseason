package frc.robot.autos;

import frc.robot.Constants;
import frc.robot.commands.MoveMotorDistance;
import frc.robot.commands.intake;
import frc.robot.subsystems.Swerve;
import java.util.List;

import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.math.controller.ProfiledPIDController;
import edu.wpi.first.math.controller.RamseteController;
import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.math.trajectory.Trajectory;
import edu.wpi.first.math.trajectory.TrajectoryConfig;
import edu.wpi.first.math.trajectory.TrajectoryGenerator;
import edu.wpi.first.wpilibj2.command.InstantCommand;
import edu.wpi.first.wpilibj2.command.SequentialCommandGroup;
import edu.wpi.first.wpilibj2.command.SwerveControllerCommand;
import edu.wpi.first.wpilibj2.command.WaitCommand;

public class exampleAuto extends SequentialCommandGroup {

    //Subsystem
    private final intake intake = new intake();
    double setTime = 3;
     private final TalonFX motor1 = new TalonFX(21);
    private final TalonFX motor2 = new TalonFX(22);
    

    public exampleAuto(Swerve s_Swerve){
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
                // Pass through these two interior waypoints, \
                List.of(new Translation2d(1, 1), new Translation2d(1, 1.5), new Translation2d(1, 1.75), new Translation2d(1, 2)),
                // End 3 meters straight ahead of where we started, facing forward
                new Pose2d(1, 2.2, new Rotation2d(0)),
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
            /////////////////////////////
                Trajectory TrajectoryTwo =
            TrajectoryGenerator.generateTrajectory(
                // Start at the origin facing the +X direction
                new Pose2d(0, 0, new Rotation2d(0)),
                // Pass through these two interior waypoints, making an 's' curve path
                List.of(new Translation2d(1, 1), new Translation2d(1,2), new Translation2d(1.8, 2.2), new Translation2d(1, 1)),
                // End 3 meters straight ahead of where we started, facing forward
                new Pose2d(0, 0, new Rotation2d(0)),
                config);

          
                        var thetaController2 =
            new ProfiledPIDController(
                Constants.AutoConstants.kPThetaController, 0, 0, Constants.AutoConstants.kThetaControllerConstraints);
        thetaController2.enableContinuousInput(-Math.PI, Math.PI);

        SwerveControllerCommand swerveControllerCommand2 =
            new SwerveControllerCommand(
                TrajectoryTwo,
                s_Swerve::getPose,
                Constants.Swerve.swerveKinematics,
                new PIDController(Constants.AutoConstants.kPXController, 0, 0),
                new PIDController(Constants.AutoConstants.kPYController, 0, 0),
                thetaController,
                s_Swerve::setModuleStates,
                s_Swerve);
        ///////////////////
            Trajectory TrajectoryThree =
            TrajectoryGenerator.generateTrajectory(
                // Start at the origin facing the +X direction
                new Pose2d(0, 0, new Rotation2d(0)),
                // Pass through these two interior waypoints, making an 's' curve path
                List.of(new Translation2d(.5,.2), new Translation2d(1.9,-.35)),
                // End 3 meters straight ahead of where we started, facing forward
                new Pose2d(0, 0, new Rotation2d(0)),
                config);

          
                        var thetaController3 =
            new ProfiledPIDController(
                Constants.AutoConstants.kPThetaController, 0, 0, Constants.AutoConstants.kThetaControllerConstraints);
        thetaController3.enableContinuousInput(-Math.PI, Math.PI);

        SwerveControllerCommand swerveControllerCommand3 =
            new SwerveControllerCommand(
                TrajectoryThree,
                s_Swerve::getPose,
                Constants.Swerve.swerveKinematics,
                new PIDController(Constants.AutoConstants.kPXController, 0, 0),
                new PIDController(Constants.AutoConstants.kPYController, 0, 0),
                thetaController,
                s_Swerve::setModuleStates,
                s_Swerve);


        

        addCommands(
            new WaitCommand(1),
            new InstantCommand(() -> s_Swerve.setPose(TrajectoryOne.getInitialPose())),
            new WaitCommand(5),
            new MoveMotorDistance(List.of(motor1,motor2), 10),  
           // new InstantCommand(() -> indefector.indefectorRun()),
            new WaitCommand(1)
           // new InstantCommand(() -> indefector.indexStop()) 
           );
        
        
    }
}
