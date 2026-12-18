package first.robot.mechanisms;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import org.wpilib.hardware.bus.CANPort;
import org.wpilib.command3.Command;
import org.wpilib.command3.Mechanism;

public class FlywheelMechanism implements Mechanism {
    private final SparkMax motor;

    public FlywheelMechanism(CANPort canPort, int canId) {
        this.motor = new SparkMax(canPort, canId, MotorType.kBrushless);
    }


    private void setOutput(double percentOutput) {
        motor.setVoltage(percentOutput);
    }

    private void stopMotor() {
        motor.stopMotor();
    }

    public Command spin(double percentOutput) {
        return runRepeatedly(() -> setOutput(percentOutput)).named("Flywheel.Spin");
    }

    /** Stops the flywheel. */
    public Command stop() {
        return runRepeatedly(this::stopMotor).named("Flywheel.Stop");
    }
}
