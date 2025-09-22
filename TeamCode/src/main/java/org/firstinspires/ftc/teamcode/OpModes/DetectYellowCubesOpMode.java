//package org.firstinspires.ftc.teamcode.OpModes;
//
//import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
//import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
//
//import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
//import org.firstinspires.ftc.teamcode.vision.YellowCubePipeline;
//import org.opencv.core.Rect;
//import org.openftc.easyopencv.*;
//
//import com.acmerobotics.dashboard.FtcDashboard;
//
//import java.util.List;
//
//@TeleOp(name = "Detect Yellow Cubes", group = "Vision")
//public class DetectYellowCubesOpMode extends LinearOpMode {
//    OpenCvCamera camera;
//    YellowCubePipeline pipeline;
//
//    @Override
//    public void runOpMode() {
//        // Get webcam from hardwareMap
//        WebcamName webcamName = hardwareMap.get(WebcamName.class, "Webcam 1");
//        camera = OpenCvCameraFactory.getInstance().createWebcam(webcamName);
//
//        // Create the OpenCV pipeline
//        pipeline = new YellowCubePipeline();
//        camera.setPipeline(pipeline);
//
//        // ✅ Start streaming once camera is opened
//        camera.openCameraDeviceAsync(() -> {
//            camera.startStreaming(320, 240, OpenCvCameraRotation.UPRIGHT);
//        }); // ✅ Don't forget this semicolon
//
//        // (Optional) Start dashboard camera stream
//        FtcDashboard.getInstance().startCameraStream(camera, 0);
//
//        telemetry.addLine("Camera initialized. Waiting to start...");
//        telemetry.update();
//
//        waitForStart();
//
//        while (opModeIsActive()) {
//            int count = pipeline.getDetectedRects().size();
//            telemetry.addData("Detected Cubes", count);
//
//            // Optionally show rectangle info
//            int index = 1;
//            for (Rect rect : pipeline.getDetectedRects()) {
//                telemetry.addData("Cube " + index++, "x=%d y=%d w=%d h=%d", rect.x, rect.y, rect.width, rect.height);
//            }
//
//            telemetry.update();
//        }
//
//        camera.stopStreaming();
//    }
//}
