package djimrtc.natives.receiver;

import java.util.Arrays;

public class MRTCPinPointInformation {
    char[] comments;
    int flags;
    float height;
    int index;
    double latitude;
    double longitude;
    int pinType;

    public char[] getComments() {
    }

    public int getFlags() {
    }

    public float getHeight() {
        return this.height;
    }

    public int getIndex() {
    }

    public double getLatitude() {
    }

    public double getLongitude() {
    }

    public int getPinType() {
    }

    public void setComments(char[] arr_c) {
        this.comments = arr_c;
    }

    public void setFlags(int v) {
    }

    public void setHeight(float f) {
    }

    public void setIndex(int v) {
    }

    public void setLatitude(double f) {
    }

    public void setLongitude(double f) {
    }

    public void setPinType(int v) {
    }

    @Override
    public String toString() {
        return "MRTCPinPointInformation{pinType=" + this.pinType + ", index=" + this.index + ", longitude=" + this.longitude + ", latitude=" + this.latitude + ", height=" + this.height + ", flags=" + this.flags + ", comments=" + Arrays.toString(this.comments) + '}';
    }
}

