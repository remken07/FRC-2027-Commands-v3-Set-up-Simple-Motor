package first.robot.opmode;

import first.robot.Robot;
import org.wpilib.opmode.OpMode;
import first.robot.Constants;

public class MyTeleop implements OpMode {
    private final Robot robot;
    public MyTeleop(Robot robot) {
        this.robot = robot;
    }

    @Override
    public void start(){
    robot.operatorController.a().whileTrue(robot.shooter.spin(Constants.SHOOTER_MAX_SPEED));
    
    }

    @Override
    public void periodic() {
    }

    @Override
    public void end() {
        robot.scheduler.cancelAll();
    }


}
