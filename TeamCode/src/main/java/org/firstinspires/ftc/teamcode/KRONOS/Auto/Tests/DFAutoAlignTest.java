package org.firstinspires.ftc.teamcode.KRONOS.Auto.Tests;

import com.pedropathing.geometry.Pose;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.KRONOS.CONSTANTS;
import org.firstinspires.ftc.teamcode.KRONOS.Mechanisms.DFAutoAlign;
import org.firstinspires.ftc.teamcode.KRONOS.Mechanisms.Intake;
import org.firstinspires.ftc.teamcode.KRONOS.Mechanisms.Kicks;
import org.firstinspires.ftc.teamcode.KRONOS.Mechanisms.MecanumDrive;
import org.firstinspires.ftc.teamcode.KRONOS.Mechanisms.Outtake;

@TeleOp
public class DFAutoAlignTest extends OpMode {

    private DFAutoAlign autoAlign = new DFAutoAlign();
    private Intake intake = new Intake();
    private Outtake shooter = new Outtake();
    private Kicks kicks = new Kicks();
    private CONSTANTS constants = new CONSTANTS();
    private MecanumDrive drive = new MecanumDrive();

    public void init() {
        autoAlign.initialize(hardwareMap, new Pose2D(DistanceUnit.INCH, 0, 0, AngleUnit.DEGREES, 0));
        intake.initialize(hardwareMap);
        shooter.initialize(hardwareMap);
        kicks.initialize(hardwareMap);
        drive.initialize(hardwareMap);
    }
    public void init_loop() {
        telemetry.addData("Turret Angle", autoAlign.getTurretAngle());
        intake.intake();
        shooter.readyShooter(constants.FAR_VELOCITY, constants.HOOD_FAR);
        telemetry.update();
        kicks.reset();
    }
    public void loop() {
        autoAlign.autoAlign(false);
        telemetry.addData("Turret Theta", autoAlign.getTheta());
        telemetry.addData("Turret Angle", autoAlign.getTurretAngle());
        telemetry.addData("Turret Angle Ticks", autoAlign.turret.getPosition());
        telemetry.addData("Req. Turret Angle Ticks", autoAlign.autoAlign(false));
        telemetry.addData("Turret Angle Theta", (autoAlign.turret.getPosition()-autoAlign.autoAlign(false)));
        telemetry.addData("Robot Heading", autoAlign.getRobotHeading());
        telemetry.addData("Pinpoint X Encoder", autoAlign.pinpoint.getPosX(DistanceUnit.INCH));
        telemetry.addData("Pinpoint Y Encoder", autoAlign.pinpoint.getPosY(DistanceUnit.INCH));
        telemetry.update();
        if (gamepad1.y) {
            kicks.kick();
        }
        drive.driveFieldRelative(-gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x);

    }
}
