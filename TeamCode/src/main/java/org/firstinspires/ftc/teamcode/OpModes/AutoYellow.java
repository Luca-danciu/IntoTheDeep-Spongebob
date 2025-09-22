package org.firstinspires.ftc.teamcode.OpModes;
import androidx.annotation.NonNull;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.arcrobotics.ftclib.controller.PIDController;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.Hardware.Horizontal;
import org.firstinspires.ftc.teamcode.Hardware.Lift;
import org.firstinspires.ftc.teamcode.MecanumDrive;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;

@Config
//@Autonomous(name = "\uD83D\uDFE8\uD83D\uDFE8\uD83D\uDFE8\uD83D\uDFE8")
public class AutoYellow extends LinearOpMode {

    private PIDController controller;

    public static double p = 0.0009, i = 0.001, d = 0.000012, f = 0.00000006;
    public static int target = 0;

    public final double ticks_in_degree = 1.493;


    private DcMotor rlift = null;
    private DcMotor llift;
    public Lift lift = new Lift();
    public Horizontal intake = new Horizontal();

    int tr0 =  0;
    boolean tr1 = false;
    boolean tr2 = false;
    int c = 0;

    @Override
    public void runOpMode() {
        Pose2d initialPose = new Pose2d(36, 63.25, Math.toRadians(-90));

        MecanumDrive drive = new MecanumDrive(hardwareMap, initialPose);
        TelemetryPacket packet = new TelemetryPacket();
        int state = 0;
        ElapsedTime stateTimer = new ElapsedTime();

        controller = new PIDController(p, i, d);

        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());

        rlift = hardwareMap.get(DcMotor.class, "GearboxR");
        llift = hardwareMap.get(DcMotor.class, "GearboxL");

        lift.initLiftTeleOp(hardwareMap);
        intake.intakeinit(hardwareMap);




//        TrajectoryActionBuilder tab1 = drive.actionBuilder(initialPose);
////                .lineToYSplineHeading(10, Math.toRadians(90))
////
////                .
////
////                .waitSeconds(3);
////        TrajectoryActionBuilder tab2 = drive.actionBuilder(initialPose)
////                .lineToY(37)
////                .setTangent(Math.toRadians(0))
////                .lineToX(18)
////                .waitSeconds(3)
////                .setTangent(Math.toRadians(0))
////                .lineToXSplineHeading(46, Math.toRadians(180))
////                .waitSeconds(3);
////        TrajectoryActionBuilder tab3 = drive.actionBuilder(initialPose)
////                .lineToYSplineHeading(33, Math.toRadians(180))
////                .waitSeconds(2)
////                .strafeTo(new Vector2d(46, 30))
////                .waitSeconds(3);
////        Action trajectoryActionCloseOut = tab1.endTrajectory().fresh()
////                .strafeTo(new Vector2d(48, 12))
////                .build();
//
//        // actions that need to happen on init; for instance, a claw tightening.
//
//
////        while (!isStopRequested() && !opModeIsActive())
////
////
////        telemetry.update();
//

        waitForStart();
        if (isStopRequested()) return;
        intake.WithoutTraction();
        lift.Catch();

