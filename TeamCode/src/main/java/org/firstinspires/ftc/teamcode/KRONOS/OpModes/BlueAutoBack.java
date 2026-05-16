package org.firstinspires.ftc.teamcode.KRONOS.OpModes;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.KRONOS.CONSTANTS;
import org.firstinspires.ftc.teamcode.KRONOS.Mechanisms.DFAutoAlign;
import org.firstinspires.ftc.teamcode.KRONOS.Mechanisms.Intake;
import org.firstinspires.ftc.teamcode.KRONOS.Mechanisms.Kicks;
import org.firstinspires.ftc.teamcode.KRONOS.Mechanisms.Outtake;
import org.firstinspires.ftc.teamcode.KRONOS.MrPhilAutoClasses.SimplifiedOdometryRobot;

@Autonomous
public class BlueAutoBack extends LinearOpMode {
    private SimplifiedOdometryRobot autoBot = new SimplifiedOdometryRobot(this);
    private Outtake shooter = new Outtake();
    private Intake intake = new Intake();
    private Kicks kicks = new Kicks();
    private DFAutoAlign autoAlign = new DFAutoAlign();
    private CONSTANTS constants = new CONSTANTS();
    private Pose2D startPose = new Pose2D(DistanceUnit.INCH,0, 16, AngleUnit.DEGREES, 90);

    public void initialize() {
        autoBot.initialize(false);
        shooter.initialize(hardwareMap);
        intake.initialize(hardwareMap);
        kicks.initialize(hardwareMap);
        kicks.reset();
        autoAlign.initialize(hardwareMap, startPose);
    }

    public void runOpMode() {
        initialize();
        waitForStart();
        if (opModeIsActive()) {
            intake.intake();
            shooter.readyShooter(constants.FAR_AUTO_VELOCITY_1, constants.HOOD_FAR);
            autoBot.strafe(-8, 1.0, 0);
            autoAlign.turret.setPosition(0.344);
            sleep(4000);
            kicks.kick();
            shooter.readyShooter(constants.FAR_AUTO_VELOCITY_1, constants.HOOD_FAR);
            autoBot.strafe(-30, 1.0, 0);
            autoBot.drive(70, 0.5, 0);
            sleep(250);
            autoBot.drive(-70, 1.0, 0);
            autoAlign.turret.setPosition(0.345);
            autoBot.strafe(20, 1.0, 0);
            kicks.kick();
            autoBot.turnTo(5, 1.0, 0);
            autoBot.drive(68, 0.5, 0);
            sleep(200);
            autoBot.drive(-20, 1.0, 0);
            autoBot.drive(20, 1.0, 0);
            autoBot.drive(-65, 0.8 ,0);
            autoBot.turnTo(0, 1.0, 0);
            kicks.kick();
            autoBot.turnTo(5, 1.0, 0);
            autoBot.drive(65, 0.5, 0);
            sleep(450);
            autoBot.drive(-20, 1.0, 0);
            autoBot.drive(20, 1.0, 0);
            autoBot.drive(-60, 0.8, 0);
            autoBot.turnTo(0, 1.0, 0);
            kicks.kick();
            autoBot.strafe(-35, 1.0, 0);
        }
    }
}
