package com.dji.active.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.CompoundButton.OnCheckedChangeListener;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.TextView;
import com.dji.active.R.id;
import com.dji.active.R.string;
import dji.common.error.DJIError;
import dji.sdksharedlib.DJISDKCache;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.listener.DJISetCallback;

public class ActivateGestureControlView extends ActivateBaseView {
    class MyHandler extends Handler {
        final ActivateGestureControlView bKD;

        private MyHandler(ActivateGestureControlView activateGestureControlView0) {
        }

        MyHandler(ActivateGestureControlView activateGestureControlView0, com.dji.active.ui.ActivateGestureControlView.1 activateGestureControlView$10) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    class TipDialog extends Dialog {
        final ActivateGestureControlView bKD;
        TextView bKE;
        Handler handler;
        int mCount;

        TipDialog(ActivateGestureControlView activateGestureControlView0, Context context0) {
        }

        private void IL() {
            this.findViewById(id.tips_cancel).setOnClickListener(new View.OnClickListener() {
                final TipDialog bKF;

                @Override  // android.view.View$OnClickListener
                public void onClick(View view0) {
                }
            });
            this.bKE = (TextView)this.findViewById(id.tips_ok);
            this.bKE.setOnClickListener(new View.OnClickListener() {
                final TipDialog bKF;

                @Override  // android.view.View$OnClickListener
                public void onClick(View view0) {
                }
            });
        }

        @Override  // android.app.Dialog
        protected void onCreate(Bundle bundle0) {
        }

        class com.dji.active.ui.ActivateGestureControlView.TipDialog.1 extends Handler {
            final TipDialog bKF;

            com.dji.active.ui.ActivateGestureControlView.TipDialog.1(TipDialog activateGestureControlView$TipDialog0) {
            }

            @Override  // android.os.Handler
            public void handleMessage(Message message0) {
                Resources resources0 = this.bKF.getContext().getResources();
                super.handleMessage(message0);
                if(this.bKF.mCount <= 0) {
                    this.bKF.bKE.setText(resources0.getString(string.activate_gesture_tips_ok_ok));
                    this.bKF.bKE.setEnabled(true);
                    return;
                }
                this.bKF.bKE.setText(resources0.getString(string.activate_gesture_tips_ok, new Object[]{this.bKF.mCount + ""}));
                --this.bKF.mCount;
                this.bKF.handler.sendEmptyMessageDelayed(0, 1000L);
            }
        }

    }

    private static final String KEY;
    private Switch bJL;
    private static final int bJN;
    private static final int bJO;
    private boolean isEnable;

    public ActivateGestureControlView(Context context0, AttributeSet attributeSet0) {
    }

    @Override  // com.dji.active.ui.ActivateBaseView
    public boolean FI() {
        return super.FI();
    }

    private void IK() {
        this.bJL.setChecked(true);
    }

    @Override  // com.dji.active.ui.ActivateBaseView
    public void Ik() {
        boolean z = this.bJL.isChecked();
        DJISDKCache.getInstance().setValue(KeyHelper.getIntelligentFlightAssistantKey("HandGestureEnabled"), Boolean.valueOf(z), new DJISetCallback() {
            final ActivateGestureControlView bKD;

            {
                ActivateGestureControlView.this = activateGestureControlView0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        });
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateGestureControlView activateGestureControlView0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateGestureControlView activateGestureControlView0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {

        class com.dji.active.ui.ActivateGestureControlView.1 implements CompoundButton.OnCheckedChangeListener {
            final ActivateGestureControlView bKD;

            com.dji.active.ui.ActivateGestureControlView.1(ActivateGestureControlView activateGestureControlView0) {
            }

            @Override  // android.widget.CompoundButton$OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton0, boolean z) {
            }
        }

    }

    private void onCancelClick() {
    }
}

