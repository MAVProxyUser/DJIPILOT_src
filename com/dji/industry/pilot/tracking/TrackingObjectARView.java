package com.dji.industry.pilot.tracking;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.Location3D;
import com.dji.industry.pilot.utils.GpsUtils;
import com.dji.industry.pilot.view.SwappableLayout.ViewState;
import dji.common.airlink.PhysicalSource;
import dji.common.flightcontroller.LocationCoordinate3D;
import dji.common.flightcontroller.flightassistant.SmartTrackTargetMode;
import dji.keysdk.DJIKey;
import dji.liveviewar.PinAr;
import dji.sdk.mission.MissionControl;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;

public class TrackingObjectARView extends View {
    class ViewModel implements KeyView {
        private LocationCoordinate3D aircraftLocation;
        CompositeDisposable cCd;
        private ViewState dDf;
        private TrackingLiveStreamModel dyf;
        private LocationCoordinate3D gpA;
        final TrackingObjectARView gpB;
        PinAr gpr;
        private List gpt;
        private Location3D gpu;
        private Location3D gpv;
        private Location3D gpw;
        private KeyPresenter gpx;
        private DJIKey gpy;
        private DJIKey gpz;
        private int tG;
        private List waypointList;

        private ViewModel() {
            this.cCd = new CompositeDisposable();
            this.gpr = MissionControl.getInstance().getPinArOperator();
            this.dyf = new TrackingLiveStreamModel();
            this.gpA = new LocationCoordinate3D(0.0, 0.0, 0.0f);
        }

        ViewModel(TrackingObjectARView trackingObjectARView0, com.dji.industry.pilot.tracking.TrackingObjectARView.1 trackingObjectARView$10) {
        }

        private void Illlll(Long long0) throws Exception {
        }

        private PhysicalSource Oooooooo(CameraIndex cameraIndex0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwww(Location3D location3D0) throws Exception {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Location3D location3D0) throws Exception {
        }

        private List Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Location3D location3D0) {
        }

        private PointF Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Location3D location3D0) {
        }

