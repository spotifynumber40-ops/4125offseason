// CameraHandler.java
package frc.robot;

import edu.wpi.first.cameraserver.CameraServer;
import edu.wpi.first.cscore.UsbCamera;
import edu.wpi.first.cscore.VideoSink;

public class CameraHandler {
    private UsbCamera camera;
    private VideoSink server;

    public CameraHandler() {
        camera = CameraServer.startAutomaticCapture("Intake", 0); // Name the Camera
        camera.setResolution(640, 480);
        server = CameraServer.getServer();
    }

    public UsbCamera getCamera() {
        return camera;
    }

    public VideoSink getServer(){
        return server;
    }
}