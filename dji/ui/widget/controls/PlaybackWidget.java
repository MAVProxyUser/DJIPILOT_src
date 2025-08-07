package dji.ui.widget.controls;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.internal.logics.CommonUtil;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;
import dji.keysdk.KeyManager;
import dji.keysdk.MobileNetworkKey;
import dji.keysdk.RemoteControllerKey;
import dji.thirdparty.rx.functions.Action1;
import dji.ui.base.DULButtonWidget;
import dji.ui.internal.Events.CameraModeChangingEvent;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.model.widget.PlaybackWidgetAppearances;
import dji.ui.utils.CameraUtil;

public class PlaybackWidget extends DULButtonWidget {
    public interface OnPlaybackListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraMode arg1);
    }

    static final String TAG;
    private boolean dFf;
    private boolean isRecording;
    private boolean isShootingIntervalPhoto;
    private CameraMode jFg;
    private DJIKey mFE;
    private boolean mYN;
    private DJIKey mZI;
    private boolean mZT;
    private boolean mZV;
    private DJIKey mZq;
    private CameraKey muI;
    private DJIKey myG;
    private DJIKey naP;
    private DJIKey naQ;
    private DJIKey naR;
    private DJIKey naS;
    private boolean naT;
    private boolean naU;
    private boolean naV;
    private boolean naW;
    private boolean naX;
    private PlaybackWidgetAppearances naY;
    private OnPlaybackListener naZ;
    private DJIKey nat;
    private DJIKey nau;
    private DJIKey naw;
    private boolean nax;
    private boolean nay;
    private DJIKey nba;
    private DJIKey nbb;
    private DJIKey nbc;
    private boolean nbd;
    private boolean nbe;
    private boolean nbf;

    public PlaybackWidget(Context context0) {
        this(context0, null, 0);
    }

    public PlaybackWidget(Context context0, AttributeSet attributeSet0) {
    }

    public PlaybackWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.DULFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
        if((this.isRecording) && (CameraUtil.Vl(this.keyIndex))) {
            this.setVisibility(8);
            return;
        }
        this.setVisibility(0);
        this.edC();
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlaybackWidget playbackWidget0) {
        return playbackWidget0.keyIndex;
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlaybackWidget playbackWidget0, boolean z) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
        int v = CommonUtil.getIrLensIndex(this.keyIndex);
        this.muI = CameraKey.create("Mode", this.keyIndex);
        this.Wwwwwwwwwwwwwwwwwww(this.muI);
        this.mFE = CameraKey.create("IsRecording", this.keyIndex);
        this.Wwwwwwwwwwwwwwwwwww(this.mFE);
        this.nat = CameraKey.create("IsShootingPhoto", this.keyIndex);
        this.Wwwwwwwwwwwwwwwwwww(this.nat);
        this.myG = CameraKey.create("IsShootingIntervalPhoto", this.keyIndex);
        this.Wwwwwwwwwwwwwwwwwww(this.myG);
        this.nau = CameraKey.create("IsShootingBurstPhoto", this.keyIndex);
        this.Wwwwwwwwwwwwwwwwwww(this.nau);
        this.naP = CameraKey.create("SDCardIsInserted", this.keyIndex);
        this.Wwwwwwwwwwwwwwwwwww(this.naP);
        this.naQ = CameraKey.create("SDCardIsBusy", this.keyIndex);
        this.Wwwwwwwwwwwwwwwwwww(this.naQ);
        this.naR = CameraKey.create("SDCardIsVerified", this.keyIndex);
        this.Wwwwwwwwwwwwwwwwwww(this.naR);
        this.mZI = CameraKey.create("isInternalStorageSupported");
        this.Wwwwwwwwwwwwwwwwwww(this.mZI);
        this.mZq = CameraKey.create("IsStoringPhoto", this.keyIndex);
        this.Wwwwwwwwwwwwwwwwwww(this.mZq);
        this.naw = CameraKey.create("IsShootPhotoEnabled", this.keyIndex);
        this.Wwwwwwwwwwwwwwwwwww(this.naw);
        this.naS = MobileNetworkKey.createLinkKey("LteLinkState");
        this.Wwwwwwwwwwwwwwwwwww(this.naS);
        this.nba = CameraKey.create("SDCardIsInserted", v);
        this.Wwwwwwwwwwwwwwwwwww(this.nba);
        this.nbc = CameraKey.create("SDCardIsVerified", v);
        this.Wwwwwwwwwwwwwwwwwww(this.nbc);
        this.nbb = CameraKey.create("SDCardIsBusy", v);
        this.Wwwwwwwwwwwwwwwwwww(this.nbb);
        Boolean boolean0 = (Boolean)KeyManager.getInstance().getValue(RemoteControllerKey.create("IsMasterSlaveModeV3Supported"));
        this.naX = boolean0 != null && (boolean0.booleanValue());
    }

    private boolean atf() {
    }

    public void edC() {
        int v = (this.isRecording) || (this.nax) || (this.isShootingIntervalPhoto) || (this.naT) || (this.mYN) || !this.nay || (this.dFf) || (this.mZV) || (this.edG()) ? 0 : 1;
        if(((this.edH()) || (this.mZT)) && this.jFg != CameraMode.PLAYBACK && v != 0) {
            if(this.naZ != null) {
                this.setEnabled(true);
                return;
            }
            this.setEnabled(false);
            return;
        }
        this.setEnabled(false);
    }

    private boolean edG() {
    }

    private boolean edH() {
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public BaseWidgetAppearances getWidgetAppearances() {
        if(this.naY == null) {
            this.naY = new PlaybackWidgetAppearances();
        }
        return this.naY;
    }

    @Override  // dji.ui.base.BaseFrameLayout, dji.ui.base.DULWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.DULFrameLayoutWidget
    public void onAttachedToWindow() {

        class dji.ui.widget.controls.PlaybackWidget.1 implements Action1 {
            final PlaybackWidget nbg;

            dji.ui.widget.controls.PlaybackWidget.1(PlaybackWidget playbackWidget0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraModeChangingEvent events$CameraModeChangingEvent0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.msE.setEnabled(z);
        this.msE.setAlpha((z ? 1.0f : 0.5f));
    }

    public void setOnPlaybackListener(OnPlaybackListener playbackWidget$OnPlaybackListener0) {
    }
}

