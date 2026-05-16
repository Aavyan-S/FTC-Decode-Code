package org.firstinspires.ftc.teamcode.KRONOS.Auto.Real;

import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;
import com.pedropathing.paths.PathChain;
import com.pedropathing.util.Timer;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.KRONOS.CONSTANTS;
import org.firstinspires.ftc.teamcode.KRONOS.Mechanisms.DFAutoAlign;
import org.firstinspires.ftc.teamcode.KRONOS.Mechanisms.Intake;
import org.firstinspires.ftc.teamcode.KRONOS.Mechanisms.Kicks;
import org.firstinspires.ftc.teamcode.KRONOS.Mechanisms.Outtake;
import org.firstinspires.ftc.teamcode.pedroPathing.Constants;

@Autonomous
public class BlueAutoTopFifteenBall extends OpMode {

    private Follower follower;
    private Pose2D startingPose = new Pose2D(DistanceUnit.INCH, 0, 0, AngleUnit.DEGREES, 90);
    private Timer pathTimer, opModeTimer;
    private Outtake shooter = new Outtake();
    private Intake intake = new Intake();
    private Kicks kicks = new Kicks();
    private DFAutoAlign autoAlign = new DFAutoAlign();
    private CONSTANTS constants = new CONSTANTS();

    public enum PathState {
        DRIVE_START_SHOT_1,
        SHOOT_PRELOAD,
        DRIVE_SHOT_1_INTAKE_1,
        DRIVE_INTAKE_1,
        INTAKE_1,
        DRIVE_INTAKE_1_SHOT_2,
        SHOOT_2,
        DRIVE_SHOT_2_INTAKE_2,
        DRIVE_INTAKE_2,
        INTAKE_2,
        DRIVE_INTAKE_2_SHOT_3,
        SHOOT_3,
        DRIVE_SHOT_3_INTAKE_3,
        DRIVE_INTAKE_3,
        INTAKE_3,
        DRIVE_INTAKE_3_SHOT_4,
        SHOOT_4,
        DRIVE_SHOT_4_INTAKE_4,
        DRIVE_INTAKE_4,
        INTAKE_4,
        DRIVE_INTAKE_4_SHOT_5,
        SHOOT_5,
        DRIVE_SHOT_5_LEAVE_LAUNCH,
        ALL_DONE
    }

    PathState pathState;

    private Pose startPose = new Pose(20, 123.5, Math.toRadians(144));
    private Pose shootPose = new Pose(48, 96, Math.toRadians(140));
    private Pose intake1StartPose = new Pose(48, 82, Math.toRadians(180));
    private Pose intake1EndPose = new Pose(20, 82, Math.toRadians(180));
    private Pose intake2StartPose = new Pose(48, 58, Math.toRadians(180));
    private Pose intake2EndPose = new Pose(14, 58, Math.toRadians(180));
    private Pose gateIntakePose = new Pose(11, 59, Math.toRadians(160));
    private Pose leavePose = new Pose(48, 115, Math.toRadians(180));

    private PathChain driveStartPoseShootPose, driveShootPoseIntake1StartPose, driveIntake1StartPoseIntake1EndPose, driveIntake1EndPoseShootPose, driveShootPoseIntake2StartPose, driveIntake2StartPoseIntake2EndPose, driveIntake2EndPoseShootPose, driveShootPoseGatePose, driveIntake2StartPoseGatePose, driveGatePoseShootPose, driveShootPoseLeavePose, driveGatePoseIntake2EndPose;

