package com.dji.industry.pilot.flightbase.setting.rtk.advanced;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.flightbase.setting.MenuFragment;
import dji.keysdk.DJIKey;

public class RtkDeviceNameModifyFragment extends MenuFragment implements KeyView {
    private String dQw;
    private KeyPresenter drg;
    private DJIKey duy;
    private static final int esD;
    private DJIKey esE;
    private DJIKey esF;
    private DJIKey esG;
    EditText mAdvDeviceNameEditEt;
    Button mAdvDeviceNameSaveBt;

    private void Ccc(Boolean boolean0) throws Exception {
    }

    private static void O0(Throwable throwable0) throws Exception {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkDeviceNameModifyFragment rtkDeviceNameModifyFragment0, boolean z) {
    }

    private void aMh() {
        InputMethodManager inputMethodManager0 = (InputMethodManager)this.getActivity().getSystemService("input_method");
        if(inputMethodManager0 != null) {
            this.mAdvDeviceNameEditEt.setFocusable(true);
            this.mAdvDeviceNameEditEt.setFocusableInTouchMode(true);
            this.mAdvDeviceNameEditEt.requestFocus();
            this.mAdvDeviceNameEditEt.setSelection(this.mAdvDeviceNameEditEt.getText().toString().length());
            inputMethodManager0.showSoftInput(this.mAdvDeviceNameEditEt, 0);
        }
    }

    private void ajs() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public String azL() {
    }

    private void fL(boolean z) {
        this.mAdvDeviceNameSaveBt.setClickable(z);
        this.mAdvDeviceNameSaveBt.setBackgroundResource((z ? 0x7F080156 : 0x7F080119));  // drawable:bg_white_radius_5dp
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    private void id(String s) {
        if(s == null) {
            return;
        }
        this.fL(s.length() == 4);
        this.dQw = s;
        this.mAdvDeviceNameEditEt.setText(this.dQw);
    }

    private void initView() {

        class com.dji.industry.pilot.flightbase.setting.rtk.advanced.RtkDeviceNameModifyFragment.1 implements TextWatcher {
            final RtkDeviceNameModifyFragment esH;

            com.dji.industry.pilot.flightbase.setting.rtk.advanced.RtkDeviceNameModifyFragment.1(RtkDeviceNameModifyFragment rtkDeviceNameModifyFragment0) {
            }

            @Override  // android.text.TextWatcher
            public void afterTextChanged(Editable editable0) {
            }

            @Override  // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
            }

            @Override  // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence0, int v, int v1, int v2) {
            }
        }

    }

    public static void lambda$FokOLCecai_Cb5hej7emYqbOdTA(RtkDeviceNameModifyFragment rtkDeviceNameModifyFragment0, String s) {
    }

    public static void lambda$MWb4CteBuq3LWAVXFjevwRfnIjY(Throwable throwable0) {
    }

    public static void lambda$XnB1IQj59XXtFvD1X_AUfrex-Mw(RtkDeviceNameModifyFragment rtkDeviceNameModifyFragment0, Boolean boolean0) {
    }

    public static void lambda$g6HVPnlgdJDqE5RQa3OBCS3puw4(RtkDeviceNameModifyFragment rtkDeviceNameModifyFragment0) {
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
        super.onResume();
        this.mAdvDeviceNameEditEt.postDelayed(new -..Lambda.RtkDeviceNameModifyFragment.g6HVPnlgdJDqE5RQa3OBCS3puw4(this), 500L);
    }

    @Override  // androidx.fragment.app.Fragment
    public void onStop() {
        this.drg.onStop();
        super.onStop();
    }

    public void saveDeviceName() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

