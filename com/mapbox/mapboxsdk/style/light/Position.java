package com.mapbox.mapboxsdk.style.light;

public class Position {
    private float azimuthalAngle;
    private float polarAngle;
    private float radialCoordinate;

    public Position(float f, float f1, float f2) {
        this.radialCoordinate = f;
        this.azimuthalAngle = f1;
        this.polarAngle = f2;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null && this.getClass() == object0.getClass()) {
            if(Float.compare(((Position)object0).radialCoordinate, this.radialCoordinate) != 0) {
                return false;
            }
            return Float.compare(((Position)object0).azimuthalAngle, this.azimuthalAngle) != 0 ? false : Float.compare(((Position)object0).polarAngle, this.polarAngle) == 0;
        }
        return false;
    }

    public static Position fromPosition(float f, float f1, float f2) {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }
}

