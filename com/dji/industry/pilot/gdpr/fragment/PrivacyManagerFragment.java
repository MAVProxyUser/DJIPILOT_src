package com.dji.industry.pilot.gdpr.fragment;

import android.os.Bundle;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.dji.dynamic_assets.DynamicAssetsHelper;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pilot.gdpr.view.PrivacyAuthDialog;
import com.dji.industry.pilot.gdpr.view.PrivacyAuthItemView;
import com.dji.industry.pilot.subsamplingimage.SubSamplingImageActivity;
import java.util.List;

public class PrivacyManagerFragment extends PrivacyBaseFragment {
    public interface onApproximateLocationSwitchListener {
        void onValueChange(boolean arg1);
    }

    private List eDO;
    private PrivacyAuthItemView eDP;
    private PrivacyAuthItemView eDQ;
    private boolean eDR;
    private onApproximateLocationSwitchListener eDS;
    private PrivacyAuthDialog eDT;
    ImageView mAuthHeadImg;
    LinearLayout mAuthHeadLayout;
    TextView mAuthHeadTipsTv;
    LinearLayout mContentLayout;

    public PrivacyManagerFragment() {
        this.eDR = false;
    }

    private void IN() {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrivacyAuthItemView privacyAuthItemView0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrivacyAuthItemView privacyAuthItemView0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrivacyAuthItemView privacyAuthItemView0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrivacyAuthItemView privacyAuthItemView0, boolean z) {
        if(z) {
            this.gv(true);
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(privacyAuthItemView0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(onApproximateLocationSwitchListener privacyManagerFragment$onApproximateLocationSwitchListener0) {
        this.eDS = privacyManagerFragment$onApproximateLocationSwitchListener0;
    }

    @Override  // com.dji.industry.pilot.gdpr.fragment.PrivacyBaseFragment
    protected int aRe() {
    }

    public void aRf() {
        if(this.eDO != null && this.eDO.size() > 0) {
            for(Object object0: this.eDO) {
                ((PrivacyAuthItemView)object0).gF(false);
                ((PrivacyAuthItemView)object0).setSwitchEnable(false);
            }
        }
    }

    private ClickableSpan aRg() {
        return new ClickableSpan() {
            final PrivacyManagerFragment eDU;

            {
                PrivacyManagerFragment.this = privacyManagerFragment0;
                super();
            }

            @Override  // android.text.style.ClickableSpan
            public void onClick(View view0) {
                SubSamplingImageActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrivacyManagerFragment.this.getContext(), DynamicAssetsHelper.Pm() + "images/civil_aviation_administration.jpg", 0x7F110BE2);  // string:gdpr_device_utmiss_href "Regulations on Real-time Flight Data for Light and 
                                                                                                                                                                                                          // Small Civilian UAVs"
            }

            @Override  // android.text.style.ClickableSpan
            public void updateDrawState(TextPaint textPaint0) {
                textPaint0.setUnderlineText(false);
            }
        };
    }

    private void av(View view0) {
    }

    private static void gA(boolean z) {
    }

    public void gt(boolean z) {
    }

    public void gu(boolean z) {
    }

    private void gv(boolean z) {
    }

    private static void gw(boolean z) {
    }

    private void gx(boolean z) {
    }

    private static void gy(boolean z) {
    }

    private static void gz(boolean z) {
    }

    public static void lambda$1IF2Izq2P2KNTNi710R52eQtzKQ(boolean z) {
    }

    public static void lambda$3Ja9qxHn27IWwNRTeLrF1jBnvAM(boolean z) {
    }

    public static void lambda$Af3VehTymJicrXdy1Zzt27SXvjU(boolean z) {
        PrivacyManagerFragment.gw(z);
    }

    public static void lambda$INu69iN-QzRb5ITJs0HWg-I_NL4(boolean z) {
    }

    public static void lambda$ZJ8aMKNGao_SjIxjnSsPNBjvxjk(PrivacyManagerFragment privacyManagerFragment0, View view0) {
        privacyManagerFragment0.av(view0);
    }

    public static void lambda$cbbhXJ_dTF-MpipMy0-gTHjtr30(PrivacyAuthItemView privacyAuthItemView0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$dX8QzSeG-pAerQMzh8IJSlSR2js(PrivacyManagerFragment privacyManagerFragment0, PrivacyAuthItemView privacyAuthItemView0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$x85su5ftFixow039OTnDb9zmDyY(PrivacyManagerFragment privacyManagerFragment0, boolean z) {
    }

    public static void lambda$ye_VMVlsdDLpWOaz7GoIkzfSn8w(PrivacyManagerFragment privacyManagerFragment0, PrivacyAuthItemView privacyAuthItemView0, boolean z) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.gdpr.fragment.PrivacyBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override  // com.dji.industry.pilot.gdpr.fragment.PrivacyBaseFragment
    public void onDestroyView() {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onStart() {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onStop() {
    }
}

