package com.dji.active.ui;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.widget.RadioButton;
import android.widget.RadioGroup.OnCheckedChangeListener;
import android.widget.RadioGroup;
import com.dji.active.IActiveInject;
import com.dji.active.R.id;
import com.dji.active.R.string;
import com.dji.service.areacode.DJIAreaCodeManger;
import dji.midware.data.config.P3.Ccode;
import dji.midware.interfaces.DJIDataCallBack;

public class ActivateSetUnitVideoView extends ActivateBaseView {
    class MyHandler extends Handler {
        final ActivateSetUnitVideoView bMc;

        private MyHandler(ActivateSetUnitVideoView activateSetUnitVideoView0) {
        }

        MyHandler(ActivateSetUnitVideoView activateSetUnitVideoView0, com.dji.active.ui.ActivateSetUnitVideoView.1 activateSetUnitVideoView$10) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
            super.handleMessage(message0);
            if(this.bMc.bJH == null) {
                return;
            }
            switch(message0.what) {
                case 1: {
                    this.bMc.bJH.Ht();
                    return;
                }
                case 2: {
                    this.bMc.bJH.fail(((String)message0.obj));
                    return;
                }
                default: {
                    return;
                }
            }
        }
    }

    private static final int bLQ;
    private static final int bLR;
    private final String[] bLT;
    private RadioButton bLU;
    private RadioButton bLV;
    private final int bLW;
    private final int bLX;
    private int bLY;
    private int bLZ;
    private boolean bMa;
    private boolean bMb;
    IActiveInject inject;

    public ActivateSetUnitVideoView(Context context0) {
    }

    public ActivateSetUnitVideoView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.bLT = new String[]{"JP", "US", "CA", "MX", "KP", "PH", "MM", "TH", "KH", "VN"};
        this.bLW = 1;
        this.bLX = 0;
        this.bLY = 0;
        this.bLZ = 0;
        this.bMa = true;
        this.bMb = false;
    }

    public ActivateSetUnitVideoView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void IN() {
        if(this.isInEditMode()) {
            return;
        }
        this.bLY = this.inject.Ge();
        if(this.bLY == this.inject.Gp()) {
            ((RadioButton)this.findViewById(id.activate_unit_metric)).setChecked(true);
        }
        else if(this.bLY == this.inject.Gq()) {
            ((RadioButton)this.findViewById(id.activate_unit_imperial)).setChecked(true);
        }
        else {
            ((RadioButton)this.findViewById(id.activate_unit_metric_km)).setChecked(true);
        }
        String s = DJIAreaCodeManger.INSTANCE.getAreaCodeFromCache();
        int v1 = 0;
        for(int v = 0; v < this.bLT.length; ++v) {
            if(s.equals(this.bLT[v])) {
                v1 = 1;
            }
        }
        if(v1 != 0) {
            this.bLU.setText(this.getResources().getString(string.activiate_setting_video_ntsc) + this.getResources().getString(string.activate_setting_recommand));
            this.bLU.setChecked(true);
            return;
        }
        this.bLV.setText(this.getResources().getString(string.activiate_setting_video_pal) + this.getResources().getString(string.activate_setting_recommand));
        this.bLV.setChecked(true);
    }

    @Override  // com.dji.active.ui.ActivateBaseView
    public void Ik() {

        class com.dji.active.ui.ActivateSetUnitVideoView.3 implements DJIDataCallBack {
            final ActivateSetUnitVideoView bMc;

            com.dji.active.ui.ActivateSetUnitVideoView.3() {
                ActivateSetUnitVideoView.this = activateSetUnitVideoView0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                if(ccode0 != Ccode.TIMEOUT && ccode0 != Ccode.NOCONNECT && !ActivateSetUnitVideoView.this.bMb) {
                    Message message0 = ActivateSetUnitVideoView.this.mHandler.obtainMessage();
                    message0.what = 2;
                    message0.obj = ccode0.value() + "";
                    ActivateSetUnitVideoView.this.mHandler.sendMessage(message0);
                    return;
                }
                ActivateSetUnitVideoView.this.mHandler.sendEmptyMessage(1);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateSetUnitVideoView activateSetUnitVideoView0, int v) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateSetUnitVideoView activateSetUnitVideoView0, int v) {
    }

    private void initView() {

        class com.dji.active.ui.ActivateSetUnitVideoView.1 implements RadioGroup.OnCheckedChangeListener {
            final ActivateSetUnitVideoView bMc;

            com.dji.active.ui.ActivateSetUnitVideoView.1() {
                ActivateSetUnitVideoView.this = activateSetUnitVideoView0;
                super();
            }

            @Override  // android.widget.RadioGroup$OnCheckedChangeListener
            public void onCheckedChanged(RadioGroup radioGroup0, int v) {
                if(v == id.activate_unit_metric) {
                    int v1 = ActivateSetUnitVideoView.this.inject.Gp();
                    ActivateSetUnitVideoView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateSetUnitVideoView.this, v1);
                    return;
                }
                if(v == id.activate_unit_imperial) {
                    int v2 = ActivateSetUnitVideoView.this.inject.Gq();
                    ActivateSetUnitVideoView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateSetUnitVideoView.this, v2);
                    return;
                }
                int v3 = ActivateSetUnitVideoView.this.inject.Gr();
                ActivateSetUnitVideoView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateSetUnitVideoView.this, v3);
            }
        }


        class com.dji.active.ui.ActivateSetUnitVideoView.2 implements RadioGroup.OnCheckedChangeListener {
            final ActivateSetUnitVideoView bMc;

            com.dji.active.ui.ActivateSetUnitVideoView.2(ActivateSetUnitVideoView activateSetUnitVideoView0) {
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

