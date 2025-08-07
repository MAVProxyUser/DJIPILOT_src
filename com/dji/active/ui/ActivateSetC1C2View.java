package com.dji.active.ui;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.Spinner;
import com.dji.active.IActiveInject;
import com.dji.active.R.drawable;
import com.dji.active.R.layout;
import com.dji.active.R.string;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.ProductType;
import dji.midware.data.manager.P3.DJIProductManager;
import dji.midware.data.model.P3.DataRcGetCustomFuction;
import dji.midware.data.model.P3.DataRcSetCustomFuction.DJICustomType;
import dji.midware.interfaces.DJIDataCallBack;

public class ActivateSetC1C2View extends ActivateBaseView {
    class MyHandler extends Handler {
        final ActivateSetC1C2View bLp;

        private MyHandler(ActivateSetC1C2View activateSetC1C2View0) {
        }

        MyHandler(ActivateSetC1C2View activateSetC1C2View0, com.dji.active.ui.ActivateSetC1C2View.1 activateSetC1C2View$10) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    private ImageView bJM;
    private static final int bJN;
    private static final int bJO;
    private DJICustomType[] bLl;
    private Spinner bLm;
    private Spinner bLn;
    private static final int bLo;
    IActiveInject inject;

    public ActivateSetC1C2View(Context context0, AttributeSet attributeSet0) {
    }

    private void IN() {
        if(this.isInEditMode()) {
            return;
        }
        this.bLl = this.inject.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(true, this.getContext());
        ProductType productType0 = DJIProductManager.getInstance().dpo();
        int v = this.bLl.length;
        String[] arr_s = new String[v];
        String[] arr_s1 = new String[v];
        int[] arr_v = this.inject.Gm();
        for(int v1 = 0; v1 < v; ++v1) {
            int v2 = this.inject.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bLl[v1]);
            String s = v2 == 0 ? String.valueOf(this.bLl[v1]) : this.getContext().getString(v2);
            arr_s[v1] = s;
            arr_s1[v1] = s;
            if(this.bLl[v1].value() == arr_v[0]) {
                arr_s[v1] = arr_s[v1] + this.getContext().getString(string.activate_setting_recommand);
            }
            if(this.bLl[v1].value() == arr_v[1]) {
                arr_s1[v1] = arr_s1[v1] + this.getContext().getString(string.activate_setting_recommand);
            }
        }
        ArrayAdapter arrayAdapter0 = new ArrayAdapter(this.getContext(), layout.v2_active_wifi_spinner_layout, arr_s);
        this.bLm.setAdapter(arrayAdapter0);
        ArrayAdapter arrayAdapter1 = new ArrayAdapter(this.getContext(), layout.v2_active_wifi_spinner_layout, arr_s1);
        this.bLn.setAdapter(arrayAdapter1);
        this.Uuuuuuuuuu(arr_v[0], arr_v[1]);
        if(this.inject.isKumquatSeries(DJIProductManager.getInstance().dpo())) {
            this.bJM.setImageResource(drawable.activate_set_c1c2_kumquat);
            return;
        }
        if(productType0 == ProductType.Mammoth) {
            this.bJM.setImageResource(drawable.active_wm100_rc_setting_fn_c);
        }
    }

    @Override  // com.dji.active.ui.ActivateBaseView
    public void Ik() {

        class com.dji.active.ui.ActivateSetC1C2View.2 implements DJIDataCallBack {
            final ActivateSetC1C2View bLp;

            com.dji.active.ui.ActivateSetC1C2View.2(ActivateSetC1C2View activateSetC1C2View0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {

                class com.dji.active.ui.ActivateSetC1C2View.2.1 implements DJIDataCallBack {
                    final com.dji.active.ui.ActivateSetC1C2View.2 bLq;

                    com.dji.active.ui.ActivateSetC1C2View.2.1(com.dji.active.ui.ActivateSetC1C2View.2 activateSetC1C2View$20) {
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onFailure(Ccode ccode0) {
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onSuccess(Object object0) {
                    }
                }

            }
        }

    }

    private void Uuuuuuuuuu(int v, int v1) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivateSetC1C2View activateSetC1C2View0, int v, int v1) {
    }

    private int eM(int v) {
    }

    private void initView() {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    private void updateView() {
        DataRcGetCustomFuction.getInstance().start(new DJIDataCallBack() {
            final ActivateSetC1C2View bLp;

            {
                ActivateSetC1C2View.this = activateSetC1C2View0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }
}

