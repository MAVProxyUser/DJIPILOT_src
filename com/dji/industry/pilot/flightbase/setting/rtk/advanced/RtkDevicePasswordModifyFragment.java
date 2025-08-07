package com.dji.industry.pilot.flightbase.setting.rtk.advanced;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.uikit.widget.PasswordView.PasswordListener;
import com.dji.industry.pandora.uikit.widget.PasswordView;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.flightbase.setting.MenuFragment;
import dji.keysdk.DJIKey;

public class RtkDevicePasswordModifyFragment extends MenuFragment implements KeyView {
    static final boolean $assertionsDisabled;
    private View cX;
    private TextView cfF;
    private KeyPresenter drg;
    private String esM;
    private DJIKey esN;
    TextView mPasswordModifyDescTv;
    PasswordView mPasswordModifyInputView;
    Button mPasswordModifySaveBt;

    static {
    }

    private void Cc(Boolean boolean0) throws Exception {
    }

    private void Hz() {
    }

    private void Kkkkkkkkkkkkkk(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Mmmmmmmmmmm(Boolean boolean0) throws Exception {
    }

    private void OO000000000(Throwable throwable0) throws Exception {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkDevicePasswordModifyFragment rtkDevicePasswordModifyFragment0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkDevicePasswordModifyFragment rtkDevicePasswordModifyFragment0, String s) {
    }

    private void aMi() {

        class com.dji.industry.pilot.flightbase.setting.rtk.advanced.RtkDevicePasswordModifyFragment.1 implements PasswordListener {
            final RtkDevicePasswordModifyFragment esO;

            com.dji.industry.pilot.flightbase.setting.rtk.advanced.RtkDevicePasswordModifyFragment.1(RtkDevicePasswordModifyFragment rtkDevicePasswordModifyFragment0) {
            }

            @Override  // com.dji.industry.pandora.uikit.widget.PasswordView$PasswordListener
            public void Td() {
            }

            @Override  // com.dji.industry.pandora.uikit.widget.PasswordView$PasswordListener
            public void Wwwwwwwwwwwwwwwwwwww(String s, boolean z) {
                AndUtil.L(this.esO.mPasswordModifyInputView);
            }

            @Override  // com.dji.industry.pandora.uikit.widget.PasswordView$PasswordListener
            public void dd(String s) {
                this.esO.mPasswordModifySaveBt.setBackground(AndUtil.jc(0x7F080119));  // drawable:bg_gray_radius_5dp
                this.esO.mPasswordModifySaveBt.setClickable(false);
            }
        }

    }

    private void aMj() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public String azL() {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
        return 0x7F0D02D9;  // layout:setting_ui_rtk_adv_password_modify_layout
    }

    public static void lambda$HvBXLKbJCWsNVV_LYWe8o4lPNic(RtkDevicePasswordModifyFragment rtkDevicePasswordModifyFragment0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$i808A6TMenW9umb7yf_KATzT3aA(RtkDevicePasswordModifyFragment rtkDevicePasswordModifyFragment0, Boolean boolean0) {
    }

    public static void lambda$tYeFo86g2uIEL9krtGoZ0kfmVtA(RtkDevicePasswordModifyFragment rtkDevicePasswordModifyFragment0, Boolean boolean0) {
    }

    public static void lambda$uISeP5bX3TeQ-O46CvgGkbSCpWE(RtkDevicePasswordModifyFragment rtkDevicePasswordModifyFragment0, Throwable throwable0) {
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

    @Override  // androidx.fragment.app.Fragment
    public void onResume() {
    }

    public void onSaveClick() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

