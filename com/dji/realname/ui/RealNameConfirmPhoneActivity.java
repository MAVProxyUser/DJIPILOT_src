package com.dji.realname.ui;

import android.app.Activity;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.TextView;
import com.dji.realname.IRealNameInject;
import com.dji.realname.R.id;
import com.dji.realname.R.string;
import com.dji.realname.RealNameInjectManager;
import com.dji.realname.bean.DJIVerifyPhoneModel;
import com.dji.realname.controller.DJIVerifyPhoneManager;
import com.dji.realname.protocol.PhoneVerifyProtocolBox.VerifyPhoneCallBack;
import com.dji.realname.protocol.PhoneVerifyProtocolBox;
import com.dji.realname.util.RealNameUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.manager.P3.ServiceManager;
import dji.midware.interfaces.DJIDataCallBack;
import org.json.JSONObject;

public class RealNameConfirmPhoneActivity extends Activity implements View.OnClickListener {
    private TextView bNn;
    private TextView epW;
    IRealNameInject hiA;
    private TextView hit;
    private View hiu;
    private View hiv;
    private TextView hiw;
    private TextView hix;
    private View hiy;
    DJIVerifyPhoneManager hiz;
    private TextView mTvTitle;

    private void IS() {

        class com.dji.realname.ui.RealNameConfirmPhoneActivity.3 implements DialogInterface.OnClickListener {
            final RealNameConfirmPhoneActivity hiB;

            com.dji.realname.ui.RealNameConfirmPhoneActivity.3(RealNameConfirmPhoneActivity realNameConfirmPhoneActivity0) {
            }

            @Override  // android.content.DialogInterface$OnClickListener
            public void onClick(DialogInterface dialogInterface0, int v) {
            }
        }


        class com.dji.realname.ui.RealNameConfirmPhoneActivity.4 implements DialogInterface.OnClickListener {
            final RealNameConfirmPhoneActivity hiB;

            com.dji.realname.ui.RealNameConfirmPhoneActivity.4(RealNameConfirmPhoneActivity realNameConfirmPhoneActivity0) {
            }

            @Override  // android.content.DialogInterface$OnClickListener
            public void onClick(DialogInterface dialogInterface0, int v) {
            }
        }

    }

    private void Je() {
    }

    private void Jg() {
    }

