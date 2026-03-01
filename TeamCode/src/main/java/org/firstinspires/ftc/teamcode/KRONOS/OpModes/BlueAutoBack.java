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
public class BlueAutoBack extends LinearOpMode {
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
            intake.intake();
            shooter.readyShooter(constants.FAR_VELOCITY, constants.HOOD_FAR);
            telemetry.addLine("Aligning Left");
            telemetry.update();
            while (limelight.alignL()) {
            }
            telemetry.addLine("Not Aligning");
            telemetry.update();
            sleep(3000);
            kicks.kick();
            autoBot.drive(27, 1.0, 0);
            autoBot.turnTo(90, 1.0, 0);
            autoBot.drive(45, 1.0, 0);
            shooter.readyShooter(constants.FAR_VELOCITY, constants.HOOD_FAR);
            autoBot.drive(-45, 1.0, 0);
            autoBot.strafe(20, 1.0, 0);
            telemetry.addLine("Aligning Right");
            telemetry.update();
            while (limelight.alignR()) {
            }
            telemetry.addLine("Not Aligning");
            telemetry.update();
            kicks.kick();
            autoBot.strafe(-44, 1.0, 0);
            autoBot.drive(45, 1.0, 0);
            shooter.readyShooter(constants.FAR_VELOCITY, constants.HOOD_FAR);
            autoBot.drive(-45, 1.0, 0);
            autoBot.strafe(44, 1.0, 0);
            kicks.kick();
            autoBot.strafe(-78, 1.0, 0);
            autoBot.drive(30.5, 1.0, 0);
            shooter.readyShooter(constants.MED_VELOCITY, constants.HOOD_MED);
            autoBot.drive(-30.5, 1.0, 0);
            telemetry.addLine("Aligning Left");
            telemetry.update();
            while (limelight.alignL()) {
            }
            telemetry.addLine("Not Aligning");
            telemetry.update();
            kicks.kick();
            autoBot.strafe(-40, 1.0, 0);
        }
    }
}
