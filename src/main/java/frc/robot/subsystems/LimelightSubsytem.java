package frc.robot.subsystems;

import edu.wpi.first.networktables.NetworkTable;
import edu.wpi.first.networktables.NetworkTableEntry;
import edu.wpi.first.networktables.NetworkTableInstance;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class LimelightSubsytem extends SubsystemBase {

    private final NetworkTable limelightTable;

    public LimelightSubsytem() {
        limelightTable = NetworkTableInstance.getDefault().getTable("limelight");
    }

    /** Returns the detected AprilTag ID */
    public int getAprilTagID() {
        return (int) limelightTable.getEntry("tid").getDouble(-1);
    }

    /** Gets the horizontal offset (tx) */
    public double getTargetOffsetX() {
        return limelightTable.getEntry("tx").getDouble(0.0);
    }

    /** Gets the vertical offset (ty) */
    public double getTargetOffsetY() {
        return limelightTable.getEntry("ty").getDouble(0.0);
    }

    /** Gets the area of the detected target */
    public double getTargetArea() {
        return limelightTable.getEntry("ta").getDouble(0.0);
    }

    /** Gets the latency (tl) */
    public double getLatency(){
        return limelightTable.getEntry("tl").getDouble(0.0);
    }

    /** Checks if AprilTag ID 2 is detected */
    public boolean isAprilTag2Detected() {
        return getAprilTagID() == 2;
    }

    /** Estimates distance based on the target area */
    public double estimateDistanceFeet() {
        double area = getTargetArea();
        return area > 0 ? (1 / Math.sqrt(area)) * 5 : -1; // Example scaling factor
    }

    /** Checks if a target is visible (tv) */
    public boolean isTargetVisible() {
        return limelightTable.getEntry("tv").getDouble(0) == 1;
    }
}