package org.firstinspires.ftc.teamcode.Test;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

//@TeleOp(name = "Tester1Servo" , group = "TEST")
public class Tester1Servo extends LinearOpMode {
    public Servo servo;

    public void runOpMode() throws InterruptedException {

        servo = hardwareMap.get(Servo.class, "servo");

        waitForStart();

        while(opModeIsActive() && !isStopRequested()){

            if (gamepad1.cross){
                servo.setPosition(0);
            }
            if (gamepad1.square){
                servo.setPosition(0.35);
            }
            if (gamepad1.triangle){
                servo.setPosition(0.7);
            }
            if (gamepad1.circle){
                servo.setPosition(1);
            }
        }
    }
}
