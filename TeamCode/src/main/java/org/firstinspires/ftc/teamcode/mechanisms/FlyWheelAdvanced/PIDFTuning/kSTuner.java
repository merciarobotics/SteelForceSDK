package org.firstinspires.ftc.teamcode.mechanisms.FlyWheelAdvanced.PIDFTuning;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.FlyWheelAdvanced.PollenMotor;

@TeleOp
public class kSTuner extends OpMode {

    PollenMotor pollenMotor = new PollenMotor();

    private double kS = 0; // around 0.17-0.18

    double[] incriments = {0.000001, 0.00001, 0.0001, 0.001, 0.01};
    int incrimentIndex = 4; // starts at 0.01

    @Override
    public void init() {
        pollenMotor.initPIDF(hardwareMap);
    }

    @Override
    public void loop() {
        if (gamepad1.dpadLeftWasPressed() && incrimentIndex < 4 ) {
            incrimentIndex++;
        } else if (gamepad1.dpadRightWasPressed() && incrimentIndex > 0) {
            incrimentIndex--;
        }

        double currentStep = incriments[incrimentIndex];

        if (gamepad1.dpadUpWasPressed()) { kS += currentStep; }
        if (gamepad1.dpadDownWasPressed()) { kS -= currentStep; }

        pollenMotor.setPollenMotor(kS);

        telemetry.addData("Step","%.6f", currentStep);
        telemetry.addData("kS", "%.6f", kS);
        telemetry.addData("RPM", pollenMotor.getRPM());
        telemetry.addData("Ticks Per Second", pollenMotor.getTicksPerSec());



    }
}