        Actions.runBlocking(
                drive.actionBuilder(initialPose)

                        .strafeTo( new Vector2d(50, 55) )
                        .turn(Math.toRadians(-40))
                        .waitSeconds(0.05)
                        .afterTime(0.1, LiftUp())
//                        .afterTime(2.5, LiftStop())
                        .waitSeconds(0.6)
                        .afterTime(0.01, LiftRelease())
                        .waitSeconds(0.2)
                        .afterTime(0.05, ReleaseDone())
                        .waitSeconds(0.15)
                        .afterTime(0.1, LiftDown())
                        .afterTime(0.01, PrepareCatch())
                        .waitSeconds(0.5)
// mai in fata
                        .turn(Math.toRadians(43))
                        .strafeTo( new Vector2d(41, 48))
                        .waitSeconds(0.05)
                        .afterTime(0.2, PickPos())
                        .afterTime(0.5, CatchSample())
                        .waitSeconds(0.7)
                        .afterTime(0.1, TransferState0())
                        .afterTime(0.3, TransferState1())
                        .afterTime(0.8, TransferState2())
                        .afterTime(1.2, TransferState3())
                        .afterTime(1.3, TransferState4())
                        .strafeTo( new Vector2d(50, 55) )
                        .turn(Math.toRadians(-35))
                        .afterTime(0.1, LiftUp())
//                        .afterTime(2.5, LiftStop())
                        .waitSeconds(0.6)
                        .afterTime(0.01, LiftRelease())
                        .waitSeconds(0.2)
                        .afterTime(0.05, ReleaseDone())
                        .waitSeconds(0.15)
                        .afterTime(0.1, LiftDown())
                        .afterTime(0.01, PrepareCatch())
                        .waitSeconds(0.5)
//                        .afterTime(0.1, LiftUp())
////                        .afterTime(2.5, LiftStop())
//                        .waitSeconds(2)
//                        .afterTime(0.1, LiftRelease())
//                        .waitSeconds(0.5)
//                        .afterTime(0.05, ReleaseDone())
//                        .waitSeconds(0.3)
//                        .afterTime(0.5, LiftDown())
//                        .waitSeconds(1.5)

                        .turn(Math.toRadians(33))
                        .strafeTo( new Vector2d(50.5, 51 ))
                        .waitSeconds(0.05)
                        .afterTime(0.2, PickPos())
                        .afterTime(0.5, CatchSample())
                        .waitSeconds(0.6)
                        .afterTime(0.05, TransferState0())
                        .afterTime(0.3, TransferState1())
                        .afterTime(0.8, TransferState2())
                        .afterTime(1.2, TransferState3())
                        .afterTime(1.3, TransferState4())
                        .strafeTo( new Vector2d(50, 55) )

                        .waitSeconds(0.2)
                        .turn(Math.toRadians(-40))
                        .afterTime(0.1, LiftUp())
//                        .afterTime(2.5, LiftStop())
                        .waitSeconds(0.4)
                        .afterTime(0.01, LiftRelease())
                        .waitSeconds(0.2)
                        .afterTime(0.05, ReleaseDone())
                        .waitSeconds(0.15)
                        .afterTime(0.5, LiftDownLast())
                        .waitSeconds(0.5)


                        .turn(Math.toRadians(65))
                        .waitSeconds(0.05)
                        .afterTime(0.01, PrepareCatch())
                        .strafeTo( new Vector2d(47.5, 47))
                        .waitSeconds(0.05)
                        .afterTime(0.1, LastSample())
                        .afterTime(0.3, PickPos())
                        .afterTime(0.5, CatchSample())
                        .waitSeconds(0.6)
                        .afterTime(0.05, TransferState0())
                        .afterTime(0.3, TransferState1())
                        .afterTime(0.8, TransferState2())
                        .afterTime(1.2, TransferState3())
                        .afterTime(1.3, TransferState4())
                        .strafeTo( new Vector2d(50, 55) )
                        .turn(Math.toRadians(-60))
                        .waitSeconds(0.1)
                        .afterTime(0.1, LiftUp())
//                        .afterTime(2.5, LiftStop())
                        .waitSeconds(0.6)
                        .afterTime(0.05, LiftRelease())
                        .waitSeconds(0.2)
                        .afterTime(0.05, ReleaseDone())
                        .waitSeconds(0.15)
                        .afterTime(0.1, LiftDownLast())
                        .waitSeconds(0.5)
                        .afterTime(1, Park())
                        .strafeToLinearHeading(new Vector2d(17, 0), Math.toRadians(0))
////                        .strafeTo( new Vector2d(42, 50) )
////                        .turn(Math.toRadians(-45))
//
//                        .waitSeconds(2)
                        .build()

        );
    }
    public class liftUp implements Action{
        @Override
        public boolean run(@NonNull TelemetryPacket packet){
            lift.LeftD.setPosition(0.4);
            lift.RightD.setPosition(0.6);
            target = 49000;
//            tr0  = true;
            for (tr0 = 0 ; tr0 < 2000; tr0++){
                double liftPos = rlift.getCurrentPosition();
                double pid = controller.calculate(liftPos, target);
                double feedForward = Math.cos(Math.toRadians(target / ticks_in_degree)) * f;
                double power = pid + feedForward;

                rlift.setPower(-power);
                llift.setPower(power);
                if (liftPos > 43000){
                    lift.Basket();
                }
                if (liftPos > 48000) {
                    rlift.setPower(0);
                    llift.setPower(0);
                    tr0+=1000;
                }

                telemetry.addData("Lift Position", liftPos);
                telemetry.addData("Target", target);
                telemetry.addData("Power", power);
                telemetry.update();
            }

            return false;
        }
    }
    public Action LiftUp(){
        return new liftUp();
    }

    public class liftRelease implements Action{
        @Override
        public boolean run(@NonNull TelemetryPacket packet){
            lift.Release();
            return false;
        }
    }
    public Action LiftRelease(){
        return new liftRelease();
    }
    public class liftDown implements Action{
        @Override
        public boolean run(@NonNull TelemetryPacket packet){
            lift.LeftD.setPosition(0.4);
            lift.RightD.setPosition(0.6);
            target = 0;
            for (tr0 = 0 ; tr0 < 2000; tr0++){
                double liftPos = rlift.getCurrentPosition();
                double pid = controller.calculate(liftPos, target);
                double feedForward = Math.cos(Math.toRadians(target / ticks_in_degree)) * f;
                double power = pid + feedForward;

                rlift.setPower(-power);
                llift.setPower(power);

                if (liftPos <100) {
                    rlift.setPower(0);
                    llift.setPower(0);
                    tr0+=1000;
                }

                telemetry.addData("Lift Position", liftPos);
                telemetry.addData("Target", target);
                telemetry.addData("Power", power);
                telemetry.update();
            }
            intake.WithoutTransfPosArm();
            intake.ExtendoOut();
            intake.Open();
            intake.PrePick();
            return false;
        }
    }
    public Action LiftDown(){
        return new liftDown();
    }
    public class liftDownlast implements Action{
        @Override
        public boolean run(@NonNull TelemetryPacket packet){
            lift.LeftD.setPosition(0.4);
            lift.RightD.setPosition(0.6);
            target = 0;
            for (tr0 = 0 ; tr0 < 2000; tr0++){
                double liftPos = rlift.getCurrentPosition();
                double pid = controller.calculate(liftPos, target);
                double feedForward = Math.cos(Math.toRadians(target / ticks_in_degree)) * f;
                double power = pid + feedForward;

                rlift.setPower(-power);
                llift.setPower(power);

                if (liftPos <100) {
                    rlift.setPower(0);
                    llift.setPower(0);
                    tr0+=1000;
                }

                telemetry.addData("Lift Position", liftPos);
                telemetry.addData("Target", target);
                telemetry.addData("Power", power);
                telemetry.update();
            }

            return false;
        }
    }
    public Action LiftDownLast(){
        return new liftDownlast();
    }
    public class releaseDone implements Action{
        @Override
        public boolean run(@NonNull TelemetryPacket packet){
            lift.LeftD.setPosition(0.4);
            lift.RightD.setPosition(0.6);

            return false;
        }
    }
    public Action ReleaseDone(){
        return new releaseDone();
    }

    public class prepareCatch implements Action{
        @Override
        public boolean run(@NonNull TelemetryPacket packet){
//            lift.Basket();
//            lift.Release();
            intake.WithoutTransfPosArm();
            intake.ExtendoOut();
            intake.Open();
            intake.PrePick();
            return false;
        }
    }
    public Action PrepareCatch(){
        return new prepareCatch();
    }
    public class pick implements Action{
        @Override
        public boolean run(@NonNull TelemetryPacket packet){
            intake.Pick();
            return false;
        }
    }
    public Action PickPos(){
        return new pick();
    }
    public class catchSample implements Action{
        @Override
        public boolean run(@NonNull TelemetryPacket packet){
            intake.Close();
            return false;
        }
    }
    public Action CatchSample(){
        return new catchSample();
    }

    public class transferState0 implements Action{
        @Override
        public boolean run(@NonNull TelemetryPacket packet){

            lift.Release();
            intake.WithoutTransfPosArmAuto();
            intake.TransferPosUnghi();

            return false;
        }
    }
    public Action TransferState0(){
        return new transferState0();
    }
    public class transferState1 implements Action{
        @Override
        public boolean run(@NonNull TelemetryPacket packet){

            intake.Transfer();
            intake.ExtendoTransfer();
            return false;
        }
    }
    public Action TransferState1(){
        return new transferState1();
    }

    public class transferState2 implements Action{
        @Override
        public boolean run(@NonNull TelemetryPacket packet){

            lift.TransferPositionAuto();

            return false;
        }
    }
    public Action TransferState2(){
        return new transferState2();
    }

    public class transferState3 implements Action{
        @Override
        public boolean run(@NonNull TelemetryPacket packet){

            lift.Catch();

            return false;
        }
    }
    public Action TransferState3(){
        return new transferState3();
    }

    public class transferState4 implements Action{
        @Override
        public boolean run(@NonNull TelemetryPacket packet){
            intake.Open();

            return false;
        }
    }
    public Action TransferState4(){
        return new transferState4();
    }

    public class lastSample implements Action{
        @Override
        public boolean run(@NonNull TelemetryPacket packet){
            intake.RotatieIntake.setPosition(0.4);

            return false;
        }
    }
    public Action LastSample(){
        return new lastSample();
    }
    public class park implements Action{
        @Override
        public boolean run(@NonNull TelemetryPacket packet){
            lift.ParcareAuto();
            return false;
        }
    }
    public Action Park(){
        return new park();
    }
}
