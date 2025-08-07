package com.dji.active.ui;

import android.content.Context;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import android.util.AttributeSet;
import com.dji.active.R.string;
import com.dji.active.controller.BaseActiveDeviceController.DJIActiveDeviceListener;
import com.dji.active.controller.BaseActiveDeviceController;
import com.dji.active.controller.BaseActiveWebController.DJIActiveWebListener;
import com.dji.active.controller.BaseActiveWebController;
import com.dji.active.controller.DJIActiveLauncher;
import com.dji.active.controller.EagleActiveDeviceController;
import com.dji.active.controller.EagleActiveWebController;
import com.dji.active.controller.RtkDongleDeviceActiveController;
import com.dji.active.controller.RtkDongleWebActiveController;
import com.dji.active.model.DJIActiveSnModel.DJISnModel;
import com.dji.active.model.DJIActiveSnModel;
import dji.midware.data.config.P3.ProductType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class WM247ActivateAccountView extends BaseActivateAccountView {
    private DJIActiveWebListener bJA;
    private DJIActiveDeviceListener bJB;
    private boolean bJw;
    private DJIActiveSnModel bOA;
    private HashMap bOB;
    private HashMap bOC;
    List bOD;
    List bOE;
    private BaseActiveDeviceController bOu;
    private BaseActiveWebController bOv;
    private EagleActiveDeviceController bOw;
    private EagleActiveWebController bOx;
    private BaseActiveWebController bOy;
    private BaseActiveDeviceController bOz;

    public WM247ActivateAccountView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.bOB = new HashMap();
        this.bOC = new HashMap();
        this.bOD = new ArrayList();
        this.bOE = new ArrayList();
        this.bJw = false;
        this.bJA = new DJIActiveWebListener() {
            final WM247ActivateAccountView bOF;

            @Override  // com.dji.active.controller.BaseActiveWebController$DJIActiveWebListener
            public void GU() {

                class com.dji.active.ui.WM247ActivateAccountView.2.2 implements Runnable {
                    final com.dji.active.ui.WM247ActivateAccountView.2 bOG;

                    com.dji.active.ui.WM247ActivateAccountView.2.2() {
                        com.dji.active.ui.WM247ActivateAccountView.2.this = wM247ActivateAccountView$20;
                        super();
                    }

                    @Override
                    public void run() {
                        com.dji.active.ui.WM247ActivateAccountView.2.this.bOF.bNp.setText(string.v2_active_failure_retry);
                        com.dji.active.ui.WM247ActivateAccountView.2.this.bOF.A(true);
                        String s = com.dji.active.ui.WM247ActivateAccountView.2.this.bOF.getContext().getResources().getString(string.v2_active_failure_resolution);
                        Object[] arr_object = {com.dji.active.ui.WM247ActivateAccountView.2.this.bOF.getContext().getResources().getString(WM247ActivateAccountView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(com.dji.active.ui.WM247ActivateAccountView.2.this.bOF).GV().descIds)};
                        com.dji.active.ui.WM247ActivateAccountView.2.this.bOF.aC(String.format(s, arr_object));
                    }
                }

            }

            @Override  // com.dji.active.controller.BaseActiveWebController$DJIActiveWebListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIActiveSnModel dJIActiveSnModel0) {

                class com.dji.active.ui.WM247ActivateAccountView.2.1 implements Runnable {
                    final DJIActiveSnModel bGx;
                    final com.dji.active.ui.WM247ActivateAccountView.2 bOG;

                    com.dji.active.ui.WM247ActivateAccountView.2.1(DJIActiveSnModel dJIActiveSnModel0) {
                        com.dji.active.ui.WM247ActivateAccountView.2.this = wM247ActivateAccountView$20;
                        this.bGx = dJIActiveSnModel0;
                        super();
                    }

                    @Override
                    public void run() {
                    }
                }

            }
        };
        this.bJB = new DJIActiveDeviceListener() {
            final WM247ActivateAccountView bOF;

            @Override  // com.dji.active.controller.BaseActiveDeviceController$DJIActiveDeviceListener
            public void GU() {
                com.dji.active.ui.WM247ActivateAccountView.3.2 wM247ActivateAccountView$3$20 = new Runnable() {
                    final com.dji.active.ui.WM247ActivateAccountView.3 bOH;

                    @Override
                    public void run() {
                    }
                };
                this.bOF.post(wM247ActivateAccountView$3$20);
            }

            @Override  // com.dji.active.controller.BaseActiveDeviceController$DJIActiveDeviceListener
            public void onSuccess() {

                class com.dji.active.ui.WM247ActivateAccountView.3.1 implements Runnable {
                    final com.dji.active.ui.WM247ActivateAccountView.3 bOH;

                    com.dji.active.ui.WM247ActivateAccountView.3.1() {
                        com.dji.active.ui.WM247ActivateAccountView.3.this = wM247ActivateAccountView$30;
                        super();
                    }

                    @Override
                    public void run() {
                    }
                }

            }
        };
        HashMap hashMap0 = DJIActiveLauncher.getInstance().GY();
        for(Object object0: hashMap0.keySet()) {
            String s = (String)object0;
            if(((DJISnModel)hashMap0.get(s)).deviceType == 26) {
                this.bOB.put(s, hashMap0.get(s));
                continue;
            }
            this.bOC.put(s, hashMap0.get(s));
        }
        if(ActivateDataManager.getInstance().It()) {
            this.bOx = new EagleActiveWebController(this.getContext(), this.bJA);
            this.bOx.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bOC);
            this.bOD.add(this.bOx);
            this.bOw = new EagleActiveDeviceController(this.getContext(), this.bJB);
            this.bOE.add(this.bOw);
        }
        if(this.bOB.size() > 0) {
            this.bOv = new RtkDongleWebActiveController(this.getContext(), this.bJA);
            this.bOv.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bOB);
            this.bOD.add(this.bOv);
            this.bOu = new RtkDongleDeviceActiveController(this.getContext(), this.bJB);
            this.bOE.add(this.bOu);
        }
        if(this.bOD.size() > 0 && this.bOE.size() > 0) {
            this.bOy = (BaseActiveWebController)this.bOD.remove(0);
            this.bOz = (BaseActiveDeviceController)this.bOE.remove(0);
            this.bNq = ActiveState.bNI;
        }
        this.log("web controller size:" + this.bOD.size() + " device controller size: " + this.bOD.size());
    }

    @Override  // com.dji.active.ui.BaseActivateAccountView
    protected void Ie() {
        BaseActiveWebController baseActiveWebController0 = this.bOv;
        if(baseActiveWebController0 != null) {
            baseActiveWebController0.h(true);
        }
        EagleActiveWebController eagleActiveWebController0 = this.bOx;
        if(eagleActiveWebController0 != null) {
            eagleActiveWebController0.h(true);
        }
    }

    @Override  // com.dji.active.ui.BaseActivateAccountView
    public void If() {
    }

    private void Ig() {
    }

    private void Ii() {
        this.bNp.setText(string.v2_activate_activate);
        this.A(true);
        this.Uuuuuuuuuuu(string.v2_active_dialog_need_internet, string.v2_active_dialog_22);
    }

    private void Ij() {

        class com.dji.active.ui.WM247ActivateAccountView.4 implements Runnable {
            final WM247ActivateAccountView bOF;

            com.dji.active.ui.WM247ActivateAccountView.4(WM247ActivateAccountView wM247ActivateAccountView0) {
            }

            @Override
            public void run() {
            }
        }

    }

    private void Jq() {
        this.bNp.setText(string.v2_activate_activate);
        this.A(true);
        this.aC(this.eJ(string.v2_active_remote_success_rtkdongle));
    }

    private void Uuuuuuuuuuu(int v, int v1) {

        class com.dji.active.ui.WM247ActivateAccountView.1 implements DialogInterface.OnClickListener {
            final WM247ActivateAccountView bOF;

            com.dji.active.ui.WM247ActivateAccountView.1(WM247ActivateAccountView wM247ActivateAccountView0) {
            }

            @Override  // android.content.DialogInterface$OnClickListener
            public void onClick(DialogInterface dialogInterface0, int v) {
            }
        }

    }

    static BaseActiveDeviceController Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WM247ActivateAccountView wM247ActivateAccountView0) {
        return wM247ActivateAccountView0.bOz;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WM247ActivateAccountView wM247ActivateAccountView0) {
    }

    static BaseActiveDeviceController Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WM247ActivateAccountView wM247ActivateAccountView0, BaseActiveDeviceController baseActiveDeviceController0) {
    }

    static BaseActiveWebController Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WM247ActivateAccountView wM247ActivateAccountView0) {
    }

    static BaseActiveWebController Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WM247ActivateAccountView wM247ActivateAccountView0, BaseActiveWebController baseActiveWebController0) {
    }

    static DJIActiveSnModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WM247ActivateAccountView wM247ActivateAccountView0, DJIActiveSnModel dJIActiveSnModel0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WM247ActivateAccountView wM247ActivateAccountView0, String s) {
    }

    @Override  // com.dji.active.ui.BaseActivateAccountView
    protected ProductType getProductType() {
    }

    @Override  // com.dji.active.ui.BaseActivateAccountView
    protected String getSn() {
    }

    private void log(String s) {
    }

    @Override  // com.dji.active.ui.BaseActivateAccountView
    protected void n(boolean z) {
    }

    @Override  // com.dji.active.ActivateStatusListener
    public void onPause() {
    }
}

