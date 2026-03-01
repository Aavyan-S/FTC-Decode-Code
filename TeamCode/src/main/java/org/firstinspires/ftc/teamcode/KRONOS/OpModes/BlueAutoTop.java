package org.firstinspires.ftc.teamcode.KRONOS.OpModes;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.KRONOS.CONSTANTS;
import org.firstinspires.ftc.teamcode.KRONOS.Mechanisms.Intake;
import org.firstinspires.ftc.teamcode.KRONOS.Mechanisms.Kicks;
import org.firstinspires.ftc.teamcode.KRONOS.Mechanisms.LimelightConfig;
import org.firstinspires.ftc.teamcode.KRONOS.Mechanisms.Outtake;
import org.firstinspires.ftc.teamcode.KRONOS.MrPhilAutoClasses.SimplifiedOdometryRobot;

@Autonomous
public class BlueAutoTop extends LinearOpMode {
    private SimplifiedOdometryRobot autoBot = new SimplifiedOdometryRobot(this);
    private Outtake shooter = new Outtake();
    private Intake intake = new Intake();
    private Kicks kicks = new Kicks();
    private LimelightConfig limelight = new LimelightConfig();
    private CONSTANTS constants = new CONSTANTS();

    public void initialize() {
        autoBot.initialize(false);
        shooter.initialize(hardwareMap);
        intake.initialize(hardwareMap);
        kicks.initialize(hardwareMap);
        kicks.reset();
        limelight.blueInit(hardwareMap);
    }

    public void runOpMode() {
        initialize();
        waitForStart();
        if (opModeIsActive()) {
            shooter.readyShooter(constants.CLOSE_VELOCITY, constants.HOOD_CLOSE);
            intake.intake();
            autoBot.drive(-20, 0.8, 0);
            sleep(1000);
            kicks.kick();
            autoBot.drive(-10, 0.8, 0);
            autoBot.turnTo(40, 0.8, 0);
            while (!limelight.alignR()) {
            }
            autoBot.strafe(35, 0.8, 0);
            shooter.readyShooter(constants.CLOSE_VELOCITY, constants.HOOD_CLOSE);
            autoBot.drive(30.5, 0.8, 0);
            sleep(500);
            autoBot.drive(-30.5, 0.8, 0);
            autoBot.strafe(-30, 0.8, 0);
            while (!limelight.alignR()) {
            }
            //autoBot.turnTo(0, 0.8, 0);
            //sleep(1000);
            kicks.kick();
            //autoBot.drive(-10, 0.8, 0);
            //autoBot.turnTo(40, 0.8, 0);
            autoBot.strafe(68, 0.8, 0);
            autoBot.drive(40, 0.8, 0);
            sleep(500);
            autoBot.drive(-40, 0.8, 0);
            shooter.readyShooter(constants.CLOSE_VELOCITY, constants.HOOD_CLOSE);
            autoBot.strafe(-63, 0.8, 0);
            //autoBot.turnTo(0, 0.8, 0);
            //sleep(1000);
            kicks.kick();
            //sleep(1000);
            //autoBot.turnTo(40, 0.8, 0);
            autoBot.strafe(102, 0.8, 0);
            autoBot.drive(42, 0.6, 0);
            sleep(500);
            autoBot.drive(-42, 0.8, 0);
            shooter.readyShooter(constants.CLOSE_VELOCITY, constants.HOOD_CLOSE);
            autoBot.strafe(-95, 0.8, 0);
            kicks.kick();
            autoBot.drive(-20, 0.8, 0);
        }
    }
}