        private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Location3D location3D0) {
            if(this.aircraftLocation != null && location3D0 != null) {
                this.gpA.setLatitude(location3D0.latitude);
                this.gpA.setLongitude(location3D0.longitude);
                this.gpA.setAltitude(location3D0.getAltitude());
                return GpsUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.aircraftLocation, this.gpA) <= 2.0;
            }
            return false;
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewState swappableLayout$ViewState0, int v) {
        }

        static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewModel trackingObjectARView$ViewModel0) {
        }

        private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartTrackTargetMode smartTrackTargetMode0) {
            if(smartTrackTargetMode0 == SmartTrackTargetMode.UNCERTAIN) {
                return 1;
            }
            if(smartTrackTargetMode0 == SmartTrackTargetMode.TO_CONFIRM) {
                return 2;
            }
            return smartTrackTargetMode0 == SmartTrackTargetMode.VIRTUAL_POINT ? 3 : 0;
        }

        static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewModel trackingObjectARView$ViewModel0, ViewState swappableLayout$ViewState0, int v) {
        }

        static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewModel trackingObjectARView$ViewModel0) {
            return trackingObjectARView$ViewModel0.bDG();
        }

        private void bDD() {
        }

        private void bDE() {
            this.bDF();
            int v = 0;
            int v1 = TrackingObjectARView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingObjectARView.this) != null || TrackingObjectARView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingObjectARView.this) != null || TrackingObjectARView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingObjectARView.this) != null || TrackingObjectARView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingObjectARView.this) != null ? 1 : 0;
            if(this.gpt != null && this.gpt.size() > 0 || this.gpu != null || this.gpv != null || this.gpw != null || this.waypointList != null && this.waypointList.size() > 1) {
                v = 1;
            }
            TrackingObjectARView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingObjectARView.this, null);
            TrackingObjectARView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingObjectARView.this, null);
            TrackingObjectARView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingObjectARView.this, null);
            TrackingObjectARView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingObjectARView.this, null);
            if(v != 0) {
                if(this.dyf.getCameraIndex() == CameraIndex.FPV) {
                    if(this.gpv != null && !this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gpv)) {
                        PointF pointF0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gpv);
                        TrackingObjectARView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingObjectARView.this, pointF0);
                    }
                    else if(this.gpu != null && !this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gpu)) {
                        PointF pointF1 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gpu);
                        TrackingObjectARView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingObjectARView.this, pointF1);
                    }
                }
                if(this.gpw != null && !this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gpw)) {
                    PointF pointF2 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gpw);
                    TrackingObjectARView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingObjectARView.this, pointF2);
                }
                List list0 = this.cv(this.gpt);
                TrackingObjectARView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingObjectARView.this, list0);
                List list1 = this.cw(this.waypointList);
                TrackingObjectARView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingObjectARView.this, list1);
                TrackingObjectARView.this.invalidate();
                return;
            }
            if(v1 != 0) {
                TrackingObjectARView.this.invalidate();
            }
        }

        private void bDF() {
        }

        private boolean bDG() {
        }

        private boolean bDH() {
        }

        private boolean bDI() {
        }

        private List cv(List list0) {
        }

        private List cw(List list0) {
        }

        private Location3D cx(List list0) throws Exception {
        }

        public static void lambda$DXY35jqxkblu8RH60rqKVpY_IhQ(ViewModel trackingObjectARView$ViewModel0, Location3D location3D0) {
        }

        public static Location3D lambda$IKhZXX3rASCzTAJDBFz-WdUZfnA(ViewModel trackingObjectARView$ViewModel0, List list0) {
            return trackingObjectARView$ViewModel0.cx(list0);
        }

        public static void lambda$RNOBNa_3EWWoMUI-ApusclG9mck(ViewModel trackingObjectARView$ViewModel0, Location3D location3D0) {
        }

        public static void lambda$S2cyh124DjkIsYIrmoyx0UkYHRo(ViewModel trackingObjectARView$ViewModel0, List list0) {
            trackingObjectARView$ViewModel0.v(list0);
        }

        public static void lambda$nUpOhBHY1MUS-HBibtxRBx2XiJQ(ViewModel trackingObjectARView$ViewModel0, Long long0) {
        }

        public void onStart() {
        }

        public void onStop() {
        }

        @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
        public void transformValue(DJIKey dJIKey0, Object object0) {
        }

        @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
        public void updateWidget(DJIKey dJIKey0, Object object0) {
        }

        private void v(List list0) throws Exception {
        }
    }

    private final int aLb;
    public static final int goX;
    public static final int goY;
    private Drawable goZ;
    private Drawable gpa;
    private Drawable gpb;
    private Drawable gpc;
    private Drawable gpd;
    private Drawable gpe;
    private List gpf;
    private ViewModel gpg;
    private Matrix gph;
    private List gpi;
    private PointF gpj;
    private PointF gpk;
    private PointF gpl;
    private List gpm;
    private int gpn;
    private int gpo;
    private final int gpp;
    private int gpq;
    private Paint mPaint;

    public TrackingObjectARView(Context context0) {
    }

    public TrackingObjectARView(Context context0, AttributeSet attributeSet0) {
    }

    public TrackingObjectARView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Www(Canvas canvas0) {
    }

    private void Wwww(Canvas canvas0) {
        PointF pointF0 = this.gpl;
        if(pointF0 != null) {
            int v = (int)(((double)this.gpe.getIntrinsicWidth()) * 0.6);
            int v1 = (int)(((double)this.gpe.getIntrinsicHeight()) * 0.6);
            float[] arr_f = {pointF0.x, pointF0.y};
            this.gph.mapPoints(arr_f);
            float f = arr_f[0] - ((float)v) / 2.0f;
            int v2 = (int)(arr_f[1] - ((float)v1) / 2.0f);
            this.gpe.setBounds(((int)f), v2, v + ((int)f), v1 + v2);
            this.gpe.draw(canvas0);
        }
    }

    private void Wwwww(Canvas canvas0) {
    }

    private void Wwwwww(Canvas canvas0) {
    }

    private void Wwwwwww(Canvas canvas0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwww(RectF rectF0) {
    }

    static PointF Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingObjectARView trackingObjectARView0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingObjectARView trackingObjectARView0) {
    }

    static PointF Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingObjectARView trackingObjectARView0) {
    }

    static PointF Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingObjectARView trackingObjectARView0, PointF pointF0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingObjectARView trackingObjectARView0, int v) {
    }

    static PointF Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingObjectARView trackingObjectARView0) {
    }

    static PointF Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingObjectARView trackingObjectARView0, PointF pointF0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingObjectARView trackingObjectARView0, List list0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingObjectARView trackingObjectARView0, int v) {
        trackingObjectARView0.gpn = v;
        return v;
    }

    static PointF Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingObjectARView trackingObjectARView0, PointF pointF0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingObjectARView trackingObjectARView0, List list0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingObjectARView trackingObjectARView0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewState swappableLayout$ViewState0, int v) {
    }

    private void bDC() {
    }

    private void init() {
    }

    @Override  // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.gpg.onStart();
    }

    @Override  // android.view.View
    protected void onDetachedFromWindow() {
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
    }

    class com.dji.industry.pilot.tracking.TrackingObjectARView.1 {
    }

}

