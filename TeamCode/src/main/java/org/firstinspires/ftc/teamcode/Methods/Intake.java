package org.firstinspires.ftc.teamcode.Methods;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.mechanisms.IntakeMotor;
import org.firstinspires.ftc.teamcode.mechanisms.Servos;

public class Intake {

    IntakeMotor intakeMotor = new IntakeMotor();
    Servos servos = new Servos();
    int intakePower = 1;
    boolean reverseIntake = false;
    boolean servoState = false;
    public void initIntake(HardwareMap hwMap) {
        intakeMotor.init(hwMap);
        servos.init(hwMap);
    }

    public void fullIntake(int ditection) {

        intakeMotor.setIntakePower(ditection * intakePower);
        servos.setPollenServo(1);
        servos.setBeltServo(1);
        servoState = true;

    }

    public void stopInake() {
        intakeMotor.setIntakePower(0);
        servos.setPollenServo(0);
        servos.setBeltServo(0);
        servoState = false;
    }

    public void setServo(double power) {
        servos.setPollenServo(power);
        servos.setBeltServo(power);
        servoState = (power != 0);
    }
    public boolean getServoState() {
        return servoState;
    }

}
