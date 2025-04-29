package frc.robot.autos;

import frc.robot.Constants;
import frc.robot.commands.ElevatorThenAlgaeOut;
import frc.robot.commands.ElevatorThenAlgaeUp;
import frc.robot.commands.ForwardAlgaeThenShoot;
import frc.robot.commands.MonitorDistanceCommand;
import frc.robot.commands.MoveDistanceThenSetPercentOutput;
import frc.robot.commands.elevatorTest;
import frc.robot.commands.intake;
import frc.robot.subsystems.IntakeSubsystem;
import frc.robot.subsystems.RangeSensor;
import frc.robot.subsystems.Swerve;

import java.util.ArrayList;
import java.util.List;

import org.ejml.equation.IntegerSequence.Range;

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

public class side extends SequentialCommandGroup {

    //Subsystem
    private final intake intake = new intake();
    private final IntakeSubsystem intakeSubsystem = new IntakeSubsystem();
    private final elevatorTest elevatorTest = new elevatorTest();
    private final RangeSensor rangeSensor = new RangeSensor(18);
    double setTime = 3;
    private final TalonFX motor1 = new TalonFX(21);
    private final TalonFX motor2 = new TalonFX(22);
    private final TalonFX motor3 = new TalonFX(9);
    private final TalonFX endefector = new TalonFX(24);
    private final TalonFX motor4 = new TalonFX(16);

