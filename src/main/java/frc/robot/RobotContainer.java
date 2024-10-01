// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import java.util.List;

import edu.wpi.first.wpilibj.GenericHID;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.JoystickButton;
import edu.wpi.first.wpilibj2.command.button.POVButton;
import frc.robot.commands.AprilTagCommand;
import frc.robot.commands.CurveDrive;
import frc.robot.commands.FireServo;
import frc.robot.commands.LimeLight;
import frc.robot.commands.MoveLeftRight;
import frc.robot.commands.MoveUpDown;
import frc.robot.commands.ShootHundred;
import frc.robot.commands.Shooty;
import frc.robot.subsystems.AprilTagSubsystem;
import frc.robot.subsystems.DriveTrain;
import frc.robot.subsystems.Fire;
import frc.robot.subsystems.LimeLightSubsystem;
import frc.robot.subsystems.Shooter;
import frc.robot.subsystems.Turret;
import frc.robot.commands.ShootFifty;

/**
 * This class is where the bulk of the robot should be declared. Since
 * Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in
 * the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of
 * the robot (including
 * subsystems, commands, and button mappings) should be declared here.
 */
public class RobotContainer {
    // The robot's subsystems and commands are defined here...
    public static DriveTrain m_driveTrain = new DriveTrain();
    public static Turret m_turret = new Turret();
    public static Shooter m_shooter = new Shooter();
    public static LimeLightSubsystem m_limeLightSubsystem = new LimeLightSubsystem();
    public static AprilTagSubsystem m_apriltagsubsystem = new AprilTagSubsystem();
    public static Fire m_fire = new Fire();

    public static LimeLight m_limeLight = new LimeLight(m_limeLightSubsystem);
    public static AprilTagCommand m_apriltagkcommand = new AprilTagCommand(m_apriltagsubsystem);
    public static CurveDrive m_curveDrive = new CurveDrive(m_driveTrain);
    public static MoveUpDown m_moveUpDown = new MoveUpDown(m_turret);
    public static FireServo m_fireServo = new FireServo(m_fire);
    public static MoveLeftRight m_moveLeftRight = new MoveLeftRight(m_turret);
    public static ShootFifty m_shootFifty = new ShootFifty(m_shooter);
    public static ShootHundred m_shootHundred = new ShootHundred(m_shooter);
    public static Shooty m_shooty = new Shooty(m_shooter);

    public static XboxController controller = new XboxController(0);

    public static POVButton l = new POVButton(controller, 270);
    public static POVButton r = new POVButton(controller, 90);
    public static POVButton u = new POVButton(controller, 180);
    public static POVButton d = new POVButton(controller, 0);

    public static JoystickButton lback = new JoystickButton(controller, 9);
    public static JoystickButton rback = new JoystickButton(controller, 10);
    public static JoystickButton lb = new JoystickButton(controller, 5);
    public static JoystickButton rb = new JoystickButton(controller, 6);
    public static JoystickButton a = new JoystickButton(controller, 1);
    public static JoystickButton x = new JoystickButton(controller, 3);
    public static JoystickButton y = new JoystickButton(controller, 4);
    public static JoystickButton b = new JoystickButton(controller, 2);
    public static JoystickButton smallLeft = new JoystickButton(controller, 7);

    // PPMecanumControllerCommand autoCommand = new
    /**
     * The container for the robot. Contains subsystems, OI devices, and commands.
     */
    /**
     * The container for the robot. Contains subsystems, OI devices, and commands.
     */
    public RobotContainer() {
        // Configure the button bindings
        configureButtonBindings();
        /*
         * rback.whileHeld(m_moveUpDown);
         * lback.whileHeld(m_moveUpDown);
         * lb.whileHeld(m_moveLeftRight);
         * rb.whileHeld(m_moveLeftRight);
         * smallLeft.whileHeld(m_fireServo);
         * 
         * a.whileHeld(m_shooty);
         * y.whileHeld(m_shootFifty);
         * x.whileHeld(m_shootHundred);
         * 
         * b.whileHeld(m_limeLight);
         */
        m_limeLightSubsystem.setDefaultCommand(RobotContainer.m_limeLight);
        m_driveTrain.setDefaultCommand(RobotContainer.m_curveDrive);
        m_turret.setDefaultCommand(RobotContainer.m_moveUpDown);
        m_fire.setDefaultCommand(RobotContainer.m_fireServo);
        m_shooter.setDefaultCommand(m_shootHundred);
    }

    /**
     * Use this method to define your button->command mappings. Buttons can be
     * created by
     * instantiating a {@link GenericHID} or one of its subclasses ({@link
     * edu.wpi.first.wpilibj.Joystick} or {@link XboxController}), and then passing
     * it to a {@link
     * edu.wpi.first.wpilibj2.command.button.JoystickButton}.
     */
    private void configureButtonBindings() {
        // aim.whileTrue(m_aimRepeat);
        a.whileTrue(m_shootHundred);

    }

    /**
     * Use this to pass the autonomous command to the main {@link Robot} class.
     *
     * @return the command to run in autonomous
     */
    public Command getAutonomousCommand() {
        // An ExampleCommand will run in autonomous
        return null;
    }
}
