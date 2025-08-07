package com.amap.api.maps.utils.overlay;

import com.amap.api.maps.AMap;
import com.amap.api.maps.model.BitmapDescriptor;
import com.amap.api.maps.model.CameraPosition;
import com.amap.api.maps.model.LatLng;
import com.amap.api.maps.model.Marker;
import com.autonavi.amap.mapcore.IPoint;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;

public class SmoothMoveMarker {
    public interface MoveListener {
        void move(double arg1);
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class a extends Enum {
        public static final enum a a;
        public static final enum a b;
        public static final enum a c;
        public static final enum a d;
        public static final enum a e;
        private static final a[] f;

        static {
        }

        private a(String s, int v) {
        }

        public static a valueOf(String s) {
        }

        public static a[] values() {
        }
    }

    static class b implements ThreadFactory {
        private b() {
        }

        b(com.amap.api.maps.utils.overlay.SmoothMoveMarker.1 smoothMoveMarker$10) {
        }

        @Override
        public Thread newThread(Runnable runnable0) {
        }
    }

    class c implements Runnable {
        final SmoothMoveMarker a;

        private c(SmoothMoveMarker smoothMoveMarker0) {
        }

        c(SmoothMoveMarker smoothMoveMarker0, com.amap.api.maps.utils.overlay.SmoothMoveMarker.1 smoothMoveMarker$10) {
        }

        @Override
        public void run() {
        }
    }

    public static final float MIN_OFFSET_DISTANCE;
    private BitmapDescriptor descriptor;
    private long duration;
    private LinkedList eachDistance;
    AtomicBoolean exitFlag;
    private int index;
    private AMap mAMap;
    private long mAnimationBeginTime;
    private Object mLock;
    private long mStepDuration;
    private ExecutorService mThreadPools;
    private Marker marker;
    private MoveListener moveListener;
    private a moveStatus;
    private long pauseMillis;
    private LinkedList points;
    private double remainDistance;
    private double totalDistance;
    private boolean useDefaultDescriptor;

    public SmoothMoveMarker(AMap aMap0) {
    }

    static long access$200(SmoothMoveMarker smoothMoveMarker0) {
    }

    static long access$202(SmoothMoveMarker smoothMoveMarker0, long v) {
    }

    static a access$300(SmoothMoveMarker smoothMoveMarker0) {
        return smoothMoveMarker0.moveStatus;
    }

    static a access$302(SmoothMoveMarker smoothMoveMarker0, a smoothMoveMarker$a0) {
        smoothMoveMarker0.moveStatus = smoothMoveMarker$a0;
        return smoothMoveMarker$a0;
    }

    static int access$400(SmoothMoveMarker smoothMoveMarker0) {
    }

    static LinkedList access$500(SmoothMoveMarker smoothMoveMarker0) {
    }

    static Object access$600(SmoothMoveMarker smoothMoveMarker0) {
    }

    static IPoint access$700(SmoothMoveMarker smoothMoveMarker0, long v) {
    }

    static Marker access$800(SmoothMoveMarker smoothMoveMarker0) {
        return smoothMoveMarker0.marker;
    }

    static long access$900(SmoothMoveMarker smoothMoveMarker0) {
    }

    private void checkMarkerIcon() {
    }

    public void destroy() {
    }

    private IPoint getCurPosition(long v) {
    }

    public int getIndex() {
    }

    public Marker getMarker() {
    }

    public LatLng getPosition() {
        return this.marker == null ? null : this.marker.getPosition();
    }

    private float getRotate(IPoint iPoint0, IPoint iPoint1) {
    }

    public void removeMarker() {
    }

    private void reset() {
    }

    public void resetIndex() {
    }

    public void setDescriptor(BitmapDescriptor bitmapDescriptor0) {
        BitmapDescriptor bitmapDescriptor1 = this.descriptor;
        if(bitmapDescriptor1 != null) {
            bitmapDescriptor1.recycle();
        }
        this.descriptor = bitmapDescriptor0;
        Marker marker0 = this.marker;
        if(marker0 != null) {
            marker0.setIcon(bitmapDescriptor0);
        }
    }

    public void setMoveListener(MoveListener smoothMoveMarker$MoveListener0) {
        this.moveListener = smoothMoveMarker$MoveListener0;
    }

    public void setPoints(List list0) {
    }

    public void setPosition(LatLng latLng0) {
    }

    public void setRotate(float f) {
        if(this.marker != null) {
            AMap aMap0 = this.mAMap;
            if(aMap0 != null) {
                CameraPosition cameraPosition0 = aMap0.getCameraPosition();
                if(cameraPosition0 != null) {
                    this.marker.setRotateAngle(360.0f - f + cameraPosition0.bearing);
                }
            }
        }
    }

    public void setTotalDuration(int v) {
    }

    public void setVisible(boolean z) {
    }

    public void startSmoothMove() {
    }

    public void stopMove() {
    }

    class com.amap.api.maps.utils.overlay.SmoothMoveMarker.1 {
    }

}

