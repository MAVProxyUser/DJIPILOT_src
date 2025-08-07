package com.dji.industry.pilot.flightbase.flightinfo;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.dji.industry.pandora.utils.ConvertUtil;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.IScreenShotView;
import com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.ScreenShotType;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import dji.common.camera.ResolutionAndFrameRate;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.PhotoAspectRatio;
import dji.common.camera.SettingsDefinitions.PhotoFileFormat;
import dji.common.camera.SettingsDefinitions.VideoFileFormat;
import dji.common.error.DJIError;
import dji.keysdk.DJIKey;
import dji.keysdk.callback.SetCallback;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.disposables.CompositeDisposable;
import java.text.DecimalFormat;

public class FlightInfoPanel extends LinearLayout implements KeyView, View, IScreenShotView {
    private CompositeDisposable cCd;
    private DJIKey drU;
    private boolean drV;
    private KeyPresenter drg;
    private boolean dtA;
    private CameraMode dwF;
    private DJIKey dwy;
    private String dyA;
    private String[] dyB;
    private String[] dyC;
    private String[] dyD;
    private String[] dyE;
    private boolean dyF;
    Presenter dyG;
    private PhotoFileFormat dyH;
    private PhotoAspectRatio dyI;
    private VideoFileFormat dyJ;
    private ResolutionAndFrameRate dyK;
    private DJIKey dyL;
    private DJIKey dyM;
    private DJIKey dyN;
    private DJIKey dyO;
    private DJIKey dyP;
    private DJIKey dyQ;
    private DJIKey dyR;
    private static DecimalFormat dys;
    private float dyt;
    private float dyu;
    private float dyv;
    private float dyw;
    private int dyx;
    private int dyy;
    private String dyz;
    private float mDistance;
    TextView mFormat;
    RelativeLayout mFormatRl;
    TextView mOsdDistance;
    TextView mOsdHeight;
    TextView mOsdHs;
    TextView mOsdMediaFormatTv;
    TextView mOsdMediaScaleTv;
    TextView mOsdVs;
    TextView mOsdYawDegreeTitleTv;
    TextView mOsdYawDegreeValueTv;
    TextView mScale;
    RelativeLayout mScaleRl;
    ImageView mSpeedDirectionIv;

    static {
    }

    public FlightInfoPanel(Context context0) {
    }

    public FlightInfoPanel(Context context0, AttributeSet attributeSet0) {
    }

    public FlightInfoPanel(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.flightinfo.FlightInfoContract$View
    public void Ll(float f) {
    }

    @Override  // com.dji.industry.pilot.flightbase.flightinfo.FlightInfoContract$View
    public void Lll(float f) {
    }

    @Override  // com.dji.industry.pilot.flightbase.flightinfo.FlightInfoContract$View
    public void Llll(float f) {
    }

    @Override  // com.dji.industry.pilot.flightbase.flightinfo.FlightInfoContract$View
    public void Uuuuuuuuuuuu(float f) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightInfoPanel flightInfoPanel0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ScreenShotType screenShotType0, SingleEmitter singleEmitter0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.manualflight.livevideo.widgets.screenshot.IScreenShotView
    public Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ScreenShotType screenShotType0) {
        return Single.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.FlightInfoPanel.xfBF6X3NZxfY3H2E0cNiu5VyS_E(this, screenShotType0));
    }

    private void atD() {
    }

    private void atE() {
    }

    private void atF() {

        class com.dji.industry.pilot.flightbase.flightinfo.FlightInfoPanel.1 implements SetCallback {
            final FlightInfoPanel dyS;

            com.dji.industry.pilot.flightbase.flightinfo.FlightInfoPanel.1(FlightInfoPanel flightInfoPanel0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
            }
        }

    }

    private void atG() {
    }

    private void atH() {
    }

    private void atI() {
    }

    private void atJ() {
    }

    private void atK() {
    }

    private void init() {
    }

    private void initializeInjector() {
    }

    public static void lambda$xfBF6X3NZxfY3H2E0cNiu5VyS_E(FlightInfoPanel flightInfoPanel0, ScreenShotType screenShotType0, SingleEmitter singleEmitter0) {
    }

    private void nh(int v) {
        if(v != this.dyy) {
            this.dyy = v;
            this.mOsdYawDegreeTitleTv.setText(this.ni(this.dyy));
            this.mOsdYawDegreeValueTv.setText(String.format("%03d", ((int)this.dyy)) + "°");
        }
    }

    private String ni(int v) {
        if(v >= 23 && v <= 67) {
            return "NE";
        }
        if(v >= 68 && v <= 0x70) {
            return "E";
        }
        if(v >= 0x71 && v <= 0x9D) {
            return "SE";
        }
        if(v >= 0x9E && v <= 202) {
            return "S";
        }
        if(v >= 203 && v <= 0xF7) {
            return "SW";
        }
        if(v >= 0xF8 && v <= 292) {
            return "W";
        }
        return v < 293 || v > 337 ? "N" : "NW";
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    public void onDetachedFromWindow() {
    }

    @Subscribe(tags = {@Tag("tag_on_unit_changed")}, thread = EventThread.MAIN_THREAD)
    public void onEventUnitChanged(Integer integer0) {
        this.dyF = true;
        this.atD();
        this.Llll(this.mDistance);
        this.Lll(this.dyt);
        this.Ll(this.dyu);
        this.Uuuuuuuuuuuu(this.dyv);
        this.dyF = false;
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
        if(dJIKey0.equals(this.dyL)) {
            this.dyH = (PhotoFileFormat)object0;
            return;
        }
        if(dJIKey0.equals(this.dyM)) {
            this.dyI = (PhotoAspectRatio)object0;
            return;
        }
        if(dJIKey0.equals(this.dyN)) {
            this.dyJ = (VideoFileFormat)object0;
            return;
        }
        if(dJIKey0.equals(this.dyO)) {
            this.dyK = (ResolutionAndFrameRate)object0;
            return;
        }
        if(dJIKey0.equals(this.dwy)) {
            this.dwF = (CameraMode)object0;
            return;
        }
        if(dJIKey0.equals(this.dyQ)) {
            if(ConvertUtil.O0000000000(object0).booleanValue()) {
                this.atF();
                return;
            }
        }
        else if(dJIKey0.equals(this.drU)) {
            this.drV = ((Boolean)object0).booleanValue();
        }
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

