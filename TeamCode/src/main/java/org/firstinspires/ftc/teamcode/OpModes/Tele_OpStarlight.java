package org.firstinspires.ftc.teamcode.OpModes;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;
import org.firstinspires.ftc.robotcore.external.JavaUtil;
import org.firstinspires.ftc.teamcode.Hardware.Drivetrain;
import org.firstinspires.ftc.teamcode.Hardware.Horizontal;
import org.firstinspires.ftc.teamcode.Hardware.Lift;


@Config
//@com.qualcomm.robotcore.eventloop.opmode.TeleOp(name = "Tele_OpStarlight")

public class Tele_OpStarlight extends LinearOpMode {

    public DcMotor FrontLeft;
    public DcMotor FrontRight;
    public DcMotor RearLeft;
    public DcMotor RearRight;
    public DcMotor Intake;
    public DcMotor Tower;
    public DcMotor Lift;

    public Servo LeftIntake;
    public Servo Arm;
    public Horizontal intake = new Horizontal();



    ElapsedTime timer = new ElapsedTime();

    private final FtcDashboard dashboard = FtcDashboard.getInstance();


    boolean slowForwards;
    boolean slowBackwards;

    double forward, strafe, rotate;
    double  slowRotateRight, slowRotateLeft ;

    public static double targetPosition;

    public void runOpMode() throws InterruptedException {

        TelemetryPacket packet = new TelemetryPacket();
        dashboard.setTelemetryTransmissionInterval(25);

        RearLeft= hardwareMap.get(DcMotor.class, "RearLeft");
        RearRight = hardwareMap.get(DcMotor.class, "RearRight");
        FrontRight = hardwareMap.get(DcMotor.class, "FrontRight");
        FrontLeft = hardwareMap.get(DcMotor.class, "FrontLeft");
//        Lift = hardwareMap.get(DcMotor.class, "Lift");
//        Intake = hardwareMap.get(DcMotor.class, "Intake");
//        Tower = hardwareMap.get(DcMotor.class, "Tower");
//        LeftIntake = hardwareMap.get(Servo.class, "LeftIntake");
//        Arm = hardwareMap.get(Servo.class, "Arm");
//
        intake.intakeinit(hardwareMap);

        RearLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        RearRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        FrontRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        FrontLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//        Intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//        Lift.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
//        Tower.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);


        RearLeft.setDirection(DcMotorSimple.Direction.REVERSE);
        FrontLeft.setDirection(DcMotorSimple.Direction.REVERSE);



        waitForStart();

        while (opModeIsActive() && !isStopRequested()) {




            double forward = -gamepad1.left_stick_y;
            double strafe = gamepad1.left_stick_x;
            double turn = gamepad1.right_stick_x;
            double denominator = JavaUtil.maxOfList(JavaUtil.createListWith(1, Math.abs(forward) + Math.abs(strafe) + Math.abs(turn)));
//            FrontLeft.setPower((forward + strafe + turn) / denominator*2); //Math.min(1,(forward+ strafe + turn) / denominator *1.22))
//            RearLeft.setPower((forward - (strafe - turn)) / denominator*2);
//            FrontRight.setPower((forward - (strafe + turn)) / denominator*2);
//            RearRight.setPower((forward + (strafe - turn)) / denominator*2);

//            FrontLeft.setPower((forward -strafe + turn) / denominator*2); //Math.min(1,(forward+ strafe + turn) / denominator *1.22))
//            RearLeft.setPower((forward - (-strafe - turn)) / denominator*2);
//            FrontRight.setPower((forward + (strafe - turn)) / denominator*2);
//            RearRight.setPower((forward - (strafe + turn)) / denominator*2);
            FrontLeft.setPower((forward + strafe + turn) / denominator * 2); //Math.min(1,(forward+ strafe + turn) / denominator *1.22))
            RearLeft.setPower((forward - (strafe - turn)) / denominator * 2);
            FrontRight.setPower((forward - (strafe + turn)) / denominator * 2);
            RearRight.setPower((forward + (strafe - turn)) / denominator * 2);
            intake.WithoutTraction();
//            if (gamepad1.dpad_right) Intake.setPower(-1);
//            else Intake.setPower(0);
//
//            if (gamepad1.cross) Tower.setPower(1);
//            else if (gamepad1.circle) Tower.setPower(-1);
//            else Tower.setPower(0);
//
//            if (gamepad1.dpad_up) Lift.setPower(1);
//            else if (gamepad1.dpad_down) Lift.setPower(-1);
//            else Lift.setPower(0);
//
//            if (gamepad1.triangle) Arm.setPosition(0.15);
//            if (gamepad1.square) Arm.setPosition(0.7);
//
//            if (gamepad1.right_bumper) LeftIntake.setPosition(0);
//            if (gamepad1.left_bumper)  LeftIntake.setPosition(0.3);
//
//
//            telemetry.addData("Timer:", timer);
//            telemetry.update();
//            dashboard.sendTelemetryPacket(packet);

        }

    }


}
