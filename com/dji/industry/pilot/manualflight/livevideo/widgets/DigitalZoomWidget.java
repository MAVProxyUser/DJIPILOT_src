package com.dji.industry.pilot.manualflight.livevideo.widgets;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatButton;
import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.flightbase.setting.rc.professional.model.CustomRcProFunction;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.camera.SettingsDefinitions.DisplayMode;
import dji.common.camera.SettingsDefinitions.PIPPosition;
import dji.common.camera.SettingsDefinitions.ThermalDigitalZoomFactor;
import dji.common.camera.SettingsDefinitions.ThermalProfile;
import dji.common.camera.SettingsDefinitions.ThermalResolution;
import dji.common.remotecontroller.ProfessionalRC.Event;
import dji.internal.logics.CommonUtil;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;

public class DigitalZoomWidget extends AppCompatButton implements KeyView {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class VisibleDigitalZoomFactor extends Enum {
        public static final enum VisibleDigitalZoomFactor fdq;
        public static final enum VisibleDigitalZoomFactor fdr;
        public static final enum VisibleDigitalZoomFactor fds;
        public static final enum VisibleDigitalZoomFactor fdt;
        private static final VisibleDigitalZoomFactor[] fdu;
        float value;

        static {
        }

        private VisibleDigitalZoomFactor(String s, int v, float f) {
        }

        public static VisibleDigitalZoomFactor find(float f) {
        }

        public static VisibleDigitalZoomFactor valueOf(String s) {
            return (VisibleDigitalZoomFactor)Enum.valueOf(VisibleDigitalZoomFactor.class, s);
        }

        public static VisibleDigitalZoomFactor[] values() {
        }
    }

    protected DisplayMode cKM;
    protected KeyPresenter drg;
    protected DJIKey dvq;
    protected CameraType dwG;
    protected int dwT;
    protected DJIKey fcz;
    private static final String[] fdc;
    private int fdd;
    private static int fde;
    private CameraType fdf;
    private CameraType fdg;
    protected DJIKey fdh;
    protected DJIKey fdi;
    protected DJIKey fdj;
    protected DJIKey fdk;
    protected ThermalProfile fdl;
    protected ThermalDigitalZoomFactor fdm;
    protected VisibleDigitalZoomFactor fdn;
    protected PIPPosition fdo;
    private CompositeDisposable mCompositeDisposable;

    static {
    }

    public DigitalZoomWidget(Context context0) {
    }

    public DigitalZoomWidget(Context context0, AttributeSet attributeSet0) {
    }

    public DigitalZoomWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private ObservableSource Wwwwwwwwwww(int v, Boolean boolean0) throws Exception {
    }

    private ObservableSource Wwwwwwwwwwww(int v, Boolean boolean0) throws Exception {
    }

    private ObservableSource Wwwwwwwwwwwww(int v, Boolean boolean0) throws Exception {
    }

    private Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, float f) {
    }

    private Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraType settingsDefinitions$CameraType0) {
    }

    public void amQ() {
        this.setClickable(true);
        this.setBackgroundResource(0x7F080353);  // drawable:ic_action_btn_bg
        this.setTextSize(0, ((float)this.getResources().getDimensionPixelSize(0x7F0703A0)));  // dimen:dic_text_size_16sp
        this.setTextColor(this.getResources().getColor(0x7F060138));  // color:gdpr_text_dark_gray
        this.setTypeface(null, 1);
        this.setGravity(17);
        this.setTextAlignment(4);
        this.mCompositeDisposable = new CompositeDisposable();
        this.drg = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).UP().UN();
    }

    protected void asD() {
    }

    private boolean atf() {
    }

    public boolean bgF() {
    }

    public void bgG() {
    }

    public void bgH() {
    }

    private boolean bgI() {
    }

    private void bgJ() {
    }

    private void bgK() {
    }

    private void bgL() {
    }

    private void bgM() {
    }

    protected void init() {
        if(this.drg == null) {
            return;
        }
        this.dvq = CameraKey.create("CameraType", this.dwT);
        this.dwG = (CameraType)this.drg.getValue(this.dvq);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dwG);
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dvq, CameraType.class).observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.DigitalZoomWidget.F6BxTyKBq2CU4u_J5ZXjZlQKQes(this)));
    }

    public static void lambda$F6BxTyKBq2CU4u_J5ZXjZlQKQes(DigitalZoomWidget digitalZoomWidget0, CameraType settingsDefinitions$CameraType0) {
    }

    public static ObservableSource lambda$IpaQP8l-PL_vVKrckRikOiksMSc(DigitalZoomWidget digitalZoomWidget0, int v, Boolean boolean0) {
        return digitalZoomWidget0.Wwwwwwwwwwww(v, boolean0);
    }

    public static ObservableSource lambda$lfjjuBRw1yP43JzzufzVuTyErzg(DigitalZoomWidget digitalZoomWidget0, int v, Boolean boolean0) {
    }

    public static ObservableSource lambda$qut09Bxq1mvfhfQlDxVpmlP4vLA(DigitalZoomWidget digitalZoomWidget0, int v, Boolean boolean0) {
    }

    @Override  // android.widget.TextView
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.View
    protected void onDetachedFromWindow() {
    }

    public void onEventProfessionalButton(Event professionalRC$Event0) {
    }

    @Override  // android.view.View
    public boolean performClick() {
    }

    public void setKeyIndex(int v) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
        if(dJIKey0.equals(this.fdk)) {
            if(this.fdl.getResolution() == ThermalResolution.RESOLUTION_640x512 && !CommonUtil.isTP1810Camera(this.dwT)) {
                this.fdd = 4;
                return;
            }
            this.fdd = 3;
            return;
        }
        if(dJIKey0.equals(this.fdh)) {
            this.bgJ();
            return;
        }
        if(dJIKey0.equals(this.fdi)) {
            this.bgK();
            return;
        }
        if(dJIKey0.equals(this.fdj)) {
            if(this.bgI()) {
                this.bgJ();
            }
            else {
                this.bgK();
            }
            this.bgL();
            return;
        }
        if(dJIKey0.equals(this.fcz)) {
            if(this.bgI()) {
                this.bgJ();
            }
            else {
                this.bgK();
            }
            this.bgL();
            return;
        }
        if(dJIKey0.equals(this.dvq)) {
            this.fdg = (CameraType)object0;
            CameraType settingsDefinitions$CameraType0 = this.fdg;
            if(this.fdf != settingsDefinitions$CameraType0) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$CameraType0);
                this.fdf = this.fdg;
            }
        }
    }

    class com.dji.industry.pilot.manualflight.livevideo.widgets.DigitalZoomWidget.1 {
        static final int[] fdp;

        static {
            com.dji.industry.pilot.manualflight.livevideo.widgets.DigitalZoomWidget.1.fdp = new int[CustomRcProFunction.values().length];
            try {
                com.dji.industry.pilot.manualflight.livevideo.widgets.DigitalZoomWidget.1.fdp[CustomRcProFunction.Z30_ZOOM_T.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.manualflight.livevideo.widgets.DigitalZoomWidget.1.fdp[CustomRcProFunction.Z30_ZOOM_W.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

