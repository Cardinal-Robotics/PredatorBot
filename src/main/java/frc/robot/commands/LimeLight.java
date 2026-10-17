// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import frc.robot.subsystems.LimeLightSubsystem;
import frc.robot.RobotContainer;

import edu.wpi.first.wpilibj2.command.Command;

public class LimeLight extends Command {
    public LimeLight(LimeLightSubsystem limeLightSubsystem) {
        //addRequirements(RobotContainer.m_limeLightSubsystem);
    }

    // Called every time the scheduler runs while the command is scheduled.
    @Override
    public void execute() {
        //RobotContainer.m_limeLightSubsystem.tagSensor();
    }

    // Called when the command is initially scheduled.
    @Override
    public void initialize() {
    }

    @Override
    public void end(boolean interrupted) {
    }

    @Override
    public boolean isFinished() {
        return false;
    }
}
