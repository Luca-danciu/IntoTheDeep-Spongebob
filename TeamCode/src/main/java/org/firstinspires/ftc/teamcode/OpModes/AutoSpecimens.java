package org.firstinspires.ftc.teamcode.OpModes;
import androidx.annotation.NonNull;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.acmerobotics.roadrunner.AccelConstraint;
import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.AngularVelConstraint;
import com.acmerobotics.roadrunner.Arclength;
import com.acmerobotics.roadrunner.MinMax;
import com.acmerobotics.roadrunner.MinVelConstraint;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.Pose2dDual;
import com.acmerobotics.roadrunner.PosePath;
import com.acmerobotics.roadrunner.ProfileAccelConstraint;
import com.acmerobotics.roadrunner.TranslationalVelConstraint;
import com.acmerobotics.roadrunner.Vector2d;
import com.acmerobotics.roadrunner.VelConstraint;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.arcrobotics.ftclib.controller.PIDController;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.Hardware.Horizontal;
import org.firstinspires.ftc.teamcode.Hardware.Lift;
import org.firstinspires.ftc.teamcode.MecanumDrive;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;

import java.util.Arrays;

@Config
//@Autonomous(name = "\uD83D\uDFE6\uD83D\uDFE6\uD83D\uDFE6\uD83D\uDFE6\uD83D\uDFE6")
public class AutoSpecimens extends LinearOpMode {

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
        int state = 0;
        ElapsedTime stateTimer = new ElapsedTime();
        Pose2d initialPose = new Pose2d(50, 63.25, Math.toRadians(-90));
        MecanumDrive drive = new MecanumDrive(hardwareMap, initialPose);
        TelemetryPacket packet = new TelemetryPacket();

        controller = new PIDController(p, i, d);

        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());

        rlift = hardwareMap.get(DcMotor.class, "GearboxR");
        llift = hardwareMap.get(DcMotor.class, "GearboxL");

        lift.initLiftTeleOp(hardwareMap);
        intake.intakeinit(hardwareMap);


        waitForStart();
        if (isStopRequested()) return;
        intake.WithoutTraction();
        lift.Catch();
