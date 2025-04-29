/// Started and completed 02/08/2025 John T.
/// only had lines defined and notated no code has been altered

package frc.robot; // Defines the package where this class is located

// -----------------------------------------------------------------------------
// IMPORT STATEMENTS
// Importing CTRE Phoenix libraries for motor and sensor configurations
import com.ctre.phoenix6.configs.CANcoderConfiguration; // Configuration settings for CTRE CANCoder (absolute encoder)
import com.ctre.phoenix6.configs.TalonFXConfiguration; // Configuration settings for CTRE TalonFX motor controllers

/**
 * The CTREConfigs class centralizes and manages the configurations for CTRE motor controllers and sensors.
 * It initializes and applies predefined configurations to ensure consistency across all motor and sensor hardware.
 */
public final class CTREConfigs {
    /** Configuration object for swerve module angle motors (TalonFX) */
    public TalonFXConfiguration swerveAngleFXConfig = new TalonFXConfiguration();

    /** Configuration object for swerve module drive motors (TalonFX) */
    public TalonFXConfiguration swerveDriveFXConfig = new TalonFXConfiguration();

    /** Configuration object for swerve module CANCoders (absolute encoders) */
    public CANcoderConfiguration swerveCANcoderConfig = new CANcoderConfiguration();

    /**
     * Constructor: Initializes all swerve motor and sensor configurations.
     * Values are loaded from the Constants class to ensure uniformity.
     */
    public CTREConfigs(){
        /** ------------------- Swerve CANCoder Configuration ------------------- */
        // Set the sensor direction (normal/inverted) for the CANCoder
        swerveCANcoderConfig.MagnetSensor.SensorDirection = Constants.Swerve.cancoderInvert;

        /** ------------------- Swerve Angle Motor Configuration ------------------- */
        /* Motor Inversion and Neutral Mode */
        // Configures the angle motor inversion based on predefined settings
        swerveAngleFXConfig.MotorOutput.Inverted = Constants.Swerve.angleMotorInvert;

        // Sets the neutral mode of the motor (Brake or Coast)
        swerveAngleFXConfig.MotorOutput.NeutralMode = Constants.Swerve.angleNeutralMode;

        /* Gear Ratio and Wrapping Configuration */
        // Sets the sensor-to-mechanism ratio to account for gear reductions
        swerveAngleFXConfig.Feedback.SensorToMechanismRatio = Constants.Swerve.angleGearRatio;

        // Enables continuous input wrapping, ensuring the motor can rotate indefinitely
        swerveAngleFXConfig.ClosedLoopGeneral.ContinuousWrap = true;

        /* Current Limiting Configuration */
        // Enables current limiting to protect the motor and electronics
        swerveAngleFXConfig.CurrentLimits.SupplyCurrentLimitEnable = Constants.Swerve.angleEnableCurrentLimit;
        swerveAngleFXConfig.CurrentLimits.SupplyCurrentLimit = Constants.Swerve.angleCurrentLimit; // Maximum allowable current
        swerveAngleFXConfig.CurrentLimits.SupplyCurrentLowerLimit = Constants.Swerve.angleCurrentThreshold; // Lower current threshold
        swerveAngleFXConfig.CurrentLimits.SupplyCurrentLowerTime = Constants.Swerve.angleCurrentThresholdTime; // Time before limit is applied

        /* PID Controller Configuration for Angle Motor */
        // Sets PID gains for precise angle control
        swerveAngleFXConfig.Slot0.kP = Constants.Swerve.angleKP; // Proportional gain
        swerveAngleFXConfig.Slot0.kI = Constants.Swerve.angleKI; // Integral gain
        swerveAngleFXConfig.Slot0.kD = Constants.Swerve.angleKD; // Derivative gain

        /** ------------------- Swerve Drive Motor Configuration ------------------- */
        /* Motor Inversion and Neutral Mode */
        // Configures drive motor inversion based on predefined settings
        swerveDriveFXConfig.MotorOutput.Inverted = Constants.Swerve.driveMotorInvert;

        // Sets the neutral mode of the drive motor (Brake or Coast)
        swerveDriveFXConfig.MotorOutput.NeutralMode = Constants.Swerve.driveNeutralMode;

        /* Gear Ratio Configuration */
        // Sets the sensor-to-mechanism ratio to account for gear reductions
        swerveDriveFXConfig.Feedback.SensorToMechanismRatio = Constants.Swerve.driveGearRatio;

        /* Current Limiting Configuration */
        // Enables current limiting to prevent excessive power draw
        swerveDriveFXConfig.CurrentLimits.SupplyCurrentLimitEnable = Constants.Swerve.driveEnableCurrentLimit;
        swerveDriveFXConfig.CurrentLimits.SupplyCurrentLimit = Constants.Swerve.driveCurrentLimit; // Maximum current limit
        swerveDriveFXConfig.CurrentLimits.SupplyCurrentLowerLimit = Constants.Swerve.driveCurrentThreshold; // Lower current threshold
        swerveDriveFXConfig.CurrentLimits.SupplyCurrentLowerTime = Constants.Swerve.driveCurrentThresholdTime; // Time before current limiting applies

        /* PID Controller Configuration for Drive Motor */
        // Sets PID gains for precise drive control
        swerveDriveFXConfig.Slot0.kP = Constants.Swerve.driveKP; // Proportional gain
        swerveDriveFXConfig.Slot0.kI = Constants.Swerve.driveKI; // Integral gain
        swerveDriveFXConfig.Slot0.kD = Constants.Swerve.driveKD; // Derivative gain

        /* Open-Loop and Closed-Loop Ramp Rate Configuration */
        // Configures ramping to prevent sudden voltage spikes
        swerveDriveFXConfig.OpenLoopRamps.DutyCycleOpenLoopRampPeriod = Constants.Swerve.openLoopRamp; // Open-loop ramp time
        swerveDriveFXConfig.OpenLoopRamps.VoltageOpenLoopRampPeriod = Constants.Swerve.openLoopRamp; // Open-loop voltage ramp time

        swerveDriveFXConfig.ClosedLoopRamps.DutyCycleClosedLoopRampPeriod = Constants.Swerve.closedLoopRamp; // Closed-loop ramp time
        swerveDriveFXConfig.ClosedLoopRamps.VoltageClosedLoopRampPeriod = Constants.Swerve.closedLoopRamp; // Closed-loop voltage ramp time
    }
}