
// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;


import edu.wpi.first.math.controller.PIDController;
import frc.robot.RobotContainer;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.DriveTrain;
import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.networktables.NetworkTable;
import edu.wpi.first.networktables.NetworkTableInstance;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import java.lang.Math;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.math.kinematics.MecanumDriveKinematics;
import edu.wpi.first.math.kinematics.MecanumDriveOdometry;
import edu.wpi.first.math.kinematics.MecanumDriveWheelPositions;
import edu.wpi.first.math.kinematics.MecanumDriveWheelSpeeds;
import frc.robot.Constants;
import edu.wpi.first.wpilibj.DriverStation;
import edu.wpi.first.wpilibj.Timer;
import com.ctre.phoenix6.hardware.core.CorePigeon2;
//import edu.wpi.first.wpilibj.GenericHID.Hand;
import com.revrobotics.spark.SparkMax;

public class CurveDrive extends Command {
    public CorePigeon2 gyro = new CorePigeon2(0);
    Double POVAngle;
    Double POVStore = 0.0;
    Double RAngleStore = 0.0;
    Timer resetTimer = new Timer();
    Pose2d pose = new Pose2d();
    // Concerning the following constants, refer to the comment above
    // getWheelPositions() method
    /*
     * Short Description of vals
     * Circ: Comp .479 | Pred .319
     * Gear: Comp 8.46 | Pred 10.71
     */
    final double Circ = .479;
    final double Gear = 8.46;
    /*
     * Values for Comp2023 Bot are
     * x = .2255 (+x points left, -x points right)
     * y = .2586 (+y points up, -y points down)
     * Values for Predator (testing)
     * x = .1967
     * y = .1746
     * Before you deploy code, make sure you confirm which robot you are using
     * and change the values respectively
     */
    Translation2d frontLeftLocation = new Translation2d(.2255, .2586);
    Translation2d backLeftLocation = new Translation2d(.2255, -.2586);
    Translation2d backRightLocation = new Translation2d(-.2255, -.2586);
    Translation2d frontRightLocation = new Translation2d(-.2255, .2586);
    public MecanumDriveKinematics kinematics = new MecanumDriveKinematics(frontLeftLocation, frontRightLocation,
            backLeftLocation, backRightLocation);
    SparkMax[] motorControllers = RobotContainer.m_driveTrain.getSpark();
    PIDController turnController;
    SmartDashboard smartDashboard;
    MecanumDriveOdometry odometry;

    /** Creates a new CurveDrive. */
    public CurveDrive(DriveTrain driveTrain) {
        // Use addRequirements() here to declare subsystem dependencies.
        addRequirements(RobotContainer.m_driveTrain);
    }

    // Called when the command is initially scheduled.
    @Override
    public void initialize() {
        // gyro.reset();
        resetTimer.reset();
        POVAngle = 0.0;
        turnController = new PIDController(.0075, 0.0000, 0.00);
        motorControllers[0].getEncoder().setPosition(0);
        motorControllers[1].getEncoder().setPosition(0);
        motorControllers[2].getEncoder().setPosition(0);
        motorControllers[3].getEncoder().setPosition(0);

        odometry = new MecanumDriveOdometry(
                kinematics,
                new Rotation2d(getYaw()),
                this.getWheelPositions(motorControllers),
                new Pose2d(0, 0, new Rotation2d(0)));
    }