//        VelConstraint baseVelConstraint = new MinVelConstraint(Arrays.asList(
//                new TranslationalVelConstraint(50.0),
//                new AngularVelConstraint(Math.PI / 2)
//        ));
//        AccelConstraint baseAccelConstraint = new ProfileAccelConstraint(-10.0, 25.0);
        Actions.runBlocking(
                drive.actionBuilder(initialPose)
                        .afterTime(0.01, LiftPrepareHang())
                        .afterTime(0.01, CloseAll())
                        .waitSeconds(0.1)
                        .strafeToSplineHeading(new Vector2d(60, 40), Math.toRadians(-90))
                        .strafeToSplineHeading(new Vector2d(60, 32.5), Math.toRadians(-90))
                        .afterTime(0.01, LiftHang())
                        .afterTime(0.3, LiftRelease())
                        .afterTime(0.35,LiftDown())
                        .waitSeconds(0.1)
                        .strafeToSplineHeading(new Vector2d(20, 48), Math.toRadians(-90))
                        .strafeToSplineHeading(new Vector2d(8, 15), Math.toRadians(-90))
                        .strafeToSplineHeading(new Vector2d(13, 50), Math.toRadians(-90))
                        .strafeToSplineHeading(new Vector2d(0, 15), Math.toRadians(-90))
                        .afterTime(0.95, SpecimensTake())
                        .afterTime(1.15, TransferState3())
                        .afterTime(1.55, LiftPrepareHang())
                        .strafeToSplineHeading(new Vector2d(0, 52), Math.toRadians(-90))
                        .strafeToSplineHeading(new Vector2d(65, 40), Math.toRadians(-90))
                        .strafeToSplineHeading(new Vector2d(65, 29), Math.toRadians(-90))
                        .afterTime(0.01, LiftHang())
                        .afterTime(0.5, LiftRelease())
                        .afterTime(0.7,LiftDown())
                        .waitSeconds(0.1)
                        .afterTime(0.4, SpecimensTake())
                        .afterTime(2.2, TransferState3())
                        .afterTime(2.4, LiftPrepareHang())
                        .strafeToSplineHeading(new Vector2d(13, 53), Math.toRadians(-90))
                        .waitSeconds(0.05)
                        .strafeToSplineHeading(new Vector2d(58, 28), Math.toRadians(-90))
                        .waitSeconds(0.01)
                        .lineToYConstantHeading(28)
                        .afterTime(0.01, LiftHang())
                        .afterTime(0.7, LiftRelease())
                        .afterTime(1.0,LiftDown())
                        .waitSeconds(0.2)
                        .afterTime(0.01, SpecimensTake())
                        .afterTime(1.8, TransferState3())
                        .afterTime(2, LiftPrepareHang())
                        .strafeToSplineHeading(new Vector2d(10, 51), Math.toRadians(-90))
                        .strafeToSplineHeading(new Vector2d(55, 27), Math.toRadians(-90))
                        .waitSeconds(0.01)
                        .lineToYConstantHeading(25)
                        .afterTime(0.01, LiftHang())
                        .afterTime(0.6, LiftRelease())
                        .afterTime(0.9,LiftDown())
                        .waitSeconds(1)
                        .strafeTo(new Vector2d(15, 55))
                        .afterTime(0.01, Park())

//                        .strafeToLinearHeading(new Vector2d(55, 40), Math.toRadians(-45))
                        .build()

        );

    }
    public class liftPrepareHang implements Action{
        @Override
        public boolean run(@NonNull TelemetryPacket packet){
            lift.HangFinal();
            lift.Catch();
            target = 7000;
//            tr0  = true;
            for (tr0 = 0 ; tr0 < 2000; tr0++){
                double liftPos = rlift.getCurrentPosition();
                double pid = controller.calculate(liftPos, target);
                double feedForward = Math.cos(Math.toRadians(target / ticks_in_degree)) * f;
                double power = pid + feedForward;

                rlift.setPower(-power);
                llift.setPower(power);

                if (liftPos > 6500) {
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
    public Action LiftPrepareHang(){
        return new liftPrepareHang();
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
    public class liftHang implements Action{
        @Override
        public boolean run(@NonNull TelemetryPacket packet){
            lift.HangFinal();
            target = 26000;
            for (tr0 = 0 ; tr0 < 2000; tr0++){
                double liftPos = rlift.getCurrentPosition();
                double pid = controller.calculate(liftPos, target);
                double feedForward = Math.cos(Math.toRadians(target / ticks_in_degree)) * f;
                double power = pid + feedForward;

                rlift.setPower(-power);
                llift.setPower(power);

                if (liftPos > 25500) {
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
    public Action LiftHang(){
        return new liftHang();
    }
    public class liftDown implements Action{
        @Override
        public boolean run(@NonNull TelemetryPacket packet){
            lift.Specimens();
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
    public Action LiftDown(){
        return new liftDown();
    }




    public class transferState3 implements Action{
        @Override
        public boolean run(@NonNull TelemetryPacket packet){

            lift.CatchAuto();

            return false;
        }
    }
    public Action TransferState3(){
        return new transferState3();
    }


    public class specimensTake implements Action{
        @Override
        public boolean run(@NonNull TelemetryPacket packet){
            lift.Specimens();
            lift.Release();
            return false;
        }
    }
    public Action SpecimensTake(){
        return new specimensTake();
    }

    public class closeAll implements Action{
        @Override
        public boolean run(@NonNull TelemetryPacket packet){
            intake.ExtendoIn();
//            intake.ClosePosArmAuto();
            return false;
        }
    }
    public Action CloseAll(){
        return new closeAll();
    }
    public class park implements Action{
        @Override
        public boolean run(@NonNull TelemetryPacket packet){
            lift.HangFinal();
            return false;
        }
    }
    public Action Park(){
        return new park();
    }
}

