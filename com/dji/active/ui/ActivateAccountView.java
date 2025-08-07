package com.dji.active.ui;

import android.content.Context;
import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import com.dji.active.IActiveInject;
import com.dji.active.R.string;
import com.dji.active.controller.BaseActiveDeviceController.DJIActiveDeviceListener;
import com.dji.active.controller.BaseActiveDeviceController;
import com.dji.active.controller.BaseActiveWebController.DJIActiveWebListener;
import com.dji.active.controller.BaseActiveWebController;
import com.dji.active.controller.PayloadActiveDeviceController;
import com.dji.active.controller.PayloadActiveWebController;
import com.dji.active.model.DJIActiveSnModel;
import dji.midware.data.config.P3.ProductType;
import dji.midware.data.manager.P3.DataCameraEvent;

public class ActivateAccountView extends BaseActivateAccountView {
    private DJIActiveSnModel bGM;
    private DJIActiveWebListener bJA;
    private DJIActiveDeviceListener bJB;
    private BaseActiveWebController bJp;
    private BaseActiveDeviceController bJq;
    private PayloadActiveWebController bJr;
    private PayloadActiveDeviceController bJs;
    private ProductType bJt;
    private boolean bJu;
    private final int bJv;
    private boolean bJw;
    Handler bJx;
    private DJIActiveWebListener bJy;
    private DJIActiveDeviceListener bJz;
    private IActiveInject inject;
    private Context mContext;

    public ActivateAccountView(Context context0, AttributeSet attributeSet0) {
    }

    @Override  // com.dji.active.ui.BaseActivateAccountView
    protected void Ie() {
    }

    @Override  // com.dji.active.ui.BaseActivateAccountView
    public void If() {
    }

    private void Ig() {
    }

    private void Ih() {
    }

    private void Ii() {
        int v;
        this.bNp.setText(string.v2_activate_activate);
        this.A(true);
        if(this.inject.Gx()) {
            v = string.v2_active_need_connect_internet_osmo;
        }
        else {
            v = this.bJt == ProductType.P34K ? string.v2_active_need_connect_internet_p3 : string.v2_active_dialog_22;
        }
        this.Uuuuuuuuuuu(string.v2_active_dialog_need_internet, v);
    }

    private void Ij() {

        class com.dji.active.ui.ActivateAccountView.7 implements Runnable {
            final ActivateAccountView bJC;

            com.dji.active.ui.ActivateAccountView.7(ActivateAccountView activateAccountView0) {
            }

            @Override
            public void run() {
                this.bJC.Ji();
                if(this.bJC.mDialog != null) {
                    this.bJC.mDialog.dismiss();
                }
            }
        }

    }

