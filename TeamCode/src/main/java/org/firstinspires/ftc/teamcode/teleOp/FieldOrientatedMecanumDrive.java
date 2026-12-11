package org.firstinspires.ftc.teamcode.teleOp;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.mechanisms.Servos;
import org.firstinspires.ftc.teamcode.mechanisms.DriveTrain;
import org.firstinspires.ftc.teamcode.mechanisms.FlyWheelAdvanced.PollenMotor;
import org.firstinspires.ftc.teamcode.mechanisms.FlyWheelAdvanced.NectarMotor;
import org.firstinspires.ftc.teamcode.mechanisms.IntakeMotor;

@TeleOp
public class FieldOrientatedMecanumDrive extends OpMode {
    DriveTrain driveTrain = new DriveTrain();
    IntakeMotor intakeMotor = new IntakeMotor();
    PollenMotor pollenMotor = new PollenMotor();
    NectarMotor nectarMotor = new NectarMotor();
    Servos servos = new Servos();

    @Override
    public void init() {
        driveTrain.init(hardwareMap);
        intakeMotor.init(hardwareMap);
        pollenMotor.initPIDF(hardwareMap);
        nectarMotor.initPIDF(hardwareMap);
        servos.init(hardwareMap);
    }

    double forward, strafe, rotate;
    int intake_motor_c = 1;
    int pollen_motor_c = 1;
    int nectar_motor_c = 1;
    int pollenMotorTargetRPM = 1500;
    int nectarMotorTargetRPM = 1500;
    boolean reverseIntake = false;
    boolean reversePollenMotor = false;
    boolean reverseNectarMotor = false;
    boolean activatePollen = false;
    boolean activateNectar = false;
    boolean activateArmServo = false;
    boolean servoState = false;


    @Override
    public void loop() {
        // --------------- Drive Train Logic ----------------

        forward = -gamepad1.left_stick_y;
        strafe = gamepad1.left_stick_x;
        rotate = gamepad1.right_stick_x;

        driveTrain.drive(forward, strafe, rotate);

        // --------------- Intake Logic ----------------


        if (gamepad1.crossWasReleased()) {
            intake_motor_c = -intake_motor_c;
            reverseIntake = true;
        } else {
            reverseIntake = false;
        }

        if (gamepad1.circle) {
            intakeMotor.setIntakePower(intake_motor_c);
            servos.setPollenServo(1);
            servos.setBeltServo(1);
            servos.setNectarServo(1);
            servoState = true;
        } else {
            intakeMotor.setIntakePower(0);
            servos.setPollenServo(0);
            servos.setBeltServo(0);
            servoState = false;
        }

        if(gamepad1.squareWasReleased()) {
            activateArmServo = !activateArmServo;
        }

        if (activateArmServo){
            servos.setArmServo(1);
            servoState = true;
        } else {
            servos.setArmServo(0);
            servoState = false;
        }


        // --------------- Fly Wheel Motor Logic ----------------

        if (gamepad1.leftBumperWasReleased()) {
            pollen_motor_c = -pollen_motor_c;
            reversePollenMotor = !reversePollenMotor;
        }

        if(gamepad1.leftTriggerWasReleased()) {
            activatePollen = !activatePollen;
        }

        if (gamepad1.dpadUpWasReleased()) { pollenMotorTargetRPM +=10; }
        if (gamepad1.dpadDownWasReleased()) { pollenMotorTargetRPM -= 10; }

        if (gamepad1.dpadRightWasReleased()) { nectarMotorTargetRPM +=10; }
        if (gamepad1.dpadLeftWasReleased()) { nectarMotorTargetRPM -= 10; }

        if (activatePollen) {
            pollenMotor.setMotorRPM(pollenMotorTargetRPM *pollen_motor_c);
            if (pollenMotor.getRPM() > 1000) {
                pollenMotorTargetRPM = 2700;
                servos.setPollenServo(1);
                servos.setBeltServo(1);
                servoState = true;
            }
        } else {
            pollenMotor.setPollenMotor(0);
            servos.setPollenServo(0);
            servos.setBeltServo(0);
            servoState = false;
            pollenMotorTargetRPM = 1500;
        }

        if (gamepad1.rightBumperWasReleased()) {
            nectar_motor_c = -nectar_motor_c;
            reverseNectarMotor = !reverseNectarMotor;
        }

        if(gamepad1.rightTriggerWasReleased()) {
            activateNectar = !activateNectar;
        }

        if (activateNectar) {
            nectarMotor.setMotorRPM(nectarMotorTargetRPM * nectar_motor_c);
            if (nectarMotor.getRPM() > 1000) {
                nectarMotorTargetRPM = 2700;
                servos.setNectarServo(1);
                servoState = true;
            }
        } else {
            nectarMotor.setNectarMotor(0);
            servos.setNectarServo(0);
            servoState = false;
            nectarMotorTargetRPM = 1500;
        }

        // ------------- Telemetry ------------------

        telemetry.addData("Pollen motor state", activatePollen);
        telemetry.addData("Pollen motor RPM", pollenMotor.getRPM());
        telemetry.addData("Pollen Tick Per Sec", pollenMotor.getTicksPerSec());
        telemetry.addData("Pollen motor TargetRPM" , pollenMotorTargetRPM);

        telemetry.addData("\n Nectar motor state", activateNectar);
        telemetry.addData("Nectar motor RPM", nectarMotor.getRPM());
        telemetry.addData("Nectar Tick Per Sec", nectarMotor.getTicksPerSec());
        telemetry.addData("Nectar motor target RPM", nectarMotorTargetRPM);

        telemetry.addData("\n Reverse Pollen motor direction", reversePollenMotor);
        telemetry.addData("Reverse Nectar motor direction", reverseNectarMotor);
        telemetry.addData("Reverse intake direction", reverseIntake);

        telemetry.addData("\n Servo state", servoState);
        telemetry.addData("Activate Arm Servo", activateArmServo);

        }

    }
