package dji.ui.internal.advance;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import dji.common.camera.SettingsDefinitions.GainModeTemperatureRange;
import dji.common.camera.SettingsDefinitions.ThermalGainMode;
import dji.common.camera.SettingsDefinitions.ThermalProfile;
import dji.common.error.DJIError;
import dji.keysdk.DJIKey;
import dji.keysdk.callback.SetCallback;
import dji.thirdparty.rx.Subscription;
import dji.thirdparty.rx.functions.Action1;
import dji.ui.base.ListViewWidget;
import dji.ui.internal.Events.TemperatureUnitChangedEvent;
import dji.ui.utils.UILibSharedPreferences;

public class ThermalGainModeListWidget extends ListViewWidget {
    private static final String TAG;
    protected DJIKey mBP;
    private int[] mCo;
    protected DJIKey mCp;
    protected DJIKey mCr;
    protected ThermalProfile mCs;
    private ThermalGainMode mCt;
    private GainModeTemperatureRange mCu;
    protected int[] mCv;
    protected int[] mCw;
    private boolean mCx;
    private Subscription subscription;

    public ThermalGainModeListWidget(Context context0) {
        super(context0, null, 0);
        this.mCv = new int[]{-40, 550};
        this.mCw = new int[]{-25, 0x87};
    }

    public ThermalGainModeListWidget(Context context0, AttributeSet attributeSet0) {
    }

    public ThermalGainModeListWidget(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.mCv = new int[]{-40, 550};
        this.mCw = new int[]{-25, 0x87};
    }

    @Override  // dji.ui.base.ListViewWidget
    public void Illlllllllllllll(View view0, int v) {

        class dji.ui.internal.advance.ThermalGainModeListWidget.2 implements SetCallback {
            final ThermalGainModeListWidget mCy;
            final ThermalGainMode mCz;

            dji.ui.internal.advance.ThermalGainModeListWidget.2(ThermalGainMode settingsDefinitions$ThermalGainMode0) {
                ThermalGainModeListWidget.this = thermalGainModeListWidget0;
                this.mCz = settingsDefinitions$ThermalGainMode0;
                super();
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.ui.base.ListViewWidget
    public void Wwwwwwwwww(TextView textView0) {
    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalGainModeListWidget thermalGainModeListWidget0) {
        thermalGainModeListWidget0.dZy();
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalGainModeListWidget thermalGainModeListWidget0, boolean z) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    private void dZy() {
    }

    protected void dZz() {
    }

    protected String getUnitStr() {
        int v = UILibSharedPreferences.dn(this.getContext());
        if(v == 0) {
            return "°F";
        }
        return v == 2 ? "K" : "℃";
    }

    @Override  // dji.ui.base.ListViewWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {

        class dji.ui.internal.advance.ThermalGainModeListWidget.1 implements Action1 {
            final ThermalGainModeListWidget mCy;

            dji.ui.internal.advance.ThermalGainModeListWidget.1(ThermalGainModeListWidget thermalGainModeListWidget0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TemperatureUnitChangedEvent events$TemperatureUnitChangedEvent0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    private void mG() {
    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void onAttachedToWindow() {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void onDetachedFromWindow() {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }

    private int rd(int v) {
    }
}

