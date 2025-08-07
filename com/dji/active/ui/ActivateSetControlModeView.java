package com.dji.active.ui;

import android.content.Context;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.widget.ImageView;
import android.widget.RadioGroup.OnCheckedChangeListener;
import android.widget.RadioGroup;
import android.widget.TextView;
import com.dji.active.IActiveInject;
import com.dji.active.R.id;
import com.dji.active.R.string;
import dji.common.error.DJIError;
import dji.log.DJILog;
import dji.midware.data.model.P3.DataRcSetControlMode.ControlMode;
import dji.sdksharedlib.listener.DJISetCallback;

public class ActivateSetControlModeView extends ActivateBaseView {
    class ModeResMap {
        final ActivateSetControlModeView bLI;
        int bLK;
        ControlMode bLL;
        int[] bLM;
        int[] bLN;
        int gb;

        public ModeResMap(ActivateSetControlModeView activateSetControlModeView0, int v, int v1, ControlMode dataRcSetControlMode$ControlMode0, int[] arr_v, int[] arr_v1) {
        }
    }

    class MyHandler extends Handler {
        final ActivateSetControlModeView bLI;

        private MyHandler(ActivateSetControlModeView activateSetControlModeView0) {
        }

        MyHandler(ActivateSetControlModeView activateSetControlModeView0, com.dji.active.ui.ActivateSetControlModeView.1 activateSetControlModeView$10) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
            super.handleMessage(message0);
            switch(message0.what) {
                case 1: {
                    this.bLI.bJH.Ht();
                    return;
                }
                case 2: {
                    this.bLI.bJH.fail(((String)message0.obj));
                    return;
                }
                case 3: {
                    this.bLI.updateView();
                    return;
                }
                default: {
                    return;
                }
            }
        }
    }

    private static final int bJN;
    private static final int bJO;
    private TextView bLA;
    private TextView bLB;
    private TextView bLC;
    private TextView bLD;
    private int bLE;
    int bLF;
    boolean bLG;
    private static final int bLH;
    private SparseArray bLr;
    private RadioGroup bLs;
    private TextView bLt;
    private ImageView bLu;
    private TextView bLv;
    private TextView bLw;
    private TextView bLx;
    private TextView bLy;
    private ImageView bLz;
    IActiveInject inject;
    private TextView mTvTitle;

    public ActivateSetControlModeView(Context context0) {
        super(context0);
        this.bLt = null;
        this.bLE = 0;
        this.bLF = 0;
        this.bLG = true;
    }

    public ActivateSetControlModeView(Context context0, AttributeSet attributeSet0) {
    }

    public ActivateSetControlModeView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void IN() {
    }

    public void IS() {
        ActivateCommonDialog activateCommonDialog0 = new ActivateCommonDialog(this.getContext());
        activateCommonDialog0.ar(this.getContext().getResources().getString(string.v2_activate_activate));
        activateCommonDialog0.eF(string.v2_active_dialog_control_mode_content);
        activateCommonDialog0.eG(string.v2_active_dialog_ok);
        activateCommonDialog0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new DialogInterface.OnClickListener() {
            final ActivateSetControlModeView bLI;

            @Override  // android.content.DialogInterface$OnClickListener
            public void onClick(DialogInterface dialogInterface0, int v) {
            }
        });
        activateCommonDialog0.eH(string.v2_active_dialog_cancel);
        activateCommonDialog0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new DialogInterface.OnClickListener() {
            final ActivateSetControlModeView bLI;

            @Override  // android.content.DialogInterface$OnClickListener
            public void onClick(DialogInterface dialogInterface0, int v) {
                ActivateSetControlModeView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bLI);
                dialogInterface0.dismiss();
            }
        });
        activateCommonDialog0.Io().setCancelable(false);
    }

    private void IT() {
    }

    @Override  // com.dji.active.ui.ActivateBaseView
    public void Ik() {

        class com.dji.active.ui.ActivateSetControlModeView.4 implements DJISetCallback {
            final ActivateSetControlModeView bLI;
            final ControlMode bLJ;

            com.dji.active.ui.ActivateSetControlModeView.4(ActivateSetControlModeView activateSetControlModeView0, ControlMode dataRcSetControlMode$ControlMode0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateSetControlModeView activateSetControlModeView0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateSetControlModeView activateSetControlModeView0, int v) {
    }

    private void initView() {
        this.mTvTitle = (TextView)this.findViewById(id.activate_control_mode_title);
        this.bLs = (RadioGroup)this.findViewById(id.activate_control_mode_group);
        this.bLt = (TextView)this.findViewById(id.activate_control_mode_img_title);
        this.bLu = (ImageView)this.findViewById(id.activate_control_mode_left_img);
        this.bLv = (TextView)this.findViewById(id.activate_control_mode_left_up);
        this.bLw = (TextView)this.findViewById(id.activate_control_mode_left_turn_left);
        this.bLx = (TextView)this.findViewById(id.activate_control_mode_left_turn_right);
        this.bLy = (TextView)this.findViewById(id.activate_control_mode_left_down);
        this.bLz = (ImageView)this.findViewById(id.activate_control_mode_right_img);
        this.bLA = (TextView)this.findViewById(id.activate_control_mode_right_up);
        this.bLB = (TextView)this.findViewById(id.activate_control_mode_right_turn_left);
        this.bLC = (TextView)this.findViewById(id.activate_control_mode_right_turn_right);
        this.bLD = (TextView)this.findViewById(id.activate_control_mode_right_down);
        try {
            this.bLs.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
                final ActivateSetControlModeView bLI;

                @Override  // android.widget.RadioGroup$OnCheckedChangeListener
                public void onCheckedChanged(RadioGroup radioGroup0, int v) {
                    this.bLI.bLF = v;
                    if(this.bLI.bLG) {
                        this.bLI.IS();
                    }
                    else {
                        this.bLI.bLE = this.bLI.bLF;
                        this.bLI.updateView();
                    }
                    this.bLI.bLG = true;
                }
            });
        }
        catch(Exception exception0) {
            DJILog.e("activate", exception0.toString(), new Object[0]);
        }
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    private void setRcControlModeReport(int v) {
    }

    private void updateView() {
        int v = this.bLE;
        if(v != 0) {
            ModeResMap activateSetControlModeView$ModeResMap0 = (ModeResMap)this.bLr.get(v);
            this.bLt.setText(activateSetControlModeView$ModeResMap0.bLK);
            this.bLu.setImageResource(activateSetControlModeView$ModeResMap0.bLM[0]);
            this.bLz.setImageResource(activateSetControlModeView$ModeResMap0.bLM[1]);
            this.bLv.setText(activateSetControlModeView$ModeResMap0.bLN[0]);
            this.bLw.setText(activateSetControlModeView$ModeResMap0.bLN[1]);
            this.bLx.setText(activateSetControlModeView$ModeResMap0.bLN[2]);
            this.bLy.setText(activateSetControlModeView$ModeResMap0.bLN[3]);
            this.bLA.setText(activateSetControlModeView$ModeResMap0.bLN[4]);
            this.bLB.setText(activateSetControlModeView$ModeResMap0.bLN[5]);
            this.bLC.setText(activateSetControlModeView$ModeResMap0.bLN[6]);
            this.bLD.setText(activateSetControlModeView$ModeResMap0.bLN[7]);
        }
    }
}