    private void Jh() {
        Intent intent0 = this.getIntent();
        intent0.setClass(this, RealNameVerifyPhoneActivity.class);
        this.startActivity(intent0);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RealNameConfirmPhoneActivity realNameConfirmPhoneActivity0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JSONObject jSONObject0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RealNameConfirmPhoneActivity realNameConfirmPhoneActivity0) {
        realNameConfirmPhoneActivity0.Jg();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, int v3, DialogInterface.OnClickListener dialogInterface$OnClickListener0, DialogInterface.OnClickListener dialogInterface$OnClickListener1) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RealNameConfirmPhoneActivity realNameConfirmPhoneActivity0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RealNameConfirmPhoneActivity realNameConfirmPhoneActivity0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RealNameConfirmPhoneActivity realNameConfirmPhoneActivity0, JSONObject jSONObject0, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, int v, int v1, DialogInterface.OnClickListener dialogInterface$OnClickListener0, DialogInterface.OnClickListener dialogInterface$OnClickListener1) {
    }

    public void bZM() {
    }

    private void bZN() {
    }

    private void bZO() {
        if(DJIVerifyPhoneManager.getInstance().bZw().isFinishRealName) {
            this.bZP();
            return;
        }
        if(!this.hiA.Gs()) {
            this.hiA.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, this.eJ(string.realname_phone_title), this.eJ(string.realname_sign_in_register), this.eJ(0x104000A), null, null, null);
            return;
        }
        this.Jh();
    }

    private void bZP() {

        class com.dji.realname.ui.RealNameConfirmPhoneActivity.1 implements DialogInterface.OnClickListener {
            final RealNameConfirmPhoneActivity hiB;

            com.dji.realname.ui.RealNameConfirmPhoneActivity.1(RealNameConfirmPhoneActivity realNameConfirmPhoneActivity0) {
            }

            @Override  // android.content.DialogInterface$OnClickListener
            public void onClick(DialogInterface dialogInterface0, int v) {
            }
        }


        class com.dji.realname.ui.RealNameConfirmPhoneActivity.2 implements DialogInterface.OnClickListener {
            final RealNameConfirmPhoneActivity hiB;

            com.dji.realname.ui.RealNameConfirmPhoneActivity.2(RealNameConfirmPhoneActivity realNameConfirmPhoneActivity0) {
            }

            @Override  // android.content.DialogInterface$OnClickListener
            public void onClick(DialogInterface dialogInterface0, int v) {
            }
        }

    }

    private void bZQ() {
        int v = DJIVerifyPhoneManager.getInstance().bZE();
        DJIVerifyPhoneModel dJIVerifyPhoneModel0 = DJIVerifyPhoneManager.getInstance().bZw();
        String s = dJIVerifyPhoneModel0.verifyPhone;
        String s1 = this.hiz.bZD();
        String s2 = this.hiz.bZC();
        if(v == 0) {
            if(RealNameUtils.Illlllllllllll(this)) {
                PhoneVerifyProtocolBox.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, dJIVerifyPhoneModel0.verifyPhoneArea, s2, s1, this.oV(s2));
                return;
            }
            this.bZS();
            return;
        }
        switch(v) {
            case 1: {
                if(RealNameUtils.Illlllllllllll(this)) {
                    PhoneVerifyProtocolBox.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s2, this.oU(s2));
                    return;
                }
                if(ServiceManager.getInstance().isRemoteOK()) {
                    this.oL(s2);
                    return;
                }
                this.bZS();
                return;
            }
            case 2: {
                break;
            }
            default: {
                return;
            }
        }
        if(RealNameUtils.Illlllllllllll(this)) {
            PhoneVerifyProtocolBox.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s2, s, s1, this.oU(s2));
            return;
        }
        if((ServiceManager.getInstance().isRemoteOK()) && (this.hiz.hhi.equals(s2))) {
            this.oL(s2);
            return;
        }
        this.bZS();
    }

    private void bZR() {

        class com.dji.realname.ui.RealNameConfirmPhoneActivity.9 implements DialogInterface.OnClickListener {
            final RealNameConfirmPhoneActivity hiB;

            com.dji.realname.ui.RealNameConfirmPhoneActivity.9(RealNameConfirmPhoneActivity realNameConfirmPhoneActivity0) {
            }

            @Override  // android.content.DialogInterface$OnClickListener
            public void onClick(DialogInterface dialogInterface0, int v) {
            }
        }

    }

    private void bZS() {

        class com.dji.realname.ui.RealNameConfirmPhoneActivity.10 implements DialogInterface.OnClickListener {
            final RealNameConfirmPhoneActivity hiB;

            com.dji.realname.ui.RealNameConfirmPhoneActivity.10() {
                RealNameConfirmPhoneActivity.this = realNameConfirmPhoneActivity0;
                super();
            }

            @Override  // android.content.DialogInterface$OnClickListener
            public void onClick(DialogInterface dialogInterface0, int v) {
            }
        }

    }

    private String eJ(int v) {
    }

    public void oL(String s) {

        class com.dji.realname.ui.RealNameConfirmPhoneActivity.11 implements DJIDataCallBack {
            final String bGQ;
            final RealNameConfirmPhoneActivity hiB;

            com.dji.realname.ui.RealNameConfirmPhoneActivity.11(RealNameConfirmPhoneActivity realNameConfirmPhoneActivity0, String s) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {

                class com.dji.realname.ui.RealNameConfirmPhoneActivity.11.2 implements Runnable {
                    final com.dji.realname.ui.RealNameConfirmPhoneActivity.11 hiC;

                    com.dji.realname.ui.RealNameConfirmPhoneActivity.11.2(com.dji.realname.ui.RealNameConfirmPhoneActivity.11 realNameConfirmPhoneActivity$110) {
                    }

                    @Override
                    public void run() {
                    }
                }

            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {

                class com.dji.realname.ui.RealNameConfirmPhoneActivity.11.1 implements Runnable {
                    final com.dji.realname.ui.RealNameConfirmPhoneActivity.11 hiC;

                    com.dji.realname.ui.RealNameConfirmPhoneActivity.11.1() {
                        com.dji.realname.ui.RealNameConfirmPhoneActivity.11.this = realNameConfirmPhoneActivity$110;
                        super();
                    }

                    @Override
                    public void run() {
                    }
                }

            }
        }

    }

    private VerifyPhoneCallBack oU(String s) {

        class com.dji.realname.ui.RealNameConfirmPhoneActivity.7 implements VerifyPhoneCallBack {
            final String bGQ;
            final RealNameConfirmPhoneActivity hiB;

            com.dji.realname.ui.RealNameConfirmPhoneActivity.7(String s) {
                RealNameConfirmPhoneActivity.this = realNameConfirmPhoneActivity0;
                this.bGQ = s;
                super();
            }

            @Override  // com.dji.realname.protocol.PhoneVerifyProtocolBox$VerifyPhoneCallBack
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JSONObject jSONObject0) {
            }

            @Override  // com.dji.realname.protocol.PhoneVerifyProtocolBox$VerifyPhoneCallBack
            public void eN(int v) {
            }
        }

    }

    private VerifyPhoneCallBack oV(String s) {

        class com.dji.realname.ui.RealNameConfirmPhoneActivity.8 implements VerifyPhoneCallBack {
            final String bGQ;
            final RealNameConfirmPhoneActivity hiB;

            com.dji.realname.ui.RealNameConfirmPhoneActivity.8(RealNameConfirmPhoneActivity realNameConfirmPhoneActivity0, String s) {
            }

            @Override  // com.dji.realname.protocol.PhoneVerifyProtocolBox$VerifyPhoneCallBack
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JSONObject jSONObject0) {
            }

            @Override  // com.dji.realname.protocol.PhoneVerifyProtocolBox$VerifyPhoneCallBack
            public void eN(int v) {
            }
        }

    }

    private void oW(String s) {
    }

    @Override  // android.app.Activity
    public void onBackPressed() {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        int v = view0.getId();
        if(v == id.activate_confirm_account_layout) {
            this.Je();
            return;
        }
        if(v == id.activate_phone_layout) {
            this.bZO();
            return;
        }
        if(v == id.activate_confirm_activate_ly) {
            if(!this.hiA.Gs()) {
                IRealNameInject iRealNameInject0 = RealNameInjectManager.getInstance.getRealNameInject();
                if(iRealNameInject0 != null) {
                    iRealNameInject0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, this.eJ(string.realname_phone_title), this.eJ(string.realname_sign_in_register), this.eJ(0x104000A), new DialogInterface.OnClickListener() {
                        final RealNameConfirmPhoneActivity hiB;

                        @Override  // android.content.DialogInterface$OnClickListener
                        public void onClick(DialogInterface dialogInterface0, int v) {
                        }
                    }, null, null);
                }
                return;
            }
            if(!DJIVerifyPhoneManager.getInstance().bZw().isFinishRealName) {
                IRealNameInject iRealNameInject1 = RealNameInjectManager.getInstance.getRealNameInject();
                if(iRealNameInject1 != null) {
                    iRealNameInject1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, this.eJ(string.realname_phone_title), this.eJ(string.realname_activate_need_phone), this.eJ(0x104000A), new DialogInterface.OnClickListener() {
                        final RealNameConfirmPhoneActivity hiB;

                        @Override  // android.content.DialogInterface$OnClickListener
                        public void onClick(DialogInterface dialogInterface0, int v) {
                        }
                    }, null, null);
                }
                return;
            }
            this.bZQ();
        }
    }

    @Override  // android.app.Activity
    protected void onCreate(Bundle bundle0) {
    }

    @Override  // android.app.Activity
    protected void onDestroy() {
    }

    @Override  // android.app.Activity
    protected void onResume() {
    }
}

