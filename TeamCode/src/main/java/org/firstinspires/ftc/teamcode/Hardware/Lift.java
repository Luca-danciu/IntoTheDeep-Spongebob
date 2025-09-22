package org.firstinspires.ftc.teamcode.Hardware;

import com.arcrobotics.ftclib.controller.PIDController;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DistanceSensor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.NormalizedColorSensor;
import com.qualcomm.robotcore.hardware.PwmControl;
import com.qualcomm.robotcore.hardware.Servo;

import org.checkerframework.checker.units.qual.A;

public class Lift {


    public Servo RightD;
    public Servo LeftD;
    public Servo Outtake;
    public Servo Gearbox;


    public void initLiftTeleOp(HardwareMap hardwareMap) {

        Outtake = hardwareMap.get(Servo.class,"Outtake");
        RightD = hardwareMap.get(Servo.class,"RightD");
        LeftD = hardwareMap.get(Servo.class,"LeftD" );
        Gearbox = hardwareMap.get(Servo.class,"Gearbox" );
//        OuttakeExtendo = hardwareMap.get(Servo.class,"OuttakeExtendo" );
    }

    public void SpeedGear(){
        Gearbox.setPosition(0.39);
    }


    public void PowerGear(){
        Gearbox.setPosition(0.48);
    }



    public void Specimens(){
        LeftD.setPosition(0);
        RightD.setPosition(1);
    }
    public void SpecimensTeleOp(){
        LeftD.setPosition(0);
        RightD.setPosition(1);
    }
    public void HangFinalTeleOp(){
        LeftD.setPosition(0.58);
        RightD.setPosition(0.42);
    }

    public void Basket(){
        LeftD.setPosition(0.25);
        RightD.setPosition(0.75);

    }
    public void ParcareAuto(){
        LeftD.setPosition(0.3);
        RightD.setPosition(0.7);

    }
    public void FirstAuto(){
        LeftD.setPosition(0.35);
        RightD.setPosition(0.65);

    }

    public void HangFinal(){
        LeftD.setPosition(0.58);
        RightD.setPosition(0.42);
    }


    public void Catch(){
        Outtake.setPosition(.38);

    }
    public void CatchAuto(){
        Outtake.setPosition(.39);
    }

    public void Release(){
        Outtake.setPosition(.65);

    }

    public void TransferPosition(){
        LeftD.setPosition(0.75);
        RightD.setPosition(0.25);

    }

    public void TransferPositionAuto(){
        LeftD.setPosition(0.74);
        RightD.setPosition(0.26);

    }

}