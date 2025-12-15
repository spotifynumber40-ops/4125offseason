package frc.robot;

import edu.wpi.first.wpilibj.Joystick;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj.smartdashboard.SendableChooser;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.networktables.NetworkTable;
import edu.wpi.first.networktables.NetworkTableEntry;
import edu.wpi.first.networktables.NetworkTableInstance;
import edu.wpi.first.cameraserver.CameraServer;
import edu.wpi.first.cscore.UsbCamera;
import edu.wpi.first.wpilibj2.command.*;
import edu.wpi.first.wpilibj2.command.button.JoystickButton;
import edu.wpi.first.wpilibj2.command.button.Trigger;

import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.NeutralModeValue;
import com.pathplanner.lib.auto.AutoBuilder;
import com.pathplanner.lib.commands.FollowPathCommand;
import com.ctre.phoenix6.hardware.CANrange;

import java.util.List;
import java.util.Map;

import org.ejml.dense.row.linsol.qr.BaseLinearSolverQrp_DDRM;
import org.ejml.sparse.csc.decomposition.lu.LuUpLooking_DSCC;

import frc.robot.autos.*;
import frc.robot.commands.*;
import frc.robot.subsystems.*;

public class RobotContainer {

    private CameraHandler cameraHandler; // Add CameraHandler instance

    /* ✅ Motor Controllers */
    private final TalonFX motor1 = new TalonFX(21);
    private final TalonFX motor2 = new TalonFX(22);
    private final TalonFX motor3 = new TalonFX(9);
    private final TalonFX endefector = new TalonFX(24);
    private final TalonFX motor4 = new TalonFX(16);

    
    /* ✅ Controllers */
    private final Joystick driver = new Joystick(0);
    private final Joystick buttonBoard = new Joystick(2);
    private final Joystick buttonBoard2 = new Joystick(3);


    /* ✅ Drive Controls */
    private final int translationAxis = XboxController.Axis.kLeftY.value;
    private final int strafeAxis = XboxController.Axis.kLeftX.value;
    private final int rotationAxis = XboxController.Axis.kRightX.value;
    
    /* ✅ Driver Buttons */
    private final JoystickButton zeroGyro = new JoystickButton(driver, XboxController.Button.kY.value);
    private final JoystickButton robotCentric = new JoystickButton(driver, XboxController.Button.kStart.value);
    private final JoystickButton robotCentric2 = new JoystickButton(driver, XboxController.Button.kRightBumper.value);
   //   private final JoystickButton KanyeButton = new JoystickButton(driver, XboxController.Button.kStart.value);
    private final JoystickButton resetPosition = new JoystickButton(buttonBoard,9);
    private final JoystickButton resetPosition2 = new JoystickButton(buttonBoard,9);

    private final JoystickButton forwardButton = new JoystickButton(driver, XboxController.Button.kA.value);
    private final JoystickButton leftBump = new JoystickButton(driver, XboxController.Button.kLeftBumper.value);
    private final JoystickButton rightBump = new JoystickButton(driver, XboxController.Button.kRightBumper.value);
    private final JoystickButton driveUp = new JoystickButton(driver, XboxController.Button.kX.value);
   // private final JoystickButton driveDown = new JoystickButton(driver, XboxController.Button.kB.value);
    private final JoystickButton algaeIn = new JoystickButton(buttonBoard2,11);
    private final JoystickButton algaeOut = new JoystickButton(buttonBoard2,10);
    private final JoystickButton pingPong = new JoystickButton(buttonBoard2,10);



    /* ✅ Button Board Bindings */
   private final JoystickButton L4Auto = new JoystickButton(buttonBoard, 12);
   private final JoystickButton L3 = new JoystickButton(buttonBoard, 10);
   private final JoystickButton L2 = new JoystickButton(buttonBoard, 11);
   //private final JoystickButton L1 = new JoystickButton(driver, XboxController.Button.kB.value);
 



   private final JoystickButton resetAlgae = new JoystickButton(buttonBoard,1);
   private final JoystickButton algaeUp = new JoystickButton(buttonBoard,1);
    private final JoystickButton algaeDown = new JoystickButton(buttonBoard,2);

    private final JoystickButton elevatorUp = new JoystickButton(driver, XboxController.Button.kStart.value);
    private final JoystickButton elevatorSlow = new JoystickButton(buttonBoard,5);


    private final JoystickButton eject = new JoystickButton(buttonBoard,4);
   private final JoystickButton align = new JoystickButton(driver, XboxController.Button.kB.value);
   private final JoystickButton elevatorD = new JoystickButton(buttonBoard,9);
   private final JoystickButton checkDistanceButton = new JoystickButton(buttonBoard,3);
   private final JoystickButton highAlgae = new JoystickButton(buttonBoard2,9);
   private final JoystickButton lowAlgae = new JoystickButton(buttonBoard2,12);


