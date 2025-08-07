package com.dji.realname.ui;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.dji.realname.IRealNameInject;
import com.dji.realname.R.string;
import com.dji.realname.bean.DJIVerifyPhoneModel;
import com.dji.realname.contract.DJIAddPhoneContract.AddPhonePresenter;
import com.dji.realname.contract.DJIAddPhoneContract.AddPhoneView;
import com.dji.realname.controller.DJIAddPhonePresenter;
import com.dji.realname.protocol.PhoneVerifyProtocolBox.VerifyPhoneCallBack;
import dji.publics.DJIObject.ActivateAction;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

public class RealNameVerifyPhoneActivity extends Activity implements View.OnClickListener, AddPhoneView {
    public static final String KEY_TYPE;
    private boolean eQh;
    IRealNameInject hiA;
    public static final String hiE;
    private EditText hiK;
    private EditText hiL;
    private TextView hiM;
    private ImageView hiN;
    private ImageView hiO;
    private Button hiP;
    private ViewGroup hiQ;
    private EditText hiR;
    private ImageView hiS;
    private View hiT;
    private boolean hiU;
    private static final int hiV;
    private static final int hiW;
    public static final int hiX;
    public static final int hiY;
    public static final int hiZ;
    private DJIVerifyPhoneModel hip;
    public static final int hja;
    public static final String hjb;
    public static final String hjc;
    public static final String hjd;
    public static final int hje;
    public static final String hjf;
    public static final String hjg;
    private AddPhonePresenter hjh;
    private boolean hji;
    private TextWatcher hjj;
    private Handler mHandler;
    private String mSn;
    String phoneNum;

    @Override  // com.dji.realname.contract.DJIAddPhoneContract$AddPhoneView
    public void Wwwwwwww(boolean z, String s) {
    }

    @Override  // com.dji.realname.contract.DJIAddPhoneContract$AddPhoneView
    public void Wwwwwwwww(boolean z, String s) {
    }

    @Override  // com.dji.realname.contract.DJIAddPhoneContract$AddPhoneView
    public void Wwwwwwwwww(boolean z, String s) {
    }

    @Override  // com.dji.realname.contract.DJIAddPhoneContract$AddPhoneView
    public void Wwwwwwwwwww(boolean z, String s) {
    }

    private void Wwwwwwwwwwwww(String[] arr_s) {
    }

    private void Wwwwwwwwwwwwwww(TextView textView0) {
    }

    private void Wwwwwwwwwwwwwwww(TextView textView0) {
    }

    static TextView Wwwwwwwwwwwwwwwwwwwwwwwwww(RealNameVerifyPhoneActivity realNameVerifyPhoneActivity0) {
    }

    static EditText Wwwwwwwwwwwwwwwwwwwwwwwwwww(RealNameVerifyPhoneActivity realNameVerifyPhoneActivity0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(RealNameVerifyPhoneActivity realNameVerifyPhoneActivity0) {
    }

    static EditText Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(RealNameVerifyPhoneActivity realNameVerifyPhoneActivity0) {
    }

    static ImageView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RealNameVerifyPhoneActivity realNameVerifyPhoneActivity0) {
    }

