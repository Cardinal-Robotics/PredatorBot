// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.wpilibj.Servo;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.RobotContainer;

public class Turret extends SubsystemBase {
    /** Creates a new Test. */
    public double Hposition;
    public double Vposition;
    public static Servo horiPivot;
    public static Servo vertiPivot;
    public static Servo fireServo;
    public double Y = .25;
    public double X = .5;

    public Turret() {
        horiPivot = new Servo(3);
        vertiPivot = new Servo(2);

    }

    public void UpDown() {
        if (RobotContainer.controller.getRawButton(10) == true) {
            Y = Y + .01;
        } else if (RobotContainer.controller.getRawButton(9) == true) {
            Y = Y - .01;
        }
        if (Y < .1) {
            Y = .1;
        }
        if (Y > .4) {
            Y = .4;
        }
        vertiPivot.set(Y);
    }

    public void LeftRight() {
        if (RobotContainer.controller.getRightBumper() == true) {
            X = X + .01;
        } else if (RobotContainer.controller.getLeftBumper() == true) {
            X = X - .01;
        }
        if (X < 0) {
            X = .1;
        }
        if (X > 1) {
            X = 1;
        }
        horiPivot.set(X);
        SmartDashboard.putNumber("servo x output", X);
        SmartDashboard.putNumber("servo y output", Y);
    }

    @Override
    public void periodic() {
        // This method will be called once per scheduler run
    }
}
