package com.dji.industry.pilot.flightbase.checklist.sdcard;

import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.view.View;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.data.repository.object.NullValue;
import com.dji.industry.pilot.domain.model.MultiRcAuthority.MultiRcGimbalStateListener;
import com.dji.industry.pilot.domain.model.MultiRcAuthority;
import com.dji.industry.pilot.flightbase.checklist.BaseCheckListItemLayout;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.keysdk.DJIKey;
import dji.ui.internal.SlidingDialog.OnEventListener;
import dji.ui.internal.SlidingDialog;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;

public class SDCardStatusWidget extends BaseCheckListItemLayout implements KeyView {
    private KeyPresenter drg;
    private boolean duo;
    private DJIKey dvq;
    private DJIKey dwA;
    private DJIKey dwB;
    private DJIKey dwC;
    private DJIKey dwD;
    private DJIKey dwE;
    private CameraMode dwF;
    private CameraType dwG;
    private long dwH;
    private int dwI;
    private boolean dwJ;
    private boolean dwK;
    private boolean dwL;
    private boolean dwM;
    private boolean dwN;
    private boolean dwO;
    private int dwP;
    private String dwQ;
    private SlidingDialog dwR;
    private boolean dwS;
    protected int dwT;
    private int dwU;
    private int dwV;
    private MultiRcGimbalStateListener dwW;
    private CameraType dwX;
    private DJIKey dwq;
    private DJIKey dwr;
    private DJIKey dws;
    private DJIKey dwt;
    private DJIKey dwu;
    private DJIKey dwv;
    private DJIKey dww;
    private DJIKey dwx;
    private DJIKey dwy;
    private DJIKey dwz;
    private CompositeDisposable mCompositeDisposable;

    public SDCardStatusWidget(Context context0) {
        this(context0, null);
    }

    public SDCardStatusWidget(Context context0, AttributeSet attributeSet0) {
    }

    public SDCardStatusWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Illlllllllllllllllllll(Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcAuthority multiRcAuthority0) {
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu().Wwwwwwwwwwwwww(new -..Lambda.eJQQFt_NxyUDbNwugAmg3ghsx_E(this)));
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SDCardStatusWidget sDCardStatusWidget0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SDCardStatusWidget sDCardStatusWidget0, boolean z) {
    }

    private void asD() {
    }

    private void asG() {
    }

    private void asZ() {
    }

    private void ata() {

        class com.dji.industry.pilot.flightbase.checklist.sdcard.SDCardStatusWidget.1 implements OnEventListener {
            final SDCardStatusWidget dwY;

            com.dji.industry.pilot.flightbase.checklist.sdcard.SDCardStatusWidget.1(SDCardStatusWidget sDCardStatusWidget0) {
            }

            @Override  // dji.ui.internal.SlidingDialog$OnEventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, int v) {
            }

            @Override  // dji.ui.internal.SlidingDialog$OnEventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, int v) {
            }

            @Override  // dji.ui.internal.SlidingDialog$OnEventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, boolean z, int v) {
            }
        }

    }

    private void atb() {
    }

    private void atc() {
    }

    protected void atd() {
    }

    protected void ate() {
    }

    private boolean atf() {
    }

    private int getCurrentSDCardLabel() {
    }

    private void init() {
    }

    private void initView() {
        this.mLogoIv.setBackground(this.getResources().getDrawable(0x7F0803E6));  // drawable:ic_checklist_sd
        this.mFormatTv.setVisibility(0);
        this.mFormatTv.setEnabled(true);
        this.mFormatTv.setText("Format");
        this.mTitleTv.setText(AndUtil.iY(0x7F1102D0));  // string:checklist_manual_sd_remaining_title2 "Remaining SD Card Capacity"
    }

    public static void lambda$FoBiGBtyE_M6U_X6pR8tEbucKWU(SDCardStatusWidget sDCardStatusWidget0, Boolean boolean0) {
    }

    public static void lambda$K3ugQZzNYuxqKGB9hq43AGfvuK4(SDCardStatusWidget sDCardStatusWidget0, MultiRcAuthority multiRcAuthority0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.BaseCheckListItemLayout
    public void onAttachedToWindow() {
        KeyPresenter keyPresenter0 = this.drg;
        if(keyPresenter0 != null) {
            keyPresenter0.onStart();
        }
        MultiRcAuthority.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dwW);
        super.onAttachedToWindow();
    }

    public void onClick(View view0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.checklist.BaseCheckListItemLayout
    public void onDetachedFromWindow() {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
        if(!(object0 instanceof NullValue) && dJIKey0 != null) {
            if(dJIKey0.equals(this.dwy)) {
                this.ate();
                return;
            }
            if(dJIKey0.equals(this.dws)) {
                this.ate();
                return;
            }
            if(dJIKey0.equals(this.dwt)) {
                this.ate();
                return;
            }
            if(dJIKey0.equals(this.dwq)) {
                this.atd();
                return;
            }
            if(dJIKey0.equals(this.dwr)) {
                this.dwK = ((Boolean)object0).booleanValue();
                this.atc();
                return;
            }
            if(dJIKey0.equals(this.dvq)) {
                this.atd();
                this.ate();
                return;
            }
            if(dJIKey0.equals(this.dwA)) {
                this.ate();
                return;
            }
            if(dJIKey0.equals(this.dwB)) {
                this.ate();
                return;
            }
            if(dJIKey0.equals(this.dwC)) {
                this.ate();
                return;
            }
            if(dJIKey0.equals(this.dwD)) {
                this.ate();
                return;
            }
            if(dJIKey0.equals(this.dwE)) {
                this.ate();
                return;
            }
            if(dJIKey0.equals(this.dwx)) {
                this.asG();
            }
        }
    }
}

