package org.firstinspires.ftc.teamcode.KRONOS.Auto.Tests;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.IMU;

@Autonomous
public class ForwardIMUControl extends OpMode {
    private DcMotorEx fl, fr, bl, br;
    private IMU imu;
    private RevHubOrientationOnRobot revHubOrientation = new RevHubOrientationOnRobot(
            RevHubOrientationOnRobot.LogoFacingDirection.LEFT,
            RevHubOrientationOnRobot.UsbFacingDirection.UP
    );
    private static final double SPEED = 0.4;

    public void init() {
        fl = hardwareMap.get(DcMotorEx.class, "frontLeft");
        fr = hardwareMap.get(DcMotorEx.class, "frontRight");
        bl = hardwareMap.get(DcMotorEx.class, "backLeft");
        br = hardwareMap.get(DcMotorEx.class, "backRight");

        fl.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        fr.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        bl.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);
        br.setMode(DcMotorEx.RunMode.STOP_AND_RESET_ENCODER);

        fl.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        fr.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        bl.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        br.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);

        fl.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        fr.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        bl.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        br.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);

        fl.setDirection(DcMotorSimple.Direction.REVERSE);
        fr.setDirection(DcMotorSimple.Direction.FORWARD);
        bl.setDirection(DcMotorSimple.Direction.REVERSE);
        br.setDirection(DcMotorSimple.Direction.FORWARD);


        imu = hardwareMap.get(IMU.class, "imu");

        imu.initialize(new IMU.Parameters(revHubOrientation));

    }

    public void start() {
        fr.setPower(SPEED);
        fl.setPower(SPEED);
        bl.setPower(SPEED);
        br.setPower(SPEED);
    }

    public void loop() {
        telemetry.addData("Front Left Velocity", fl.getVelocity());
        telemetry.addData("Front Right Velocity", fr.getVelocity());
        telemetry.addData("Back Left Velocity", bl.getVelocity());
        telemetry.addData("Back Right Velocity", br.getVelocity());

        telemetry.addData("Front Left Position", fl.getCurrentPosition());
        telemetry.addData("Front Right Position", fr.getCurrentPosition());
        telemetry.addData("Back Left Position", bl.getCurrentPosition());
        telemetry.addData("Back Right Position", br.getCurrentPosition());

        if(fl.getCurrentPosition()>384.5*3) {
            fr.setPower(0);
            fl.setPower(0);
            bl.setPower(0);
            br.setPower(0);
        }
        else if(fl.getCurrentPosition()>384.5) {
            fr.setPower(1);
            fl.setPower(1);
            bl.setPower(1);
            br.setPower(1);
        }
    }
}

