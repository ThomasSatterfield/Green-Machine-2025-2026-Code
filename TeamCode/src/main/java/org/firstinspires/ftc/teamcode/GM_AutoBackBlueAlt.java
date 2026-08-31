package org.firstinspires.ftc.teamcode; // make sure this aligns with class location

import com.pedropathing.follower.Follower;
import com.pedropathing.geometry.BezierLine;
import com.pedropathing.geometry.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.paths.PathChain;
import com.pedropathing.util.Timer;
import com.qualcomm.hardware.dfrobot.HuskyLens;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import org.firstinspires.ftc.teamcode.pedroPathing.Auto_Intake;
import org.firstinspires.ftc.teamcode.pedroPathing.Auto_Shooter;
import org.firstinspires.ftc.teamcode.pedroPathing.Constants;
import org.firstinspires.ftc.teamcode.pedroPathing.HuskyLensTagDetector;

@Autonomous(name = "GM_AutoBackBlueAlt", group = "Examples")
public class GM_AutoBackBlueAlt extends OpMode {

    private DcMotorEx shooter;
    private HuskyLens huskyLens;
    private Follower follower;
    private Timer pathTimer, actionTimer, opmodeTimer;
    public double shooterTimer = 0;
    public double intakeTimer = 0;
    public double moveTimer = 0;

    HuskyLensTagDetector h1;
    Auto_Shooter s1;
    Auto_Intake i1;

    private int pathState;


        private Pose redgoalstartPose = new Pose(40, 15, Math.toRadians(275)); // Start Pose of our robot.
        private Pose redgoalscorePose = new Pose(65, 80, Math.toRadians(325)); // Scoring Pose of our robot. It is facing the goal at a 135 degree angle.
        private Pose redgoalscorePose2 = new Pose(65, 80, Math.toRadians(325)); // Scoring Pose of our robot. It is facing the goal at a 135 degree angle.
        private Pose endpose = new Pose(60, 45, Math.toRadians(185)); // Start Pose of our robot.



        private Pose startpose2 = new Pose(21, 124, Math.toRadians(135)); // Start Pose of our robot.
        private Pose bluegoalscorePose = new Pose(50, 90, Math.toRadians(135)); //may be 315

        private Pose  pickup1Pose = new Pose(40, 80, Math.toRadians(170)); // Highest (First Set) of Artifacts from the Spike Mark.
        private Pose  pickup1Pose2 = new Pose(15, 80, Math.toRadians(170)); // Highest (First Set) of Artifacts from the Spike Mark.
        private Pose pickup2Pose = new Pose(43, 130, Math.toRadians(0)); // Middle (Second Set) of Artifacts from the Spike Mark.
        private Pose pickup3Pose = new Pose(49, 135, Math.toRadians(0)); // Lowest (Third Set) of Artifacts from the Spike Mark.


        private Path scorePreload;
        private PathChain grabPickup1, scorePickup1, grabPickup2, score2, grabPickup3, scorePickup3, pickupPart2, end;

