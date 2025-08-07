package com.dji.active.controller;

import android.content.Context;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface.OnDismissListener;
import android.content.DialogInterface;
import android.widget.CompoundButton.OnCheckedChangeListener;
import android.widget.CompoundButton;
import com.dji.active.IActiveInject;
import com.dji.active.model.DJIActiveSnModel;
import com.dji.active.ui.ActivateCommonDialog;
import dji.thirdparty.afinal.FinalDb;
import dji.thirdparty.rx.functions.Action0;
import java.util.HashMap;
import java.util.List;

public class ActiveOfflineManager {
    private IActiveInject activeInject;
    private boolean bGr;
    private boolean bGs;
    final FinalDb bGt;
    private ActivateCommonDialog bGu;
    private boolean bGv;
    private Context context;

    public ActiveOfflineManager(Context context0) {

        class com.dji.active.controller.ActiveOfflineManager.1 implements Runnable {
            final ActiveOfflineManager bGw;

            com.dji.active.controller.ActiveOfflineManager.1(ActiveOfflineManager activeOfflineManager0) {
            }

            @Override
            public void run() {
            }
        }

    }

    public boolean GT() {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkkk(List list0) {

        class com.dji.active.controller.ActiveOfflineManager.3 implements CompoundButton.OnCheckedChangeListener {
            final ActiveOfflineManager bGw;

            com.dji.active.controller.ActiveOfflineManager.3(ActiveOfflineManager activeOfflineManager0) {
            }

            @Override  // android.widget.CompoundButton$OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton0, boolean z) {
            }
        }


        class com.dji.active.controller.ActiveOfflineManager.4 implements DialogInterface.OnClickListener {
            final ActiveOfflineManager bGw;
            final List bGz;

            com.dji.active.controller.ActiveOfflineManager.4(List list0) {
                ActiveOfflineManager.this = activeOfflineManager0;
                this.bGz = list0;
                super();
            }

            @Override  // android.content.DialogInterface$OnClickListener
            public void onClick(DialogInterface dialogInterface0, int v) {
            }
        }


        class com.dji.active.controller.ActiveOfflineManager.5 implements DialogInterface.OnDismissListener {
            final ActiveOfflineManager bGw;

            com.dji.active.controller.ActiveOfflineManager.5(ActiveOfflineManager activeOfflineManager0) {
            }

            @Override  // android.content.DialogInterface$OnDismissListener
            public void onDismiss(DialogInterface dialogInterface0) {
            }
        }


        class com.dji.active.controller.ActiveOfflineManager.6 implements DialogInterface.OnClickListener {
            final ActiveOfflineManager bGw;

            com.dji.active.controller.ActiveOfflineManager.6(ActiveOfflineManager activeOfflineManager0) {
            }

            @Override  // android.content.DialogInterface$OnClickListener
            public void onClick(DialogInterface dialogInterface0, int v) {
            }
        }


        class com.dji.active.controller.ActiveOfflineManager.7 implements Action0 {
            final ActiveOfflineManager bGw;

            com.dji.active.controller.ActiveOfflineManager.7(ActiveOfflineManager activeOfflineManager0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action0
            public void call() {
            }
        }

    }

    private void Kkkkkkkkkkkkkkkkkkkkkkkkk(List list0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0) {

        class com.dji.active.controller.ActiveOfflineManager.13 implements DJIActiveWebListener {
            final ActiveOfflineManager bGw;

            com.dji.active.controller.ActiveOfflineManager.13() {
                ActiveOfflineManager.this = activeOfflineManager0;
                super();
            }

            @Override  // com.dji.active.controller.BaseActiveWebController$DJIActiveWebListener
            public void GU() {
            }

            @Override  // com.dji.active.controller.BaseActiveWebController$DJIActiveWebListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIActiveSnModel dJIActiveSnModel0) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0) {

        class com.dji.active.controller.ActiveOfflineManager.11 implements DJIActiveWebListener {
            final ActiveOfflineManager bGw;

            com.dji.active.controller.ActiveOfflineManager.11(ActiveOfflineManager activeOfflineManager0) {
            }

            @Override  // com.dji.active.controller.BaseActiveWebController$DJIActiveWebListener
            public void GU() {
                ActiveOfflineManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bGw, "reportEagleServer failure");
            }

            @Override  // com.dji.active.controller.BaseActiveWebController$DJIActiveWebListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIActiveSnModel dJIActiveSnModel0) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0) {
        BaseActiveWebController baseActiveWebController0 = new BaseActiveWebController(this.context, new DJIActiveWebListener() {
            final ActiveOfflineManager bGw;

            {
                ActiveOfflineManager.this = activeOfflineManager0;
                super();
            }

            @Override  // com.dji.active.controller.BaseActiveWebController$DJIActiveWebListener
            public void GU() {
            }

            @Override  // com.dji.active.controller.BaseActiveWebController$DJIActiveWebListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIActiveSnModel dJIActiveSnModel0) {
            }
        });
        baseActiveWebController0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(hashMap0);
        try {
            baseActiveWebController0.i(true);
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
        }
    }

    static ActivateCommonDialog Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActiveOfflineManager activeOfflineManager0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIActiveSnModel dJIActiveSnModel0) {

        class com.dji.active.controller.ActiveOfflineManager.14 implements DJIActiveDeviceListener {
            final ActiveOfflineManager bGw;
            final DJIActiveSnModel bGx;

            com.dji.active.controller.ActiveOfflineManager.14(ActiveOfflineManager activeOfflineManager0, DJIActiveSnModel dJIActiveSnModel0) {
            }

            @Override  // com.dji.active.controller.BaseActiveDeviceController$DJIActiveDeviceListener
            public void GU() {
            }

            @Override  // com.dji.active.controller.BaseActiveDeviceController$DJIActiveDeviceListener
            public void onSuccess() {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0) {
    }

    static IActiveInject Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActiveOfflineManager activeOfflineManager0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActiveOfflineManager activeOfflineManager0, HashMap hashMap0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIActiveSnModel dJIActiveSnModel0) {

        class com.dji.active.controller.ActiveOfflineManager.12 implements DJIActiveDeviceListener {
            final ActiveOfflineManager bGw;
            final DJIActiveSnModel bGx;

            com.dji.active.controller.ActiveOfflineManager.12(ActiveOfflineManager activeOfflineManager0, DJIActiveSnModel dJIActiveSnModel0) {
            }

            @Override  // com.dji.active.controller.BaseActiveDeviceController$DJIActiveDeviceListener
            public void GU() {
                ActiveOfflineManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bGw, "reportEagleDevice failure");
            }

            @Override  // com.dji.active.controller.BaseActiveDeviceController$DJIActiveDeviceListener
            public void onSuccess() {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HashMap hashMap0) {

        class com.dji.active.controller.ActiveOfflineManager.2 implements Runnable {
            final ActiveOfflineManager bGw;
            final HashMap bGy;

            com.dji.active.controller.ActiveOfflineManager.2(ActiveOfflineManager activeOfflineManager0, HashMap hashMap0) {
            }

            @Override
            public void run() {
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActiveOfflineManager activeOfflineManager0, DJIActiveSnModel dJIActiveSnModel0) {
        activeOfflineManager0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIActiveSnModel0);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActiveOfflineManager activeOfflineManager0, HashMap hashMap0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIActiveSnModel dJIActiveSnModel0) {

        class com.dji.active.controller.ActiveOfflineManager.10 implements DJIActiveDeviceListener {
            final ActiveOfflineManager bGw;

            com.dji.active.controller.ActiveOfflineManager.10() {
                ActiveOfflineManager.this = activeOfflineManager0;
                super();
            }

            @Override  // com.dji.active.controller.BaseActiveDeviceController$DJIActiveDeviceListener
            public void GU() {
            }

            @Override  // com.dji.active.controller.BaseActiveDeviceController$DJIActiveDeviceListener
            public void onSuccess() {
            }
        }

    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActiveOfflineManager activeOfflineManager0) {
        return activeOfflineManager0.bGs;
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActiveOfflineManager activeOfflineManager0, boolean z) {
    }

    static Context Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActiveOfflineManager activeOfflineManager0) {
    }

    static ActivateCommonDialog Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActiveOfflineManager activeOfflineManager0, ActivateCommonDialog activateCommonDialog0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActiveOfflineManager activeOfflineManager0, DJIActiveSnModel dJIActiveSnModel0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActiveOfflineManager activeOfflineManager0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActiveOfflineManager activeOfflineManager0, HashMap hashMap0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActiveOfflineManager activeOfflineManager0, List list0) {
        activeOfflineManager0.Kkkkkkkkkkkkkkkkkkkkkkkkk(list0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIActiveSnModel dJIActiveSnModel0) {
        BaseActiveDeviceController baseActiveDeviceController0 = new BaseActiveDeviceController(this.context, new DJIActiveDeviceListener(dJIActiveSnModel0) {
            final ActiveOfflineManager bGw;
            final DJIActiveSnModel bGx;

            @Override  // com.dji.active.controller.BaseActiveDeviceController$DJIActiveDeviceListener
            public void GU() {
            }

            @Override  // com.dji.active.controller.BaseActiveDeviceController$DJIActiveDeviceListener
            public void onSuccess() {
            }
        });
        baseActiveDeviceController0.g(false);
        baseActiveDeviceController0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIActiveSnModel0);
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActiveOfflineManager activeOfflineManager0, boolean z) {
    }

    private void log(String s) {
    }
}

