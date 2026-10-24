// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.subsystems.DriveTrain;

// Luke Vu's other quirky way of driving.
public class WeirdDrive extends Command {
  private CommandXboxController xboxController;
  private DriveTrain driveTrain;

  public WeirdDrive(CommandXboxController xboxController, DriveTrain driveTrain) {
    this.xboxController = xboxController;
    this.driveTrain = driveTrain;

    addRequirements(driveTrain);
  }

  @Override
  public void execute() {
    // How this works is that the left stick is responsible for forward
    // and back driving but also with minor turning, and right stick
    // can add a lot to the turning.
    double speed = -0.4 * xboxController.getLeftY(); // forwards    
    double turn = 
      (-0.3 * xboxController.getLeftX()) + (-0.5 * xboxController.getRightX());

    driveTrain.curveDrive(speed, turn);
  }

  @Override
  public boolean isFinished() {
    return false;
  }
}
