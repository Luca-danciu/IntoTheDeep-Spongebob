package org.firstinspires.ftc.teamcode;
import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.config.Config;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.arcrobotics.ftclib.controller.PIDController;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

import org.firstinspires.ftc.teamcode.Hardware.Horizontal;

@Config
//@TeleOp
public class PIDF_Arm extends OpMode {
    private PIDController controller;

    public static double a = 0, i = 0, d = 0;
    public static double f = 0;
    public static int target = 0;
    //    private DcMotor rlift = null
    public DcMotor RearLeft;
    public DcMotor RearRight= null;

    public Horizontal intake = new Horizontal();

    private static double ticks_in_degree = 700 / 180.0;

//    private DcMotorEx Arm;


    @Override
    public void init() {
        controller = new PIDController(a, i, d);
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());


//        rlift = hardwareMap.get(DcMotor.class, "GearboxR");
        intake.intakeinit(hardwareMap);

        RearLeft = hardwareMap.get(DcMotor.class, "RearLeft");
        RearRight = hardwareMap.get(DcMotor.class, "RearRight");


        RearLeft.setDirection(DcMotorSimple.Direction.REVERSE);
    }
    @Override
    public void loop() {
        controller.setPID(a, i, d);

        int armPos = RearRight.getCurrentPosition();
        double pid = controller.calculate(armPos, target);

        double ff = Math.cos(Math.toRadians(target / ticks_in_degree)) * f;

        double power = pid + ff;
//        rlift.setPower(power);
        RearLeft.setPower(power);
        RearRight.setPower(power);


        telemetry.addData("pos", armPos);
        telemetry.addData( "target", target);
        telemetry.update();
    }
}
// pidf la lift 20
//sasiu drive control10
// tuning la rr 20p
// transferu 20
// sa impinga in net zone in auto 20p
// 10 cum scriu codu
