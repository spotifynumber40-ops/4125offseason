package frc.robot.subsystems;

import com.revrobotics.ColorSensorV3;

import edu.wpi.first.wpilibj.I2C;
//import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;

public class Proximity {
    private final I2C.Port i2cPort = I2C.Port.kOnboard;

    private ColorSensorV3 Prox = new ColorSensorV3(i2cPort);

    public Proximity(){
        
    }

    public ColorSensorV3 Color(){
        return Prox;
    }
}
