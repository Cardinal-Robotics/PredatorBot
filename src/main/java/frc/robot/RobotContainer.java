// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.button.JoystickButton;
import edu.wpi.first.wpilibj2.command.button.POVButton;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj.GenericHID;
import frc.robot.commands.DriveCommand;
import frc.robot.commands.WeirdDrive;
import frc.robot.commands.autos.Square;
import frc.robot.subsystems.DriveTrain;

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
    // Subsystems
    public static DriveTrain driveTrain = new DriveTrain();

    // Controls
    public static CommandXboxController controller = new CommandXboxController(0);

    // Commands
    public static DriveCommand driveCommand = new DriveCommand(controller, driveTrain);
    public static WeirdDrive weirdDrive = new WeirdDrive(controller, driveTrain);
    public static Square square = new Square(driveTrain);


    public RobotContainer() {
        // Configure the button bindings
        configureButtonBindings();
        //driveTrain.setDefaultCommand(driveCommand);
        driveTrain.setDefaultCommand(weirdDrive);
    }

    private void configureButtonBindings() {
        controller.a().whileTrue(square);
    }

    public Command getAutonomousCommand() {
        // An ExampleCommand will run in autonomous
        return null;
    }
}
