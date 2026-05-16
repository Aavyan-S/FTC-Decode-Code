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
public class RedAutoBack extends LinearOpMode {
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
        limelight.redInit(hardwareMap);
    }

    public void runOpMode() {
        initialize();
        waitForStart();
        if (opModeIsActive()) {
            intake.intake();
            shooter.readyShooter(constants.FAR_VELOCITY, constants.HOOD_FAR);
            autoBot.strafe(8, 1.0, 0);
            while(!limelight.alignL(0.125)){
            }
            kicks.kick();
            autoBot.strafe(20, 1.0, 0);
            autoBot.drive(46, 1.0, 0);
            autoBot.drive(-46, 1.0, 0);
            autoBot.strafe(-20, 1.0, 0);
            kicks.kick();
            autoBot.turnTo(-5, 1.0, 0);
            autoBot.drive(45, 1.0, 0);
            autoBot.drive(-20, 1.0, 0);
            autoBot.drive(20, 1.0, 0);
            autoBot.drive(-45, 1.0 ,0);
            autoBot.turnTo(0, 1.0, 0);
            kicks.kick();
            autoBot.turnTo(-5, 1.0, 0);
            autoBot.drive(45, 1.0, 0);
            autoBot.drive(-20, 1.0, 0);
            autoBot.drive(20, 1.0, 0);
            autoBot.drive(-45, 1.0, 0);
            autoBot.turnTo(0, 1.0, 0);
            kicks.kick();
            autoBot.strafe(15, 1.0, 0);
        }
    }
}
