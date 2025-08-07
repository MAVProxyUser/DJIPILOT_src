package com.dji.active.ui;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.dji.active.ActivateUtils;
import com.dji.active.ActivateWiFiManager;
import com.dji.active.R.id;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.manager.P3.DataCameraEvent;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.util.DJIEventBusUtil;

public class ActivateEagleRebootView extends ActivateBaseView {
    private final int STATE_CONNECTING;
    private int anN;
    private TextView bKA;
    private boolean bKB;
    private final int bKt;
    private final int bKu;
    private final int bKv;
    private final int bKw;
    private View bKx;
    private ImageView bKy;
    private ImageView bKz;
    private int mDelay;
    Handler mHandler;
    private TextView mTvTip;

    public ActivateEagleRebootView(Context context0, AttributeSet attributeSet0) {
    }

    @Override  // com.dji.active.ui.ActivateBaseView
    public boolean FI() {
    }

    @Override  // com.dji.active.ui.ActivateBaseView
    public boolean FJ() {
    }

    private void IF() {
    }

    private void IG() {

        class com.dji.active.ui.ActivateEagleRebootView.3 implements DJIDataCallBack {
            final ActivateEagleRebootView bKC;

            com.dji.active.ui.ActivateEagleRebootView.3() {
                ActivateEagleRebootView.this = activateEagleRebootView0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private void IH() {
        this.mHandler.postDelayed(new Runnable() {
            final ActivateEagleRebootView bKC;

            @Override
            public void run() {
                ActivateWiFiManager.getInstance().ev(ActivateDataManager.getInstance().FR());
            }
        }, 20000L);
    }

    private void II() {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwww(ActivateEagleRebootView activateEagleRebootView0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwww(ActivateEagleRebootView activateEagleRebootView0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateEagleRebootView activateEagleRebootView0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateEagleRebootView activateEagleRebootView0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateEagleRebootView activateEagleRebootView0) {
        activateEagleRebootView0.IH();
    }

    static ImageView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateEagleRebootView activateEagleRebootView0) {
        return activateEagleRebootView0.bKz;
    }

    static TextView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateEagleRebootView activateEagleRebootView0) {
    }

    static View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateEagleRebootView activateEagleRebootView0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateEagleRebootView activateEagleRebootView0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateEagleRebootView activateEagleRebootView0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateEagleRebootView activateEagleRebootView0) {
    }

    private void initView() {
        ActivateUtils.log("eagle reboot view init.");
        this.bKx = this.findViewById(id.activate_eagle_reboot_btn);
        this.bKy = (ImageView)this.findViewById(id.activate_eagle_reboot_tip_img);
        this.bKz = (ImageView)this.findViewById(id.activate_eagle_reboot_wait_icon);
        this.mTvTip = (TextView)this.findViewById(id.activate_eagle_reboot_tip_tv);
        this.bKA = (TextView)this.findViewById(id.activate_eagle_reboot_btn_tv);
        this.bKx.setOnClickListener(new View.OnClickListener() {
            final ActivateEagleRebootView bKC;

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        });
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {

        class com.dji.active.ui.ActivateEagleRebootView.1 extends Handler {
            final ActivateEagleRebootView bKC;

            com.dji.active.ui.ActivateEagleRebootView.1(ActivateEagleRebootView activateEagleRebootView0) {
            }

            @Override  // android.os.Handler
            public void handleMessage(Message message0) {
            }
        }

    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if(DJIEventBusUtil.getDefault().isRegistered(this)) {
            DJIEventBusUtil.getDefault().unregister(this);
        }
    }

    public void onEvent3MainThread(DataCameraEvent dataCameraEvent0) {
    }

    private void onSuccess() {
    }
}

