// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import frc.robot.RobotContainer;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj2.command.CommandScheduler;

import com.ctre.phoenix.motorcontrol.ControlMode;
import com.ctre.phoenix.motorcontrol.can.TalonSRX;

import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import edu.wpi.first.wpilibj.motorcontrol.MotorControllerGroup;

public class DriveTrain extends SubsystemBase {
    DifferentialDrive driveTrain;

    TalonSRX frontLeft;
    TalonSRX backLeft;
    TalonSRX frontRight;
    TalonSRX backRight;

    public DriveTrain() {
        frontLeft = new TalonSRX(1);
        frontRight = new TalonSRX(2);
        backLeft = new TalonSRX(3);
        backRight = new TalonSRX(4);

        backLeft.follow(frontLeft);
        backRight.follow(frontRight);

        driveTrain = new DifferentialDrive(this::setLeftWheel, this::setRightWheel);

        frontLeft.setInverted(false);
        backLeft.setInverted(false);
        backRight.setInverted(true);
        frontRight.setInverted(true);
    }

    public void setLeftWheel(double speed) { frontLeft.set(ControlMode.PercentOutput, speed);}
    public void setRightWheel(double speed) { frontRight.set(ControlMode.PercentOutput, speed);}

   
    /**
     * Speeds are [-1,1].
     * @param xSpeed
     * @param rotation 
     */
    public void curveDrive(double xSpeed, double rotation) {
        driveTrain.curvatureDrive(xSpeed, rotation, true);
    }

    public void arcadeDrive(double xSpeed, double rotation) {
        driveTrain.curvatureDrive(xSpeed, rotation, true);
    }
}
