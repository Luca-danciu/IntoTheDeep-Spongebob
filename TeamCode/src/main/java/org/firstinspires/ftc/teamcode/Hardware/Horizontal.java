package org.firstinspires.ftc.teamcode.Hardware;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.checkerframework.checker.units.qual.A;
import org.firstinspires.ftc.teamcode.R;


public class Horizontal {

    public Servo Intake;
    public DcMotorEx Extendo;
    public DcMotorEx Hang;


    public Servo LeftF;
    public Servo RightF;

    public Servo UnghiIntake;
    public Servo RotatieIntake;

    public Servo RightClutch;
    public Servo LeftClutch;



    public void intakeinit(HardwareMap hardwareMap) {



        LeftF = hardwareMap.get(Servo.class, "LeftF");
        RightF = hardwareMap.get(Servo.class, "RightF");
        UnghiIntake = hardwareMap.get(Servo.class, "UnghiIntake");
        RotatieIntake = hardwareMap.get(Servo.class, "RotatieIntake");

        LeftClutch = hardwareMap.get(Servo.class, "LeftClutch");
        RightClutch = hardwareMap.get(Servo.class, "RightClutch");
        Intake = hardwareMap.get(Servo.class, "Intake");
        Extendo = hardwareMap.get(DcMotorEx.class, "Extendo");

        Extendo.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//        Extendo.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        Extendo.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        Hang = hardwareMap.get(DcMotorEx.class, "Hang");

        Hang.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//        Extendo.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        Hang.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);


    }
    public void PrePick(){

        LeftF.setPosition(0.48);
        RightF.setPosition(0.52);
        UnghiIntake.setPosition(1);
        RotatieIntake.setPosition(0.5);

    }

    public void Pick(){

        LeftF.setPosition(0.40);
        RightF.setPosition(0.6);
        UnghiIntake.setPosition(1);

    }
    public void Open(){

        Intake.setPosition(0.33);

    }
    public void Transfer(){

        Intake.setPosition(0.12);

    }
    public void Close(){

        Intake.setPosition(0.1);

    }

    public void WithoutTransfPosArm(){

        RightF.setPosition(0.40);
        LeftF.setPosition(0.60);
        UnghiIntake.setPosition(1);
        RotatieIntake.setPosition(0.5);
    }

    public void WithoutTransfPosArmAuto(){

        RightF.setPosition(0.27);
        LeftF.setPosition(0.73);
        UnghiIntake.setPosition(1);
        RotatieIntake.setPosition(0.5);
    }
    public void TransferPosUnghi(){
        UnghiIntake.setPosition(0);
        RotatieIntake.setPosition(0.5);

    }
    public void ClosePosArm(){

        RightF.setPosition(0);
        LeftF.setPosition(1);
    }
    public void ClosePosArmAuto(){

        RightF.setPosition(0.1);
        LeftF.setPosition(0.9);
    }
    public void ClosePosArmAuto2(){
        UnghiIntake.setPosition(1);
        RightF.setPosition(0.12);
        LeftF.setPosition(0.88);
    }
    public void TransferPosArm(){

        RightF.setPosition(0.3);
        LeftF.setPosition(0.7);
    }




    public void WithoutTraction(){
        LeftClutch.setPosition(0.6);
        RightClutch.setPosition(0.2);
    }
    public void Traction(){
        LeftClutch.setPosition(0.45);
        RightClutch.setPosition(0.37);
    }

    public void ExtendoIn (){
        Extendo.setTargetPosition(0);
        Extendo.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        Extendo.setPower(1);
    }public void ExtendoTransfer (){
        Extendo.setTargetPosition(-20);
        Extendo.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        Extendo.setPower(1);
    }public void ExtendoInAuto (){
        Extendo.setTargetPosition(-10);
        Extendo.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        Extendo.setPower(1);
    }
    public void ExtendoHang (){
        Extendo.setTargetPosition(-150);
        Extendo.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        Extendo.setPower(1);
    }
    public void IntakeHang (){
        Extendo.setTargetPosition(0);
        Extendo.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        Extendo.setPower(1);
        RightF.setPosition(0.25);
        LeftF.setPosition(0.75);
        UnghiIntake.setPosition(0.5);
        RotatieIntake.setPosition(0.5);
    }

    public void ExtendoOut (){
        Extendo.setTargetPosition(-260);
        Extendo.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        Extendo.setPower(1);
    }

}