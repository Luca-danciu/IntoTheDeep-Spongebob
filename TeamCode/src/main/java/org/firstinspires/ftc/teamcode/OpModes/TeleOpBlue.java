package org.firstinspires.ftc.teamcode.OpModes;


import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.JavaUtil;

//@com.qualcomm.robotcore.eventloop.opmode.TeleOp(name = "Tele_OpBlue")

public class TeleOpBlue extends LinearOpMode {

    public DcMotor FrontLeft;
    public DcMotor FrontRight;

    public Servo gripper;

    public Servo  arm;

    public void runOpMode() throws InterruptedException {

        arm = hardwareMap.get(Servo.class,"arm");
        FrontRight = hardwareMap.get(DcMotor.class, "FrontRight");
        FrontLeft = hardwareMap.get(DcMotor.class, "FrontLeft");
        gripper = hardwareMap.get(Servo.class,"gripper");

        FrontRight.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        FrontLeft.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);




        FrontRight.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        FrontLeft.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);




        waitForStart();

        while (opModeIsActive() && !isStopRequested()) {


            double forward = -gamepad1.right_stick_x;
            double turn = gamepad1.left_stick_y;
            double denominator = JavaUtil.maxOfList(JavaUtil.createListWith(1, Math.abs(forward)  + Math.abs(turn)));
            FrontLeft.setPower((forward + turn) / denominator * 2);
            FrontRight.setPower((forward - turn) / denominator * 2);

            if (gamepad1.square) {
                arm.setPosition(0.35);
            }
            if (gamepad1.triangle) {
                arm.setPosition(0.7);
            }
            if(gamepad1.right_bumper){
                gripper.setPosition(0);
            }
            if(gamepad1.left_bumper){
                gripper.setPosition(0.2);
            }
        }}
}