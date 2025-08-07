package com.dji.industry.pilot.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.hwangjr.rxbus.RxBus;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.camera.SettingsDefinitions.StorageLocation;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;

public class EMMCStateWidget extends FrameLayout implements KeyView {
    private KeyPresenter drg;
    private DJIKey dug;
    private DJIKey duh;
    private DJIKey dvq;
    private CameraMode dwF;
    private long dwH;
    private int dwI;
    private boolean dwM;
    private boolean dwO;
    private int dwP;
    private CameraType dwX;
    private DJIKey dwy;
    protected CameraIndex dzq;
    private DJIKey eYp;
    private boolean fbH;
    private DJIKey gHl;
    private DJIKey gHm;
    private DJIKey gHn;
    private DJIKey gHo;
    private DJIKey gHp;
    private DJIKey gHq;
    private Disposable gHr;
    private StorageLocation gcg;
    protected CompositeDisposable mCompositeDisposable;
    TextView mEMMCTv;

    public EMMCStateWidget(Context context0) {
    }

    public EMMCStateWidget(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public EMMCStateWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwww(CameraType settingsDefinitions$CameraType0) throws Exception {
    }

    protected void asD() {
    }

    protected void atd() {
        if(this.gcg == StorageLocation.INTERNAL_STORAGE) {
            this.setVisibility(0);
            return;
        }
        this.setVisibility(8);
    }

    protected void bPp() {
    }

    private void bPq() {
    }

    protected boolean bPr() {
    }

    private void dg(Boolean boolean0) throws Exception {
        this.fbH = false;
        this.mEMMCTv.setTextColor((this.dwP >= 200 ? this.getResources().getColor(0x7F060195) : this.getResources().getColor(0x7F0602D4)));  // color:manual_osd_text_white
    }

    public static void lambda$0CtOi16wwljVoWTW24K_2ok_8L4(EMMCStateWidget eMMCStateWidget0, Boolean boolean0) {
        eMMCStateWidget0.dg(boolean0);
    }

    public static void lambda$sH23DEtjq4YqFNAxzp1v8XBrnrQ(EMMCStateWidget eMMCStateWidget0, CameraType settingsDefinitions$CameraType0) {
    }

    private void lu(boolean z) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
        if(this.mCompositeDisposable != null && !this.mCompositeDisposable.isDisposed()) {
            this.mCompositeDisposable.dispose();
            this.mCompositeDisposable = null;
        }
        KeyPresenter keyPresenter0 = this.drg;
        if(keyPresenter0 != null) {
            keyPresenter0.onStop();
        }
        RxBus.aWN().unregister(this);
        super.onDetachedFromWindow();
    }

    public void onMainCameraIndexChanged(CameraIndex cameraIndex0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

