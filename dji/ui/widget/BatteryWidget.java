package dji.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import dji.common.battery.ConnectionState;
import dji.common.battery.PairingState;
import dji.common.flightcontroller.BatteryThresholdBehavior;
import dji.internal.logics.CommonUtil;
import dji.keysdk.BatteryKey;
import dji.keysdk.DJIKey;
import dji.keysdk.ProductKey;
import dji.log.DJILog;
import dji.ui.base.DULDynamicFrameLayoutWidget;
import dji.ui.model.base.BaseDynamicWidgetAppearances;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.model.widget.BatteryWidgetAppearances;
import java.util.concurrent.locks.ReentrantLock;

public class BatteryWidget extends DULDynamicFrameLayoutWidget {
    private static final String TAG;
    private ConnectionState batteryConnectionState;
    private int batteryPercentage;
    private BatteryThresholdBehavior batteryWarningLevel;
    private BatteryKey dxW;
    private int goHomeBattery;
    private boolean isConnected;
    private static final int mTQ;
    private static final int mTR;
    private static final int mTS;
    private static final int mTT;
    private ImageView mTU;
    private String mTV;
    private int mTW;
    private int mTX;
    private int mTY;
    private DJIKey mTZ;
    private DJIKey mUa;
    private DJIKey mUb;
    private DJIKey mUc;
    private BatteryWidgetAppearances mUd;
    private BatteryKey mUe;
    private TextView mUf;
    private TextView mUg;
    private ImageView mUh;
    private ProductKey mUi;
    private BatteryKey mUj;
    private PairingState mUk;
    private BatteryKey mUl;
    private int mUm;
    private String mUn;
    private TextView mUo;
    private TextView mUq;
    private int mUr;
    private int mUs;
    private BatteryKey mUt;
    private BatteryKey mUu;
    private String mUv;
    private String mUw;
    private TextView mUx;
    private int mUy;
    private ReentrantLock mUz;
    private TextView mrE;

    public BatteryWidget(Context context0) {
    }

    public BatteryWidget(Context context0, AttributeSet attributeSet0) {
    }

    public BatteryWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Illllllllllll(View view0, int v) {
    }

    private void Illllllllllllllllllllllllllll(View view0, int v) {
    }

    private void Vv(int v) {
    }

    @Override  // dji.ui.base.DULDynamicFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
        if(dJIKey0.equals(this.mTZ)) {
            this.onBatteryPercentageChange(this.batteryPercentage);
            return;
        }
        if(!dJIKey0.equals(this.mUa) && !dJIKey0.equals(this.dxW)) {
            if(dJIKey0.equals(this.mUb)) {
                this.onRemainingBatteryStateChange(this.batteryWarningLevel);
                return;
            }
            this.ecx();
            return;
        }
        this.onBatteryConnectionStateChange(this.batteryConnectionState);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ImageView imageView0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TextView textView0, String s) {
        if(textView0 != null) {
            textView0.setText(s);
        }
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    private void ecA() {
    }

    private boolean ecB() {
    }

    private void ecC() {
    }

    private void ecD() {
    }

    private boolean ecE() {
    }

    private boolean ecF() {
    }

    private void ecw() {
        if(this.ecz()) {
            if(this.mUh != null && this.mUh.getVisibility() == 8 || this.mUg != null && this.mUg.getVisibility() == 8 || this.mUo != null && this.mUo.getVisibility() == 8) {
                DJILog.save("BatteryWidget", "updateVisibleViews, double battery");
                this.Illllllllllllllllllllllllllll(this.mUh, 0);
                this.Illllllllllllllllllllllllllll(this.mUg, 0);
                this.Illllllllllllllllllllllllllll(this.mUf, 0);
                this.Illllllllllllllllllllllllllll(this.mUo, 0);
                this.Illllllllllllllllllllllllllll(this.mUq, 0);
                this.Illllllllllllllllllllllllllll(this.mTU, 8);
                this.Illllllllllllllllllllllllllll(this.mrE, 8);
                this.Illllllllllllllllllllllllllll(this.mUx, 8);
                this.getWidgetAppearances().ebK();
                return;
            }
        }
        else if(this.mTU != null && this.mTU.getVisibility() == 8 || this.mrE != null && this.mrE.getVisibility() == 8 || this.mUx != null && this.mUx.getVisibility() == 8) {
            DJILog.save("BatteryWidget", "updateVisibleViews, single battery");
            this.Illllllllllllllllllllllllllll(this.mTU, 0);
            this.Illllllllllllllllllllllllllll(this.mrE, 0);
            this.Illllllllllllllllllllllllllll(this.mUx, 0);
            this.Illllllllllllllllllllllllllll(this.mUh, 8);
            this.Illllllllllllllllllllllllllll(this.mUg, 8);
            this.Illllllllllllllllllllllllllll(this.mUf, 8);
            this.Illllllllllllllllllllllllllll(this.mUo, 8);
            this.Illllllllllllllllllllllllllll(this.mUq, 8);
            this.getWidgetAppearances().ebK();
        }
    }

    private void ecx() {
    }

    private void ecy() {
    }

    private boolean ecz() {
        return this.mUk == PairingState.PAIRED || this.mUk == PairingState.UNPAIRED || this.mUm >= 2 || (CommonUtil.isNeedDoubleBattery());
    }

    private float ft(Object object0) {
    }

    protected BaseDynamicWidgetAppearances getWidgetAppearances() {
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public BaseWidgetAppearances getWidgetAppearances() {
    }

    @Override  // dji.ui.base.BaseDynamicFrameLayout, dji.ui.base.DULWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void onBatteryConnectionStateChange(ConnectionState connectionState0) {
    }

    public void onBatteryPercentageChange(int v) {
    }

    public void onRemainingBatteryStateChange(BatteryThresholdBehavior batteryThresholdBehavior0) {
    }
}

