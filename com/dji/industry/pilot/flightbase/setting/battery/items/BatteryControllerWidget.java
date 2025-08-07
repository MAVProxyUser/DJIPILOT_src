package com.dji.industry.pilot.flightbase.setting.battery.items;

import android.content.Context;
import android.util.AttributeSet;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell.OnItemSelectedListener;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.zhy.autolayout.AutoLinearLayout;
import dji.common.battery.BatteryOverview;
import dji.common.battery.ConnectionState;
import dji.common.product.Model;
import dji.keysdk.DJIKey;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Function3;

public class BatteryControllerWidget extends AutoLinearLayout implements OnItemSelectedListener, KeyView, OnSeekBarChangeListener {
    private int[] dNA;
    private Model dNB;
    private BatteryOverview[] dNC;
    private DJIKey dND;
    private DJIKey dNE;
    private DJIKey dNF;
    private DJIKey dNG;
    private DJIKey dNH;
    private DJIKey dNI;
    private DJIKey dNo;
    private long dNw;
    private int dNx;
    private int dNy;
    private int dNz;
    private KeyPresenter dtQ;
    private DJIKey duu;
    private DJIKey duv;
    protected CompositeDisposable mCompositeDisposable;
    SpinnerCell mSettingMenuBatteryDischargeTime;
    SpinnerCell mSettingMenuBatteryDischargeTime1;
    BatteryWarningSeekBar mSettingMenuBatteryLowBattery;
    BatteryWarningSeekBar mSettingMenuBatterySuperLowBattery;

    public BatteryControllerWidget(Context context0) {
        this(context0, null);
    }

    public BatteryControllerWidget(Context context0, AttributeSet attributeSet0) {
    }

    public BatteryControllerWidget(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.dNw = 0L;
        this.dNx = 15;
        this.dNy = 10;
        this.dNz = 50;
        this.initialize(context0);
    }

    public BatteryControllerWidget(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private void IN() {
    }

    private void O0000000(Boolean boolean0) throws Exception {
    }

    private void O00000000(Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Boolean boolean0) throws Exception {
        if(!boolean0.booleanValue()) {
            this.aAY();
            return;
        }
        this.mSettingMenuBatterySuperLowBattery.setOnSeekBarChangeListener(this);
        this.mSettingMenuBatterySuperLowBattery.Ccccccc(v - this.dNy - 5, this.dNy);
        this.mSettingMenuBatterySuperLowBattery.setProgress(v - this.dNy - 5);
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.nz(v).subscribe(new -..Lambda.BatteryControllerWidget.MCuoEoQgSVK3AWTEIY1Zk9lZ-Mc(this)));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
    }

