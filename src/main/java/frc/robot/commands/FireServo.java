// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import frc.robot.RobotContainer;
import frc.robot.subsystems.Fire;
import frc.robot.subsystems.Turret;
import edu.wpi.first.wpilibj2.command.Command;

public class FireServo extends Command {
    /** Creates a new FireServo. */
    public FireServo(Fire fire) {
        // Use addRequirements() here to declare subsystem dependencies.
        addRequirements(RobotContainer.m_fire);
    }

    // Called when the command is initially scheduled.
    @Override
    public void initialize() {
    }

    // Called every time the scheduler runs while the command is scheduled.
    @Override
    public void execute() {
        if (RobotContainer.controller.getRawButton(7) == true) {
            RobotContainer.m_fire.fire();
        }
        if (RobotContainer.controller.getRawButton(8) == true) {
            RobotContainer.m_fire.reload();
        }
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
}
