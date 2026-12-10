package org.firstinspires.ftc.teamcode.mechanisms;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Servos {
    private CRServo pollenServo;
    private CRServo beltServo;

    public void init(HardwareMap hwMap) {

        pollenServo = hwMap.get(CRServo.class, "Pollen_Servo");
        beltServo = hwMap.get(CRServo.class, "Belt_Servo");

    }

    public void setPollenServo(double power) {
        pollenServo.setPower(power);
    }

    public void setBeltServo(double power) {
        beltServo.setPower(power);
    }

    public void stopServos() {
        pollenServo.setPower(0);
        beltServo.setPower(0);
    }
}