    public side(Swerve s_Swerve){
        TrajectoryConfig config =
            new TrajectoryConfig(
                    Constants.AutoConstants.kMaxSpeedMetersPerSecond,
                    Constants.AutoConstants.kMaxAccelerationMetersPerSecondSquared)
                .setKinematics(Constants.Swerve.swerveKinematics);

        // An example trajectory to follow.  All units in meters.
        Trajectory exampleTrajectory3 =
            TrajectoryGenerator.generateTrajectory(
                // Start at the origin facing the +X direction
                new Pose2d(0, 0, new Rotation2d(0)),
                // Pass through these two interior waypoints, making an 's' curve path
                List.of(new Translation2d(1, 0)),
                // End 3 meters straight ahead of where we started, facing forward
                new Pose2d(1.4, 0.0, new Rotation2d(0)),
                config);

          
                        var thetaController =
            new ProfiledPIDController(
                Constants.AutoConstants.kPThetaController, 0, 0, Constants.AutoConstants.kThetaControllerConstraints);
        thetaController.enableContinuousInput(-Math.PI, Math.PI);

        SwerveControllerCommand swerveControllerCommand =
            new SwerveControllerCommand(
                exampleTrajectory3,
                s_Swerve::getPose,
                Constants.Swerve.swerveKinematics,
                new PIDController(Constants.AutoConstants.kPXController, 0, 0),
                new PIDController(Constants.AutoConstants.kPYController, 0, 0),
                thetaController,
                s_Swerve::setModuleStates,
                s_Swerve);


                /////
                Trajectory exampleTrajectory4 =
            TrajectoryGenerator.generateTrajectory(
                // Start at the origin facing the +X direction
                new Pose2d(1.4, 0, new Rotation2d(0)),
                // Pass through these two interior waypoints, making an 's' curve path
                List.of(new Translation2d(-.7, 1)),
                // End 3 meters straight ahead of where we started, facing forward
                new Pose2d(-1., 1.5, new Rotation2d(180)),
                config);

          
                        var thetaController2 =
            new ProfiledPIDController(
                Constants.AutoConstants.kPThetaController, 0, 0, Constants.AutoConstants.kThetaControllerConstraints);
        thetaController.enableContinuousInput(-Math.PI, Math.PI);

        SwerveControllerCommand swerveControllerCommand2 =
            new SwerveControllerCommand(
                exampleTrajectory3,
                s_Swerve::getPose,
                Constants.Swerve.swerveKinematics,
                new PIDController(Constants.AutoConstants.kPXController, 0, 0),
                new PIDController(Constants.AutoConstants.kPYController, 0, 0),
                thetaController,
                s_Swerve::setModuleStates,
                s_Swerve);
                ////
                 Trajectory exampleTrajectory5 =
            TrajectoryGenerator.generateTrajectory(
                // Start at the origin facing the +X direction
                new Pose2d(0, 0, new Rotation2d(0)),
                // Pass through these two interior waypoints, making an 's' curve path
                List.of(new Translation2d(0, .1)),
                // End 3 meters straight ahead of where we started, facing forward
                new Pose2d(0, .25, new Rotation2d(0)),
                config);

          
                        var thetaController3 =
            new ProfiledPIDController(
                Constants.AutoConstants.kPThetaController, 0, 0, Constants.AutoConstants.kThetaControllerConstraints);
        thetaController.enableContinuousInput(-Math.PI, Math.PI);

        SwerveControllerCommand swerveControllerCommand3 =
            new SwerveControllerCommand(
                exampleTrajectory3,
                s_Swerve::getPose,
                Constants.Swerve.swerveKinematics,
                new PIDController(Constants.AutoConstants.kPXController, 0, 0),
                new PIDController(Constants.AutoConstants.kPYController, 0, 0),
                thetaController,
                s_Swerve::setModuleStates,
                s_Swerve);
            ////
            /// 
            /*  ArrayList<Pose2d> poses = new ArrayList<Pose2d>();
            poses.add(new Pose2d(1.4, 0  , new Rotation2d(0)));
            poses.add(new Pose2d(-1,0, new Rotation2d(0))); */    
            Trajectory exampleTrajectory6 = 
             TrajectoryGenerator.generateTrajectory(
                // Start at the origin facing the +X direction
                new Pose2d(1.4, 0, new Rotation2d(0)),
                // Pass through these two interior waypoints, making an 's' curve path
                List.of(new Translation2d(1, 0)),
              // new ArrayList<Pose2d>(new Pose2d(1.4, 0, new Rotation2d(0)),
               //new ArrayList<Translation2d>(),
                // End 3 meters straight ahead of where we started, facing forward
                new Pose2d(0, 0, new Rotation2d(0)),
                config);

                        var thetaController4 =
            new ProfiledPIDController(
                Constants.AutoConstants.kPThetaController, 0, 0, Constants.AutoConstants.kThetaControllerConstraints);
        thetaController.enableContinuousInput(-Math.PI, Math.PI);

        SwerveControllerCommand swerveControllerCommand4 =
            new SwerveControllerCommand(
                exampleTrajectory6,
                s_Swerve::getPose,
                Constants.Swerve.swerveKinematics,
                new PIDController(Constants.AutoConstants.kPXController, 0, 0),
                new PIDController(Constants.AutoConstants.kPYController, 0, 0),
                thetaController,
                s_Swerve::setModuleStates,
                s_Swerve);


        addCommands(
           new InstantCommand(() -> s_Swerve.setPose(exampleTrajectory3.getInitialPose())),
            swerveControllerCommand,
            new MoveDistanceThenSetPercentOutput(List.of(motor1, motor2), 4.8),
            new InstantCommand(() -> intake.oneElevator()),
            new WaitCommand(.5),
            new InstantCommand(() -> intake.algeaUp()),
            new WaitCommand(.2),
            new InstantCommand(() -> intake.stop()),
            new InstantCommand(() -> intake.algeaRollerIn()),
            new WaitCommand(.4),
            new InstantCommand(() -> intake.stop()),
            new InstantCommand(() -> intake.algeaDown()),
            new WaitCommand(.3),
            new InstantCommand(() -> intake.stop()),
            new InstantCommand(() -> s_Swerve.setPose(exampleTrajectory6.getInitialPose())),
            swerveControllerCommand4
           /*  new InstantCommand(() -> s_Swerve.setPose(exampleTrajectory5.getInitialPose())),
            swerveControllerCommand3,
            new MoveDistanceThenSetPercentOutput(List.of(motor1, motor2),3.6),
            new InstantCommand(() -> intake.intakeIn()),
            new WaitCommand(.2),
            new InstantCommand(() -> intake.stop()),
            new InstantCommand(() -> s_Swerve.setPose(exampleTrajectory6.getInitialPose())),
            swerveControllerCommand4,
            new InstantCommand(() -> elevatorTest.elevatorDown()),
            new WaitCommand(.75),
            new InstantCommand(() -> elevatorTest.stop()),
            new InstantCommand(() -> s_Swerve.setPose(exampleTrajectory4.getInitialPose())),
            swerveControllerCommand2,
            new ElevatorThenAlgaeUp(List.of(motor1, motor2), List.of(motor4), 10.1),
            new InstantCommand(() -> elevatorTest.elevatorUp()),
            new WaitCommand(.25),
            new ForwardAlgaeThenShoot(intakeSubsystem) */
           );
        
        
    }
}
