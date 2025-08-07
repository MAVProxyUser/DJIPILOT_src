package com.dji.mapkit.core.models.annotations;

import com.dji.mapkit.core.models.BasePointCollection;
import com.dji.mapkit.core.models.DJIBitmapDescriptor;
import com.dji.mapkit.core.models.DJILatLng;
import java.util.List;

public class DJIPolylineOptions extends BasePointCollection {
    private static final String TAG;
    private float gUT;
    private static final float gUV;
    private boolean gUW;
    private boolean gUX;
    private DJIBitmapDescriptor gUY;
    private boolean gUZ;
    private float gVa;
    private boolean gVb;
    private int mColor;
    private boolean mVisible;
    private float mZIndex;

    public DJIPolylineOptions Kk(DJILatLng dJILatLng0) {
    }

    public DJIPolylineOptions Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIBitmapDescriptor dJIBitmapDescriptor0) {
    }

    public DJIPolylineOptions Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLng[] arr_dJILatLng) {
    }

    public DJIPolylineOptions aD(float f) {
        this.gUT = f;
        return this;
    }

    public DJIPolylineOptions aE(float f) {
    }

    public DJIPolylineOptions aF(float f) {
    }

    public boolean bSD() {
    }

    public boolean bSE() {
    }

    public float bSF() {
    }

    public DJIBitmapDescriptor bSG() {
    }

    public DJIPolylineOptions ds(List list0) {
    }

    public int getColor() {
        return this.mColor;
    }

    public float getWidth() {
    }

    public float getZIndex() {
    }

    public boolean isClickable() {
    }

    public boolean isGeodesic() {
    }

    public boolean isVisible() {
        return this.mVisible;
    }

    public DJIPolylineOptions lO(boolean z) {
    }

    public DJIPolylineOptions lP(boolean z) {
        this.gUX = z;
        return this;
    }

    public DJIPolylineOptions lQ(boolean z) {
    }

    public DJIPolylineOptions lR(boolean z) {
        this.gUZ = z;
        return this;
    }

    public DJIPolylineOptions lS(boolean z) {
        this.gVb = z;
        return this;
    }

    public DJIPolylineOptions yt(int v) {
        this.mColor = v;
        return this;
    }
}