    private static ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Observable observable0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.battery.items.BatteryWarningSeekBar$OnSeekBarChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryWarningSeekBar batteryWarningSeekBar0, int v) {
    }

    private static ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Observable observable0) {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, Integer integer0) throws Exception {
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int[] arr_v1, Integer integer0, Integer integer1) throws Exception {
        if(integer0 != null && integer1 != null) {
            arr_v[0] = (int)integer0;
            arr_v1[0] = (int)integer1;
            return Boolean.valueOf(true);
        }
        return Boolean.valueOf(false);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int v, int[] arr_v1, Boolean boolean0) throws Exception {
        if(boolean0.booleanValue()) {
            if(arr_v[0] == v) {
                return;
            }
            this.dNw = System.currentTimeMillis();
            if(arr_v1[0] > v - 5) {
                this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.nA(v - 5).subscribe(new -..Lambda.BatteryControllerWidget.VScsDQLAjL5YVUGM-xEX15Ox6RU(this, v)));
                return;
            }
            this.mSettingMenuBatterySuperLowBattery.setOnSeekBarChangeListener(this);
            this.mSettingMenuBatterySuperLowBattery.Ccccccc(v - this.dNy - 5, this.dNy);
            this.mSettingMenuBatterySuperLowBattery.setProgress(arr_v1[0] - this.dNy);
            this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.nz(v).subscribe(new -..Lambda.BatteryControllerWidget.JcqQ6U8fP6UY3PnRk8yAOfuoxWE(this)));
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ConnectionState[] arr_connectionState, int[] arr_v, int[] arr_v1, Boolean boolean0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.battery.items.BatteryWarningSeekBar$OnSeekBarChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryWarningSeekBar batteryWarningSeekBar0, int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.battery.items.BatteryWarningSeekBar$OnSeekBarChangeListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryWarningSeekBar batteryWarningSeekBar0, int v, boolean z) {
    }

    private void aAW() {
    }

    private void aAX() {
    }

    private void aAY() {

        class com.dji.industry.pilot.flightbase.setting.battery.items.BatteryControllerWidget.1 implements Function3 {
            final int[] dNJ;
            final int[] dNK;
            final ConnectionState[] dNL;
            final BatteryControllerWidget dNM;

            com.dji.industry.pilot.flightbase.setting.battery.items.BatteryControllerWidget.1(BatteryControllerWidget batteryControllerWidget0, int[] arr_v, int[] arr_v1, ConnectionState[] arr_connectionState) {
            }

            public Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer integer0, Integer integer1, ConnectionState connectionState0) throws Exception {
            }

            @Override  // io.reactivex.functions.Function3
            public Object apply(Object object0, Object object1, Object object2) throws Exception {
            }
        }

    }

    private void asD() {
    }

    private void initListener() {
    }

    private void initialize(Context context0) {
    }

    public static ObservableSource lambda$42RxTiuaneqSI8_Q7y3xJcFW6Vg(int v, Observable observable0) {
    }

    public static void lambda$AliTbdsBN2_kpznluXOqeocfjsM(BatteryControllerWidget batteryControllerWidget0, Boolean boolean0) {
    }

    public static void lambda$Daj4IlbIRAKjE1_SVcGyeQVlm5E(int v) {
    }

    public static void lambda$HUKNckH8ryDRq38BRlUiW0NxTZk(BatteryControllerWidget batteryControllerWidget0, ConnectionState[] arr_connectionState, int[] arr_v, int[] arr_v1, Boolean boolean0) {
    }

    public static void lambda$HxTiAw3erUas8n8sC4ApsIg2Hmc(BatteryControllerWidget batteryControllerWidget0, int[] arr_v, int v, int[] arr_v1, Boolean boolean0) {
    }

    public static void lambda$JcqQ6U8fP6UY3PnRk8yAOfuoxWE(BatteryControllerWidget batteryControllerWidget0, Boolean boolean0) {
    }

    public static void lambda$MCuoEoQgSVK3AWTEIY1Zk9lZ-Mc(BatteryControllerWidget batteryControllerWidget0, Boolean boolean0) {
    }

    public static void lambda$VScsDQLAjL5YVUGM-xEX15Ox6RU(BatteryControllerWidget batteryControllerWidget0, int v, Boolean boolean0) {
    }

    public static void lambda$kE0O0rqt4LGD74o6mGSzeMrcnns(int v) {
    }

    public static Boolean lambda$mECGTvpGBStF4BNopIGAaLl6310(int[] arr_v, int[] arr_v1, Integer integer0, Integer integer1) {
    }

    public static ObservableSource lambda$unboKnzK5rtsSNJbM65JUiN3isI(int v, Observable observable0) {
    }

    public static ObservableSource lambda$uosSaALQ-GAOHkBBbDDqX1wvu_I(BatteryControllerWidget batteryControllerWidget0, int v, Integer integer0) {
    }

    private Observable nA(int v) {
    }

    private static void nB(int v) throws Exception {
    }

    private static void nC(int v) throws Exception {
    }

    private Observable nz(int v) {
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
        if(dJIKey0.equals(this.dND)) {
            this.dNB = (Model)object0;
            return;
        }
        if(dJIKey0.equals(this.dNo)) {
            this.dNC = (BatteryOverview[])object0;
        }
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

