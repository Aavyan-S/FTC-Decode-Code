package org.firstinspires.ftc.teamcode.KRONOS.OpModes;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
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
public class MainTeleOp extends LinearOpMode {

    private MecanumDrive drive = new MecanumDrive();
    private Intake intake = new Intake();
    private Outtake outtake = new Outtake();
    private Kicks kicks = new Kicks();
    private DFAutoAlign autoAlign = new DFAutoAlign();
    private CONSTANTS constants = new CONSTANTS();
    private Pose2D startingPose = new Pose2D(DistanceUnit.INCH, 0, 0, AngleUnit.DEGREES, 0);

    public void initialize() {
        drive.initialize(hardwareMap);
        intake.initialize(hardwareMap);
        outtake.initialize(hardwareMap);
        kicks.initialize(hardwareMap);
        autoAlign.initialize(hardwareMap, startingPose);
    }

    public void runOpMode() {
        initialize();
        waitForStart();
//        while (opModeInInit()) {
//            while (isBlue == 0) {
//
//                telemetry.addLine("Press A to set Blue Alliance\nPress B to set Red Alliance");
//                telemetry.update();
//
//                if (gamepad1.a) {
//                    isBlue = 1;
//                } else if (gamepad1.b) {
//                    isBlue = 2;
//                }
//
//            }
//            if (isBlue == 1) {
//                telemetry.addLine("Alliance set to BLUE\nPress both bumpers simultaneously to reset choice");
//            }
//            if (isBlue == 2) {
//                telemetry.addLine("Alliance set to RED\nPress both bumpers simultaneously to reset choice");
//            }
//            if (gamepad1.left_bumper && gamepad1.right_bumper) {
//                isBlue = 0;
//            }
//        }
        while(opModeIsActive()) {
            driverControls();
        }
    }

    public void driverControls() {
        autoAlign.autoAlign(true);
        drive.driveFieldRelative(-gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x);

        if (gamepad1.left_trigger > 0.7) {
            intake.intake();
        } else if (gamepad1.right_trigger > 0.7) {
            intake.outIntake();
        } else {
            intake.intakeStop();
        }


        if (gamepad1.a) {
            outtake.readyShooter(constants.CLOSE_VELOCITY, constants.HOOD_CLOSE);

        } else if (gamepad1.b) {
            outtake.readyShooter(constants.MED_VELOCITY, constants.HOOD_MED);

        } else if (gamepad1.x) {
            outtake.readyShooter(constants.FAR_VELOCITY, constants.HOOD_FAR);

        }
        else {
            outtake.stopShooter();
        }


        if (gamepad1.dpad_up) {
            drive.imu.resetYaw();
        }


        if (gamepad1.y) {
            kicks.kick();
            kicks.reset();
        }

        if (gamepad1.dpad_down) {
            autoAlign.reset(startingPose);
        }

        kicks.reset();
        telemetry.addData("Shooter Velocity", outtake.getVelocity());
        telemetry.update();
    }
}
