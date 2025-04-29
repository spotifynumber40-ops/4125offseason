package frc.robot.commands;

import com.ctre.phoenix6.Orchestra;

public class Music {
    private Orchestra Kanye = new Orchestra();
    private frc.robot.subsystems.Swerve music = new frc.robot.subsystems.Swerve();

public void Kanye(){
    Kanye.addInstrument(music.Mod0().driveMotor());

    Kanye.addInstrument(music.Mod1().driveMotor());
   
    Kanye.addInstrument(music.Mod2().driveMotor());

    Kanye.addInstrument(music.Mod3().driveMotor());

    Kanye.addInstrument(music.Mod0().angleMotor());

    Kanye.addInstrument(music.Mod1().angleMotor());
   
    Kanye.addInstrument(music.Mod2().angleMotor());

    Kanye.addInstrument(music.Mod3().angleMotor());

    Kanye.loadMusic("KanyeWest.chrp");
    Kanye.play();

}

public void NoMoreKanye(){
    Kanye.stop();
    Kanye.clearInstruments();
}
} 