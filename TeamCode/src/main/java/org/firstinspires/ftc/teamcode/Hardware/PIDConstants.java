package org.firstinspires.ftc.teamcode.Hardware;

public class PIDConstants {
    public static double Kp = 2;  // Proportional gain
    public static double Ki = 0.0;   // Integral gain ( KEEP THIS 0 )
    public static double Kd = 0.0;   // Derivative gain
}
//package org.firstinspires.ftc.teamcode;
//
//import com.acmerobotics.dashboard.FtcDashboard;
//import com.acmerobotics.dashboard.config.Config;
//import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
//import com.arcrobotics.ftclib.controller.PIDController;
//import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
//import com.qualcomm.robotcore.eventloop.opmode.OpMode;
//import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
//import com.qualcomm.robotcore.hardware.CRServo;
//import com.qualcomm.robotcore.hardware.ColorSensor;
//import com.qualcomm.robotcore.hardware.DcMotor;
//import com.qualcomm.robotcore.hardware.Servo;
//import com.qualcomm.robotcore.util.ElapsedTime;
//
//import org.opencv.core.Mat;
//
//@Config
//@TeleOp(name="PIDF Slides Test :)")
//public class PIDF_Slides_test extends OpMode {
//    private PIDController controller;
//    public static double p = 0, i = 0, d = 0, f = 0;
//    public static int target = 0;
//    public final double ticks_in_degree = 145.1 / 360.0;
//    private DcMotor rlift = null;
//
//    @Override
//    public void init(){
//        controller = new PIDController(p, i, d);
//        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
//
//        rlift = hardwareMap.get(DcMotor.class, "rlift");
//
//    }
//    @Override
//    public void loop(){
//        controller.setPID(p, i, d);
//        int liftPos = rlift.getCurrentPosition();
//        double pid = controller.calculate(liftPos, target);
//        double ff = Math.cos(Math.toRadians(target/ticks_in_degree)) * f;
//
//        double power = pid + ff;
//        rlift.setPower(power);
//
//        telemetry.addData("lift pos", liftPos);
//        telemetry.addData("lift target", target);
//        telemetry.update();
//
//    }
//
//}