    // Called every time the scheduler runs while the command is scheduled.
    @Override
    public void execute() {
        NetworkTable table = NetworkTableInstance.getDefault().getTable("limelight");
        double x = table.getEntry("tx").getDouble(0.0);
        double y = table.getEntry("ty").getDouble(0.0);
        double aim = 0;

        if (RobotContainer.controller.getAButton()) {
            RobotContainer.m_limeLightSubsystem.align();
        }

        if (RobotContainer.controller.getYButton()) {
            zeroHeading();
            this.setRAngle(0);
        }
        if (RobotContainer.controller.getXButton()) {
            resetPose(pose);
            zeroHeading();
            this.setRAngle(0);
        }
        // motorControllers is an array of all 4 spark maxes in order fl, bl, br, fr
        motorControllers = RobotContainer.m_driveTrain.getSpark();
        MecanumDriveWheelPositions wheelPositions = this.getWheelPositions(motorControllers);
        double POVAngle = RobotContainer.controller.getPOV();
        double angleDiff = 0;
        // If POVAngle != -1 meaning dpad is pressed, sets global angle variable to dpad
        // angle
        if (POVAngle != -1) {
            this.setRAngle(POVAngle);
        }

        double rightX = -RobotContainer.controller.getRightX();
        double rightY = RobotContainer.controller.getRightY();
        double desiredAngle = arctanCalc(rightX, rightY);
        if (pythagoras(rightX, rightY) < 0.96) {
            rightX = 0;
            rightY = 0;

            //desiredAngle = this.getRAngle();
        }

        double leftX = -RobotContainer.controller.getLeftX();
        double leftY = RobotContainer.controller.getLeftY();
        if (Math.abs(leftX) < 0.1) {
            leftX = 0.0;
        }
        if (Math.abs(leftY) < 0.1) {
            leftY = 0.0;
        }
        turnController.setSetpoint(0.0);
        Rotation2d gyroRot = new Rotation2d(getYaw());
        Rotation2d gyroRotInv = new Rotation2d(getYaw()).times(-1.0);
        double gyroAngle = gyroRotInv.getDegrees() % 360;
        if (gyroAngle > 180) {
            gyroAngle -= 360;
        }
        if (gyroAngle < -180) {
            gyroAngle += 360;
        }
        angleDiff = desiredAngle - gyroAngle;
        if (Math.abs(angleDiff) < 1.5) {
            angleDiff = 0;
        }
        if (angleDiff > 180.0) {
            angleDiff -= 360;
        }
        if (desiredAngle > 180.0) {
            desiredAngle -= 360;
        }
        SmartDashboard.putNumber("Angle diff", angleDiff);

        /*
        double turn = RobotContainer.controller.getRightX();
        if (Math.abs(turn) < 0.1) {
            turn = 0.0;
        }
         */
        double turnAmount = -turnController.calculate(angleDiff);
        if (Math.abs(angleDiff) < 0.3) {
            turnAmount = 0;
        }
        if (angleDiff < 0 && turnAmount > 0) {
            turnAmount = -turnAmount;
        } else if (angleDiff > 0 && turnAmount < 0) {
            turnAmount = -turnAmount;
        }
        if (turnAmount > .8) {
            turnAmount = .8;
        }
        if (turnAmount < -.8) {
            turnAmount = -.8;
        }
        postPose();
        SmartDashboard.putNumber("frontLeftRel", motorControllers[0].getEncoder().getPosition());
        SmartDashboard.putNumber("backLeftRel", motorControllers[1].getEncoder().getPosition());
        SmartDashboard.putNumber("backRightRel", motorControllers[2].getEncoder().getPosition());
        SmartDashboard.putNumber("frontRightRel", motorControllers[3].getEncoder().getPosition());
        SmartDashboard.putNumber("POVAngle", POVAngle);
        SmartDashboard.putNumber("GyroAngle", gyroAngle);
        SmartDashboard.putNumber("angleDiff", angleDiff);
        SmartDashboard.putNumber("PIDOut", turnAmount);
        SmartDashboard.putNumber("DesiredAngle", desiredAngle);

        // Disabled turning because of gyro issues, change 0 back to turnAmount to fix.
        // Change new Rotation2d(0) to gyroRotInv
        // RobotContainer.m_driveTrain.MecDriveR(-leftX, turn, -leftY);
        RobotContainer.m_driveTrain.MecDriveF(-leftX, 0, -leftY, new Rotation2d(0));
        
        // sets the POVAngle as as global level variable - stores dpad state

        double xOffset = table.getEntry("tx").getDouble(0.0);
        if (RobotContainer.controller.getRawButton(7)) {
            if (xOffset < -5) {
                desiredAngle = desiredAngle - .4;
            } else if (xOffset > 5) {
                desiredAngle = desiredAngle + .4;
            }
        }

        this.setPOV(POVAngle);
        this.setRAngle(desiredAngle);
        this.setPose(wheelPositions, gyroRot);
        ;

        /*
         * if (RobotContainer.controller.getBButton()) {
         * if (x > 20) {
         * aim = x;
         * } else {
         * aim = x * .2;
         * }
         * RobotContainer.m_driveTrain.rotate(aim * .1);
         * }
         */

    }

    // Called once the command ends or is interrupted.
    @Override
    public void end(boolean interrupted) {
    }

    // Returns true when the command should end.
    @Override
    public boolean isFinished() {
        return false;
    }

    public void setPOV(double angle) {
        POVStore = angle;
        return;
    }

    public double getPOV() {
        return POVStore;
    }

    public void setRAngle(double angle) {
        RAngleStore = angle;
        return;
    }

    public double getRAngle() {
        return RAngleStore;
    }

    public Rotation2d getRot() {
        return new Rotation2d(getYaw());
    }

    public void setPose(MecanumDriveWheelPositions wheelPositions, Rotation2d gyroAngle) {
        pose = odometry.update(gyroAngle, wheelPositions);
    }

    public Pose2d getPose() {
        return pose;
    }

    public void resetPose(Pose2d pose2d) {
        odometry = new MecanumDriveOdometry(
                kinematics,
                getRot(),
                getWheelPositions(RobotContainer.m_driveTrain.getSpark()));
    }

    /*
     * MecanumDriveWheelPositions takes meters,
     * in other words, it takes the encoder count from the spark maxes,
     * and the code needs to adjust that amount according to the gear ratio
     * and the radius of the wheels
     * 
     * Comp2023 Bot
     * Gear Ratio: 8.46:1
     * Wheel Diameter: 6'' .152m | Circumference: 18.85'' .479m
     * Predator Bot
     * Gear Ratio: 10.71:1
     * Wheel Diameter: 4'' .102m | Circumference: 12.57'' .319m
     * Circumferences in meters are defined by constant Circ
     * Gear Ratios are defined by constans Gear
     * Change these constants at the beginning of the program depending on the robot
     * you are using
     */
    public MecanumDriveWheelPositions getWheelPositions(SparkMax[] motorControllers) {
        return new MecanumDriveWheelPositions(
                // This object takes motorControllers in order fl, fr, bl, br
                (motorControllers[0].getEncoder().getPosition() / Gear) * Circ,
                (motorControllers[3].getEncoder().getPosition() / Gear) * Circ,
                (motorControllers[1].getEncoder().getPosition() / Gear) * Circ,
                (motorControllers[2].getEncoder().getPosition() / Gear) * Circ);
    }

