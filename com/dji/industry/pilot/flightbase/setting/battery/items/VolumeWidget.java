package com.dji.industry.pilot.flightbase.setting.battery.items;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import butterknife.ButterKnife;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.zhy.autolayout.AutoLinearLayout;
import dji.common.battery.BatteryOverview;
import dji.common.battery.ConnectionState;
import dji.common.battery.WarningRecord;
import dji.common.product.Model;
import dji.keysdk.DJIKey;
import dji.ui.utils.UILibSharedPreferences;
import io.reactivex.disposables.CompositeDisposable;
import java.text.DecimalFormat;

public class VolumeWidget extends AutoLinearLayout implements KeyView {
    public static class BatteryCellInfo {
        public int LC;
        public float dPC;
        public int dPD;
        public boolean dPE;

        public BatteryCellInfo(int v, WarningRecord warningRecord0, int v1) {
            this.dPC = 0.0f;
            this.LC = 50;
            boolean z = false;
            this.dPD = 0;
            this.dPE = false;
            this.dPC = ((float)v) / 1000.0f;
            this.LC = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dPC, 100);
            if(warningRecord0 != null) {
                if(warningRecord0.getDamagedCellIndex() == v1) {
                    z = true;
                }
                this.dPE = z;
                if(warningRecord0.getLowVoltageCellIndex() == v1) {
                    this.dPD = 2;
                    return;
                }
                this.dPD = BatteryCellInfo.Uuuu(this.dPC);
            }
        }

        public static int Uuuu(float f) {
        }

