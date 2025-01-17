// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.networktables.NetworkTable;
import edu.wpi.first.networktables.NetworkTableInstance;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.CommandScheduler;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.RobotContainer;

public class LimeLightSubsystem extends SubsystemBase {
    /** Creates a new LimeLightSubsystem. */
    NetworkTable table;
    int direction = 0;
    boolean yAligned = false;

    public LimeLightSubsystem() {
    }

    public void tagSensor() {
        table = NetworkTableInstance.getDefault().getTable("limelight"); // gets 8 values from limelight
        double isVisible = table.getEntry("tv").getDouble(4300);
        double x = table.getEntry("tx").getDouble(100.0); // if no value, sets to zero
        SmartDashboard.putNumber("distance", x);
        SmartDashboard.putNumber("Is Visible", isVisible);
        SmartDashboard.putNumber("Direction", direction);
    }

    private double test;

    public void align() {
        table = NetworkTableInstance.getDefault().getTable("limelight");
        double s = table.getEntry("ts").getDouble(40000);
        double x = table.getEntry("tx").getDouble(100.0);
        double y = table.getEntry("ty").getDouble(100.0);
        SmartDashboard.putNumber("Skew", s);
        if (x > 1) {
            RobotContainer.m_driveTrain.frontLeft.set(0.2);
            RobotContainer.m_driveTrain.frontRight.set(-0.2);
            RobotContainer.m_driveTrain.backLeft.set(-0.2);
            RobotContainer.m_driveTrain.backRight.set(0.2);
            SmartDashboard.putString("Aligned?", "moving");
        } else if (x < -1) {
            RobotContainer.m_driveTrain.frontLeft.set(-0.2);
            RobotContainer.m_driveTrain.backLeft.set(0.2);
            RobotContainer.m_driveTrain.frontRight.set(0.2);
            RobotContainer.m_driveTrain.backRight.set(-0.2);
            SmartDashboard.putString("Aligned?", "moving");

        } else {
            // Robot is aligned, stop moving
            RobotContainer.m_driveTrain.frontLeft.set(0.0);
            RobotContainer.m_driveTrain.backLeft.set(0.0);
            RobotContainer.m_driveTrain.frontRight.set(0.0);
            RobotContainer.m_driveTrain.backRight.set(0.0);
            SmartDashboard.putString("Aligned?", "Yes");
        }
        if (x < 1 && x > -1) {
            if (y < -1) {
                RobotContainer.m_driveTrain.frontLeft.set(0.2);
                RobotContainer.m_driveTrain.backLeft.set(0.2);
                RobotContainer.m_driveTrain.frontRight.set(0.2);
                RobotContainer.m_driveTrain.backRight.set(0.2);
                SmartDashboard.putString("Aligned?", "moving");
            } else if (y > 1) {
                RobotContainer.m_driveTrain.frontLeft.set(-0.2);
                RobotContainer.m_driveTrain.backLeft.set(-0.2);
                RobotContainer.m_driveTrain.frontRight.set(-0.2);
                RobotContainer.m_driveTrain.backRight.set(-0.2);
                SmartDashboard.putString("Aligned?", "moving");
            } else {
                RobotContainer.m_driveTrain.frontLeft.set(0);
                RobotContainer.m_driveTrain.backLeft.set(0);
                RobotContainer.m_driveTrain.frontRight.set(0);
                RobotContainer.m_driveTrain.backRight.set(0);
                SmartDashboard.putString("Aligned?", "unmoving"); // GOD IS THE UNMOVED MOVER
            }
        }
    }

    /*
     * public void LimeLightX() {
     * table = NetworkTableInstance.getDefault().getTable("limelight");
     * double x = table.getEntry("tx").getDouble(0.0);
     * double[] botpose_blue = table.getEntry("botpose_wpiblue").getDoubleArray(new
     * double[7]);
     * 
     * double OldRange = (30 - -30);
     * double NewRange = (.64 - .32);
     * double NewValue = (((x - -30) * NewRange) / OldRange) + .32;
     * double turn = NewValue;
     * 
     * Turret.horiPivot.set(turn);
     * }
     * 
     * public void LimeLightY() {
     * table = NetworkTableInstance.getDefault().getTable("limelight");
     * double y = table.getEntry("ty").getDouble(0.0);
     * double area = table.getEntry("ta").getDouble(0.0);
     * 
     * double OldRange = (25 - -25);
     * double NewRange = (.45 - .25);
     * double NewValue = (((y - -25) * NewRange) / OldRange) + .2;
     * double turn = NewValue;
     * if (area < 1) {
     * Turret.vertiPivot.set(turn + .04);
     * }
     * if (area > 1) {
     * Turret.vertiPivot.set(turn);
     * }
     * }
     * 
     * public void Number() {
     * table = NetworkTableInstance.getDefault().getTable("limelight");
     * double[] botpose_blue = table.getEntry("botpose_wpiblue").getDoubleArray(new
     * double[7]);
     * double[] botpose_red = table.getEntry("botpose_wpired").getDoubleArray(new
     * double[7]);
     * SmartDashboard.putNumber("X", botpose_red[0]);
     * SmartDashboard.putNumber("Y", botpose_red[1]);
     * // SmartDashboard.putNumber("array 2", botpose_red[2]);
     * // SmartDashboard.putNumber("array 3", botpose_red[3]);
     * // SmartDashboard.putNumber("array 4", botpose_red[4]);
     * SmartDashboard.putNumber("Yaw", botpose_red[5]);
     * // SmartDashboard.putNumber("array 6", botpose_red[6]);
     * }
     * 
     * public void lineup() {
     * table = NetworkTableInstance.getDefault().getTable("limelight");
     * double[] botpose_blue = table.getEntry("botpose_wpiblue").getDoubleArray(new
     * double[7]);
     * double[] botpose_red = table.getEntry("botpose_wpired").getDoubleArray(new
     * double[7]);
     * if (botpose_red[0] != 0) {
     * if (botpose_red[0] < 1.6 || botpose_red[0] > 1.7) {
     * RobotContainer.m_driveTrain.straight(botpose_red[0] - 1.6);
     * } else if (botpose_red[0] >= 1.6 && botpose_blue[0] < 1.7) {
     * if (botpose_red[1] < 1.3 || botpose_red[1] > 1.4) {
     * RobotContainer.m_driveTrain.strafeRight(botpose_red[1]);
     * }
     * } else if (botpose_blue[1] >= 1.3 && botpose_blue[1] < 1.4) {
     * RobotContainer.m_driveTrain.straight(0);
     * }
     * }
     * }
     */

    @Override
    public void periodic() {
        // CommandScheduler.getInstance().setDefaultCommand(RobotContainer.m_limeLightSubsystem,
        // RobotContainer.m_limeLight);
        // This method will be called once per scheduler run
    }
}
