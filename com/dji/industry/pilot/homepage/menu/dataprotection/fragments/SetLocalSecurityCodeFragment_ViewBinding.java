package com.dji.industry.pilot.homepage.menu.dataprotection.fragments;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatTextView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.dji.industry.pandora.uikit.widget.EditText;
import com.dji.industry.pilot.homepage.menu.dataprotection.views.DeviceInfoView;

public class SetLocalSecurityCodeFragment_ViewBinding implements Unbinder {
    private SetLocalSecurityCodeFragment eJV;
    private View eJW;

    public SetLocalSecurityCodeFragment_ViewBinding(SetLocalSecurityCodeFragment setLocalSecurityCodeFragment0, View view0) {
        this.eJV = setLocalSecurityCodeFragment0;
        setLocalSecurityCodeFragment0.mDeviceInfoView = (DeviceInfoView)Utils.findRequiredViewAsType(view0, 0x7F0A0327, "field \'mDeviceInfoView\'", DeviceInfoView.class);  // id:device_info
        View view1 = Utils.findRequiredView(view0, 0x7F0A0C5C, "field \'mConfirmBtn\' and method \'onClickView\'");  // id:set_security_code_btn
        setLocalSecurityCodeFragment0.mConfirmBtn = (AppCompatButton)Utils.castView(view1, 0x7F0A0C5C, "field \'mConfirmBtn\'", AppCompatButton.class);  // id:set_security_code_btn
        this.eJW = view1;
        view1.setOnClickListener(new DebouncingOnClickListener(setLocalSecurityCodeFragment0) {
            final SetLocalSecurityCodeFragment eJX;
            final SetLocalSecurityCodeFragment_ViewBinding eJY;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        setLocalSecurityCodeFragment0.mUsernameEditText = (EditText)Utils.findRequiredViewAsType(view0, 0x7F0A1090, "field \'mUsernameEditText\'", EditText.class);  // id:username_et
        setLocalSecurityCodeFragment0.mSecurityCodeEditText = (EditText)Utils.findRequiredViewAsType(view0, 0x7F0A0C5D, "field \'mSecurityCodeEditText\'", EditText.class);  // id:set_security_code_et
        setLocalSecurityCodeFragment0.mSecurityCodeAgainEditText = (EditText)Utils.findRequiredViewAsType(view0, 0x7F0A0C5B, "field \'mSecurityCodeAgainEditText\'", EditText.class);  // id:set_security_code_again_et
        setLocalSecurityCodeFragment0.mErrorTv = (AppCompatTextView)Utils.findRequiredViewAsType(view0, 0x7F0A09E1, "field \'mErrorTv\'", AppCompatTextView.class);  // id:password_error_tv
        setLocalSecurityCodeFragment0.mUsernameErrorTv = (AppCompatTextView)Utils.findRequiredViewAsType(view0, 0x7F0A108F, "field \'mUsernameErrorTv\'", AppCompatTextView.class);  // id:username_error_tv
        setLocalSecurityCodeFragment0.mAccountWrapper = Utils.findRequiredView(view0, 0x7F0A0044, "field \'mAccountWrapper\'");  // id:account
        setLocalSecurityCodeFragment0.mAccountTv = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0046, "field \'mAccountTv\'", TextView.class);  // id:account_tv
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

