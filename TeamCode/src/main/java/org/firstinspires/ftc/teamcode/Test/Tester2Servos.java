package org.firstinspires.ftc.teamcode.Test;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

import java.security.acl.Group;

//@TeleOp(name = "Test2Servos", group = "TEST")
public class Tester2Servos extends LinearOpMode {
    public Servo servoD;
    public Servo servoS;

    public void runOpMode() throws InterruptedException {

        servoD = hardwareMap.get(Servo.class, "dreapta");
        servoS = hardwareMap.get(Servo.class, "stanga");

        waitForStart();

        while(opModeIsActive() && !isStopRequested()){

            if (gamepad1.cross){
                servoD.setPosition(0);
                servoS.setPosition(1);
            }
            if (gamepad1.square){
                servoD.setPosition(0.35);
                servoS.setPosition(0.65);
            }
            if (gamepad1.triangle){
                servoD.setPosition(0.7);
                servoS.setPosition(0.3);
            }
            if (gamepad1.circle){
                servoD.setPosition(1);
                servoS.setPosition(0);
            }
        }
    }
}