    public void buildPaths() {
        driveGatePoseIntake2EndPose = follower.pathBuilder()
                .addPath(new BezierLine(gateIntakePose, intake2EndPose))
                .setConstantHeadingInterpolation(gateIntakePose.getHeading())
                .build();
        driveStartPoseShootPose = follower.pathBuilder()
                .addPath(new BezierLine(startPose, shootPose))
                .setLinearHeadingInterpolation(startPose.getHeading(), shootPose.getHeading())
                .build();
        driveShootPoseIntake1StartPose = follower.pathBuilder()
                .addPath(new BezierLine(shootPose, intake1StartPose))
                .setLinearHeadingInterpolation(shootPose.getHeading(), intake1StartPose.getHeading())
                .build();
        driveIntake1StartPoseIntake1EndPose = follower.pathBuilder()
                .addPath(new BezierLine(intake1StartPose, intake1EndPose))
                .setLinearHeadingInterpolation(intake1StartPose.getHeading(), intake1EndPose.getHeading())
                .build();
        driveIntake1EndPoseShootPose = follower.pathBuilder()
                .addPath(new BezierLine(intake1EndPose, shootPose))
                .setLinearHeadingInterpolation(intake1EndPose.getHeading(), shootPose.getHeading())
                .build();
        driveShootPoseIntake2StartPose = follower.pathBuilder()
                .addPath(new BezierLine(shootPose, intake2StartPose))
                .setLinearHeadingInterpolation(shootPose.getHeading(), intake2StartPose.getHeading())
                .build();
        driveIntake2StartPoseIntake2EndPose = follower.pathBuilder()
                .addPath(new BezierLine(intake2StartPose, intake2EndPose))
                .setLinearHeadingInterpolation(intake1StartPose.getHeading(), intake2EndPose.getHeading())
                .build();
        driveIntake2EndPoseShootPose = follower.pathBuilder()
                .addPath(new BezierLine(intake2EndPose, shootPose))
                .setLinearHeadingInterpolation(intake2EndPose.getHeading(), shootPose.getHeading())
                .build();
        driveShootPoseGatePose = follower.pathBuilder()
                .addPath(new BezierLine(shootPose, gateIntakePose))
                .setLinearHeadingInterpolation(shootPose.getHeading(), gateIntakePose.getHeading())
                .build();
        driveIntake2StartPoseGatePose = follower.pathBuilder()
                .addPath(new BezierLine(intake2StartPose, gateIntakePose))
                .setLinearHeadingInterpolation(intake2StartPose.getHeading(), gateIntakePose.getHeading())
                .build();
        driveGatePoseShootPose = follower.pathBuilder()
                .addPath(new BezierLine(gateIntakePose, shootPose))
                .setLinearHeadingInterpolation(gateIntakePose.getHeading(), shootPose.getHeading())
                .build();
        driveShootPoseLeavePose = follower.pathBuilder()
                .addPath(new BezierLine(shootPose, leavePose))
                .setLinearHeadingInterpolation(shootPose.getHeading(), leavePose.getHeading())
                .build();
    }

