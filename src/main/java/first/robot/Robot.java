// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package first.robot;

import org.wpilib.command3.Scheduler;
import org.wpilib.epilogue.Epilogue;
import org.wpilib.epilogue.Logged;
import org.wpilib.framework.OpModeRobot;
import org.wpilib.hardware.bus.CANPort;

import first.robot.mechanisms.FlywheelMechanism;
import org.wpilib.command3.button.CommandXboxController;

@Logged
public class Robot extends OpModeRobot {
  public final Scheduler scheduler = Scheduler.getDefault();

  public final FlywheelMechanism shooter = new FlywheelMechanism(CANPort.CAN_S0, Constants.SHOOTER_CAN_ID);

  public final CommandXboxController operatorController = new CommandXboxController(Constants.OPERATOR_CONTROLLER_PORT);

  public Robot() {
    shooter.setDefaultCommand(shooter.stop());
  }

  @Override
  public void robotPeriodic() {
    scheduler.run();
    Epilogue.update(this);
  }
}
