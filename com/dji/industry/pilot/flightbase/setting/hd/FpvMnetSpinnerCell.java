package com.dji.industry.pilot.flightbase.setting.hd;

import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell.OnItemSelectedListener;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.data.utils.SharedPreferencesUtil;
import com.dji.industry.pilot.domain.model.MultiRcAuthority.MultiRcOnlineRcsCountListener;
import com.dji.industry.pilot.domain.model.MultiRcAuthority;
import dji.common.remotecontroller.RCMode;
import dji.internal.mobilenetwork.MobileNetworkLinkType;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;

public class FpvMnetSpinnerCell extends SpinnerCell implements OnItemSelectedListener, KeyView, MultiRcOnlineRcsCountListener {
    public interface OnNetworkLinkTypeListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MobileNetworkLinkType arg1);
    }

    private MobileNetworkLinkType dXQ;
    private DJIKey dXR;
    private DJIKey dXS;
    private boolean dXT;
    private DJIKey dXU;
    private Presenter dXV;
    private OnNetworkLinkTypeListener dXW;
    private boolean dXX;
    private KeyPresenter drg;
    private DJIKey dtv;
    protected CompositeDisposable mCompositeDisposable;

    public FpvMnetSpinnerCell(Context context0) {
    }

    public FpvMnetSpinnerCell(Context context0, AttributeSet attributeSet0) {
    }

    public FpvMnetSpinnerCell(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.dXX = true;
        this.init();
    }

    private void Wwwwwwwwwwwww(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MobileNetworkLinkType mobileNetworkLinkType0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MobileNetworkLinkType mobileNetworkLinkType0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompoundButton compoundButton0, boolean z) {
        SharedPreferencesUtil.putBoolean("pref_key_4g_alert_message", ((boolean)(((int)z) ^ 1)), true);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MobileNetworkLinkType mobileNetworkLinkType0) {
        this.setOnItemSelectedListener(null);
        this.iL(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mobileNetworkLinkType0));
        this.setOnItemSelectedListener(this);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mobileNetworkLinkType0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MobileNetworkLinkType mobileNetworkLinkType0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MobileNetworkLinkType mobileNetworkLinkType0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        this.setMobileNetworkLink(mobileNetworkLinkType0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MobileNetworkLinkType mobileNetworkLinkType0, Boolean boolean0) throws Exception {
    }

    private void aFH() {
    }

    private void aFI() {
        int v = 0;
        int v1 = !this.dXV.aFV() || !this.dXT ? 0 : 1;
        View view0 = (View)this.getParent();
        if(v1 == 0) {
            v = 8;
        }
        view0.setVisibility(v);
    }

    private void aFJ() {
    }

    private void asD() {
    }

    private void ey(boolean z) {
        TextView textView0 = (TextView)((View)this.getParent()).findViewById(0x7F0A0D03);  // id:setting_menu_hd_4g_tag_des
        if(textView0 != null) {
            textView0.setText((z ? 0x7F1118F2 : 0x7F1118FE));  // string:setting_menu_hd_4g_mobile_info_des "LTE Dual Link supports longer range image 
                                                               // transmission via only one channel.\nUsing LTE Dual Link as a backup channel is recommended. 
                                                               // When OcuSync signal is weak, image transmission automatically switches to LTE Dual 
                                                               // Link."
        }
    }

    private List ez(boolean z) {
    }

    private void init() {
    }

    public static void lambda$-wMGSMfSkHZE_mPIX2_XMZ11s3c(FpvMnetSpinnerCell fpvMnetSpinnerCell0, DialogInterface dialogInterface0) {
    }

    public static void lambda$00LMAYCPY9ypAiTRcbCyF5l2WVI(FpvMnetSpinnerCell fpvMnetSpinnerCell0, MobileNetworkLinkType mobileNetworkLinkType0, Boolean boolean0) {
    }

    public static void lambda$3AHZ-HNgS_KXGolZFfpdKJHvsss(FpvMnetSpinnerCell fpvMnetSpinnerCell0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        fpvMnetSpinnerCell0.Wwwwwwwwwwwww(materialDialog0, dialogAction0);
    }

    public static void lambda$4VBm5BzOj60SloDkpXFYCuW7LmA(CompoundButton compoundButton0, boolean z) {
    }

    public static void lambda$7GIwUaZEVloMHS453o6CBsbr-iA(FpvMnetSpinnerCell fpvMnetSpinnerCell0, MobileNetworkLinkType mobileNetworkLinkType0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$ubaW377EYpXx4CwBaD_yGNLrdME(FpvMnetSpinnerCell fpvMnetSpinnerCell0) {
        fpvMnetSpinnerCell0.aFJ();
    }

    @Override  // com.dji.industry.pilot.domain.model.MultiRcAuthority$MultiRcOnlineRcsCountListener
    public void mo(int v) {
    }

    @Override  // android.view.ViewGroup
    public void onDetachedFromWindow() {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SpinnerCell$OnItemSelectedListener
    public void onItemSelected(SpinnerCell spinnerCell0, int v, int v1, String s) {
        MobileNetworkLinkType mobileNetworkLinkType0 = this.oy(v1);
        if(this.dXQ == mobileNetworkLinkType0) {
            return;
        }
        if(this.dXV != null && (this.dXV.aFV())) {
            if(((RCMode)this.drg.getValue(this.dtv)) == RCMode.CHANNEL_B) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dXQ);
                ToastBox.iT(0x7F1118FE);  // string:setting_menu_not_support_lte_multi_rcs "In dual control mode or current RC 
                                          // set as secondary controller. LTE Dual Link unavailable"
                return;
            }
            if(MultiRcAuthority.getInstance().aqf() > 1) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dXQ);
                ToastBox.iT(0x7F1118FE);  // string:setting_menu_not_support_lte_multi_rcs "In dual control mode or current RC 
                                          // set as secondary controller. LTE Dual Link unavailable"
                return;
            }
            if((SharedPreferencesUtil.getBoolean("pref_key_4g_alert_message", true, true)) && (mobileNetworkLinkType0 == MobileNetworkLinkType.LINK_AUTO || mobileNetworkLinkType0 == MobileNetworkLinkType.LINK_LTE)) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mobileNetworkLinkType0);
                return;
            }
            this.setMobileNetworkLink(mobileNetworkLinkType0);
        }
    }

    private MobileNetworkLinkType oy(int v) {
    }

    private void setMobileNetworkLink(MobileNetworkLinkType mobileNetworkLinkType0) {
    }

    public void setNetworkLinkTypeListener(OnNetworkLinkTypeListener fpvMnetSpinnerCell$OnNetworkLinkTypeListener0) {
    }

    public void setPresenter(Presenter hDMenuContract$Presenter0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.flightbase.setting.hd.FpvMnetSpinnerCell.1 {
        static final int[] dXY;

        static {
        }
    }

}

