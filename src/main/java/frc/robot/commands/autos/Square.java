// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands.autos;

import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.DriveTrain;

/* You should consider using the more terse Command factories API instead https://docs.wpilib.org/en/stable/docs/software/commandbased/organizing-command-based.html#defining-commands */
public class Square extends Command {
  Timer timer = new Timer();
  DriveTrain driveTrain;

  public Square(DriveTrain driveTrain) {
    this.driveTrain = driveTrain;
    addRequirements(driveTrain);
  }

  // Called when the command is initially scheduled.
  @Override
  public void initialize() {
    timer.restart();
  }

  // Called every time the scheduler runs while the command is scheduled.
  @Override
  public void execute() {
    if(!timer.hasElapsed(1)) {
      driveTrain.curveDrive(0.2, 0);
    } else if(!timer.hasElapsed(1.5)) {
      driveTrain.curveDrive(0.3, 0.65);
    } else if(!timer.hasElapsed(2.5)) {
      driveTrain.curveDrive(0.2, 0);
    } else if(!timer.hasElapsed(3)) {
      driveTrain.curveDrive(0.3, 0.65);
    } else if(!timer.hasElapsed(4)) {
      driveTrain.curveDrive(0.2, 0);
    } else if(!timer.hasElapsed(4.5)) {
      driveTrain.curveDrive(0.3, 0.65);
    } else if(!timer.hasElapsed(5.5)) {
      driveTrain.curveDrive(0.2, 0);
    } else if(!timer.hasElapsed(5)) {
      driveTrain.curveDrive(0.3, 0.65);
    } else if(!timer.hasElapsed(6)) {
      driveTrain.curveDrive(0.2, 0);
    } else if(!timer.hasElapsed(6.5)) {
      driveTrain.curveDrive(0.3, 0.65);
    } else if(!timer.hasElapsed(7.5)) {
      driveTrain.curveDrive(0.2, 0);
    } 
  }

  // Called once the command ends or is interrupted.
  @Override
  public void end(boolean interrupted) {
    driveTrain.curveDrive(0, 0);
  }

  // Returns true when the command should end.
  @Override
  public boolean isFinished() {
    return timer.hasElapsed(7.6);
  }
}
