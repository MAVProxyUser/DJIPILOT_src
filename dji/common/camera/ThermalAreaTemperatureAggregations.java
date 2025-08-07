package dji.common.camera;

import android.graphics.Point;

public class ThermalAreaTemperatureAggregations {
    public interface Callback {
        void onUpdate(ThermalAreaTemperatureAggregations arg1);
    }

    private float averageTemperature;
    private float maxTemperature;
    private Point maxTemperaturePosition;
    private float minTemperature;
    private Point minTemperaturePosition;

    public ThermalAreaTemperatureAggregations(float f, float f1, Point point0, float f2, Point point1) {
        this.averageTemperature = f;
        this.minTemperature = f1;
        this.maxTemperature = f2;
        this.minTemperaturePosition = point0;
        this.maxTemperaturePosition = point1;
    }

    @Override
    public boolean equals(Object object0) {
    }

    public float getAverageAreaTemperature() {
    }

    public float getMaxAreaTemperature() {
    }

    public Point getMaxTemperaturePoint() {
    }

    public float getMinAreaTemperature() {
    }

    public Point getMinTemperaturePoint() {
        return this.minTemperaturePosition;
    }

    @Override
    public int hashCode() {
    }
}

