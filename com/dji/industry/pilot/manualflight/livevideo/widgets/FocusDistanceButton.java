package com.dji.industry.pilot.manualflight.livevideo.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.common.event.SimpleEvent;
import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract.Presenter;
import com.hwangjr.rxbus.RxBus;
import dji.common.camera.ResolutionAndFrameRate;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.camera.SettingsDefinitions.DisplayMode;
import dji.common.camera.SettingsDefinitions.HybridZoomSpec;
import dji.common.camera.SettingsDefinitions.ShootPhotoMode;
import dji.common.camera.SettingsDefinitions.VideoResolution;
import dji.common.error.DJIError;
import dji.internal.logics.CommonUtil;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;
import dji.keysdk.KeyManager;
import dji.keysdk.callback.SetCallback;
import dji.log.DJILog;

public class FocusDistanceButton extends AppCompatTextView implements View.OnClickListener, KeyView {
    private static final String TAG;
    private DisplayMode cKM;
    private KeyPresenter drg;
    private DJIKey dvq;
    private CameraMode dwF;
    private CameraType dwG;
    private int dwT;
    private DJIKey dwy;
    private Presenter eWD;
    private DJIKey faQ;
    private DJIKey faS;
    private DJIKey faT;
    private ShootPhotoMode fba;
    private boolean fbg;
    private int fcZ;
    private DJIKey fcz;
    private DJIKey fdF;
    private DJIKey fdG;
    private DJIKey fdH;
    private int fdI;
    private int fdJ;
    private boolean fdK;
    private boolean fdL;
    private ResolutionAndFrameRate fdM;
    private int mMaxSize;

    static {
        FocusDistanceButton.TAG = "FocusDistanceButton";
    }

    public FocusDistanceButton(Context context0) {
    }

    public FocusDistanceButton(Context context0, AttributeSet attributeSet0) {
    }

