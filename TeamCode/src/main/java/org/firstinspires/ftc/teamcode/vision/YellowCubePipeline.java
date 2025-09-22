package org.firstinspires.ftc.teamcode.vision;

import org.opencv.core.*;
import org.opencv.imgproc.Imgproc;
import org.openftc.easyopencv.OpenCvPipeline;
import java.util.ArrayList;
import java.util.List;

public class YellowCubePipeline extends OpenCvPipeline {
    private Mat hsv = new Mat();
    private Mat mask = new Mat();
    private Mat output = new Mat();
    private List<Rect> cubeRects = new ArrayList<>();

    public List<Rect> getDetectedRects() {
        return cubeRects;
    }

    @Override
    public Mat processFrame(Mat input) {
        cubeRects.clear();
        input.copyTo(output);

        Imgproc.cvtColor(input, hsv, Imgproc.COLOR_RGB2HSV);

        Scalar lowerYellow = new Scalar(20, 100, 100);
        Scalar upperYellow = new Scalar(30, 255, 255);
        Core.inRange(hsv, lowerYellow, upperYellow, mask);

        List<MatOfPoint> contours = new ArrayList<>();
        Mat hierarchy = new Mat();
        Imgproc.findContours(mask, contours, hierarchy, Imgproc.RETR_EXTERNAL, Imgproc.CHAIN_APPROX_SIMPLE);

        for (MatOfPoint contour : contours) {
            Rect rect = Imgproc.boundingRect(contour);
            if (rect.area() > 500) {
                cubeRects.add(rect);
                Imgproc.rectangle(output, rect, new Scalar(255, 0, 0), 2);
            }
        }

        return output;
    }
}
