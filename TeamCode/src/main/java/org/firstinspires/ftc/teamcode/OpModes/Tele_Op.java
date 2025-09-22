package org.firstinspires.ftc.teamcode.OpModes;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.arcrobotics.ftclib.controller.PIDController;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.DigitalChannel;
import com.qualcomm.robotcore.hardware.DistanceSensor;
import com.qualcomm.robotcore.hardware.NormalizedColorSensor;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;
import org.firstinspires.ftc.robotcore.external.JavaUtil;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.teamcode.Hardware.Drivetrain;
import org.firstinspires.ftc.teamcode.Hardware.Horizontal;
import org.firstinspires.ftc.teamcode.Hardware.Lift;

@Config
@com.qualcomm.robotcore.eventloop.opmode.TeleOp(name = "Tele_Op")
//
public class Tele_Op extends LinearOpMode {

    public DcMotor FrontLeft;
    public DcMotor FrontRight;
    public DcMotor RearLeft;
    public DcMotor RearRight;


    private PIDController controller;
    public static double p = 0.0009 , i = 0.001, d = 0.000012, f = 0.00000006;
    public static int target = 0;
//    public static double p = 0.0006, i = 0.001, d = 0.000012, f = 0.00000006;

    public final double ticks_in_degree = 1.493;
    private DcMotor rlift = null;
    private DcMotor llift;

    NormalizedColorSensor colorSensor1;
    NormalizedColorSensor colorSensor2;
    int HangPos = 0;

    ElapsedTime timer = new ElapsedTime();
    ElapsedTime timerIntakeExtendoIn = new ElapsedTime();
    ElapsedTime timerTransferLift = new ElapsedTime();


    private final FtcDashboard dashboard = FtcDashboard.getInstance();


//    public static double Kp = (0.0012); //pid lift


//    public static double targetPosition;


    //    boolean liftrequest,retractrequest;
    boolean outtakerequest = false;
    boolean stopIntake = false;

    Drivetrain drive = new Drivetrain();
    public Horizontal intake = new Horizontal();
    public Lift lift = new Lift();


    public static double viteza_lift = 80; // cm/s
    public double position = 30000;
    public double rotation = 0;
    public double point = 30;
    public double RotationIntake;


    boolean ouuttakeon;

    private static final int MAX_POSITION = 1000;
    private static final int MIN_POSITION = 0;
    private static final double SPEED = 300;
    double middlePosition = 0.5;
    enum  IntakeColect {
        START,
        STOP,
        TRANSFER
    }

    public IntakeColect currentIntakeState;

    public void runOpMode() throws InterruptedException {

        int state = 0; // Variabilă pentru a ține evidența stării
        ElapsedTime stateTimer = new ElapsedTime();

        int stateHang = 0; // Variabilă pentru a ține evidența stării
        ElapsedTime stateTimerHang = new ElapsedTime();

        int Ascent = 0; // Variabilă pentru a ține evidența stării
        ElapsedTime stateTimerAscent = new ElapsedTime();

        ElapsedTime liftRequest = new ElapsedTime();
        ElapsedTime retractRequest = new ElapsedTime();

        drive.initDrivetrain(hardwareMap);
        lift.initLiftTeleOp(hardwareMap);
        intake.intakeinit(hardwareMap);

        TelemetryPacket packet = new TelemetryPacket();

        dashboard.setTelemetryTransmissionInterval(25);

        retractRequest.time();
        liftRequest.time();

        timerTransferLift.time();
        timerIntakeExtendoIn.time();

        ouuttakeon = false;
        stopIntake = false;


        controller = new PIDController(p, i, d);
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());

        RearLeft = hardwareMap.get(DcMotor.class, "RearLeft");
        RearRight = hardwareMap.get(DcMotor.class, "RearRight");
        FrontRight = hardwareMap.get(DcMotor.class, "FrontRight");
        FrontLeft = hardwareMap.get(DcMotor.class, "FrontLeft");


        rlift = hardwareMap.get(DcMotor.class, "GearboxR");
        llift = hardwareMap.get(DcMotor.class, "GearboxL");


        RearLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        RearRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        FrontRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        FrontLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        RearLeft.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        RearRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);


        FrontRight.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        FrontLeft.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

//        gearbox = new GearboxR(GearboxL);


        RearLeft.setDirection(DcMotorSimple.Direction.REVERSE);
        FrontLeft.setDirection(DcMotorSimple.Direction.REVERSE);
        lift.SpeedGear();
        intake.WithoutTraction();

        waitForStart();

        while (opModeIsActive() && !isStopRequested()) {

            dashboard.sendTelemetryPacket(packet);
//            double powerRight = returnPower(targetPosition, lift.GearboxR.getCurrentPosition(), Kp, 0, 0);
//            double powerLeft = returnPower(targetPosition, lift.GearboxL.getCurrentPosition(), Kp, 0, 0);
//            lift.GearboxL.setPower(powerLeft);
//            lift.GearboxR.setPower(powerRight);


            double forward = -gamepad1.left_stick_y;
            double strafe = gamepad1.left_stick_x;
            double turn = gamepad1.right_stick_x;
            double denominator = JavaUtil.maxOfList(JavaUtil.createListWith(1, Math.abs(forward) + Math.abs(strafe) + Math.abs(turn)));
            FrontLeft.setPower((forward + strafe + turn) / denominator * 2); //Math.min(1,(forward+ strafe + turn) / denominator *1.22))
            RearLeft.setPower((forward - (strafe - turn)) / denominator * 2);
            FrontRight.setPower((forward - (strafe + turn)) / denominator * 2);
            RearRight.setPower((forward + (strafe - turn)) / denominator * 2);


//            double distance = distanceSensor.getDistance(DistanceUnit.CM);
//            double distance2 = distanceSensor2.getDistance(DistanceUnit.CM);

            controller.setPID(p, i, d);
            int liftPos = rlift.getCurrentPosition();
            double pid = controller.calculate(liftPos, target);
            double ff = Math.cos(Math.toRadians(target / ticks_in_degree)) * f;

            double power = pid + ff;
            rlift.setPower(-power);
            llift.setPower(power);


            double HangPos = -gamepad2.right_stick_y;
            intake.Hang.setPower(HangPos);

//Outtake

            //Gripper
            if (gamepad1.left_bumper) {
                lift.Catch();
                outtakerequest = true;
            }
            if (gamepad1.right_bumper) {
                lift.Release();
                outtakerequest = false;
            }



            //Diferential
            if (gamepad1.triangle) {
                lift.Basket();
                outtakerequest = false;
            }

            if (gamepad1.square) {
                lift.SpecimensTeleOp();

                outtakerequest = false;
            }

            if (gamepad1.circle) {
                lift.HangFinalTeleOp();
                target = 7000;
            }
            if (gamepad1.cross) {

                outtakerequest = false;
            }

//Gearbox
            if (gamepad2.right_stick_button){ lift.SpeedGear();}
//            p= 0.0006;}
            if (gamepad2.left_stick_button) {lift.PowerGear();}
//                p = 0.0009;}

//Clutch
            if (gamepad1.right_stick_button) intake.Traction();
            if (gamepad1.left_stick_button) intake.WithoutTraction();

//Lift
            if (gamepad1.dpad_up) {
                target = 40000;
            }

            if (gamepad1.dpad_down) {
                target = 0;
            }
            if (gamepad1.dpad_left) {
                target = 30000;
            }



            if (gamepad1.left_trigger > 0.6) {
                target = target - 500;
            }

            if (gamepad1.right_trigger > 0.6) {
                target = target + 500;
            }


            double joystickInput = gamepad2.left_stick_x;
            if (joystickInput == 0){
                intake.RotatieIntake.setPosition(0.5);

            }
            if (joystickInput > 0 &&  joystickInput <= 0.2){
                intake.RotatieIntake.setPosition(0.4);

            }
            if (joystickInput > 0.2 &&  joystickInput <= 0.4){
                intake.RotatieIntake.setPosition(0.3);

            }
            if (joystickInput > 0.4 &&  joystickInput <= 0.6){
                intake.RotatieIntake.setPosition(0.2);

            }
            if (joystickInput > 0.6 &&  joystickInput <= 0.8){
                intake.RotatieIntake.setPosition(0.1);

            }
            if (joystickInput > 0.8 &&  joystickInput <= 1){
                intake.RotatieIntake.setPosition(0);

            }
            if (joystickInput < 0 &&  joystickInput >= -0.2){
                intake.RotatieIntake.setPosition(0.6);

            }
            if (joystickInput < -0.2 &&  joystickInput >= -0.4){
                intake.RotatieIntake.setPosition(0.7);

            }
            if (joystickInput < -0.4 &&  joystickInput >= -0.6){
                intake.RotatieIntake.setPosition(0.8);

            }
            if (joystickInput < -0.6 &&  joystickInput >= -0.8){
                intake.RotatieIntake.setPosition(0.9);

            }
            if (joystickInput < -0.8 &&  joystickInput >= -1){
                intake.RotatieIntake.setPosition(1);

            }

            if (gamepad2.dpad_up) intake.ExtendoOut();
            if (gamepad2.dpad_down) intake.ExtendoIn();


            if (gamepad2.cross) {
                intake.Pick();
            }
            if (gamepad2.square) {
                intake.PrePick();
            }
            if (gamepad2.circle) {
                intake.WithoutTransfPosArm();
//                intake.TransferPosUnghi();
//                intake.Transfer();
            }
            if (gamepad2.share) {
                intake.ClosePosArm();
                intake.TransferPosUnghi();

            }
            switch (state) {
                case 0:
                    if (gamepad2.triangle) {
                        target = 0;
                        lift.Release();
                        lift.HangFinalTeleOp();
                        intake.WithoutTransfPosArmAuto();
//                        intake.TransferPosUnghi();
                        stateTimer.reset();
                        state = 1;
                    }
                    break;

                case 1:
                    if (stateTimer.milliseconds() >= 200) {
//                        intake.Transfer();
                        intake.ExtendoTransfer();
                        stateTimer.reset();
                        state = 2;
                    }
                    break;

                case 2:
                    if (stateTimer.milliseconds() >= 300) {
                        intake.TransferPosUnghi();
                        intake.Transfer();
                        stateTimer.reset();
                        state = 3;
                    }
                    break;

                case 3:
                    if (stateTimer.milliseconds() >= 600) {
                        lift.TransferPosition();
                        stateTimer.reset();
                        state = 4;
                    }
                    break;
                case 4:
                    if (stateTimer.milliseconds() >= 300) {
                        lift.Catch();
                        stateTimer.reset();
                        state = 5;
                    }
                    break;

                case 5:
                    if (stateTimer.milliseconds() >= 400) {
                        intake.Open();
                        stateTimer.reset();
                        state = 6;
                    }
                    break;
                case 6:
                    if (stateTimer.milliseconds() >= 400) {
                        lift.Basket();
                        stateTimer.reset();
                        state = 7;

                    }
                    break;

                case 7:
                    state = 0;
                    break;

            }

            switch (stateHang) {
                case 0:
                    if (gamepad1.dpad_right) {
                        target = 25000;
                        stateTimerHang.reset();
                        stateHang = 1;
                    }
                    break;

                case 1:
                    if (liftPos > 23000) {
                        lift.Release();
                        stateTimerHang.reset();
                        stateHang = 2;
                    }
                    break;

                case 2:
                    if (stateTimerHang.milliseconds() >= 200) {
                        lift.Specimens();

                        target = 0;
                        stateHang = 3;
                    }
                    break;

                case 3:
                    stateHang = 0;
                    break;
            }





            if (gamepad2.right_bumper) intake.Close();
            if (gamepad2.left_bumper) intake.Open();

            telemetry.addData("lift pos", liftPos);
            telemetry.addData("Current Position", intake.Extendo.getCurrentPosition());
            telemetry.addData("lift target", target);
            telemetry.addData("state", currentIntakeState);
            telemetry.update();
            dashboard.sendTelemetryPacket(packet);

        }

    }
}