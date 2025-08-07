package com.dji.industry.pilot.flightbase.setting.common.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog.Builder;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell.OnCheckedChangedListener;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.service.areacode.DJIAreaCodeManger.DJIAreaCodeEvent;
import dji.common.product.Model;
import dji.keysdk.DJIKey;
import dji.log.DJILog;

public class EidSwitchWidget extends SwitcherCell implements OnCheckedChangedListener, KeyView {
    private static final String TAG;
    private final String dSn;
    private final String dSo;
    private DJIKey dSp;
    private DJIKey dSq;
    private DJIKey dSr;
    private String dSs;
    private boolean dSt;
    private Model dqS;
    private KeyPresenter drg;
    private DJIKey dtR;
    private String dvX;

    static {
        EidSwitchWidget.TAG = EidSwitchWidget.class.getSimpleName();
    }

    public EidSwitchWidget(Context context0) {
    }

    public EidSwitchWidget(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.dSn = "FR";
        this.dSo = "1581E";
        this.dSs = "";
        this.dvX = "";
        this.dSt = false;
        this.dqS = Model.UNKNOWN_AIRCRAFT;
    }

    public EidSwitchWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private static void Illlllllllllllllllllllllllll(Throwable throwable0) throws Exception {
    }

    private static void Illllllllllllllllllllllllllll(Throwable throwable0) throws Exception {
        DJILog.e(("set enable falild. " + throwable0.getMessage()), new Object[0]);
    }

    private static void QQOOOO(Boolean boolean0) throws Exception {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void aCU() {
    }

    private boolean aCV() {
    }

    private boolean aCW() {
    }

    private boolean aCX() {
        switch(com.dji.industry.pilot.flightbase.setting.common.widget.EidSwitchWidget.1.cZP[this.dqS.ordinal()]) {
            case 2: 
            case 3: 
            case 4: 
            case 5: 
            case 6: {
                return true;
            }
            default: {
                return false;
            }
        }
    }

    public static void lambda$JXcpDy6_bwZm9t7f8uALt1WjaxQ(Throwable throwable0) {
    }

    public static void lambda$PSw6z4NJDduc3pmEz8PM-72vG_c(Throwable throwable0) {
    }

    public static void lambda$XYpqMTLPbMUur_gneO2mEFHzRns(EidSwitchWidget eidSwitchWidget0, boolean z, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$cA9izdz9TcLcp5BRelUFwQcF5vo(Boolean boolean0) {
    }

    public static void lambda$dMwSlPhFFvoD2hrfVSHy8sfSEEY(Boolean boolean0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SwitcherCell$OnCheckedChangedListener
    public void onCheckedChanged(SwitcherCell switcherCell0, boolean z) {
        if(z == this.dSt) {
            return;
        }
        if(!z) {
            new Builder(this.getContext()).gj(0x7F1104D5).gs(0x7F1100E4).gA(0x7F1100E0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.EidSwitchWidget.XYpqMTLPbMUur_gneO2mEFHzRns(this, z)).QY().show();  // string:eid_boardcast_switchoff_warning_prompt "Disabling e-identification broadcast 
                                                                                                                                                                                                             // may violate local regulations. Disable e-identification broadcast?"
            return;
        }
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dSq, Boolean.valueOf(z)).subscribe(-..Lambda.EidSwitchWidget.dMwSlPhFFvoD2hrfVSHy8sfSEEY.INSTANCE, -..Lambda.EidSwitchWidget.PSw6z4NJDduc3pmEz8PM-72vG_c.INSTANCE);
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void onEvent3MainThread(DJIAreaCodeEvent dJIAreaCodeManger$DJIAreaCodeEvent0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
        DJILog.d(("key:" + dJIKey0 + " value:" + object0), new Object[0]);
        if(dJIKey0.equals(this.dSp)) {
            this.dSs = (String)object0;
            this.cpv.setText(this.getResources().getText(0x7F111874) + ": " + "1581E" + this.dSs);  // string:setting_menu_common_eid_serial "ANSI/CTA 2063 SN"
            return;
        }
        if(dJIKey0.equals(this.dSq)) {
            this.dSt = ((Boolean)object0).booleanValue();
            this.setOnCheckedChangedListener(null);
            this.setChecked(this.dSt);
            this.setOnCheckedChangedListener(this);
            return;
        }
        if(dJIKey0.equals(this.dtR)) {
            this.dqS = (Model)object0;
            this.aCU();
            if(this.aCV()) {
                this.cqh.setVisibility(0);
                return;
            }
            this.cqh.setVisibility(4);
        }
    }

    class com.dji.industry.pilot.flightbase.setting.common.widget.EidSwitchWidget.1 {
        static final int[] cZP;

        static {
        }
    }

}

