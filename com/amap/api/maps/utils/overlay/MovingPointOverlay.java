package com.amap.api.maps.utils.overlay;

import com.amap.api.maps.AMap;
import com.amap.api.maps.AMapUtils;
import com.amap.api.maps.model.BasePointOverlay;
import com.amap.api.maps.model.CameraPosition;
import com.amap.api.maps.model.LatLng;
import com.autonavi.amap.mapcore.IPoint;
import com.autonavi.amap.mapcore.MapProjection;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

public class MovingPointOverlay {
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

    class b implements ThreadFactory {
        final MovingPointOverlay a;

        private b(MovingPointOverlay movingPointOverlay0) {
        }

        b(MovingPointOverlay movingPointOverlay0, com.amap.api.maps.utils.overlay.MovingPointOverlay.1 movingPointOverlay$10) {
        }

        @Override
        public Thread newThread(Runnable runnable0) {
        }
    }

    class c implements Runnable {
        final MovingPointOverlay a;

        private c() {
        }

        c(MovingPointOverlay movingPointOverlay0, com.amap.api.maps.utils.overlay.MovingPointOverlay.1 movingPointOverlay$10) {
        }

        @Override
        public void run() {
        }
    }

    private a STATUS;
    private BasePointOverlay baseOverlay;
    private long duration;
    private LinkedList eachDistance;
    AtomicBoolean exitFlag;
    private int index;
    private AMap mAMap;
    private long mAnimationBeginTime;
    private Object mLock;
    private long mStepDuration;
    private ExecutorService mThreadPools;
    private MoveListener moveListener;
    private long pauseMillis;
    private LinkedList points;
    private double remainDistance;
    private double totalDistance;
    private boolean useDefaultDescriptor;

    public MovingPointOverlay(AMap aMap0, BasePointOverlay basePointOverlay0) {
    }

    static long access$200(MovingPointOverlay movingPointOverlay0) {
    }

    static long access$202(MovingPointOverlay movingPointOverlay0, long v) {
    }

    static a access$300(MovingPointOverlay movingPointOverlay0) {
    }

    static a access$302(MovingPointOverlay movingPointOverlay0, a movingPointOverlay$a0) {
    }

    static int access$400(MovingPointOverlay movingPointOverlay0) {
        return movingPointOverlay0.index;
    }

    static LinkedList access$500(MovingPointOverlay movingPointOverlay0) {
    }

    static Object access$600(MovingPointOverlay movingPointOverlay0) {
    }

    static IPoint access$700(MovingPointOverlay movingPointOverlay0, long v) {
        return movingPointOverlay0.getCurPosition(v);
    }

    static BasePointOverlay access$800(MovingPointOverlay movingPointOverlay0) {
    }

    static long access$900(MovingPointOverlay movingPointOverlay0) {
    }

    public void destroy() {
    }

    private IPoint getCurPosition(long v) {
        long v1 = this.duration;
        if(v > v1) {
            this.exitFlag.set(true);
            IPoint iPoint0 = new IPoint();
            this.index = this.points.size() - 1;
            LatLng latLng0 = (LatLng)this.points.get(this.index);
            --this.index;
            this.index = Math.max(this.index, 0);
            this.remainDistance = 0.0;
            MapProjection.lonlat2Geo(latLng0.longitude, latLng0.latitude, iPoint0);
            MoveListener movingPointOverlay$MoveListener0 = this.moveListener;
            if(movingPointOverlay$MoveListener0 != null) {
                movingPointOverlay$MoveListener0.move(this.remainDistance);
            }
            return iPoint0;
        }
        double f = this.totalDistance;
        double f1 = ((double)v) * f / ((double)v1);
        this.remainDistance = f - f1;
        double f2 = 1.0;
        double f3 = f1;
        int v2 = 0;
        while(v2 < this.eachDistance.size()) {
            double f4 = (double)(((Double)this.eachDistance.get(v2)));
            if((f3 > f4)) {
                f3 -= f4;
                ++v2;
                continue;
            }
            if((f4 > 0.0)) {
                f2 = f3 / f4;
            }
            goto label_30;
        }
        v2 = 0;
    label_30:
        if(v2 != this.index) {
            MoveListener movingPointOverlay$MoveListener1 = this.moveListener;
            if(movingPointOverlay$MoveListener1 != null) {
                movingPointOverlay$MoveListener1.move(this.remainDistance);
            }
        }
        this.index = v2;
        LatLng latLng1 = (LatLng)this.points.get(v2);
        LatLng latLng2 = (LatLng)this.points.get(v2 + 1);
        IPoint iPoint1 = new IPoint();
        MapProjection.lonlat2Geo(latLng1.longitude, latLng1.latitude, iPoint1);
        IPoint iPoint2 = new IPoint();
        MapProjection.lonlat2Geo(latLng2.longitude, latLng2.latitude, iPoint2);
        int v3 = iPoint2.x - iPoint1.x;
        int v4 = iPoint2.y - iPoint1.y;
        if((AMapUtils.calculateLineDistance(latLng1, latLng2) > 1.0f)) {
            float f5 = this.getRotate(iPoint1, iPoint2);
            AMap aMap0 = this.mAMap;
            if(aMap0 != null) {
                CameraPosition cameraPosition0 = aMap0.getCameraPosition();
                if(cameraPosition0 != null) {
                    this.baseOverlay.setRotateAngle(360.0f - f5 + cameraPosition0.bearing);
                }
            }
        }
        return new IPoint(((int)(((double)iPoint1.x) + ((double)v3) * f2)), ((int)(((double)iPoint1.y) + ((double)v4) * f2)));
    }

    public int getIndex() {
    }

    public BasePointOverlay getObject() {
    }

    public LatLng getPosition() {
    }

    private float getRotate(IPoint iPoint0, IPoint iPoint1) {
    }

    public void removeMarker() {
    }

    private void reset() {
        try {
            if(this.STATUS == a.c || this.STATUS == a.d) {
                this.exitFlag.set(true);
                this.mThreadPools.awaitTermination(this.mStepDuration + 20L, TimeUnit.MILLISECONDS);
                this.baseOverlay.setAnimation(null);
                this.STATUS = a.a;
                return;
            }
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
            return;
        }
    }

    public void resetIndex() {
    }

    public void setMoveListener(MoveListener movingPointOverlay$MoveListener0) {
    }

    public void setPoints(List list0) {
    }

    public void setPosition(LatLng latLng0) {
    }

    public void setRotate(float f) {
    }

    public void setTotalDuration(int v) {
        this.duration = (long)(v * 1000);
    }

    public void setVisible(boolean z) {
    }

    public void startSmoothMove() {
    }

    public void stopMove() {
    }

    class com.amap.api.maps.utils.overlay.MovingPointOverlay.1 {
    }

}

