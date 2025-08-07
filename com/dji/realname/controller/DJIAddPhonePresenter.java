package com.dji.realname.controller;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import com.dji.realname.contract.DJIAddPhoneContract.AddPhonePresenter;
import com.dji.realname.contract.DJIAddPhoneContract.AddPhoneView;
import com.dji.realname.protocol.PhoneVerifyProtocolBox.VerifyPhoneCallBack;
import com.dji.realname.protocol.PhoneVerifyProtocolBox;
import dji.logic.manager.DJIUSBWifiSwitchManager;
import dji.midware.data.manager.P3.ServiceManager;
import org.json.JSONObject;

public class DJIAddPhonePresenter implements AddPhonePresenter {
    class MyHandler extends Handler {
        final DJIAddPhonePresenter hhg;

        MyHandler(DJIAddPhonePresenter dJIAddPhonePresenter0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    private AddPhoneView hgZ;
    private Handler hha;
    private String hhb;
    public static final int hhc;
    String hhd;
    private VerifyPhoneCallBack hhe;
    private VerifyPhoneCallBack hhf;
    private Context mContext;
    private String mSn;
    String phoneNum;
    int remainTime;

    public DJIAddPhonePresenter(AddPhoneView dJIAddPhoneContract$AddPhoneView0, Context context0) {
    }

    @Override  // com.dji.realname.contract.DJIAddPhoneContract$AddPhonePresenter
    public void Kkkkkkkkkkkkkkkkkkkkkk(String s, String s1, String s2) {
    }

    @Override  // com.dji.realname.contract.DJIAddPhoneContract$AddPhonePresenter
    public void Uu(String s, String s1) {
        if((ServiceManager.getInstance().isRemoteOK()) && (DJIUSBWifiSwitchManager.getInstance().Kkkkkkkkkkkkkkkk(null))) {
            this.hha.postDelayed(new Runnable() {
                final DJIAddPhonePresenter hhg;

                @Override
                public void run() {
                }
            }, 100L);
            return;
        }
        PhoneVerifyProtocolBox.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, "+86", this.hhe);
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAddPhonePresenter dJIAddPhonePresenter0) {
    }

    static Context Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAddPhonePresenter dJIAddPhonePresenter0) {
        return dJIAddPhonePresenter0.mContext;
    }

    static VerifyPhoneCallBack Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAddPhonePresenter dJIAddPhonePresenter0) {
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAddPhonePresenter dJIAddPhonePresenter0) {
    }

    static AddPhoneView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAddPhonePresenter dJIAddPhonePresenter0) {
        return dJIAddPhonePresenter0.hgZ;
    }

    @Override  // com.dji.realname.contract.DJIAddPhoneContract$AddPhonePresenter
    public void Xxxxxxxxxxx(String s, String s1) {
        this.Kkkkkkkkkkkkkkkkkkkkkk(s, s1, null);
    }

    @Override  // com.dji.realname.contract.DJIAddPhoneContract$AddPhonePresenter
    public void bZn() {
    }

    @Override  // com.dji.realname.contract.DJIAddPhoneContract$AddPhonePresenter
    public boolean bZo() {
        return false;
    }

    private String generateKey() {
    }

    @Override  // com.dji.realname.contract.DJIAddPhoneContract$AddPhonePresenter
    public void oI(String s) {
        this.Uu(s, null);
    }

    @Override  // com.dji.realname.contract.DJIAddPhoneContract$AddPhonePresenter
    public void setSn(String s) {
    }

    @Override  // com.dji.realname.contract.DJIAddPhoneContract$AddPhonePresenter
    public void start(int v) {
    }

    @Override  // com.dji.realname.contract.DJIAddPhoneContract$AddPhonePresenter
    public void stop() {
    }

    class com.dji.realname.controller.DJIAddPhonePresenter.2 implements VerifyPhoneCallBack {
        final DJIAddPhonePresenter hhg;

        com.dji.realname.controller.DJIAddPhonePresenter.2(DJIAddPhonePresenter dJIAddPhonePresenter0) {
        }

        @Override  // com.dji.realname.protocol.PhoneVerifyProtocolBox$VerifyPhoneCallBack
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JSONObject jSONObject0) {
        }

        @Override  // com.dji.realname.protocol.PhoneVerifyProtocolBox$VerifyPhoneCallBack
        public void eN(int v) {
        }
    }


    class com.dji.realname.controller.DJIAddPhonePresenter.3 implements VerifyPhoneCallBack {
        final DJIAddPhonePresenter hhg;

        com.dji.realname.controller.DJIAddPhonePresenter.3(DJIAddPhonePresenter dJIAddPhonePresenter0) {
        }

        @Override  // com.dji.realname.protocol.PhoneVerifyProtocolBox$VerifyPhoneCallBack
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JSONObject jSONObject0) {
        }

        @Override  // com.dji.realname.protocol.PhoneVerifyProtocolBox$VerifyPhoneCallBack
        public void eN(int v) {
        }
    }

}

