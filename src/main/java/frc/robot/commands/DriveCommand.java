// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import frc.robot.subsystems.DriveTrain;

/* You should consider using the more terse Command factories API instead https://docs.wpilib.org/en/stable/docs/software/commandbased/organizing-command-based.html#defining-commands */
public class DriveCommand extends Command {
  private CommandXboxController xboxController;
  private DriveTrain driveTrain;

  public DriveCommand(CommandXboxController xboxController, DriveTrain driveTrain) {
    this.xboxController = xboxController;
    this.driveTrain = driveTrain;

    addRequirements(driveTrain);
  }

  @Override
  public void execute() {
    double speed = xboxController.getRightTriggerAxis();
    double turn = xboxController.getLeftX();
    driveTrain.curveDrive(speed, turn);
  }

  @Override
  public boolean isFinished() {
    return false;
  }
}
