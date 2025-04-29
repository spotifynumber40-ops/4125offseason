package frc.robot.subsystems;

import com.pathplanner.lib.auto.AutoBuilder;
import com.pathplanner.lib.path.PathPlannerPath;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import java.io.IOException;
import java.text.ParseException;

/*public class PathPlannerSubsystem extends SubsystemBase {
    public PathPlannerSubsystem() {}

    /** ✅ Handle IOException & ParseException 
    public PathPlannerPath loadPath(String fromStarttoReef) {
        try {
            return PathPlannerPath.fromPathFile(fromStarttoReef); // ✅ Correct PathPlanner 2025 API usage
        } catch (IOException e) {
            e.printStackTrace(); // Print error for debugging
            System.err.println("❌ ERROR: Failed to load path due to IOException: " + fromStarttoReef);
        } catch (ParseException e) {
            e.printStackTrace(); // Print error for debugging
            System.err.println("❌ ERROR: Failed to parse path: " + fromStarttoReef);
        }
        return null; // Return null if loading fails
    }

    /** ✅ Generate a command to follow a path 
    public edu.wpi.first.wpilibj2.command.Command getFollowPathCommand(String pathName) {
        PathPlannerPath path = loadPath(pathName);
        if (path == null) {
            System.err.println("❌ ERROR: Path " + pathName + " is null. Skipping.");
            return null; // Return null if path loading failed
        }
        return AutoBuilder.followPath(path);
    }
}*/
