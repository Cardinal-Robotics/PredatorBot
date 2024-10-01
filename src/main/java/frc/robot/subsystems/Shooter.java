// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.wpilibj.motorcontrol.PWMSparkMax;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Shooter extends SubsystemBase {
    /** Creates a new Shooter. */
    public PWMSparkMax spinner;
    public PWMSparkMax spinner2;
    Timer timer = new Timer();

    public Shooter() {

        spinner = new PWMSparkMax(0);
        spinner2 = new PWMSparkMax(1);
    }

    public void Shoot(double speed) {
        spinner.set(Math.abs(speed) - 1);
    }

    public void delayShot() {
        spinner.set(-1);
        spinner2.set(-1);
        timer.delay(2);
    }

    public void fifty() {
        spinner.set(-.5);
        spinner2.set(-.5);
    }

    public void hundred() {
        spinner.set(0);
        spinner2.set(0);
    }

    public void stop() {
        spinner.set(-1);
        spinner2.set(-1);
    }

    @Override
    public void periodic() {
        // This method will be called once per scheduler run
    }
}
