package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class Servos {
    private CRServo pollenServo;
    private CRServo beltServo;
    private CRServo nectarServo;
    private Servo armServo;

    public void init(HardwareMap hwMap) {

        pollenServo = hwMap.get(CRServo.class, "Pollen_Servo");
        beltServo = hwMap.get(CRServo.class, "Belt_Servo");
        nectarServo = hwMap.get(CRServo.class, "Nectar_Servo");

        armServo = hwMap.get(Servo.class, "Arm_Servo");
        armServo.setDirection(Servo.Direction.FORWARD);
        armServo.scaleRange(0.0, 1.0);

    }

    public void setPollenServo(double power) {
        pollenServo.setPower(power);
    }

    public void setBeltServo(double power) {
        beltServo.setPower(power);
    }

    public void setNectarServo(double power) {
        nectarServo.setPower(power);
    }

    public void setArmServo(double rotation) {
        armServo.setPosition(rotation);
    }

}
