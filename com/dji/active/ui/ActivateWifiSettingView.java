package com.dji.active.ui;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup.OnCheckedChangeListener;
import android.widget.RadioGroup;
import android.widget.TextView;
import com.dji.active.IActiveInject;
import dji.common.error.DJIError;
import dji.midware.data.config.P3.Ccode;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.listener.DJISetCallback;

public class ActivateWifiSettingView extends ActivateBaseView {
    class MyHandler extends Handler {
        final ActivateWifiSettingView bNa;

        private MyHandler(ActivateWifiSettingView activateWifiSettingView0) {
        }

        MyHandler(ActivateWifiSettingView activateWifiSettingView0, com.dji.active.ui.ActivateWifiSettingView.1 activateWifiSettingView$10) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class SupportType extends Enum {
        public static final enum SupportType bNb;
        public static final enum SupportType bNc;
        public static final enum SupportType bNd;
        public static final enum SupportType bNe;
        public static final enum SupportType bNf;
        private static final SupportType[] bNg;

        static {
        }

        private SupportType(String s, int v) {
        }

        public static SupportType valueOf(String s) {
            return (SupportType)Enum.valueOf(SupportType.class, s);
        }

        public static SupportType[] values() {
        }
    }

    private static final int bJN;
    private static final int bJO;
    private static final int bLo;
    private RadioGroup bMQ;
    private RadioButton bMR;
    private TextView bMS;
    private RadioButton bMT;
    private View bMU;
    private View bMV;
    private final int bMW;
    private final int bMX;
    private int bMY;
    private SupportType bMZ;
    IActiveInject inject;

    public ActivateWifiSettingView(Context context0) {
        super(context0);
        this.bMW = 0;
        this.bMX = 1;
        this.bMY = 0;
        this.bMZ = SupportType.bNb;
    }

    public ActivateWifiSettingView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.bMW = 0;
        this.bMX = 1;
        this.bMY = 0;
        this.bMZ = SupportType.bNb;
    }

    public ActivateWifiSettingView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // com.dji.active.ui.ActivateBaseView
    public boolean FI() {
    }

    private void IN() {
    }

    @Override  // com.dji.active.ui.ActivateBaseView
    public void Ik() {

        class com.dji.active.ui.ActivateWifiSettingView.3 implements DJISetCallback {
            final ActivateWifiSettingView bNa;

            com.dji.active.ui.ActivateWifiSettingView.3(ActivateWifiSettingView activateWifiSettingView0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
                Message message0 = this.bNa.mHandler.obtainMessage();
                message0.what = 2;
                message0.obj = dJIError0.getDescription() + " ";
                this.bNa.mHandler.sendMessage(message0);
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateWifiSettingView activateWifiSettingView0, int v) {
        activateWifiSettingView0.bMY = v;
        return v;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SupportType activateWifiSettingView$SupportType0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateWifiSettingView activateWifiSettingView0, SupportType activateWifiSettingView$SupportType0) {
        activateWifiSettingView0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(activateWifiSettingView$SupportType0);
    }

    private void getWifiBand() {

        class com.dji.active.ui.ActivateWifiSettingView.2 implements DJIDataCallBack {
            final ActivateWifiSettingView bNa;

            com.dji.active.ui.ActivateWifiSettingView.2(ActivateWifiSettingView activateWifiSettingView0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private void initView() {

        class com.dji.active.ui.ActivateWifiSettingView.1 implements RadioGroup.OnCheckedChangeListener {
            final ActivateWifiSettingView bNa;

            com.dji.active.ui.ActivateWifiSettingView.1(ActivateWifiSettingView activateWifiSettingView0) {
            }

            @Override  // android.widget.RadioGroup$OnCheckedChangeListener
            public void onCheckedChanged(RadioGroup radioGroup0, int v) {
            }
        }

    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }
}

