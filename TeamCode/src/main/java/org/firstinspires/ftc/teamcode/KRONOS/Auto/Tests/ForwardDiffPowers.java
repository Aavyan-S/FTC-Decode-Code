package org.firstinspires.ftc.teamcode.KRONOS.Auto.Tests;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@Autonomous
public class ForwardDiffPowers extends OpMode {
    private DcMotorEx fl, fr, bl, br;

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
    }
    public void start() {
        fl.setPower(0.75);
        fr.setPower(1);
        bl.setPower(0.75);
        br.setPower(1);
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
            fl.setPower(0);
        }
        if(fr.getCurrentPosition()>384.5*3){
            fr.setPower(0);
        }
        if(bl.getCurrentPosition()>384.5*3) {
            bl.setPower(0);
        }
        if(br.getCurrentPosition()>384.5*3) {
            br.setPower(0);
        }
    }
}