    /* ✅ Subsystems */
    private final Swerve s_Swerve = new Swerve();
    public Swerve getSwerve() {
        return s_Swerve;
    }
    private final intake intake = new intake();
    private final IntakeSubsystem intakeSubsystem = new IntakeSubsystem();
    private final IntakeMove intakeMove = new IntakeMove();
    private final elevatorTest elevatorTest = new elevatorTest();
    private final LimelightSubsytem limelight = new LimelightSubsytem();
    private final ElevatorSubsystem elevator = new ElevatorSubsystem();
    private final IntakeSubsystem intake1 = new IntakeSubsystem();
    private final MoveMotorDistance moveMotorDistance = new MoveMotorDistance(List.of(motor1,motor2), 0);
    private final RangeSensor rangeSensorSubsystem = new RangeSensor(18); // ✅ Change CAN ID if needed
    private final AlgaeMotorSubsystem algaeMotorSubsystem = new AlgaeMotorSubsystem(motor4);
    private final RunAlgaeMotorConstantly runAlgaeMotorConstantly = new RunAlgaeMotorConstantly(algaeMotorSubsystem);


    /* ✅ Autonomous Commands */
    public final Command fourNote = new exampleAuto(s_Swerve);
    public final Command oneNoteBlue = new side(s_Swerve);
    public final Command oneNoteRed = new sidered(s_Swerve);
    public final Command tryThis = new newAuto(s_Swerve);
    
    /* ✅ SendableChooser for Autonomous Selection */
    private final SendableChooser<Command> chooser;

    /* ✅ Constructor */
    public RobotContainer() {
        
        FollowPathCommand.warmupCommand().schedule();


        cameraHandler = new CameraHandler(); // Initialize CameraHandler

        configureMotors();
        // Configure Limelight Network Tables
        setupLimelight();
        // Setup autonomous command options
       // setupAutonomousChooser();
        // Start camera streams

        // Default Swerve Command for Teleoperation
        s_Swerve.setDefaultCommand(  new TeleopSwerve(
        s_Swerve, 
        () -> -driver.getRawAxis(translationAxis), 
        () -> -driver.getRawAxis(strafeAxis), 
        () -> -driver.getRawAxis(rotationAxis), 
        () -> robotCentric.getAsBoolean(),
        () -> leftBump.getAsBoolean(),  // ✅ Left Bumper for left strafe
        () -> rightBump.getAsBoolean(),  // ✅ Right Bumper for right strafe
        () -> forwardButton.getAsBoolean()
    )
);

        
        // Configure button bindings
        configureButtonBindings();

        chooser = AutoBuilder.buildAutoChooser("Tests");
        SmartDashboard.putData("Auto Mode", chooser);

        // Debugging: Print initial CANrange sensor reading
        System.out.println("Initializing CAN3; Sensor...");
       // double testDistance = rangeSensor.getDistanceInFeet();
        //System.out.println("Initial CANrange Distance: " + testDistance + " feet");
        SmartDashboard.putNumber("Motor Position", motor1.getPosition().getValueAsDouble());
       // SmartDashboard.putNumber("TargetTicks", targetTicks);
    }

    private void startCamera() {
        UsbCamera camera = CameraServer.startAutomaticCapture();
        camera.setResolution(640, 480);
        camera.setFPS(30);
    }

     private void configureMotors() {
        //Elevator set to Brake upon initilization
        motor1.setNeutralMode(NeutralModeValue.Brake);
        motor2.setNeutralMode(NeutralModeValue.Brake);
    }

    /**
     * Configure Limelight vision processing.
     */
    private void setupLimelight() {
        NetworkTable table = NetworkTableInstance.getDefault().getTable("limelight");
        NetworkTableEntry tx = table.getEntry("tx");
        NetworkTableEntry ty = table.getEntry("ty");
        NetworkTableEntry ta = table.getEntry("ta");

        // Fetch Limelight values
        double x = tx.getDouble(0.0);
        double y = ty.getDouble(0.0);
        double area = ta.getDouble(0.0);

        // Display Limelight values on the SmartDashboard
        SmartDashboard.putNumber("LimelightX", x);
        SmartDashboard.putNumber("LimelightY", y);
        SmartDashboard.putNumber("LimelightArea", area);
        System.out.printf("X: %f\nY: %f\nArea: %f\n", x, y, area);
    }

    /**
     * Setup autonomous chooser options.
     */
    /*private void setupAutonomousChooser() {
        chooser.setDefaultOption("try this auto", tryThis);
        chooser.addOption("blueside", oneNoteBlue);
        chooser.addOption("redside", oneNoteRed);
        chooser.addOption("sss", fourNote);
        
        SmartDashboard.putData(chooser);
    }*/

