package com.dji.industry.pilot.flightbase.setting.common.liveshare.view;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import butterknife.Unbinder;
import com.dji.industry.pandora.uikit.dialog.BaseDialog;
import com.dji.industry.pandora.uikit.widget.EditText;
import com.dji.industry.pilot.data.entity.GBLiveConfig;
import com.dji.industry.pilot.data.utils.SharedPreferencesUtil;
import io.reactivex.disposables.Disposable;

public class LiveGBRegisterDialog extends BaseDialog {
    public interface IOnClickListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean arg1, GBLiveConfig arg2);

        void aCT();
    }

    private Disposable csu;
    private IOnClickListener dSh;
    EditText mAgentIdEdt;
    Button mCancelBtn;
    EditText mChannelGbEdt;
    EditText mChannelGbEdt2;
    Button mConfirmBtn;
    EditText mIpAddressEdt;
    EditText mIpPortEdt;
    EditText mPswEdt;
    EditText mServerIdEdt;
    private Unbinder mUnbinder;
    private View mView;

    public LiveGBRegisterDialog(Context context0) {
    }

    public LiveGBRegisterDialog(Context context0, IOnClickListener liveGBRegisterDialog$IOnClickListener0) {
    }

    private void IN() {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOnClickListener liveGBRegisterDialog$IOnClickListener0) {
    }

    private GBLiveConfig aCA() {
    }

    private void aCM() {
        SharedPreferencesUtil.putString("pref_key_gb28181_config_ip", this.mIpAddressEdt.getText().toString(), true);
        SharedPreferencesUtil.putString("pref_key_gb28181_config_port", this.mIpPortEdt.getText().toString(), true);
        SharedPreferencesUtil.putString("pref_key_gb28181_config_server_id", this.mServerIdEdt.getText().toString(), true);
        SharedPreferencesUtil.putString("pref_key_gb28181_config_agent_id", this.mAgentIdEdt.getText().toString(), true);
        SharedPreferencesUtil.putString("pref_key_gb28181_config_psw", this.mPswEdt.getText().toString(), true);
        SharedPreferencesUtil.putString("pref_key_gb28181_config_channel_1", this.mChannelGbEdt.getText().toString(), true);
        SharedPreferencesUtil.putString("pref_key_gb28181_config_channel_2", this.mChannelGbEdt2.getText().toString(), true);
    }

    private boolean aCN() {
        boolean z = this.aCO();
        if(!this.aCP()) {
            z = false;
        }
        if(!this.aCQ()) {
            z = false;
        }
        if(!this.aCR()) {
            z = false;
        }
        return this.aCS() ? z : false;
    }

    private boolean aCO() {
    }

    private boolean aCP() {
    }

    private boolean aCQ() {
        int v = TextUtils.isEmpty(this.mPswEdt.getText().toString()) ^ 1;
        this.mPswEdt.setErrorState(((boolean)(v ^ 1)));
        return v != 0;
    }

    private boolean aCR() {
    }

    private boolean aCS() {
        int v = TextUtils.isEmpty(this.mChannelGbEdt.getText().toString()) ^ 1;
        this.mChannelGbEdt.setErrorState(((boolean)(v ^ 1)));
        return v != 0;
    }

    private void initView() {
    }

    public void onBtnClick(View view0) {
    }

    @Override  // android.app.Dialog
    protected void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.initView();
    }

    @Override  // android.app.Dialog
    public void onDetachedFromWindow() {
    }
}