    static EditText Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RealNameVerifyPhoneActivity realNameVerifyPhoneActivity0) {
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RealNameVerifyPhoneActivity realNameVerifyPhoneActivity0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RealNameVerifyPhoneActivity realNameVerifyPhoneActivity0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RealNameVerifyPhoneActivity realNameVerifyPhoneActivity0, TextView textView0) {
    }

    static AddPhonePresenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RealNameVerifyPhoneActivity realNameVerifyPhoneActivity0) {
        return realNameVerifyPhoneActivity0.hjh;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RealNameVerifyPhoneActivity realNameVerifyPhoneActivity0, TextView textView0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RealNameVerifyPhoneActivity realNameVerifyPhoneActivity0, String[] arr_s) {
        realNameVerifyPhoneActivity0.Wwwwwwwwwwwww(arr_s);
    }

    @Override  // com.dji.realname.contract.DJIAddPhoneContract$AddPhoneView
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAddPhonePresenter dJIAddPhonePresenter0) {
    }

    public void aXJ() {
    }

    private void aXM() {
        this.hjh.bZn();
        this.hiR.setText("");
        if(this.hiQ.getVisibility() != 0) {
            this.hiQ.setVisibility(0);
        }
    }

    private void amT() {
    }

    private void bZX() {
    }

    private void bZY() {
    }

    private void bZZ() {
        this.hiM.setEnabled(true);
        this.hiM.setText(string.realname_phone_submit);
        this.hiO.setVisibility(8);
    }

    @Override  // com.dji.realname.contract.DJIAddPhoneContract$AddPhoneView
    public void bZp() {
    }

    @Override  // com.dji.realname.contract.DJIAddPhoneContract$AddPhoneView
    public void bZq() {
    }

    @Override  // com.dji.realname.contract.DJIAddPhoneContract$AddPhoneView
    public void bZr() {
    }

    @Override  // com.dji.realname.contract.DJIAddPhoneContract$AddPhoneView
    public void bZs() {
    }

    private void caa() {
        Intent intent0 = new Intent();
        intent0.putExtra("bing_result", this.hiU);
        this.setResult(1009, intent0);
        this.finish();
    }

    private String eJ(int v) {
        return this.getResources().getString(v);
    }

    public void ef(Object object0) {
    }

    @Override  // android.app.Activity
    public void finish() {
    }

    public void initView() {

        class com.dji.realname.ui.RealNameVerifyPhoneActivity.1 implements View.OnClickListener {
            final RealNameVerifyPhoneActivity hjk;

            com.dji.realname.ui.RealNameVerifyPhoneActivity.1(RealNameVerifyPhoneActivity realNameVerifyPhoneActivity0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }


        class com.dji.realname.ui.RealNameVerifyPhoneActivity.2 implements VerifyPhoneCallBack {
            final RealNameVerifyPhoneActivity hjk;
            final Dialog hjl;

            com.dji.realname.ui.RealNameVerifyPhoneActivity.2(RealNameVerifyPhoneActivity realNameVerifyPhoneActivity0, Dialog dialog0) {
            }

            @Override  // com.dji.realname.protocol.PhoneVerifyProtocolBox$VerifyPhoneCallBack
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JSONObject jSONObject0) {

                class com.dji.realname.ui.RealNameVerifyPhoneActivity.2.1 implements Runnable {
                    final String[] hjm;
                    final com.dji.realname.ui.RealNameVerifyPhoneActivity.2 hjn;

                    com.dji.realname.ui.RealNameVerifyPhoneActivity.2.1(com.dji.realname.ui.RealNameVerifyPhoneActivity.2 realNameVerifyPhoneActivity$20, String[] arr_s) {
                    }

                    @Override
                    public void run() {
                    }
                }

            }

            @Override  // com.dji.realname.protocol.PhoneVerifyProtocolBox$VerifyPhoneCallBack
            public void eN(int v) {

                class com.dji.realname.ui.RealNameVerifyPhoneActivity.2.2 implements Runnable {
                    final com.dji.realname.ui.RealNameVerifyPhoneActivity.2 hjn;

                    com.dji.realname.ui.RealNameVerifyPhoneActivity.2.2() {
                        com.dji.realname.ui.RealNameVerifyPhoneActivity.2.this = realNameVerifyPhoneActivity$20;
                        super();
                    }

                    @Override
                    public void run() {
                    }
                }

            }
        }

    }

    public static void log(String s, Object[] arr_object) {
    }

    @Override  // com.dji.realname.contract.DJIAddPhoneContract$AddPhoneView
    public void mC(boolean z) {
    }

    @Override  // com.dji.realname.contract.DJIAddPhoneContract$AddPhoneView
    public void oJ(String s) {
    }

    private boolean oX(String s) {
    }

    @Override  // android.app.Activity
    protected void onActivityResult(int v, int v1, Intent intent0) {
    }

    @Override  // android.app.Activity
    public void onBackPressed() {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // android.app.Activity
    protected void onCreate(Bundle bundle0) {
    }

    @Override  // android.app.Activity
    protected void onDestroy() {
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEvent3MainThread(ActivateAction activateAction0) {
        if(activateAction0 == ActivateAction.DESTROY) {
            this.finish();
        }
    }

    @Override  // android.app.Activity
    protected void onResume() {
    }

    @Override  // android.app.Activity
    protected void onStart() {
    }

    @Override  // com.dji.realname.contract.DJIAddPhoneContract$AddPhoneView
    public void yY(int v) {
        this.hiP.setText("(" + v + "s)");
    }

    class com.dji.realname.ui.RealNameVerifyPhoneActivity.3 implements TextWatcher {
        final RealNameVerifyPhoneActivity hjk;

        com.dji.realname.ui.RealNameVerifyPhoneActivity.3() {
            RealNameVerifyPhoneActivity.this = realNameVerifyPhoneActivity0;
            super();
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