    /**
     * Define button-to-command mappings for driver/operator controls.
     */
    private void configureButtonBindings() {

        new JoystickButton(driver, 0)
        .whileTrue(new InstantCommand(() -> intake.climbIn()))
        .whileFalse(new InstantCommand(() -> intake.stop()));

        checkDistanceButton.onTrue(new MonitorDistanceCommand(rangeSensorSubsystem, intakeSubsystem));
        algaeOut.onTrue(new ForwardAlgaeThenShoot(intakeSubsystem));
        highAlgae.onTrue(new ElevatorThenAlgaeOut(List.of(motor1, motor2),motor4,7.1));
        lowAlgae.onTrue(new ElevatorThenAlgaeOut(List.of(motor1, motor2),motor4,4.5));

        

       // lowAlgae.onTrue(new ElevatorThenAlgaeOut(List.of(motor1, motor2),motor4,7.3,4));




       //align.onTrue(new InstantCommand(() -> AlignToAprilTag.()));
       //align.onFalse(new InstantCommand(() -> elevatorTest.stop()));

       elevatorSlow.onTrue(new InstantCommand(() -> elevatorTest.elevatorHold()));
       elevatorSlow.onFalse(new InstantCommand(() -> elevatorTest.stop()));

      // align.onTrue(new InstantCommand(() -> intake.intakeIn()));
      // align.onFalse(new InstantCommand(() -> intake.stop()));
       align.onTrue(new AprilTagLime(s_Swerve, limelight));


       algaeDown.onTrue(new InstantCommand(() -> intake.algeaDown()));
       algaeDown.onFalse(new InstantCommand(() -> intake.stop()));
       algaeUp.onTrue(new InstantCommand(() -> intake.algeaUp()));
       algaeUp.onFalse(new InstantCommand(() -> intake.stop()));
       //driveDown.onTrue(new InstantCommand(() -> intake.algeaDown()));
       //driveDown.onFalse(new InstantCommand(() -> intake.stop()));
       driveUp.onTrue(new InstantCommand(() -> intake.algeaUp()));
       driveUp.onFalse(new InstantCommand(() -> intake.stop()));
       pingPong.onTrue(new InstantCommand(() -> intake.ballShooter()));
       pingPong.onFalse(new InstantCommand(() -> intake.stop()));

       algaeIn.onTrue(new InstantCommand(() -> intake.algeaRollerIn()));
       algaeIn.onFalse(new InstantCommand(() -> intake.stop()));

      // L1.onTrue(new InstantCommand(() -> intake.oneElevator()));
       //L1.onFalse(new InstantCommand(() -> intake.stop()));


       // L4Auto.onTrue(new MoveMotorDistance(List.of(motor1, motor2), 10.2));

        //
        SequentialCommandGroup moveDistanceThenPercentOutputCommand = new MoveDistanceThenSetPercentOutput(List.of(motor1, motor2), 8.5);
        SequentialCommandGroup moveDistanceThenPercentOutputCommand2 = new MoveDistanceThenSetPercentOutput(List.of(motor1, motor2), 6);
        SequentialCommandGroup moveDistanceThenPercentOutputCommand3 = new ElevatorThenAlgaeUp(List.of(motor1, motor2),List.of(motor4), 10.3);


        L3.onTrue(moveDistanceThenPercentOutputCommand);
        L2.onTrue(moveDistanceThenPercentOutputCommand2);
        L4Auto.onTrue(moveDistanceThenPercentOutputCommand3);

        resetPosition2.onTrue(new InstantCommand(moveDistanceThenPercentOutputCommand::cancel));
        resetPosition2.onTrue(new InstantCommand(moveDistanceThenPercentOutputCommand2::cancel));
        resetPosition2.onTrue(new InstantCommand(moveDistanceThenPercentOutputCommand3::cancel));


        

        
        resetPosition.onTrue(new ResetMotorEncoder(motor1,motor2, motor4));
        resetAlgae.onTrue(new ResetMotorEncoder(motor1, motor2, motor4));
        

        // ✅ Driver Buttons
        zeroGyro.onTrue(new InstantCommand(() -> s_Swerve.zeroHeading()));
       // NoKanye.onTrue(new InstantCommand(() -> KWest.NoMoreKanye()));

        elevatorD.onFalse(new InstantCommand(() -> elevatorTest.stop()));
        elevatorD.onTrue(new InstantCommand(() -> elevatorTest.elevatorDown()));
        elevatorUp.onTrue(new InstantCommand(() -> elevatorTest.elevatorUp()));
        elevatorUp.onFalse(new InstantCommand(() -> elevatorTest.stop()));

   

        // ✅ Climbing controls
        eject.onTrue(new InstantCommand(() -> intake.intakeOut()));
        eject.onFalse(new InstantCommand(() -> intake.stop()));
      
    }

    /**
     * Returns the autonomous command to run.
     */
    public Command getAutonomousCommand() {
        return chooser.getSelected();
    }
}
    