package com.dji.industry.pilot.flightbase.setting.common;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import butterknife.Unbinder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.flightbase.setting.MenuFragment;
import dji.keysdk.DJIKey;
import java.util.Objects;

public class DeviceRenameFragment extends MenuFragment implements KeyView {
    class EditTextWatcher implements TextWatcher {
        final DeviceRenameFragment dQX;
        private EditText editText;
        private int len;

        public EditTextWatcher(EditText editText0, int v) {
            this.editText = editText0;
            this.len = v;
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

    private static final int MAX_LENGTH;
    private DJIKey dQv;
    private String dQw;
    private KeyPresenter drg;
    Unbinder dxm;
    EditText mRenameCell;
    TextView mSaveTv;

    private void O00000(Boolean boolean0) throws Exception {
    }

    private void aBE() {
    }

    private void aBO() {
    }

    private void aBP() {
        InputMethodManager inputMethodManager0 = (InputMethodManager)((FragmentActivity)Objects.requireNonNull(this.getActivity())).getSystemService("input_method");
        if(inputMethodManager0 != null) {
            EditText editText0 = this.mRenameCell;
            if(editText0 != null) {
                editText0.setFocusable(true);
                this.mRenameCell.setFocusableInTouchMode(true);
                this.mRenameCell.requestFocus();
                this.mRenameCell.setSelection(this.mRenameCell.getText().toString().length());
                inputMethodManager0.showSoftInput(this.mRenameCell, 0);
            }
        }
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public String azL() {
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
        return 0x7F0D0284;  // layout:setting_menu_common_device_rename
    }

    public static void lambda$93kZ9f29NGaFi4sFgoSO5lA9BZ0(DeviceRenameFragment deviceRenameFragment0) {
    }

    public static void lambda$EaLrx2mkzqUajQPbojr1e-DGVyM(DeviceRenameFragment deviceRenameFragment0, Boolean boolean0) {
    }

    public void onClickEvent(View view0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.MenuFragment
    public void onDestroyView() {
    }

    @Override  // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onStart() {
        super.onStart();
        KeyPresenter keyPresenter0 = this.drg;
        if(keyPresenter0 != null) {
            keyPresenter0.onStart();
        }
        this.mRenameCell.postDelayed(new -..Lambda.DeviceRenameFragment.93kZ9f29NGaFi4sFgoSO5lA9BZ0(this), 500L);
    }

    @Override  // androidx.fragment.app.Fragment
    public void onStop() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

