package com.dji.industry.pilot.flightbase.setting.hd.items;

import android.content.Context;
import android.util.AttributeSet;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.uikit.widget.cell.SeekBarCell.OnSeekBarChangeListener;
import com.dji.industry.pandora.uikit.widget.cell.SeekBarCell;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.view.CommonAlertDialog.OnClickListener;
import dji.common.product.Model;
import dji.common.remotecontroller.RCMode;
import dji.keysdk.DJIKey;
import io.reactivex.disposables.CompositeDisposable;

public class LightBridgeVideoPortBandWidthWidget extends SeekBarCell implements OnSeekBarChangeListener, KeyView {
    private Model dFC;
    private DJIKey dTY;
    private DJIKey dZk;
    private DJIKey dZl;
    private DJIKey dZm;
    private boolean dZn;
    private RCMode dZo;
    private float dZp;
    private float dZq;
    private KeyPresenter dtQ;
    private DJIKey dtv;
    private static final int eav;
    private static final int eaw;
    private String[] eax;
    private String[] eay;
    private CompositeDisposable mCompositeDisposable;

    public LightBridgeVideoPortBandWidthWidget(Context context0) {
    }

    public LightBridgeVideoPortBandWidthWidget(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.eax = new String[2];
        this.eay = new String[2];
        this.initialize();
    }

    private int Uuu(float f) {
    }

    private void Wwwwwwwwwwwwwwwwww(int v, Boolean boolean0) throws Exception {

        class com.dji.industry.pilot.flightbase.setting.hd.items.LightBridgeVideoPortBandWidthWidget.1 implements OnClickListener {
            final LightBridgeVideoPortBandWidthWidget eaz;

            com.dji.industry.pilot.flightbase.setting.hd.items.LightBridgeVideoPortBandWidthWidget.1(LightBridgeVideoPortBandWidthWidget lightBridgeVideoPortBandWidthWidget0) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
            }
        }


        class com.dji.industry.pilot.flightbase.setting.hd.items.LightBridgeVideoPortBandWidthWidget.2 implements OnClickListener {
            final LightBridgeVideoPortBandWidthWidget eaz;

            com.dji.industry.pilot.flightbase.setting.hd.items.LightBridgeVideoPortBandWidthWidget.2() {
                LightBridgeVideoPortBandWidthWidget.this = lightBridgeVideoPortBandWidthWidget0;
                super();
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwww(int v, Boolean boolean0) throws Exception {

        class com.dji.industry.pilot.flightbase.setting.hd.items.LightBridgeVideoPortBandWidthWidget.3 implements OnClickListener {
            final LightBridgeVideoPortBandWidthWidget eaz;

            com.dji.industry.pilot.flightbase.setting.hd.items.LightBridgeVideoPortBandWidthWidget.3(LightBridgeVideoPortBandWidthWidget lightBridgeVideoPortBandWidthWidget0) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
            }
        }


        class com.dji.industry.pilot.flightbase.setting.hd.items.LightBridgeVideoPortBandWidthWidget.4 implements OnClickListener {
            final LightBridgeVideoPortBandWidthWidget eaz;

            com.dji.industry.pilot.flightbase.setting.hd.items.LightBridgeVideoPortBandWidthWidget.4(LightBridgeVideoPortBandWidthWidget lightBridgeVideoPortBandWidthWidget0) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aB(boolean z) {
            }

            @Override  // com.dji.industry.pilot.view.CommonAlertDialog$OnClickListener
            public void aC(boolean z) {
            }
        }

    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SeekBarCell$OnSeekBarChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SeekBarCell seekBarCell0, int v) {
        if(this.dZn) {
            this.setBandWidthForSingleMode(v);
            return;
        }
        this.setBandWidthForDualMode(v);
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SeekBarCell$OnSeekBarChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SeekBarCell seekBarCell0, int v) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SeekBarCell$OnSeekBarChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SeekBarCell seekBarCell0, int v, boolean z) {
    }

    private void aBb() {
    }

    private void aDS() {
    }

    private void aGA() {
    }

    private void aGz() {
        this.setProgress(this.Uuu(this.dZp));
        this.setSummaryLeft(this.eax[0]);
        this.setSummaryRight(this.eay[0]);
    }

    private void initialize() {
    }

    public static void lambda$ZHPoLJTjdj3ZVhU2ao5Ce6y3RWs(LightBridgeVideoPortBandWidthWidget lightBridgeVideoPortBandWidthWidget0, int v, Boolean boolean0) {
    }

    public static void lambda$_8wMGfZ9Yw18YubguCu6oi9Pn94(LightBridgeVideoPortBandWidthWidget lightBridgeVideoPortBandWidthWidget0, int v, Boolean boolean0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    private void setBandWidthForDualMode(int v) {
    }

    private void setBandWidthForSingleMode(int v) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
        if(dJIKey0.equals(this.dTY)) {
            this.dFC = (Model)object0;
        }
        else if(dJIKey0.equals(this.dtv)) {
            this.dZo = (RCMode)object0;
        }
        else if(dJIKey0.equals(this.dZk)) {
            this.dZn = ((Boolean)object0).booleanValue();
        }
        else if(dJIKey0.equals(this.dZl)) {
            this.dZp = (float)(((Float)object0));
        }
        else if(dJIKey0.equals(this.dZm)) {
            this.dZq = (float)(((Float)object0));
        }
        LogUtil.e(("value =" + object0), new Object[0]);
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
        if(!dJIKey0.equals(this.dTY) && !dJIKey0.equals(this.dtv)) {
            this.aDS();
            return;
        }
        this.aBb();
    }
}

