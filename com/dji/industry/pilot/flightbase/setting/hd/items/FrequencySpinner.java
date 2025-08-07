package com.dji.industry.pilot.flightbase.setting.hd.items;

import android.content.Context;
import android.util.AttributeSet;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell.OnItemSelectedListener;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell;
import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.utils.GlobalParamsManager;
import com.dji.industry.pilot.utils.ProductTypeUtils;
import dji.common.airlink.ChannelSelectionMode;
import dji.common.airlink.LightbridgeFrequencyBand;
import dji.common.airlink.OcuSyncFrequencyBand;
import dji.common.product.Model;
import dji.keysdk.DJIKey;
import dji.keysdk.ProductKey;
import dji.keysdk.RemoteControllerKey;
import dji.log.DJILog;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;

public class FrequencySpinner extends SpinnerCell implements OnItemSelectedListener, KeyView {
    private static final String TAG;
    private DJIKey dLx;
    private boolean dYt;
    private OcuSyncFrequencyBand dZA;
    private OcuSyncFrequencyBand[] dZB;
    private ChannelSelectionMode dZC;
    private String dZD;
    private String[] dZE;
    private Disposable dZF;
    private boolean dZG;
    private DJIKey dZu;
    private DJIKey dZv;
    private DJIKey dZw;
    private DJIKey dZx;
    private LightbridgeFrequencyBand dZy;
    private LightbridgeFrequencyBand[] dZz;
    private Model dqS;
    private KeyPresenter drg;
    private CompositeDisposable mCompositeDisposable;

    public FrequencySpinner(Context context0) {
        this(context0, null);
    }

    public FrequencySpinner(Context context0, AttributeSet attributeSet0) {
    }

    public FrequencySpinner(Context context0, AttributeSet attributeSet0, int v) {
    }