        private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, int v) {
        }
    }

    static final class PartHolder {
        private RelativeLayout dPF;
        private BatteryVerticalProgressBar dPG;
        private ImageView dPH;
        private TextView dPI;

        private PartHolder() {
        }

        PartHolder(com.dji.industry.pilot.flightbase.setting.battery.items.VolumeWidget.1 volumeWidget$10) {
        }

        static BatteryVerticalProgressBar Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PartHolder volumeWidget$PartHolder0) {
        }

        static ImageView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PartHolder volumeWidget$PartHolder0) {
        }

        static TextView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PartHolder volumeWidget$PartHolder0) {
            return volumeWidget$PartHolder0.dPI;
        }

        static ImageView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PartHolder volumeWidget$PartHolder0, ImageView imageView0) {
        }

        static RelativeLayout Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PartHolder volumeWidget$PartHolder0) {
        }

        static RelativeLayout Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PartHolder volumeWidget$PartHolder0, RelativeLayout relativeLayout0) {
        }

        static TextView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PartHolder volumeWidget$PartHolder0, TextView textView0) {
            volumeWidget$PartHolder0.dPI = textView0;
            return textView0;
        }

        static BatteryVerticalProgressBar Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PartHolder volumeWidget$PartHolder0, BatteryVerticalProgressBar batteryVerticalProgressBar0) {
        }
    }

    private Model dNB;
    private DJIKey dND;
    private DJIKey dNQ;
    private DJIKey dNR;
    private DJIKey dNT;
    private WarningRecord dNW;
    private ConnectionState dNX;
    private int dNZ;
    private DJIKey dNo;
    private static final float[] dNt;
    private BatteryOverview[] dOa;
    private static final String dOb;
    private String dOe;
    private String dOf;
    private String dOg;
    private String dOh;
    private String dOi;
    private String dOj;
    private String dOk;
    private String dOl;
    private String dOm;
    private String dOn;
    private DJIKey dOp;
    private DJIKey dOy;
    private final Drawable[] dPA;
    private final PartHolder[] dPB;
    private DJIKey dPn;
    private DJIKey dPo;
    private DJIKey dPp;
    private Integer[] dPq;
    private WarningRecord dPr;
    private Integer dPs;
    private Float dPt;
    private static final float dPu;
    private static final float dPv;
    private static final int[] dPw;
    private final Drawable[] dPx;
    private final Drawable[] dPy;
    private final Drawable[] dPz;
    private KeyPresenter dtQ;
    private int dtr;
    private DJIKey dts;
    private int duB;
    private DJIKey duw;
    private int mCellNum;
    protected CompositeDisposable mCompositeDisposable;
    private DecimalFormat mDecimalFormat;
    private int mTag;
    TextView mTvBatteryNum;
    TextView mTvBatteryStatus;
    TextView mTvRecycleTime;
    TextView mTvTemplanture;
    TextView mTvTemplantureUnit;
    TextView mTvTotalValuemePercent;
    TextView mTvVoltage;
    TextView mTvVoltageUnit;

    static {
    }

    public VolumeWidget(Context context0) {
    }

    public VolumeWidget(Context context0, AttributeSet attributeSet0) {
    }

    public VolumeWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    public VolumeWidget(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private void IN() {
    }

    private void Illllllll(Integer integer0) throws Exception {
    }

    private final String Lllll(float f) {
    }

    private void Oooo(Context context0) {
    }

    private void Wwwwww(Float float0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwww(Model model0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwww(Model model0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer[] arr_integer) throws Exception {
        this.dPq = arr_integer;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WarningRecord warningRecord0) throws Exception {
        this.dPr = warningRecord0;
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryCellInfo[] arr_volumeWidget$BatteryCellInfo) {
        if(arr_volumeWidget$BatteryCellInfo != null) {
            int v = 0;
            float f = 0.0f;
            for(int v1 = 0; v1 < arr_volumeWidget$BatteryCellInfo.length; ++v1) {
                if(v1 == 0) {
                    f = arr_volumeWidget$BatteryCellInfo[0].dPC;
                }
                else if((f > arr_volumeWidget$BatteryCellInfo[v1].dPC)) {
                    f = arr_volumeWidget$BatteryCellInfo[v1].dPC;
                }
            }
            if((f < 3.5f)) {
                v = 2;
            }
            else if((f < 3.62f)) {
                v = 1;
            }
            if(v == 2) {
                return this.getContext().getResources().getColor(0x7F060323);  // color:setting_ui_battery_red
            }
            return v == 1 ? this.getContext().getResources().getColor(0x7F060325) : this.getContext().getResources().getColor(0x7F060322);  // color:setting_ui_battery_yellow
        }
        return this.getContext().getResources().getColor(0x7F060389);  // color:white
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WarningRecord warningRecord0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WarningRecord warningRecord0, ConnectionState connectionState0) throws Exception {
        if(connectionState0 == null) {
            return;
        }
        this.dNX = connectionState0;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(warningRecord0);
    }

    private void aBe() {
    }

    private void aBg() {
    }

    static float[] aBh() {
    }

    private void asD() {
    }

    protected String getUnitStr() {
        this.dtr = UILibSharedPreferences.dn(this.getContext());
        int v = this.dtr;
        if(v == 0) {
            return "°F";
        }
        return v == 2 ? "K" : "°C";
    }

    private void initView() {
    }

    private void initialize(Context context0) {
        LayoutInflater.from(context0).inflate(0x7F0D0282, this, true);  // layout:setting_menu_battery_volume_main_layout
        ButterKnife.bind(this);
        this.IN();
        this.asD();
        this.initView();
        this.Oooo(context0);
    }

    public static void lambda$BevyyVJUSZ4hrHf2WO2Gi_5JqbY(VolumeWidget volumeWidget0, WarningRecord warningRecord0, ConnectionState connectionState0) {
    }

    public static void lambda$Rjf_Dxbnrp3yu3RdFAzw-M6xRhs(VolumeWidget volumeWidget0, Integer[] arr_integer) {
    }

    public static void lambda$TIhUbpLH_I0L7e2yefHHLxYb9Bw(VolumeWidget volumeWidget0, Integer integer0) {
    }

    public static void lambda$UTGQMqhIFgVxmobKMLCVxTwjSLw(VolumeWidget volumeWidget0, Model model0) {
    }

    public static void lambda$gI3tbOCHojrgc8CMGeqs7hW6ZRA(VolumeWidget volumeWidget0, WarningRecord warningRecord0) {
    }

    public static void lambda$iUW8ipueXTWeMVAJbK-LG8xoMj0(VolumeWidget volumeWidget0, Float float0) {
        volumeWidget0.Wwwwww(float0);
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    private void setRcTimeText(int v) {
    }

    private void setStatusText(WarningRecord warningRecord0) {
    }

    private void showView() {
        BatteryOverview[] arr_batteryOverview = this.dOa;
        if(arr_batteryOverview == null) {
            return;
        }
        for(int v = 0; v < arr_batteryOverview.length; ++v) {
            BatteryOverview batteryOverview0 = arr_batteryOverview[v];
            if(batteryOverview0 != null && batteryOverview0.getIndex() == this.mTag) {
                if(batteryOverview0.isConnected()) {
                    this.setVisibility(0);
                    this.mTvBatteryNum.setVisibility(0);
                    this.mTvBatteryNum.setText("Battery" + (this.mTag + 1));
                }
                else {
                    this.setVisibility(8);
                    this.mTvBatteryNum.setVisibility(8);
                }
            }
        }
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    private void updateView() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
        if(dJIKey0.equals(this.duw)) {
            this.aBe();
        }
        else if(dJIKey0.equals(this.dNQ)) {
            this.setStatusText(this.dNW);
        }
        else if(dJIKey0.equals(this.dNT)) {
            this.setRcTimeText(this.dNZ);
        }
        else if(dJIKey0.equals(this.dNo)) {
            this.showView();
        }
        else if(dJIKey0.equals(this.dND)) {
            this.Wwwwwwwwwwwwwwwwwwwwwwww(((Model)object0));
        }
        this.updateView();
    }

    class com.dji.industry.pilot.flightbase.setting.battery.items.VolumeWidget.1 {
    }

}

