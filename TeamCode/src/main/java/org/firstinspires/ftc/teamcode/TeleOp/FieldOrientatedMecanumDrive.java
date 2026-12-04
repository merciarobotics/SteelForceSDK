package org.firstinspires.ftc.teamcode.TeleOp;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Methods.Intake;
import org.firstinspires.ftc.teamcode.mechanisms.DriveTrain;
import org.firstinspires.ftc.teamcode.mechanisms.FlyWheelAdvanced.PollenMotor;
import org.firstinspires.ftc.teamcode.mechanisms.FlyWheelAdvanced.NectarMotor;
import org.firstinspires.ftc.teamcode.mechanisms.IntakeMotor;
import org.firstinspires.ftc.teamcode.mechanisms.Servos;

@TeleOp(name = "Field Orientated Mecanum Drive", group = "TeleOp")
public class FieldOrientatedMecanumDrive extends OpMode {
    DriveTrain driveTrain = new DriveTrain();
    IntakeMotor intakeMotor = new IntakeMotor();
    PollenMotor pollenMotor = new PollenMotor();
    NectarMotor nectarMotor = new NectarMotor();
    Servos servos = new Servos();
   Intake intake = new Intake();

    @Override
    public void init() {
        driveTrain.init(hardwareMap);
        intakeMotor.init(hardwareMap);
        pollenMotor.initPIDF(hardwareMap);
        nectarMotor.init(hardwareMap);
        servos.init(hardwareMap);
        intake.initIntake(hardwareMap);
    }

    double forward, strafe, rotate, multiplier;
    int intake_motor_c = 1; // constant used for revering the motor intake
    double pollen_motor_c = 1;
    int nectar_motor_c = 1;
    boolean reverseIntake = false;
    boolean reversePollenMotor = false;
    boolean reverseNectarMotor = false;

    boolean activatePollen = false;



    @Override
    public void loop() {
        // --------------- Drive Train Logic ----------------

        forward = -gamepad1.left_stick_y;
        strafe = gamepad1.left_stick_x;
        rotate = gamepad1.right_stick_x;

        driveTrain.driveFieldRelative(forward, strafe, rotate, multiplier);

        // --------------- Intake Logic ----------------


        if (gamepad1.crossWasReleased()) {
            intake_motor_c = -intake_motor_c;
            reverseIntake = true;
        } else {
            reverseIntake = false;
        }

        if (gamepad1.circle) {
            intake.fullIntake(intake_motor_c);
        } else {
            intake.stopInake();
        }

//        if (gamepad1.square) {
//            intake.setServo(1);
//        } else {
//            intake.setServo(0);
//        }

        // --------------- Fly Wheel Motor Logic ----------------

        if (gamepad1.leftBumperWasReleased()) {
            pollen_motor_c = -pollen_motor_c;
            reversePollenMotor = true;
        } else {
            reversePollenMotor = false;
        }


        if(gamepad1.leftTriggerWasReleased() && !activatePollen) {
            activatePollen = true;
        }
        if (gamepad1.leftTriggerWasReleased() && activatePollen) {
            activatePollen = false;
        }

        if (activatePollen) {
            pollenMotor.setPollenMotor(pollen_motor_c);
            if (pollenMotor.getRPM() > 1000) {
                intake.setServo(1);
            }
        } else {
            pollenMotor.setPollenMotor(0);
            intake.setServo(0);
        }


        if (gamepad1.rightBumperWasReleased()) {
            nectar_motor_c = -nectar_motor_c;
            reverseNectarMotor = true;
        } else {
            reverseNectarMotor = false;
        }

        nectarMotor.setNectarMotor(gamepad1.right_trigger * nectar_motor_c);

        // ------------- Telemetry ------------------

        telemetry.addData("Pollen motor is on", activatePollen);
        telemetry.addData("Nectar motor power", gamepad1.right_trigger * nectar_motor_c);

        telemetry.addData("Pollen motor RPM", pollenMotor.getRPM());
        telemetry.addData("Nectar motor RPM", nectarMotor.getRPM());
        telemetry.addData("Pollen Tick Per Sec", pollenMotor.getTicksPerSec());

        telemetry.addData("Reverse intake direction", reverseIntake);
        telemetry.addData("Reverse Pollen motor direction", reversePollenMotor);
        telemetry.addData("Reverse Nectar motor direction", reverseNectarMotor);

        telemetry.addData("Servo state", intake.getServoState());

        }

    }
