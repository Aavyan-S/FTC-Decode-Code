package org.firstinspires.ftc.teamcode.BioBuzz.Vision;

import android.util.Size;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
import org.firstinspires.ftc.vision.VisionPortal;
import org.firstinspires.ftc.vision.opencv.ColorBlobLocatorProcessor;
import org.firstinspires.ftc.vision.opencv.ColorRange;
import org.opencv.core.MatOfPoint;
import org.opencv.core.RotatedRect;

import java.util.ArrayList;
import java.util.List;

public class BlobDetection {
    private VisionPortal portal;
    private ColorBlobLocatorProcessor blobProcessor;

    public void initProcessor() {
        blobProcessor = new ColorBlobLocatorProcessor.Builder()
                .setTargetColorRange(ColorRange.YELLOW)
                .setContourMode(ColorBlobLocatorProcessor.ContourMode.EXTERNAL_ONLY)
                .setErodeSize(5)
                .setDilateSize(5)
                .build();
    }
    public void initPortal(HardwareMap hwMap) {
        portal = new VisionPortal.Builder()
                .setCamera(hwMap.get(WebcamName.class, "webcam"))
                .setCameraResolution(new Size(320, 420))
                .addProcessor(blobProcessor)
                .build();
    }

    public MatOfPoint getLargestBlob() {
        List<ColorBlobLocatorProcessor.Blob> blobs = blobProcessor.getBlobs();
        List<MatOfPoint> contours = new ArrayList<>();
        List<Integer> blobAreas = new ArrayList<>();

        for (ColorBlobLocatorProcessor.Blob blob : blobs) {
            int contourArea = blob.getContourArea();
            MatOfPoint contour = blob.getContour();
            contours.add(contour);
            blobAreas.add(contourArea);
        }

        Integer largestArea = 0;

        for (Integer area : blobAreas) {
            if (area > largestArea) {
                largestArea = area;
            }
        }
        int largestAreaIndex = blobAreas.indexOf(largestArea);
        return contours.get(largestAreaIndex);
    }
}