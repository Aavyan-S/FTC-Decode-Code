package org.firstinspires.ftc.teamcode.KRONOS.Auto.Tests;


import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.KRONOS.CONSTANTS;
import org.firstinspires.ftc.teamcode.KRONOS.Mechanisms.DFAutoAlign;
import org.firstinspires.ftc.teamcode.KRONOS.Mechanisms.Intake;
import org.firstinspires.ftc.teamcode.KRONOS.Mechanisms.Kicks;
import org.firstinspires.ftc.teamcode.KRONOS.Mechanisms.Outtake;

@TeleOp
public class ServoAngleFinder extends OpMode {

    private Servo servo;
    private Outtake outtake = new Outtake();
    private Intake intake = new Intake();
    private Kicks kicks = new Kicks();
    private DFAutoAlign autoAlign = new DFAutoAlign();
    private Pose2D startingPose = new Pose2D(DistanceUnit.INCH, 0, 0, AngleUnit.DEGREES, 0);
    private CONSTANTS constants = new CONSTANTS();
    private double servoAngle = 0.6;

    public void init() {
        servo = hardwareMap.get(Servo.class, "hood"); // Change deviceName to whatever Servo you are testing
        outtake.initialize(hardwareMap);
        intake.initialize(hardwareMap);
        kicks.initialize(hardwareMap);
        autoAlign.initialize(hardwareMap, startingPose);
    }

    public void loop() {
        outtake.readyShooter(constants.FAR_AUTO_VELOCITY_1, servoAngle);
        autoAlign.turret.setPosition(0.344);
        telemetry.addData("Servo Angle", servoAngle);
        if (gamepad1.dpad_up) {
            servoAngle += 0.01;
        }
        else if (gamepad1.dpad_down) {
            servoAngle -= 0.01;
        }
        else if (gamepad1.y) {
            servoAngle += 0.001;
        }
        else if (gamepad1.a) {
            servoAngle -= 0.001;
        }
        if (gamepad1.b) {
            kicks.kick();
        }
    }
}
