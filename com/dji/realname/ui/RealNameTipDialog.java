package com.dji.realname.ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.TextView;
import com.dji.realname.IRealNameInject;
import com.dji.realname.bean.DJIVerifyPhoneModel;
import com.dji.realname.controller.DJIVerifyPhoneManager;

public class RealNameTipDialog extends Activity {
    View hiD;
    public static final String hiE;
    private static int hiF;
    private static int hiG;
    private static int hiH;
    boolean hiI;
    private static DJIVerifyPhoneModel hip;
    TextView mTvContent;
    TextView mTvTitle;
    private static IRealNameInject realNameInject;

    static {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVerifyPhoneModel dJIVerifyPhoneModel0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RealNameTipDialog realNameTipDialog0) {
        realNameTipDialog0.bZT();
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RealNameTipDialog realNameTipDialog0) {
    }

    private void bZT() {
    }

    private void bZU() {
    }

    private void bZV() {
    }

    static IRealNameInject bZW() {
    }

    @Override  // android.app.Activity
    protected void onActivityResult(int v, int v1, Intent intent0) {
        super.onActivityResult(v, v1, intent0);
        if(v == RealNameTipDialog.hiF) {
            if(RealNameTipDialog.realNameInject.Gs()) {
                this.bZU();
                DJIVerifyPhoneManager.logRelease("DOPhone gotoVerPhone", new Object[0]);
                return;
            }
        }
        else if(v == RealNameTipDialog.hiG) {
            boolean z = intent0.getBooleanExtra("bing_result", false);
            DJIVerifyPhoneManager.logRelease(("DOPhone result=" + z), new Object[0]);
            if(z) {
                this.finish();
                if(!this.hiI) {
                    this.bZV();
                }
            }
        }
    }

    @Override  // android.app.Activity
    public void onBackPressed() {
    }

    @Override  // android.app.Activity
    protected void onCreate(Bundle bundle0) {

        class com.dji.realname.ui.RealNameTipDialog.1 implements View.OnClickListener {
            final RealNameTipDialog hiJ;

            com.dji.realname.ui.RealNameTipDialog.1(RealNameTipDialog realNameTipDialog0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }

    }

    @Override  // android.app.Activity
    protected void onResume() {
    }
}

