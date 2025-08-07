package com.dji.active.ui;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.Switch;
import com.dji.active.ActivateUtils;
import com.dji.active.IActiveInject;
import com.dji.active.R.id;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataFlycSetParams;
import dji.midware.interfaces.DJIDataCallBack;

public class ActivateBeginnerModeView extends ActivateBaseView {
    class MyHandler extends Handler {
        final ActivateBeginnerModeView bJP;

        private MyHandler(ActivateBeginnerModeView activateBeginnerModeView0) {
        }

        MyHandler(ActivateBeginnerModeView activateBeginnerModeView0, com.dji.active.ui.ActivateBeginnerModeView.1 activateBeginnerModeView$10) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    IActiveInject bJK;
    private Switch bJL;
    private ImageView bJM;
    private static final int bJN;
    private static final int bJO;

    public ActivateBeginnerModeView(Context context0) {
    }

    public ActivateBeginnerModeView(Context context0, AttributeSet attributeSet0) {
    }

    public ActivateBeginnerModeView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // com.dji.active.ui.ActivateBaseView
    public boolean FI() {
    }

    @Override  // com.dji.active.ui.ActivateBaseView
    public void Ik() {
        boolean z = this.bJL.isChecked();
        new DataFlycSetParams().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("g_config.novice_cfg.novice_func_enabled_0", Integer.valueOf(((int)z))).start(new DJIDataCallBack() {
            final ActivateBeginnerModeView bJP;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                ActivateUtils.log("Beginner mode set success");
                this.bJP.mHandler.sendEmptyMessage(1);
            }
        });
    }

    private void Im() {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mHandler = new MyHandler(this, null);
        this.bJL = (Switch)this.findViewById(id.activate_beginner_mode_switch);
        this.bJM = (ImageView)this.findViewById(id.activate_beginner_mode_img);
    }
}

