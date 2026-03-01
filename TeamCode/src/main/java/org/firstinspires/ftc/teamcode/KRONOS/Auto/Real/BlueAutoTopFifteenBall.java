package org.firstinspires.ftc.teamcode.KRONOS.Auto.Real;

import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;
import com.pedropathing.paths.PathChain;
import com.pedropathing.util.Timer;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import java.net.BindException;


public class BlueAutoTopFifteenBall extends OpMode {

    private Follower follower;
    private Timer pathTimer, opModeTimer;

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
        INTAKE_3,
        DRIVE_INTAKE_3_SHOT_4,
        SHOOT_4,
        DRIVE_SHOT_4_INTAKE_4,
        INTAKE_4,
        DRIVE_INTAKE_4_SHOT_5,
        SHOOT_5,
        DRIVE_SHOT_5_LEAVE_LAUNCH,
        ALL_DONE
    }

    PathState pathState;

    private Pose startPose = new Pose(20, 123.5, Math.toRadians(144));
    private Pose shootPose = new Pose(48, 96, Math.toRadians(135));
    private Pose intake1StartPose = new Pose(40.5, 84, Math.toRadians(180));
    private Pose intake1EndPose = new Pose(16, 84, Math.toRadians(180));
    private Pose intake2StartPose = new Pose(40.5, 60, Math.toRadians(180));
    private Pose intake2EndPose = new Pose(14, 60, Math.toRadians(180));
    private Pose gateIntakePose = new Pose(12, 61, Math.toRadians(150));
    private Pose leavePose = new Pose(48, 115, Math.toRadians(180));

    private PathChain driveStartPoseShootPose, driveShootPoseIntake1StartPose, driveIntake1StartPoseIntake1EndPose, driveIntake1EndPoseShootPose, driveShootPoseIntake2StartPose, driveIntake2StartPoseIntake2EndPose, driveIntake2EndPoseShootPose, driveShootPoseGatePose, driveGatePoseShootPose, driveShootPoseLeavePose;

    public void buildPaths() {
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
                follower.followPath(driveStartPoseShootPose);
                setPathState(PathState.SHOOT_PRELOAD);
                break;

            case SHOOT_PRELOAD:
                setPathState(PathState.DRIVE_SHOT_1_INTAKE_1);
                break;

            case DRIVE_SHOT_1_INTAKE_1:
                if (!follower.isBusy()) {
                    follower.followPath(driveShootPoseIntake1StartPose);
                    setPathState(PathState.DRIVE_INTAKE_1);
                }
                break;

            case DRIVE_INTAKE_1:
                follower.followPath(driveIntake1StartPoseIntake1EndPose);
                pathState = PathState.INTAKE_1;
                break;

            case INTAKE_1:
                pathState = PathState.DRIVE_INTAKE_1_SHOT_2;
                break;

            case DRIVE_INTAKE_1_SHOT_2:
                follower.followPath(driveIntake1EndPoseShootPose);
                pathState = PathState.SHOOT_2;
                break;

            case SHOOT_2:
                pathState = PathState.DRIVE_SHOT_2_INTAKE_2;
                break;

            case DRIVE_SHOT_2_INTAKE_2:
                follower.followPath(driveShootPoseIntake2StartPose);
                pathState = PathState.DRIVE_INTAKE_2;
                break;

            case DRIVE_INTAKE_2:
                follower.followPath(driveIntake2StartPoseIntake2EndPose);
                pathState = PathState.INTAKE_2;
                break;

            case INTAKE_2:
                pathState = PathState.DRIVE_INTAKE_2_SHOT_3;
                break;

            case DRIVE_INTAKE_2_SHOT_3:
                follower.followPath(driveIntake2EndPoseShootPose);
                pathState = PathState.SHOOT_3;
                break;

            case SHOOT_3:
                pathState = PathState.DRIVE_SHOT_3_INTAKE_3;
                break;

            case DRIVE_SHOT_3_INTAKE_3:
                follower.followPath(driveShootPoseGatePose);
                pathState = PathState.INTAKE_3;
                break;

            case INTAKE_3:
                pathState = PathState.DRIVE_INTAKE_3_SHOT_4;
                break;

            case DRIVE_INTAKE_3_SHOT_4:
                follower.followPath(driveGatePoseShootPose);
                pathState = PathState.SHOOT_4;
                break;

            case SHOOT_4:
                pathState = PathState.DRIVE_SHOT_4_INTAKE_4;
                break;

            case DRIVE_SHOT_4_INTAKE_4:
                follower.followPath(driveShootPoseGatePose);
                pathState = PathState.INTAKE_4;
                break;

            case INTAKE_4:
                pathState = PathState.DRIVE_INTAKE_4_SHOT_5;
                break;

            case DRIVE_INTAKE_4_SHOT_5:
                follower.followPath(driveGatePoseShootPose);
                pathState = PathState.SHOOT_5;
                break;

            case SHOOT_5:
                pathState = PathState.DRIVE_SHOT_5_LEAVE_LAUNCH;
                break;

            case DRIVE_SHOT_5_LEAVE_LAUNCH:
                follower.followPath(driveShootPoseLeavePose);
                pathState = PathState.ALL_DONE;
                break;

            case ALL_DONE:
                if (!follower.isBusy()) {
                    telemetry.addLine("All paths completed.");
                }
                break;

            default:
                telemetry.addLine("No paths commanded.");
                break;
        }
    }

    public void setPathState(PathState newState) {
        pathState = newState;
        pathTimer.resetTimer();
    }
    public void init() {

    }

    public void loop() {

    }
}