    private void Uuuuuuuuuuu(int v, int v1) {

        class com.dji.active.ui.ActivateAccountView.1 implements DialogInterface.OnClickListener {
            final ActivateAccountView bJC;

            com.dji.active.ui.ActivateAccountView.1() {
                ActivateAccountView.this = activateAccountView0;
                super();
            }

            @Override  // android.content.DialogInterface$OnClickListener
            public void onClick(DialogInterface dialogInterface0, int v) {
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateAccountView activateAccountView0) {
    }

    static PayloadActiveWebController Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateAccountView activateAccountView0) {
    }

    static DJIActiveSnModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateAccountView activateAccountView0, DJIActiveSnModel dJIActiveSnModel0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateAccountView activateAccountView0, String s) {
        activateAccountView0.log(s);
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

    @Override  // com.dji.active.ui.BaseActivateAccountView
    protected void onAttachedToWindow() {
    }

    public void onEvent3MainThread(DataCameraEvent dataCameraEvent0) {
    }

    @Override  // com.dji.active.ActivateStatusListener
    public void onPause() {
    }

    class com.dji.active.ui.ActivateAccountView.2 extends Handler {
        final ActivateAccountView bJC;

        com.dji.active.ui.ActivateAccountView.2(ActivateAccountView activateAccountView0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }


    class com.dji.active.ui.ActivateAccountView.3 implements DJIActiveWebListener {
        final ActivateAccountView bJC;

        com.dji.active.ui.ActivateAccountView.3() {
            ActivateAccountView.this = activateAccountView0;
            super();
        }

        @Override  // com.dji.active.controller.BaseActiveWebController$DJIActiveWebListener
        public void GU() {

            class com.dji.active.ui.ActivateAccountView.3.2 implements Runnable {
                final com.dji.active.ui.ActivateAccountView.3 bJD;

                com.dji.active.ui.ActivateAccountView.3.2(com.dji.active.ui.ActivateAccountView.3 activateAccountView$30) {
                }

                @Override
                public void run() {
                }
            }

        }

        @Override  // com.dji.active.controller.BaseActiveWebController$DJIActiveWebListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIActiveSnModel dJIActiveSnModel0) {

            class com.dji.active.ui.ActivateAccountView.3.1 implements Runnable {
                final DJIActiveSnModel bGx;
                final com.dji.active.ui.ActivateAccountView.3 bJD;

                com.dji.active.ui.ActivateAccountView.3.1(DJIActiveSnModel dJIActiveSnModel0) {
                    com.dji.active.ui.ActivateAccountView.3.this = activateAccountView$30;
                    this.bGx = dJIActiveSnModel0;
                    super();
                }

                @Override
                public void run() {
                }
            }

        }
    }


    class com.dji.active.ui.ActivateAccountView.4 implements DJIActiveDeviceListener {
        final ActivateAccountView bJC;

        com.dji.active.ui.ActivateAccountView.4(ActivateAccountView activateAccountView0) {
        }

        @Override  // com.dji.active.controller.BaseActiveDeviceController$DJIActiveDeviceListener
        public void GU() {

            class com.dji.active.ui.ActivateAccountView.4.1 implements Runnable {
                final com.dji.active.ui.ActivateAccountView.4 bJE;

                com.dji.active.ui.ActivateAccountView.4.1(com.dji.active.ui.ActivateAccountView.4 activateAccountView$40) {
                }

                @Override
                public void run() {
                }
            }

        }

        @Override  // com.dji.active.controller.BaseActiveDeviceController$DJIActiveDeviceListener
        public void onSuccess() {
        }
    }


    class com.dji.active.ui.ActivateAccountView.5 implements DJIActiveWebListener {
        final ActivateAccountView bJC;

        com.dji.active.ui.ActivateAccountView.5() {
            ActivateAccountView.this = activateAccountView0;
            super();
        }

        @Override  // com.dji.active.controller.BaseActiveWebController$DJIActiveWebListener
        public void GU() {

            class com.dji.active.ui.ActivateAccountView.5.2 implements Runnable {
                final com.dji.active.ui.ActivateAccountView.5 bJF;

                com.dji.active.ui.ActivateAccountView.5.2(com.dji.active.ui.ActivateAccountView.5 activateAccountView$50) {
                }

                @Override
                public void run() {
                    ActivateAccountView.this.bNp.setText(string.v2_active_failure_retry);
                    ActivateAccountView.this.A(true);
                    String s = ActivateAccountView.this.getContext().getResources().getString(string.v2_active_failure_resolution);
                    Object[] arr_object = {ActivateAccountView.this.getContext().getResources().getString(ActivateAccountView.this.bJp.GV().descIds)};
                    ActivateAccountView.this.aC(String.format(s, arr_object));
                }
            }

        }

        @Override  // com.dji.active.controller.BaseActiveWebController$DJIActiveWebListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIActiveSnModel dJIActiveSnModel0) {

            class com.dji.active.ui.ActivateAccountView.5.1 implements Runnable {
                final DJIActiveSnModel bGx;
                final com.dji.active.ui.ActivateAccountView.5 bJF;

                com.dji.active.ui.ActivateAccountView.5.1(com.dji.active.ui.ActivateAccountView.5 activateAccountView$50, DJIActiveSnModel dJIActiveSnModel0) {
                }

                @Override
                public void run() {
                }
            }

        }
    }


    class com.dji.active.ui.ActivateAccountView.6 implements DJIActiveDeviceListener {
        final ActivateAccountView bJC;

        com.dji.active.ui.ActivateAccountView.6(ActivateAccountView activateAccountView0) {
        }

        @Override  // com.dji.active.controller.BaseActiveDeviceController$DJIActiveDeviceListener
        public void GU() {

            class com.dji.active.ui.ActivateAccountView.6.2 implements Runnable {
                final com.dji.active.ui.ActivateAccountView.6 bJG;

                com.dji.active.ui.ActivateAccountView.6.2() {
                    com.dji.active.ui.ActivateAccountView.6.this = activateAccountView$60;
                    super();
                }

                @Override
                public void run() {
                    com.dji.active.ui.ActivateAccountView.6.this.bJC.bNp.setText(string.v2_active_failure_retry);
                    com.dji.active.ui.ActivateAccountView.6.this.bJC.A(true);
                    String s = com.dji.active.ui.ActivateAccountView.6.this.bJC.getContext().getResources().getString(string.v2_active_failure_resolution);
                    Object[] arr_object = {com.dji.active.ui.ActivateAccountView.6.this.bJC.getContext().getResources().getString(com.dji.active.ui.ActivateAccountView.6.this.bJC.bJp.GV().descIds)};
                    com.dji.active.ui.ActivateAccountView.6.this.bJC.aC(String.format(s, arr_object));
                }
            }

        }

        @Override  // com.dji.active.controller.BaseActiveDeviceController$DJIActiveDeviceListener
        public void onSuccess() {

            class com.dji.active.ui.ActivateAccountView.6.1 implements Runnable {
                final com.dji.active.ui.ActivateAccountView.6 bJG;

                com.dji.active.ui.ActivateAccountView.6.1(com.dji.active.ui.ActivateAccountView.6 activateAccountView$60) {
                }

                @Override
                public void run() {
                }
            }

        }
    }

}

