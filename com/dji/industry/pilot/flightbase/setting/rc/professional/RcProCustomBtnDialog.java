package com.dji.industry.pilot.flightbase.setting.rc.professional;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.Window;
import android.view.WindowManager.LayoutParams;
import com.dji.industry.pandora.uikit.dialog.BaseDialog;
import com.dji.industry.pilot.utils.RxBusUtil;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import dji.common.remotecontroller.ProfessionalRC.Event;

public class RcProCustomBtnDialog extends BaseDialog {
    public static final String eoO;
    private static final int eoP;
    private static final boolean eoQ;
    private static RcProCustomBtnDialog eoR;
    private RcProCustomBtnContentView eoS;
    private Handler handler;

    static {
    }

    public RcProCustomBtnDialog(Context context0) {
    }

    public RcProCustomBtnDialog(Context context0, int v) {
    }

    private static void Wwwwwwwwwwww(DialogInterface dialogInterface0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcProCustomBtnDialog rcProCustomBtnDialog0, Window window0) {
    }

    public static RcProCustomBtnDialog getInstance(Context context0) {
    }

    private void init() {
    }

    public static void lambda$BYZtkVUDtHXPNUFlYCqadVf_ZyE(RcProCustomBtnDialog rcProCustomBtnDialog0, int v) {
    }

    public static void lambda$LdQQ5U_CDSiRxXzSmOjRcz0SheY(DialogInterface dialogInterface0) {
        RcProCustomBtnDialog.Wwwwwwwwwwww(dialogInterface0);
    }

    @Override  // android.app.Dialog
    protected void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        WindowManager.LayoutParams windowManager$LayoutParams0 = this.getWindow().getAttributes();
        windowManager$LayoutParams0.width = -1;
        windowManager$LayoutParams0.height = -1;
        windowManager$LayoutParams0.dimAmount = 0.0f;
        this.getWindow().setAttributes(windowManager$LayoutParams0);
    }

    @Subscribe(tags = {@Tag("tag_close_custom_button_dialog")}, thread = EventThread.MAIN_THREAD)
    public void onEventCloseDialog(Boolean boolean0) {
        if(this.isShowing()) {
            this.dismiss();
        }
    }

    public void onEventProfessionalButton(Event professionalRC$Event0) {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public void onStart() {
    }

    @Override  // android.app.Dialog
    protected void onStop() {
        try {
            this.handler.removeCallbacksAndMessages(null);
            RxBusUtil.unregister(this);
            RcProCustomBtnDialog.eoR = null;
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
        }
        super.onStop();
    }

    private void pu(int v) {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public void show() {
    }

    class com.dji.industry.pilot.flightbase.setting.rc.professional.RcProCustomBtnDialog.1 extends Handler {
        final RcProCustomBtnDialog eoT;

        com.dji.industry.pilot.flightbase.setting.rc.professional.RcProCustomBtnDialog.1(RcProCustomBtnDialog rcProCustomBtnDialog0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }


    class com.dji.industry.pilot.flightbase.setting.rc.professional.RcProCustomBtnDialog.2 {
        static final int[] ctD;

        static {
        }
    }

}