    public void statePathUpdate() {
        switch(pathState) {
            case DRIVE_START_SHOT_1:
                intake.intake();
                follower.followPath(driveStartPoseShootPose);
                setPathState(PathState.SHOOT_PRELOAD);
                break;

            case SHOOT_PRELOAD:
                if (pathTimer.getElapsedTimeSeconds() > 2 && !follower.isBusy()) {
                    if (kicks.kick()) {
                        setPathState(PathState.DRIVE_SHOT_1_INTAKE_1);
                    }
                }
                break;

            case DRIVE_SHOT_1_INTAKE_1:
                if (!follower.isBusy()) {
                    follower.followPath(driveShootPoseIntake1StartPose);
                    setPathState(PathState.DRIVE_INTAKE_1);
                }
                break;

            case DRIVE_INTAKE_1:
                if (!follower.isBusy()) {
                    follower.followPath(driveIntake1StartPoseIntake1EndPose);
                    setPathState(PathState.INTAKE_1);
                }
                break;

            case INTAKE_1:
                if (pathTimer.getElapsedTimeSeconds() > 3) {
                    setPathState(PathState.DRIVE_INTAKE_1_SHOT_2);
                }
                break;

            case DRIVE_INTAKE_1_SHOT_2:
                if (!follower.isBusy()) {
                    follower.followPath(driveIntake1EndPoseShootPose);
                    setPathState(PathState.SHOOT_2);
                }
                break;

            case SHOOT_2:
                //intake.outIntake();
                if (!follower.isBusy() && kicks.kick()) {
                    setPathState(PathState.DRIVE_SHOT_2_INTAKE_2);
                }
                break;

            case DRIVE_SHOT_2_INTAKE_2:
                if (!follower.isBusy()) {
                    follower.followPath(driveShootPoseIntake2StartPose);
                    setPathState(PathState.DRIVE_INTAKE_2);
                }
                break;

            case DRIVE_INTAKE_2:
                intake.intake();
                if (!follower.isBusy()) {
                    follower.followPath(driveIntake2StartPoseIntake2EndPose);
                    setPathState(PathState.INTAKE_2);
                }
                break;

            case INTAKE_2:
                if (pathTimer.getElapsedTimeSeconds() > 3) {
                    setPathState(PathState.DRIVE_INTAKE_2_SHOT_3);
                }
                break;

            case DRIVE_INTAKE_2_SHOT_3:
                if (!follower.isBusy()) {
                    follower.followPath(driveIntake2EndPoseShootPose);
                    setPathState(PathState.SHOOT_3);
                }
                break;

            case SHOOT_3:
                //intake.outIntake();
                if (!follower.isBusy() && kicks.kick()) {
                    setPathState(PathState.DRIVE_SHOT_3_INTAKE_3);
                }
                break;

            case DRIVE_SHOT_3_INTAKE_3:
                if (!follower.isBusy()) {
                    follower.followPath(driveShootPoseIntake2StartPose);
                    setPathState(PathState.DRIVE_INTAKE_3);
                }
                break;

            case DRIVE_INTAKE_3:
                intake.intake();
                if (!follower.isBusy()) {
                    follower.followPath(driveIntake2StartPoseGatePose);
                    setPathState(PathState.INTAKE_3);
                }
                break;

            case INTAKE_3:
                if (!follower.isBusy() && pathTimer.getElapsedTimeSeconds() > 3) {
                    follower.followPath(driveGatePoseIntake2EndPose);
                    setPathState(PathState.DRIVE_INTAKE_3_SHOT_4);
                }
                break;

            case DRIVE_INTAKE_3_SHOT_4:
                if (!follower.isBusy()) {
                    follower.followPath(driveGatePoseShootPose);
                    //intake.outIntake();
                    setPathState(PathState.SHOOT_4);
                }
                break;

            case SHOOT_4:
                if (!follower.isBusy() && kicks.kick()) {
                    setPathState(PathState.DRIVE_SHOT_5_LEAVE_LAUNCH);
                }
                break;

//            case DRIVE_SHOT_4_INTAKE_4:
//                intake.intake();
//                if (!follower.isBusy()) {
//                    follower.followPath(driveShootPoseIntake2StartPose);
//                    setPathState(PathState.DRIVE_INTAKE_4);
//                }
//                break;
//
//            case DRIVE_INTAKE_4:
//                if (!follower.isBusy()) {
//                    follower.followPath(driveShootPoseGatePose);
//                    setPathState(PathState.INTAKE_4);
//                }
//                break;
//
//            case INTAKE_4:
//                if (!follower.isBusy() && pathTimer.getElapsedTimeSeconds() > 3) {
//                    setPathState(PathState.DRIVE_INTAKE_4_SHOT_5);
//                }
//                break;
//
//            case DRIVE_INTAKE_4_SHOT_5:
//                if (!follower.isBusy()) {
//                    follower.followPath(driveGatePoseShootPose);
//                    //intake.outIntake();
//                    setPathState(PathState.SHOOT_5);
//                }
//                break;
//
//            case SHOOT_5:
//                if (!follower.isBusy() && kicks.kick()) {
//                    setPathState(PathState.DRIVE_SHOT_5_LEAVE_LAUNCH);
//                }
//                break;

            case DRIVE_SHOT_5_LEAVE_LAUNCH:
                if (!follower.isBusy()) {
                    follower.followPath(driveShootPoseLeavePose);
                    setPathState(PathState.ALL_DONE);
                }
                break;

            case ALL_DONE:
                if (!follower.isBusy()) {
                    telemetry.addLine("All paths completed.");
                }
                break;

            default:
                telemetry.addData("pathState", pathState);
                break;
        }
    }

    public void setPathState(PathState newState) {
        pathState = newState;
        pathTimer.resetTimer();
    }
    public void init() {
        shooter.initialize(hardwareMap);
        intake.initialize(hardwareMap);
        kicks.initialize(hardwareMap);
        autoAlign.initialize(hardwareMap, startingPose);

        pathTimer = new Timer();
        opModeTimer = new Timer();
        opModeTimer.resetTimer();

        follower = Constants.createFollower(hardwareMap);
        buildPaths();
        follower.setStartingPose(startPose);
    }

    public void start() {
        opModeTimer.resetTimer();
        setPathState(PathState.DRIVE_START_SHOT_1);
    }

    public void loop() {
        autoAlign.turret.setPosition(0.5);
        shooter.readyShooter(constants.CLOMED_VELOCITY, constants.HOOD_CLOMED);
        follower.update();
        statePathUpdate();
        if (pathState != PathState.ALL_DONE) {
            telemetry.addData("path state", pathState);
            telemetry.addData("x", follower.getPose().getX());
            telemetry.addData("y", follower.getPose().getY());
            telemetry.addData("heading", follower.getHeading());
            telemetry.update();
        }
    }
}