    /*
     * wheelSpeedConsumer takes a MecanumDriveWheelSpeeds object from its caller,
     * usually the autonomous protocol, which stores the speeds it wants the wheels
     * to go in meters per second, and it converts those m/s measurements into the
     * -1.0 - 1.0 double that the SparkMax motor controllers take to set speed.
     * The equation used for this equation is a linear relationship between that
     * speed double and revolutions/s OF THE MOTOR, NOT THE WHEEL
     * f(x) = 96.655x - 1.8
     * where f(x) is revs/s and x is the double from 0.0 - 1.0
     * If the value if from -1.0 - 0.0 it simply negates the same value that is
     * outputted from the positive counterpart
     * f(-0.5) = -f(0.5)
     * It should be noted that currently m/s is converted to revs/s to speed double.
     * In the future this should be streamlined to convert directly from m/s to
     * speed
     * double. This method uses the same Gear and Circ constants utilized in
     * getWheelPositions,
     * so its behavior will be adjusted in the same way by changing them.
     */
    public void wheelSpeedConsumer(MecanumDriveWheelSpeeds wheelSpeeds) {
        motorControllers[0].set(((((wheelSpeeds.frontLeftMetersPerSecond) / Circ) * Gear) + 1.8) / 996.655);
        motorControllers[1].set(((((wheelSpeeds.rearLeftMetersPerSecond) / Circ) * Gear) + 1.8) / 996.655);
        motorControllers[2].set(((((wheelSpeeds.rearRightMetersPerSecond) / Circ) * Gear) + 1.8) / 996.655);
        motorControllers[3].set(((((wheelSpeeds.frontRightMetersPerSecond) / Circ) * Gear) + 1.8) / 996.655);
    }

    public void wheelSpeedConsumerVoltage(MecanumDriveWheelSpeeds wheelSpeeds) {
        motorControllers[0].set((Constants.kvVoltsSecondsPerMeter) / (1 / wheelSpeeds.frontLeftMetersPerSecond));
        motorControllers[1].set((Constants.kvVoltsSecondsPerMeter) / (1 / wheelSpeeds.rearLeftMetersPerSecond));
        motorControllers[2].set((Constants.kvVoltsSecondsPerMeter) / (1 / wheelSpeeds.rearRightMetersPerSecond));
        motorControllers[3].set((Constants.kvVoltsSecondsPerMeter) / (1 / wheelSpeeds.frontRightMetersPerSecond));
    }

    private double arctanCalc(double x, double y) {
        return (((Math.atan2(x, y) * 180.0) / Math.PI) + 180);
    }

    private double pythagoras(double x, double y) {
        return Math.sqrt((x * x) + (y * y));
    }

    private void postPose() {
        SmartDashboard.putNumber("PoseX", this.getPose().getX());
        SmartDashboard.putNumber("PoseY", this.getPose().getY());
        SmartDashboard.putNumber("PoseAngle", this.getPose().getRotation().getDegrees());
    }

    public void AimX() {
        NetworkTable table = NetworkTableInstance.getDefault().getTable("limelight");
        double[] botpose = table.getEntry("botpose_wpired").getDoubleArray(new double[7]);
        var alliance = DriverStation.getAlliance();
        // if (alliance.get().equals(DriverStation.Alliance.Blue)) {
        // botpose = table.getEntry("botpose_wpiblue").getDoubleArray(new double[7]);
        // } else if (alliance.get().equals(DriverStation.Alliance.Red)) {
        // botpose = table.getEntry("botpose_wpired").getDoubleArray(new double[7]);
        // }

        double xOffset = table.getEntry("tx").getDouble(0.0);
        double angle = botpose[5];
        double desiredAngle = angle + xOffset;
        if (xOffset != 50) {
            // RobotContainer.m_curveDrive.setRAngle(desiredAngle);
        }
        SmartDashboard.putNumber("desired angle", desiredAngle);
        SmartDashboard.putNumber("April tag angle", angle);
        SmartDashboard.putNumber("field x", botpose[0]);
    }

    public void zeroHeading() {
        gyro.setYaw(0);
    }

    private double getYaw() {
        return 0; //Math.toRadians(gyro.getYaw().getValueAsDouble());
    }
}

/*
 * double x = table.getEntry("tx").getDouble(0.0);
 * double a = table.getEntry("ta").getDouble(0);
 * 
 * double steering = 0;
 * double forwardSpeed = 0; //tune this
 * double desiredTargetArea = 0; //tune this
 * 
 * if (RobotContainer.driver.getBButton()) {
 * if (x > 20) {
 * steering = x;
 * } else {
 * steering = x * .2;
 * }
 */