        public void buildPaths() {
            /* This is our scorePreload path. We are using a BezierLine, which is a straight line. */
            scorePreload = new Path(new BezierLine(redgoalstartPose, redgoalscorePose));
            scorePreload.setLinearHeadingInterpolation(redgoalstartPose.getHeading(), redgoalscorePose.getHeading());



    /* Here is an example for Constant Interpolation
    scorePreload.setConstantInterpolation(startPose.getHeading()); */

            /* This is our grabPickup1 PathChain. We are using a single path with a BezierLine, which is a straight line. */
        grabPickup1 = follower.pathBuilder()
                .addPath(new BezierLine(redgoalscorePose, pickup1Pose))
                .setLinearHeadingInterpolation(redgoalscorePose.getHeading(), pickup1Pose.getHeading())
                .build();

        /* This is our scorePickup1 PathChain. We are using a single path with a BezierLine, which is a straight line. */
        pickupPart2 = follower.pathBuilder()
                .addPath(new BezierLine(pickup1Pose, pickup1Pose2))
                .setLinearHeadingInterpolation(pickup1Pose.getHeading(), pickup1Pose2.getHeading())
                .build();

        /* This is our grabPickup2 PathChain. We are using a single path with a BezierLine, which is a straight line. */
    /*    grabPickup2 = follower.pathBuilder()
                .addPath(new BezierLine(scorePose, pickup2Pose))
                .setLinearHeadingInterpolation(scorePose.getHeading(), pickup2Pose.getHeading())
                .build();

        /* This is our scorePickup2 PathChain. We are using a single path with a BezierLine, which is a straight line. */
        score2 = follower.pathBuilder()
                .addPath(new BezierLine(pickup1Pose2, redgoalscorePose2))
                .setLinearHeadingInterpolation(pickup1Pose2.getHeading(), redgoalscorePose2.getHeading())
                .build();

        /* This is our grabPickup3 PathChain. We are using a single path with a BezierLine, which is a straight line. */
        end = follower.pathBuilder()
                .addPath(new BezierLine(redgoalscorePose2, endpose))
                .setLinearHeadingInterpolation(redgoalscorePose2.getHeading(), endpose.getHeading())
                .build();

        /* This is our scorePickup3 PathChain. We are using a single path with a BezierLine, which is a straight line. */
    /*    scorePickup3 = follower.pathBuilder()
                .addPath(new BezierLine(pickup3Pose, scorePose))
                .setLinearHeadingInterpolation(pickup3Pose.getHeading(), scorePose.getHeading())
                .build();  */
        }

        public void autonomousPathUpdate() {
            switch (pathState) {
                case 0:
//                redgoalstartPose = redgoalstartPose.mirror();

                    follower.followPath(scorePreload);

                    setPathState(1);
                    break;
                      case 1:
                    if (!follower.isBusy()) {
                        if (moveTimer > 10000) {
                            follower.followPath(grabPickup1, true);
                            setPathState(2);
                        }
                    }
                    break;
                case 2:
                    if (!follower.isBusy()) {
                        if (moveTimer > 13000) {
                            follower.followPath(pickupPart2, true);
                            setPathState(3);
                        }
                    }
                    break;
                case 3:
                    if (!follower.isBusy()) {
                        if (moveTimer > 16000) {
                            follower.followPath(score2, true);
                            setPathState(4);
                        }
                    }
                    break;
                case 4:
                    if (!follower.isBusy()) {
                        if (moveTimer > 25000) {
                            follower.followPath(end, true);
                            setPathState(5);
                        }
                    }

            /* You could check for
            - Follower State: "if(!follower.isBusy()) {}"
            - Time: "if(pathTimer.getElapsedTimeSeconds() > 1) {}"
            - Robot Position: "if(follower.getPose().getX() > 36) {}"
            */

                /* This case checks the robot's position and will wait until the robot position is close (1 inch away) from the scorePose's position */
                //          if (!follower.isBusy()) {
                /* Score Preload */

                /* Since this is a pathChain, we can have Pedro hold the end point while we are grabbing the sample */
      /*              follower.followPath(grabPickup1, true);
                    setPathState(2);
                }
                break;
            case 2:
                /* This case checks the robot's position and will wait until the robot position is close (1 inch away) from the pickup1Pose's position */
                //          if (!follower.isBusy()) {
                /* Grab Sample */

                /* Since this is a pathChain, we can have Pedro hold the end point while we are scoring the sample */
       /*             follower.followPath(scorePickup1, true);
                    setPathState(3);
                }
                break;
            case 3:
                /* This case checks the robot's position and will wait until the robot position is close (1 inch away) from the scorePose's position */
                //        if (!follower.isBusy()) {
                /* Score Sample */

                /* Since this is a pathChain, we can have Pedro hold the end point while we are grabbing the sample */
          /*          follower.followPath(grabPickup2, true);
                    setPathState(4);
                }
                break;
            case 4:
                /* This case checks the robot's position and will wait until the robot position is close (1 inch away) from the pickup2Pose's position */
                //        if (!follower.isBusy()) {
                /* Grab Sample */

                /* Since this is a pathChain, we can have Pedro hold the end point while we are scoring the sample */
          /*          follower.followPath(scorePickup2, true);
                    setPathState(5);
                }
                break;
            case 5:
                /* This case checks the robot's position and will wait until the robot position is close (1 inch away) from the scorePose's position */
                //        if (!follower.isBusy()) {
                /* Score Sample */

                /* Since this is a pathChain, we can have Pedro hold the end point while we are grabbing the sample */
          /*          follower.followPath(grabPickup3, true);
                    setPathState(6);
                }
                break;
            case 6:
                /* This case checks the robot's position and will wait until the robot position is close (1 inch away) from the pickup3Pose's position */
                //      if (!follower.isBusy()) {
                /* Grab Sample */

                /* Since this is a pathChain, we can have Pedro hold the end point while we are scoring the sample */
      /*              follower.followPath(scorePickup3, true);
                    setPathState(7);
                }
                break;
            case 7:
                /* This case checks the robot's position and will wait until the robot position is close (1 inch away) from the scorePose's position */
                //         if (!follower.isBusy()) {
                /* Set the state to a Case we won't use or define, so it just stops running an new paths */
                //             setPathState(-1);
                //         }
                //         break;
            }
        }

