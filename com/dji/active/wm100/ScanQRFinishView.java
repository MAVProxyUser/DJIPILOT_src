package com.dji.active.wm100;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import android.content.Intent;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import com.dji.active.ActivateUtils;
import com.dji.active.IActiveInject;
import com.dji.active.R.id;
import com.dji.active.R.string;
import com.dji.active.controller.DJIActiveLauncher;
import com.dji.active.ui.ActivateBaseView;
import com.dji.active.ui.ActivateCommonDialog;
import com.dji.active.ui.ActivateDataManager;
import com.dji.active.ui.DJIActiveActivity;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.manager.P3.ServiceManager;
import dji.midware.data.model.P3.DataFlycActiveStatus;
import dji.midware.data.model.common.DataAbstractGetPushActiveStatus.TYPE;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.util.DJIEventBusUtil;
import dji.publics.DJIObject.DJIPublicObject.FlycSnGetted;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class ScanQRFinishView extends ActivateBaseView implements View.OnClickListener {
    private TextView bPh;
    private Button bPi;
    ActivateCommonDialog bPj;
    Dialog bPk;
    IActiveInject inject;

    public ScanQRFinishView(Context context0, AttributeSet attributeSet0) {
    }

    private void Jv() {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ScanQRFinishView scanQRFinishView0) {
        scanQRFinishView0.Jv();
    }

    static Button Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ScanQRFinishView scanQRFinishView0) {
    }

    private void initView() {
    }

    @Override  // android.view.ViewGroup
    public void onAttachedToWindow() {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        if(view0.getId() == id.active_btn_next) {
            if(!ServiceManager.getInstance().isRemoteOK()) {
                Toast.makeText(this.getContext(), string.scan_qr_activate_no_connect, 1).show();
                return;
            }
            String s = this.inject.FY();
            if(!DJIActiveLauncher.getInstance().Hq().getSn().equals(s)) {
                this.bPi.setEnabled(true);
                Toast.makeText(this.getContext(), string.scan_qr_activate_no_connect, 1).show();
                return;
            }
            ActivateDataManager.getInstance().y(false);
            ActivateUtils.log("\n************startActive:from scan qr activate****************");
            Intent intent0 = new Intent(this.getContext(), DJIActiveActivity.class);
            intent0.setFlags(0x10000000);
            this.getContext().startActivity(intent0);
            this.bJH.Ht();
        }
    }

    @Override  // android.view.ViewGroup
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        DJIEventBusUtil.getDefault().unregister(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEvent3MainThread(FlycSnGetted dJIPublicObject$FlycSnGetted0) {
        if(dJIPublicObject$FlycSnGetted0 == FlycSnGetted.SUCCESS) {
            String s = this.inject.FY();
            if(DJIActiveLauncher.getInstance().Hq().getSn().equals(s)) {
                DataFlycActiveStatus dataFlycActiveStatus0 = new DataFlycActiveStatus();
                dataFlycActiveStatus0.setVersion(DataFlycActiveStatus.getInstance().getVersion());
                dataFlycActiveStatus0.setType(TYPE.GET);
                dataFlycActiveStatus0.start(new DJIDataCallBack(dataFlycActiveStatus0) {
                    final DataFlycActiveStatus bPl;
                    final ScanQRFinishView bPm;

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onFailure(Ccode ccode0) {

                        class com.dji.active.wm100.ScanQRFinishView.1.2 implements Runnable {
                            final com.dji.active.wm100.ScanQRFinishView.1 bPn;

                            com.dji.active.wm100.ScanQRFinishView.1.2() {
                                com.dji.active.wm100.ScanQRFinishView.1.this = scanQRFinishView$10;
                                super();
                            }

                            @Override
                            public void run() {
                            }
                        }

                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onSuccess(Object object0) {

                        class com.dji.active.wm100.ScanQRFinishView.1.1 implements Runnable {
                            final com.dji.active.wm100.ScanQRFinishView.1 bPn;

                            com.dji.active.wm100.ScanQRFinishView.1.1(com.dji.active.wm100.ScanQRFinishView.1 scanQRFinishView$10) {
                            }

                            @Override
                            public void run() {

                                class com.dji.active.wm100.ScanQRFinishView.1.1.1 implements DialogInterface.OnClickListener {
                                    final com.dji.active.wm100.ScanQRFinishView.1.1 bPo;

                                    com.dji.active.wm100.ScanQRFinishView.1.1.1(com.dji.active.wm100.ScanQRFinishView.1.1 scanQRFinishView$1$10) {
                                    }

                                    @Override  // android.content.DialogInterface$OnClickListener
                                    public void onClick(DialogInterface dialogInterface0, int v) {
                                        ActivateDataManager.getInstance().y(false);
                                        ((Activity)this.bPo.bPn.bPm.getContext()).finish();
                                    }
                                }

                            }
                        }

                    }
                });
                return;
            }
            this.bPj = new ActivateCommonDialog(this.getContext());
            this.bPj.eG(string.active_ok);
            this.bPj.ar(this.getContext().getResources().getString(string.v2_activate_activate));
            this.bPj.eF(string.scan_qr_activate_not_match);
            this.bPj.Io();
            return;
        }
        this.Jv();
    }
}

