package com.dji.industry.pilot.manualflight.livevideo.widgets.thermal;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.widget.TextView;
import butterknife.OnClick;
import com.dji.industry.pandora.uikit.dialog.BasePopupWindow;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.manualflight.livevideo.LiveVideoContract.Presenter;
import com.dji.industry.pilot.view.VSeekbar;
import dji.common.camera.SettingsDefinitions.DisplayMode;
import dji.internal.logics.CommonUtil;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;
import dji.publics.widget.DJIVSeekBar.OnVSBChangeListener;
import dji.publics.widget.DJIVSeekBar;
import java.lang.ref.WeakReference;

public class DisplayModeSelectionPopupWindow2 extends BasePopupWindow implements KeyView {
    static class StaticHandler extends Handler {
        WeakReference fsv;

        public StaticHandler(DisplayModeSelectionPopupWindow2 displayModeSelectionPopupWindow20) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    private DisplayMode cKM;
    private int cmN;
    private KeyPresenter drg;
    private int dwT;
    private Presenter eWD;
    private DJIKey fcz;
    private static final int fsi;
    private static final int fsj;
    private static final int fsk;
    private static final int fsl;
    private static final int fsm;
    private DJIKey fsn;
    private Drawable fso;
    private Drawable fsp;
    private int fsq;
    private int fsr;
    private StaticHandler fss;
    private boolean fst;
    View mIrLine;
    TextView mIrTv;
    VSeekbar mVSeekBar;
    View mVisibleLine;
    TextView mVisibleTv;

    public DisplayModeSelectionPopupWindow2(Context context0, Presenter liveVideoContract$Presenter0) {

        class com.dji.industry.pilot.manualflight.livevideo.widgets.thermal.DisplayModeSelectionPopupWindow2.1 implements OnVSBChangeListener {
            final DisplayModeSelectionPopupWindow2 fsu;

            com.dji.industry.pilot.manualflight.livevideo.widgets.thermal.DisplayModeSelectionPopupWindow2.1(DisplayModeSelectionPopupWindow2 displayModeSelectionPopupWindow20) {
            }

            @Override  // dji.publics.widget.DJIVSeekBar$OnVSBChangeListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVSeekBar dJIVSeekBar0) {
            }

            @Override  // dji.publics.widget.DJIVSeekBar$OnVSBChangeListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVSeekBar dJIVSeekBar0) {
            }

            @Override  // dji.publics.widget.DJIVSeekBar$OnVSBChangeListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVSeekBar dJIVSeekBar0, int v, boolean z) {
            }
        }

    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BasePopupWindow
    public void QI() {
        super.QI();
        Presenter liveVideoContract$Presenter0 = this.eWD;
        if(liveVideoContract$Presenter0 != null) {
            this.dwT = liveVideoContract$Presenter0.getCameraIndex().value();
        }
        int v = CommonUtil.getIrLensIndex(this.dwT);
        this.fcz = CameraKey.createLensKey("DisplayModeForXT2", this.dwT, v);
        this.fsn = CameraKey.createLensKey("BlendingLevel", this.dwT, v);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fcz);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fsn);
        this.drg.onStart();
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DisplayModeSelectionPopupWindow2 displayModeSelectionPopupWindow20) {
        return displayModeSelectionPopupWindow20.cmN;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DisplayModeSelectionPopupWindow2 displayModeSelectionPopupWindow20) {
        displayModeSelectionPopupWindow20.bjz();
    }

    static StaticHandler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DisplayModeSelectionPopupWindow2 displayModeSelectionPopupWindow20) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DisplayMode settingsDefinitions$DisplayMode0, Throwable throwable0) throws Exception {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DisplayModeSelectionPopupWindow2 displayModeSelectionPopupWindow20, boolean z) {
    }

    private void aEz() {
    }

    private void bjz() {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BasePopupWindow
    public void dismiss() {
    }

    public static void lambda$VeNZ41uTAVZr6F47fuzWKTaJ-84(DisplayModeSelectionPopupWindow2 displayModeSelectionPopupWindow20, DisplayMode settingsDefinitions$DisplayMode0, Throwable throwable0) {
    }

    @OnClick({0x7F0A0A60, 0x7F0A0A58, 0x7F0A08BD})  // id:popup_display_mode_visible
    public void onClick(View view0) {
        switch(view0.getId()) {
            case 0x7F0A08BD: {  // id:msx_level_container
                this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fcz, DisplayMode.MSX).subscribe();
                return;
            }
            case 0x7F0A0A58: {  // id:popup_display_mode_ir
                this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fcz, DisplayMode.THERMAL_ONLY).subscribe();
                return;
            }
            case 0x7F0A0A60: {  // id:popup_display_mode_visible
                this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fcz, DisplayMode.VISUAL_ONLY).subscribe();
                return;
            }
            default: {
                return;
            }
        }
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

