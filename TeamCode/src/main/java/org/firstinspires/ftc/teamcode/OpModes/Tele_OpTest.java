package org.firstinspires.ftc.teamcode.OpModes;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.acmerobotics.dashboard.telemetry.TelemetryPacket;
import com.arcrobotics.ftclib.controller.PIDController;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.NormalizedColorSensor;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.JavaUtil;
import org.firstinspires.ftc.teamcode.Hardware.Drivetrain;
import org.firstinspires.ftc.teamcode.Hardware.Horizontal;
import org.firstinspires.ftc.teamcode.Hardware.Lift;


//@TeleOp(name = "TestLift")
public class Tele_OpTest extends LinearOpMode {
    public DcMotor FrontLeft;
    public DcMotor FrontRight;
    public DcMotor RearLeft;
    public DcMotor RearRight;
    public DcMotor Hang;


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

    public Tele_Op.IntakeColect currentIntakeState;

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
        Hang = hardwareMap.get(DcMotor.class, "Hang");


        rlift = hardwareMap.get(DcMotor.class, "GearboxR");
        llift = hardwareMap.get(DcMotor.class, "GearboxL");


        RearLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        RearRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        FrontRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        FrontLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        Hang.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        RearLeft.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        RearRight.setMode(DcMotor.RunMode.RUN_USING_ENCODER);


        FrontRight.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        FrontLeft.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

//        gearbox = new GearboxR(GearboxL);


        RearLeft.setDirection(DcMotorSimple.Direction.REVERSE);
        FrontLeft.setDirection(DcMotorSimple.Direction.REVERSE);
//        lift.SpeedGear();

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
            double HangPos = -gamepad2.left_stick_y;
            Hang.setPower(HangPos);

            controller.setPID(p, i, d);
            int liftPos = rlift.getCurrentPosition();
            double pid = controller.calculate(liftPos, target);
            double ff = Math.cos(Math.toRadians(target / ticks_in_degree)) * f;

            double power = pid + ff;
            rlift.setPower(power);
            llift.setPower(-power);

            if (gamepad1.right_stick_button) intake.Traction();
            if (gamepad1.left_stick_button) intake.WithoutTraction();
//            lift.Specimens();
//Lift
            if (gamepad1.dpad_up) {
                target = 25000;
            }

            if (gamepad1.dpad_right) {
                target = 9000;
            }
            if (gamepad2.dpad_up) {
                target = 20000;
            }
            if (gamepad2.dpad_left){
                target = 50000;
            }

            switch (state){
                case 0:   if (gamepad2.dpad_right) {
                    target =4500;
                    stateTimer.reset();
                    state = 1;
                }                    break;

                case 1:   if (stateTimer.milliseconds() > 1000) {
                    target =4500;
                    stateTimer.reset();
                    state = 2;
                }                    break;

                case 2:
                    state = 0;
                    break;
            }


            if (gamepad1.dpad_down) {
                target = 0;
            }

            switch (stateHang){
                case 0 :
                    if (gamepad2.cross){
                        target = 4500;
                        stateTimerHang.reset();
                        stateHang = 1;
                    }
                    break;
                case 1:
                    if (stateTimerHang.milliseconds() > 600){
                        intake.Traction();
                        stateTimerHang.reset();
                        stateHang = 2;
                    }
                    break;

                case 2:
                    FrontLeft.setPower(-1); //Math.min(1,(forward+ strafe + turn) / denominator *1.22))
                    RearLeft.setPower(-1);
                    FrontRight.setPower(-1);
                    RearRight.setPower(-1);
                    if (stateTimerHang.milliseconds() > 2000){
                        FrontLeft.setPower(0); //Math.min(1,(forward+ strafe + turn) / denominator *1.22))
                        RearLeft.setPower(0);
                        FrontRight.setPower(0);
                        RearRight.setPower(0);
                        stateTimerHang.reset();
                        stateHang = 3;

                    }
                    break;
                case 3:
                    if (stateTimerHang.milliseconds() > 200){
                        target = 50000;
                        stateHang = 4;
                    }
                    break;
                case 4:
                    stateHang = 0;
                    break;
            }


            telemetry.addData("lift pos", liftPos);
            telemetry.addData("Current Position", intake.Extendo.getCurrentPosition());
            telemetry.addData("lift target", target);
            telemetry.addData("state", currentIntakeState);
            telemetry.update();
            dashboard.sendTelemetryPacket(packet);

        }

    }
}
