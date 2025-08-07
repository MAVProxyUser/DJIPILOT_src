package com.dji.industry.pilot.flightbase.setting.hd.items;

import android.content.Context;
import android.util.AttributeSet;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell.OnItemSelectedListener;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.view.CommonAlertDialog.OnClickListener;
import dji.common.product.Model;
import dji.common.remotecontroller.RCMode;
import dji.keysdk.DJIKey;

public class AppOutputModeWidget extends SpinnerCell implements OnItemSelectedListener, KeyView {
    private Model dFC;
    private DJIKey dTY;
    private static final int dZe;
    private static final int dZf;
    private static final int dZg;
    private static final int dZh;
    private static final float dZi;
    private static final float dZj;
    private DJIKey dZk;
    private DJIKey dZl;
    private DJIKey dZm;
    private boolean dZn;
    private RCMode dZo;
    private float dZp;
    private float dZq;
    private static final String[] dZr;
    private static final String[] dZs;
    private KeyPresenter dtQ;
    private DJIKey dtv;
    private boolean mHasFocus;

    static {
    }

    public AppOutputModeWidget(Context context0) {
    }

    public AppOutputModeWidget(Context context0, AttributeSet attributeSet0) {
    }

    private void Mmmmmmmmmm(int v, int v1) {
    }

    private void Mmmmmmmmmmm(int v, int v1) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppOutputModeWidget appOutputModeWidget0, int v) {
    }

    private void aBb() {
    }

    private void aGr() {
    }

    public void initialize() {
    }

    private void oF(int v) {

        class com.dji.industry.pilot.flightbase.setting.hd.items.AppOutputModeWidget.1 implements OnClickListener {
            final AppOutputModeWidget dZt;
            final int dtF;

            com.dji.industry.pilot.flightbase.setting.hd.items.AppOutputModeWidget.1(AppOutputModeWidget appOutputModeWidget0, int v) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
            }
        }

    }

    private void oG(int v) {
        this.setOnItemSelectedListener(null);
        this.iL(v);
        this.setOnItemSelectedListener(this);
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if(this.isInEditMode()) {
            return;
        }
        this.dtQ.onStart();
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SpinnerCell$OnItemSelectedListener
    public void onItemSelected(SpinnerCell spinnerCell0, int v, int v1, String s) {
    }

    @Override  // android.view.View
    public void onWindowFocusChanged(boolean z) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
        if(!dJIKey0.equals(this.dTY) && !dJIKey0.equals(this.dtv)) {
            if(dJIKey0.equals(this.dZk)) {
                this.aGr();
                return;
            }
            if(dJIKey0.equals(this.dZm)) {
                switch(Float.floatToIntBits(this.dZq)) {
                    case 0: {
                        this.oG(1);
                        return;
                    }
                    case 0x3F800000: {
                        break;
                    }
                    default: {
                        return;
                    }
                }
                this.oG(0);
                return;
            }
            if(dJIKey0.equals(this.dZl)) {
                switch(Float.floatToIntBits(this.dZp)) {
                    case 0: {
                        this.oG(1);
                        return;
                    }
                    case 0x3F800000: {
                        break;
                    }
                    default: {
                        return;
                    }
                }
                this.oG(0);
                return;
            }
        }
        else {
            this.aBb();
        }
    }
}