        /**
         * These change the states of the paths and actions. It will also reset the timers of the individual switches
         **/
        public void setPathState(int pState) {
            pathState = pState;
            pathTimer.resetTimer();
        }

        /**
         * This is the main loop of the OpMode, it will run repeatedly after clicking "Play".
         **/
        @Override
        public void loop() {

            // These loop the movements of the robot, these must be called continuously in order to work
            follower.update();
            autonomousPathUpdate();

            h1.scanForTags();
            h1.tagWasDetected();
            h1.getDetectedTagId();

            if (h1.tagWasDetected())
                pickup1Pose = follower.getPose();

            if (h1.tagWasDetected())
                telemetry.addLine("Tag Scanned");


            // Feedback to Driver Hub for debugging
            telemetry.addData("path state", pathState);
            telemetry.addData("x", follower.getPose().getX());
            telemetry.addData("y", follower.getPose().getY());
            telemetry.addData("heading", follower.getPose().getHeading());
            telemetry.addData("Pose", pickup1Pose);
            telemetry.addData("Timer", opmodeTimer.getElapsedTime());
            telemetry.update();

            shooterTimer = opmodeTimer.getElapsedTime();
            intakeTimer = opmodeTimer.getElapsedTime();
            moveTimer = opmodeTimer.getElapsedTime();

            if (shooterTimer < 8000) {
                s1.shoot();
            }
            if (shooterTimer > 8000) {
                if (shooterTimer < 17000) {
                    s1.noshoot();
                }
            }
            if (shooterTimer > 17500) {
                s1.shoot();
                if (shooterTimer > 24000) {
                    s1.noshoot();
                }
            }

        if (moveTimer < 15000) {
            if (intakeTimer > 2000) {
                if (intakeTimer < 4000) {
                    i1.getBall();
                } else if (intakeTimer > 8000) {
                    i1.getBall();
                    if (intakeTimer > 10000) {
                        i1.noBall();
                    }
                }
            } else {
                i1.noBall();
            }
        }

            if (moveTimer > 13500) {
                i1.getBall();
                if (moveTimer > 15500) {
                    i1.noBall();
                }
            }



            if (intakeTimer > 20000) {
                i1.getBall();
            }

            }



        /**
         * This method is called once at the init of the OpMode.
         **/
        @Override
        public void init() {
            pathTimer = new Timer();
            opmodeTimer = new Timer();
            opmodeTimer.resetTimer();
            pathTimer.resetTimer();

            h1 = new HuskyLensTagDetector(hardwareMap, "huskylens");
            s1 = new Auto_Shooter(hardwareMap, "shooter");
            i1 = new Auto_Intake(hardwareMap, "intake");

            follower = Constants.createFollower(hardwareMap);
            buildPaths();
            follower.setStartingPose(redgoalstartPose);

        }

        /**
         * This method is called continuously after Init while waiting for "play".
         **/
        @Override
        public void init_loop() {
        }

        /**
         * This method is called once at the start of the OpMode.
         * It runs all the setup actions, including building paths and starting the path system
         **/
        @Override
        public void start() {
            opmodeTimer.resetTimer();
            pathTimer.resetTimer();
            setPathState(0);


        }

        /**
         * We do not use this because everything should automatically disable
         **/
        @Override
        public void stop() {
        }

    }
