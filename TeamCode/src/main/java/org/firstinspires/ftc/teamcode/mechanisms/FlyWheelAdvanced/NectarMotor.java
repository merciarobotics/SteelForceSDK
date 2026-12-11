package org.firstinspires.ftc.teamcode.mechanisms.FlyWheelAdvanced;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class NectarMotor {
    private DcMotorEx flyWheelMotor;

    public void init(HardwareMap hwMap) {
        flyWheelMotor = hwMap.get(DcMotorEx.class, "nectar_shooter");

        flyWheelMotor.setDirection(DcMotorEx.Direction.REVERSE);
    }

    public void setNectarMotor(double  power) {
        flyWheelMotor.setPower(power);
    }

    // --------------- PIDF Tuning Logic ------------------------

    // https://www.youtube.com/watch?v=KVPdbWcAyUY

    // we create another init method as PIDF tuning works without encoding
    public void initPIDF(HardwareMap hwMap) {
        flyWheelMotor = hwMap.get(DcMotorEx.class, "nectar_shooter");
        flyWheelMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        flyWheelMotor.setDirection(DcMotorEx.Direction.REVERSE);
    }

    final double ENCODER_CPM = 28;
    double kS = 0.097843;
    double kV = 0.000188;
    double kP = 0.000337 ;

    /*
    kS (constant static) is the amount of voltage needed to initially get past the static friction
    kV (constant voltage) amount of voltage needed to maintain flywheel at desired RPM
    kP (constant proportional) is a proportional constant where the further away from our target RPM brings us closer
     */

    public double getTicksPerSec() {
        // cast into a DcMotorEx class as that class has more methods than the basic DcMotor, if wanted we could just turn it into a base Dc Motor
        return flyWheelMotor.getVelocity();
    }

    public double getRPM() {
        return (getTicksPerSec() / ENCODER_CPM) *60;
    }

    public void setMotorRPM(double targetRPM) { // our target RPM - around 1000
        // call every loop
        double error = targetRPM - getRPM();
        double feedForward = (kV * targetRPM) + kS;
        double feedBack = error * kP;
        double power = feedForward + feedBack;


        setNectarMotor(power);
    }



}