    public FrequencySpinner(Context context0, AttributeSet attributeSet0, int v, int v1) {
        super(context0, attributeSet0, v, v1);
        this.dYt = false;
        this.dZy = LightbridgeFrequencyBand.UNKNOWN;
        this.dZA = OcuSyncFrequencyBand.UNKNOWN;
        this.init();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LightbridgeFrequencyBand lightbridgeFrequencyBand0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, LightbridgeFrequencyBand lightbridgeFrequencyBand0, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, OcuSyncFrequencyBand ocuSyncFrequencyBand0, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OcuSyncFrequencyBand ocuSyncFrequencyBand0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OcuSyncFrequencyBand[] arr_ocuSyncFrequencyBand) {
    }

    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OcuSyncFrequencyBand ocuSyncFrequencyBand0, boolean z) {
        if(ocuSyncFrequencyBand0 == null) {
            return 0;
        }
        switch(com.dji.industry.pilot.flightbase.setting.hd.items.FrequencySpinner.1.dZH[ocuSyncFrequencyBand0.ordinal()]) {
            case 1: {
                return z ? 5 : 0;
            }
            case 2: {
                return 1;
            }
            case 3: {
                return 2;
            }
            case 4: {
                return 3;
            }
            case 5: {
                return 4;
            }
            default: {
                return 0;
            }
        }
    }

    private void aGs() {
    }

    private void aGt() {
        if(("JP".equalsIgnoreCase(this.dZD)) && this.dZy == LightbridgeFrequencyBand.FREQUENCY_BAND_5_DOT_7_GHZ) {
            this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dZu, LightbridgeFrequencyBand.FREQUENCY_BAND_2_DOT_4_GHZ).onErrorReturnItem(Boolean.valueOf(false)).subscribe());
        }
    }

    private void aGu() {
        this.setOnItemSelectedListener(null);
        int v = 0;
        if(!this.dYt) {
            if(this.dZz != null) {
                for(int v2 = 0; true; ++v2) {
                    LightbridgeFrequencyBand[] arr_lightbridgeFrequencyBand = this.dZz;
                    if(v2 >= arr_lightbridgeFrequencyBand.length) {
                        break;
                    }
                    if(arr_lightbridgeFrequencyBand[v2].value() == this.dZy.value() && v2 < this.getEntryCount()) {
                        this.iL(v2);
                        break;
                    }
                }
            }
        }
        else if(this.dZB != null) {
            for(int v1 = 0; true; ++v1) {
                OcuSyncFrequencyBand[] arr_ocuSyncFrequencyBand = this.dZB;
                if(v1 >= arr_ocuSyncFrequencyBand.length) {
                    break;
                }
                if(arr_ocuSyncFrequencyBand[v1].getValue() == this.dZA.getValue()) {
                    this.iL(v1);
                    break;
                }
            }
        }
        if(GlobalParamsManager.getInstance().bNF()) {
            v = 8;
        }
        this.setVisibility(v);
        this.setOnItemSelectedListener(this);
    }

    private void aGv() {
    }

    private void aGw() {
    }

    private void init() {
        this.mCompositeDisposable = new CompositeDisposable();
        this.drg = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).UP().UN();
        this.dLx = ProductKey.create("ModelName");
        this.dqS = (Model)this.drg.getValue(this.dLx);
        this.dYt = ProductTypeUtils.Kkkkkk(this.dqS);
        this.dZx = RemoteControllerKey.create("CountryCode");
        this.aGs();
    }

    public static void lambda$7Z3H7mwCuTlaB1-lwnDL3xlH2Rk(FrequencySpinner frequencySpinner0) {
    }

    public static void lambda$Pa3WZgrXk64X5jIcbxK0Fjf9LJU(FrequencySpinner frequencySpinner0, int v, LightbridgeFrequencyBand lightbridgeFrequencyBand0, Boolean boolean0) {
        frequencySpinner0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, lightbridgeFrequencyBand0, boolean0);
    }

    public static void lambda$pD5K8OpajbyNpMEcSAMdb10nM0Y(FrequencySpinner frequencySpinner0, int v, OcuSyncFrequencyBand ocuSyncFrequencyBand0, Boolean boolean0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.cell.SpinnerCell$OnItemSelectedListener
    public void onItemSelected(SpinnerCell spinnerCell0, int v, int v1, String s) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
        int v = 0;
        LogUtil.d(("updateWidget " + dJIKey0.toString() + " value " + object0), new Object[0]);
        if(dJIKey0.equals(this.dZu)) {
            if(!this.dZG) {
                this.aGu();
                return;
            }
        }
        else if((dJIKey0.equals(this.dZv)) || (dJIKey0.equals(this.dZw))) {
            ArrayList arrayList0 = new ArrayList();
            if(this.dYt) {
                DJILog.saveLog(("updateWidget: chanelMode = " + this.dZC), "FrequencySpinner");
                boolean z = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dZB);
                OcuSyncFrequencyBand[] arr_ocuSyncFrequencyBand = this.dZB;
                while(v < arr_ocuSyncFrequencyBand.length) {
                    OcuSyncFrequencyBand ocuSyncFrequencyBand0 = arr_ocuSyncFrequencyBand[v];
                    if(ocuSyncFrequencyBand0.getValue() < this.dZE.length && (ocuSyncFrequencyBand0 != OcuSyncFrequencyBand.FREQUENCY_BAND_DUAL || this.dZC == ChannelSelectionMode.AUTO)) {
                        arrayList0.add(this.dZE[this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ocuSyncFrequencyBand0, z)]);
                    }
                    ++v;
                }
            }
            else {
                LightbridgeFrequencyBand[] arr_lightbridgeFrequencyBand = this.dZz;
                while(v < arr_lightbridgeFrequencyBand.length) {
                    LightbridgeFrequencyBand lightbridgeFrequencyBand0 = arr_lightbridgeFrequencyBand[v];
                    String[] arr_s = this.dZE;
                    if(lightbridgeFrequencyBand0.value() < arr_s.length) {
                        arrayList0.add(arr_s[lightbridgeFrequencyBand0.value()]);
                    }
                    ++v;
                }
            }
            this.setEntries(arrayList0);
            this.aGu();
        }
    }

    class com.dji.industry.pilot.flightbase.setting.hd.items.FrequencySpinner.1 {
        static final int[] dZH;
        static final int[] dZI;

        static {
            com.dji.industry.pilot.flightbase.setting.hd.items.FrequencySpinner.1.dZI = new int[LightbridgeFrequencyBand.values().length];
            try {
                com.dji.industry.pilot.flightbase.setting.hd.items.FrequencySpinner.1.dZI[LightbridgeFrequencyBand.FREQUENCY_BAND_5_DOT_8_GHZ.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.setting.hd.items.FrequencySpinner.1.dZI[LightbridgeFrequencyBand.FREQUENCY_BAND_5_DOT_7_GHZ.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            com.dji.industry.pilot.flightbase.setting.hd.items.FrequencySpinner.1.dZH = new int[OcuSyncFrequencyBand.values().length];
            try {
                com.dji.industry.pilot.flightbase.setting.hd.items.FrequencySpinner.1.dZH[OcuSyncFrequencyBand.FREQUENCY_BAND_DUAL.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.setting.hd.items.FrequencySpinner.1.dZH[OcuSyncFrequencyBand.FREQUENCY_BAND_2_DOT_4_GHZ.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.setting.hd.items.FrequencySpinner.1.dZH[OcuSyncFrequencyBand.FREQUENCY_BAND_5_DOT_8_GHZ.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.setting.hd.items.FrequencySpinner.1.dZH[OcuSyncFrequencyBand.FREQUENCY_BAND_840M_1_DOT_4_GHZ.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.setting.hd.items.FrequencySpinner.1.dZH[OcuSyncFrequencyBand.FREQUENCY_BAND_5_DOT_7_GHZ.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

