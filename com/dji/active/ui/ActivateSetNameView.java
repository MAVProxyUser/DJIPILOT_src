package com.dji.active.ui;

import android.app.Activity;
import android.content.Context;
import android.os.Build.VERSION;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.TextView.OnEditorActionListener;
import android.widget.TextView;
import com.dji.active.ActivateUtils;
import com.dji.active.IActiveInject;
import dji.common.error.DJIError;
import dji.midware.data.config.P3.Ccode;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.listener.DJISetCallback;

public class ActivateSetNameView extends ActivateBaseView {
    class MyHandler extends Handler {
        final ActivateSetNameView bLS;

        private MyHandler(ActivateSetNameView activateSetNameView0) {
        }

        MyHandler(ActivateSetNameView activateSetNameView0, com.dji.active.ui.ActivateSetNameView.1 activateSetNameView$10) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    private EditText bLO;
    private static final int bLP;
    private static final int bLQ;
    private static final int bLR;
    IActiveInject inject;

    public ActivateSetNameView(Context context0) {
    }

    public ActivateSetNameView(Context context0, AttributeSet attributeSet0) {
    }

    public ActivateSetNameView(Context context0, AttributeSet attributeSet0, int v) {
    }

    protected boolean IU() {

        class com.dji.active.ui.ActivateSetNameView.3 implements DJISetCallback {
            final ActivateSetNameView bLS;
            final String val$name;

            com.dji.active.ui.ActivateSetNameView.3(ActivateSetNameView activateSetNameView0, String s) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
                ActivateUtils.log(("plane name set is success :" + this.val$name));
                this.bLS.mHandler.sendEmptyMessage(2);
                ActivateDataManager.getInstance().az(this.val$name);
            }
        }

    }

    private void IV() {
        int v = Build.VERSION.SDK_INT < 19 ? 0x706 : 0x1706;
        Activity activity0 = (Activity)this.getContext();
        if(activity0 != null) {
            activity0.getWindow().addFlags(v);
        }
    }

    @Override  // com.dji.active.ui.ActivateBaseView
    public void Ik() {

        class com.dji.active.ui.ActivateSetNameView.2 implements DJIDataCallBack {
            final String bGQ;
            final ActivateSetNameView bLS;

            com.dji.active.ui.ActivateSetNameView.2(ActivateSetNameView activateSetNameView0, String s) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateSetNameView activateSetNameView0) {
    }

    public static boolean aB(String s) {
    }

    public void initView() {

        class com.dji.active.ui.ActivateSetNameView.1 implements TextView.OnEditorActionListener {
            final ActivateSetNameView bLS;

            com.dji.active.ui.ActivateSetNameView.1() {
                ActivateSetNameView.this = activateSetNameView0;
                super();
            }

            @Override  // android.widget.TextView$OnEditorActionListener
            public boolean onEditorAction(TextView textView0, int v, KeyEvent keyEvent0) {
            }
        }

    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }
}

