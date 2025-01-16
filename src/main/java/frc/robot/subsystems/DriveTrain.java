// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import frc.robot.RobotContainer;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import edu.wpi.first.wpilibj2.command.CommandScheduler;

import com.revrobotics.RelativeEncoder;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.wpilibj.drive.MecanumDrive;
import edu.wpi.first.math.kinematics.MecanumDriveWheelSpeeds;

public class DriveTrain extends SubsystemBase {
    /** Creates a new DriveTrain. */
    SparkMax frontLeft;
    SparkMax backLeft;
    SparkMax frontRight;
    SparkMax backRight;
    RelativeEncoder frontleftEncoder;
    MecanumDrive mecDrive;

    public DriveTrain() {
        
        frontLeft = new SparkMax(1, MotorType.kBrushless);
        backLeft = new SparkMax(2, MotorType.kBrushless);
        backRight = new SparkMax(3, MotorType.kBrushless);
        frontRight = new SparkMax(4, MotorType.kBrushless);

        frontLeft.getEncoder().setPosition(0.0);
        backLeft.getEncoder().setPosition(0.0);
        backRight.getEncoder().setPosition(0.0);
        frontRight.getEncoder().setPosition(0.0);

        frontLeft.setInverted(false);
        backLeft.setInverted(false);
        backRight.setInverted(true);
        frontRight.setInverted(true);

        mecDrive = new MecanumDrive(frontLeft, backLeft, frontRight, backRight);
        mecDrive.setSafetyEnabled(false);
    }

    // Field-Centric
    public void MecDriveF(double speedY, double turn, double speedX, Rotation2d angle) {
        mecDrive.driveCartesian(speedX * .5, speedY * .5, turn, angle);
    } //please bro future me you absolute idiot charlie i will kill you but you need to do this as the drive function
        //btw hi luke vu when you come to try and fix the code when it does not work
        //honorable mention ChatGPT

    // Robot-Centric
    public void MecDriveR(double speedy, double turn, double speedx) {
        mecDrive.driveCartesian(speedx, speedy, turn);
    }

    public void rotate(double rotate) {
        frontLeft.set(rotate * 0.8);
        backLeft.set(rotate * 0.8);
        frontRight.set(-rotate * 0.8);
        backRight.set(-rotate * 0.8);

        straight(0);
    }

    public void straight(double speed) {
        frontLeft.set(speed * 0.8);
        backLeft.set(speed * 0.8);
        frontRight.set(speed * 0.8);
        backRight.set(speed * 0.8);
    }

    public void strafeRight(double speed) {
        frontLeft.set(speed * 0.8);
        backLeft.set(-speed * 0.8);
        frontRight.set(-speed * 0.8);
        backRight.set(speed * 0.8);
    }

    public void strafeLeft(double speed) {
        frontLeft.set(-speed * 0.8);
        backLeft.set(speed * 0.8);
        frontRight.set(speed * 0.8);
        backRight.set(-speed * 0.8);
    }

    public void rawMove(MecanumDriveWheelSpeeds wheelSpeeds) {

    }

    public SparkMax[] getSpark() {
        SparkMax[] motorControllers = new SparkMax[4];
        motorControllers[0] = this.frontLeft;
        motorControllers[1] = this.backLeft;
        motorControllers[2] = this.backRight;
        motorControllers[3] = this.frontRight;
        return motorControllers;
    }

    @Override
    public void periodic() {
        // This method will be called once per scheduler run
        // CommandScheduler.getInstance().setDefaultCommand(RobotContainer.m_driveTrain,
        // RobotContainer.m_curveDrive);
    }
}
