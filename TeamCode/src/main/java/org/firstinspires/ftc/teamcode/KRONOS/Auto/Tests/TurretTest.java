package org.firstinspires.ftc.teamcode.KRONOS.Auto.Tests;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.KRONOS.CONSTANTS;
import org.firstinspires.ftc.teamcode.KRONOS.Mechanisms.Intake;
import org.firstinspires.ftc.teamcode.KRONOS.Mechanisms.Kicks;
import org.firstinspires.ftc.teamcode.KRONOS.Mechanisms.LimelightConfig;
import org.firstinspires.ftc.teamcode.KRONOS.Mechanisms.Outtake;
@TeleOp
public class TurretTest extends LinearOpMode {
    private Outtake shooter = new Outtake();
    private Intake intake = new Intake();
    private Kicks kicks = new Kicks();
    private LimelightConfig limelight = new LimelightConfig();
    private CONSTANTS constants = new CONSTANTS();

    private boolean alignL = false;
    private boolean alignR = true;

    public void initialize() {
        shooter.initialize(hardwareMap);
        intake.initialize(hardwareMap);
        kicks.initialize(hardwareMap);
        kicks.reset();
        limelight.blueInit(hardwareMap);
    }

    public void runOpMode() {
        initialize();
        waitForStart();
        while (opModeIsActive()) {
            intake.intake();
            if (gamepad1.left_bumper) {
                alignL = !alignL;
                alignR = !alignR;
            }
            if (gamepad1.right_bumper) {
                alignL = false;
                alignR = false;
            }
            if (alignL && !alignR) {
                limelight.alignL(0.125);
            }
            else if (alignR && !alignL) {
                limelight.alignR(0.125);
            }
            if (gamepad1.a) {
                shooter.readyShooter(constants.FAR_VELOCITY, constants.HOOD_FAR);
            }
            if (gamepad1.b) {
                shooter.readyShooter(constants.CLOSE_VELOCITY, constants.HOOD_CLOSE);
            }
            if (gamepad1.x) {
                shooter.readyShooter(constants.MED_VELOCITY, constants.HOOD_MED);
            }
            if (gamepad1.y) {
                kicks.kick();
                kicks.reset();
            }
            telemetry.addData("Align L", alignL);
            telemetry.addData("Align R", alignR);
            telemetry.addData("Limelight TX", limelight.getTx());
            telemetry.addData("Limelight Power", limelight.turret.getPower());
            telemetry.addData("Has Target", limelight.hasTarget());
            telemetry.update();
        }
    }
}