    public FocusDistanceButton(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Illllllllllll(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        if(KeyManager.getInstance() != null) {
            KeyManager keyManager0 = KeyManager.getInstance();
            DJIKey dJIKey0 = this.faS;
            com.dji.industry.pilot.manualflight.livevideo.widgets.FocusDistanceButton.1 focusDistanceButton$10 = new SetCallback() {
                final FocusDistanceButton fdN;

                private void bgr() {
                }

                public static void lambda$P90l1YPXCOsHOPptbMiTL5xwE_Q(com.dji.industry.pilot.manualflight.livevideo.widgets.FocusDistanceButton.1 focusDistanceButton$10) {
                    focusDistanceButton$10.bgr();
                }

                @Override  // dji.keysdk.callback.SetCallback
                public void onFailure(DJIError dJIError0) {
                    DJILog.d(FocusDistanceButton.access$000(), "set shootPhotoMode failure " + dJIError0.toString(), new Object[0]);
                }

                @Override  // dji.keysdk.callback.SetCallback
                public void onSuccess() {
                }
            };
            keyManager0.setValue(dJIKey0, ShootPhotoMode.SINGLE, focusDistanceButton$10);
        }
    }

    private void Illlllllllllll(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        if(KeyManager.getInstance() != null) {
            ResolutionAndFrameRate resolutionAndFrameRate0 = new ResolutionAndFrameRate(VideoResolution.RESOLUTION_1920x1080, this.fdM.getFrameRate());
            KeyManager.getInstance().setValue(this.faT, resolutionAndFrameRate0, new SetCallback() {
                final FocusDistanceButton fdN;

                private void bgr() {
                }

                public static void lambda$75s4kjyytauezpXg-x2QYB3MqRA(com.dji.industry.pilot.manualflight.livevideo.widgets.FocusDistanceButton.2 focusDistanceButton$20) {
                }

                @Override  // dji.keysdk.callback.SetCallback
                public void onFailure(DJIError dJIError0) {
                }

                @Override  // dji.keysdk.callback.SetCallback
                public void onSuccess() {
                }
            });
        }
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FocusDistanceButton focusDistanceButton0) {
        return focusDistanceButton0.dwT;
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FocusDistanceButton focusDistanceButton0) {
        return focusDistanceButton0.fdK;
    }

    private void aHF() {
        if(this.fdK) {
            this.setTextColor(AndUtil.jb(0x7F060136));  // color:gdpr_text_blue
            return;
        }
        this.setTextColor(AndUtil.jb(0x7F060138));  // color:gdpr_text_dark_gray
    }

    static String access$000() {
        return FocusDistanceButton.TAG;
    }

    private void asD() {
        KeyPresenter keyPresenter0 = this.drg;
        if(keyPresenter0 != null) {
            keyPresenter0.onStop();
        }
        this.drg = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).UP().UN();
        this.fdF = CameraKey.createLensKey("HybridZoomSpec", this.dwT, CommonUtil.getZoomLensIndex(this.dwT));
        this.dvq = CameraKey.create("CameraType", this.dwT);
        this.fdG = CameraKey.createLensKey("HybridZoomFocalLength", this.dwT, CommonUtil.getZoomLensIndex(this.dwT));
        this.faQ = CameraKey.createLensKey("IsHybridZoomSupported", this.dwT, CommonUtil.getZoomLensIndex(this.dwT));
        this.dwy = CameraKey.create("Mode", CommonUtil.getZoomLensIndex(this.dwT));
        this.faS = CameraKey.create("ShootPhotoMode", CommonUtil.getZoomLensIndex(this.dwT));
        this.fcz = CameraKey.createLensKey("DisplayModeForXT2", this.dwT, CommonUtil.getIrLensIndex(this.dwT));
        this.faT = CameraKey.createLensKey("ResolutionFrameRate", this.dwT, CommonUtil.getCurrentLensIndex(this.dwT));
        this.fdH = CameraKey.createLensKey("IsContinuousDigitalZoom", this.dwT, CommonUtil.getZoomLensIndex(this.dwT));
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fdF);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dvq);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fdG);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.faQ);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dwy);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.faS);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fcz);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.faT);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fdH);
        this.drg.onStart();
    }

    private void initView() {
    }

    public static void lambda$6WNuQZcgOroisvGeadL7cBmN-P8(FocusDistanceButton focusDistanceButton0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$HY129VD9CALp995CXBR2PBjabLM(FocusDistanceButton focusDistanceButton0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    @Override  // android.widget.TextView
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        RxBus.aWN().register(this);
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // android.view.View
    protected void onDetachedFromWindow() {
        KeyPresenter keyPresenter0 = this.drg;
        if(keyPresenter0 != null) {
            keyPresenter0.onStop();
        }
        RxBus.aWN().unregister(this);
        super.onDetachedFromWindow();
    }

    public void onEventSetVisible(SimpleEvent simpleEvent0) {
    }

    public void setPresenter(Presenter liveVideoContract$Presenter0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
        if(dJIKey0.equals(this.dvq)) {
            this.dwG = (CameraType)object0;
            return;
        }
        if(dJIKey0.equals(this.fdF)) {
            this.mMaxSize = ((HybridZoomSpec)object0).getMaxHybridFocalLength();
            this.fdJ = ((HybridZoomSpec)object0).getMinHybridFocalLength();
            return;
        }
        if(dJIKey0.equals(this.fdG)) {
            this.fdI = (int)(((Integer)object0));
            return;
        }
        if(dJIKey0.equals(this.faQ)) {
            this.fbg = ((Boolean)object0).booleanValue();
            return;
        }
        if(dJIKey0.equals(this.dwy)) {
            this.dwF = (CameraMode)object0;
            return;
        }
        if(dJIKey0.equals(this.faS)) {
            this.fba = (ShootPhotoMode)object0;
            return;
        }
        if(dJIKey0.equals(this.fcz)) {
            this.cKM = (DisplayMode)object0;
            return;
        }
        if(dJIKey0.equals(this.faT)) {
            this.fdM = (ResolutionAndFrameRate)object0;
            return;
        }
        if(dJIKey0.equals(this.fdH)) {
            this.fdL = ((Boolean)object0).booleanValue();
        }
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

