// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.wpilibj.Servo;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class Fire extends SubsystemBase {
    /** Creates a new Fire. */
    Servo fireServo;

    public Fire() {
        fireServo = new Servo(4);
    }

    public void fire() {
        fireServo.set(0);
    }

    public void reload() {
        fireServo.set(.85);
    }

    @Override
    public void periodic() {
        // This method will be called once per scheduler run
    }
}
