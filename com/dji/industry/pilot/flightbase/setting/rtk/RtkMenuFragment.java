package com.dji.industry.pilot.flightbase.setting.rtk;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.uikit.materialdialogs.internal.MDButton;
import com.dji.industry.pandora.uikit.widget.PasswordView.PasswordListener;
import com.dji.industry.pandora.uikit.widget.PasswordView;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.flightbase.setting.MenuFragment;
import com.dji.industry.pilot.flightbase.setting.center.MenuSettingManager;
import dji.keysdk.DJIKey;

public class RtkMenuFragment extends MenuFragment implements KeyView {
    private static final String TAG;
    private View cX;
    private KeyPresenter drg;
    private DJIKey duy;
    private DJIKey eqA;
    private boolean eqB;
    private SimpleDialog eqC;
    private PasswordView eqD;
    private View eqE;
    private View eqF;
    private TextView eqG;
    private MDButton eqH;
    public static final String eqy;
    private DJIKey eqz;

    private void Cccccc(Boolean boolean0) throws Exception {
    }

    private void Kkkkkkkkkkkkkkkkkkk(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        if(!this.eqB) {
            materialDialog0.dismiss();
            return;
        }
        this.aLK();
    }

    private void Kkkkkkkkkkkkkkkkkkkk(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void O00(Throwable throwable0) throws Exception {
    }

    static PasswordView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkMenuFragment rtkMenuFragment0) {
    }

    private void aLF() {
    }

    private void aLG() {
    }

    private void aLH() {

        class com.dji.industry.pilot.flightbase.setting.rtk.RtkMenuFragment.1 implements PasswordListener {
            final RtkMenuFragment eqI;

            com.dji.industry.pilot.flightbase.setting.rtk.RtkMenuFragment.1(RtkMenuFragment rtkMenuFragment0) {
            }

            @Override  // com.dji.industry.pandora.uikit.widget.PasswordView$PasswordListener
            public void Td() {
            }

            @Override  // com.dji.industry.pandora.uikit.widget.PasswordView$PasswordListener
            public void Wwwwwwwwwwwwwwwwwwww(String s, boolean z) {
            }

            @Override  // com.dji.industry.pandora.uikit.widget.PasswordView$PasswordListener
            public void dd(String s) {
                this.eqI.fI(false);
            }
        }

    }

    private void aLI() {
    }

    private void aLJ() {
    }

    private void aLK() {
    }

    private void aq(View view0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public String azL() {
    }

    private void fH(boolean z) {
    }

    private void fI(boolean z) {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    public static void lambda$3gkXNIcYCrOJrH7HAJl6KGQ3W40(RtkMenuFragment rtkMenuFragment0, Throwable throwable0) {
    }

    public static void lambda$OL0iM6gSe8LkjDizLvQ3u7uMtRs(RtkMenuFragment rtkMenuFragment0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        rtkMenuFragment0.Kkkkkkkkkkkkkkkkkkkk(materialDialog0, dialogAction0);
    }

    public static void lambda$QYzESJAUzs9b_1f_t8G1uf5oxA0(RtkMenuFragment rtkMenuFragment0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        rtkMenuFragment0.Kkkkkkkkkkkkkkkkkkk(materialDialog0, dialogAction0);
    }

    public static void lambda$QjkVxO2BRFvsshvG6Z170NG7Ej4(RtkMenuFragment rtkMenuFragment0, Boolean boolean0) {
        rtkMenuFragment0.Cccccc(boolean0);
    }

    public static void lambda$i02iXDSn_JKVFmy21U-RmFa0iKM(RtkMenuFragment rtkMenuFragment0, View view0) {
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public void onDestroyView() {
    }

    public void onRTKClick(View view0) {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onViewCreated(View view0, Bundle bundle0) {
        super.onViewCreated(view0, bundle0);
        MenuSettingManager.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwww(this, true);
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

