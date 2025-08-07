package com.airbnb.lottie.utils;

import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.animation.content.KeyPathElementContent;
import com.airbnb.lottie.model.CubicCurveData;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.model.content.ShapeData;
import java.util.List;

public class MiscUtils {
    private static PointF bkt;

    static {
    }

    static int Kkkkkkkkkkkkkkkkkkkkkkkkk(float f, float f1) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2) {
        return ((f >= f1)) && ((f <= f2));
    }

    public static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, double f2) {
    }

    public static PointF Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PointF pointF0, PointF pointF1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyPath keyPath0, int v, List list0, KeyPath keyPath1, KeyPathElementContent keyPathElementContent0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShapeData shapeData0, Path path0) {
        path0.reset();
        PointF pointF0 = shapeData0.vV();
        path0.moveTo(pointF0.x, pointF0.y);
        MiscUtils.bkt.set(pointF0.x, pointF0.y);
        for(int v = 0; v < shapeData0.vW().size(); ++v) {
            CubicCurveData cubicCurveData0 = (CubicCurveData)shapeData0.vW().get(v);
            PointF pointF1 = cubicCurveData0.uW();
            PointF pointF2 = cubicCurveData0.uX();
            PointF pointF3 = cubicCurveData0.uY();
            if((pointF1.equals(MiscUtils.bkt)) && (pointF2.equals(pointF3))) {
                path0.lineTo(pointF3.x, pointF3.y);
            }
            else {
                path0.cubicTo(pointF1.x, pointF1.y, pointF2.x, pointF2.y, pointF3.x, pointF3.y);
            }
            MiscUtils.bkt.set(pointF3.x, pointF3.y);
        }
        if(shapeData0.isClosed()) {
            path0.close();
        }
    }

    public static float clamp(float f, float f1, float f2) {
    }

    public static int clamp(int v, int v1, int v2) {
    }

    private static int floorDiv(int v, int v1) {
    }

    private static int floorMod(int v, int v1) {
    }

    public static float lerp(float f, float f1, float f2) {
    }

    public static int lerp(int v, int v1, float f) {
        return (int)(((float)v) + f * ((float)(v1 - v)));
    }
}

