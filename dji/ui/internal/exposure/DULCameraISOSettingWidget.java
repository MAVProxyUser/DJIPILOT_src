package dji.ui.internal.exposure;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.ImageView;
import dji.common.camera.SettingsDefinitions.ExposureMode;
import dji.common.camera.SettingsDefinitions.ISO;
import dji.common.error.DJIError;
import dji.keysdk.DJIKey;
import dji.keysdk.callback.SetCallback;
import dji.ui.base.DULFrameLayoutWidget;
import dji.ui.internal.DULSeekBar.OnSeekBarChangeListener;
import dji.ui.internal.DULSeekBar;
import dji.ui.model.base.BaseWidgetAppearances;

public class DULCameraISOSettingWidget extends DULFrameLayoutWidget implements View.OnClickListener, OnSeekBarChangeListener {
    private static final String TAG;
    private static final String fcI;
    private ExposureMode jFp;
    private DJIKey mJx;
    private DJIKey mKc;
    private DJIKey mKd;
    private DJIKey mKe;
    private int mKf;
    private ISO[] mKg;
    private ImageView mKh;
    private boolean mKi;
    private boolean mKj;
    private boolean mKk;
    private boolean mKl;
    private boolean mKm;
    private ISO[] mKn;
    private BaseWidgetAppearances msQ;
    private DULSeekBar msa;

    public DULCameraISOSettingWidget(Context context0) {
    }

    public DULCameraISOSettingWidget(Context context0, AttributeSet attributeSet0) {
    }

    public DULCameraISOSettingWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.internal.DULSeekBar$OnSeekBarChangeListener
    public void Kkkkkkkk(int v, boolean z) {
    }

    @Override  // dji.ui.internal.DULSeekBar$OnSeekBarChangeListener
    public void Ua(int v) {
    }

    @Override  // dji.ui.internal.DULSeekBar$OnSeekBarChangeListener
    public void Ub(int v) {
    }

    @Override  // dji.ui.base.DULFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ISO settingsDefinitions$ISO0) {

        class dji.ui.internal.exposure.DULCameraISOSettingWidget.1 implements SetCallback {
            final ISO mKo;
            final DULCameraISOSettingWidget mKp;

            dji.ui.internal.exposure.DULCameraISOSettingWidget.1(DULCameraISOSettingWidget dULCameraISOSettingWidget0, ISO settingsDefinitions$ISO0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ISO[] arr_settingsDefinitions$ISO) {
        if(arr_settingsDefinitions$ISO == null) {
            return;
        }
        this.mKk = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_settingsDefinitions$ISO);
        ISO[] arr_settingsDefinitions$ISO1 = this.mKk ? new ISO[arr_settingsDefinitions$ISO.length - 1] : new ISO[arr_settingsDefinitions$ISO.length];
        int v1 = 0;
        for(int v = 0; v < arr_settingsDefinitions$ISO.length; ++v) {
            if(arr_settingsDefinitions$ISO[v] != ISO.AUTO) {
                arr_settingsDefinitions$ISO1[v1] = arr_settingsDefinitions$ISO[v];
                ++v1;
            }
        }
        if(arr_settingsDefinitions$ISO1.length != 0) {
            this.mKg = arr_settingsDefinitions$ISO1;
            this.msa.setMax(this.mKg.length - 1);
            this.mKj = true;
            return;
        }
        this.mKj = false;
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ISO[] arr_settingsDefinitions$ISO, int v) {
    }

    static DULSeekBar Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULCameraISOSettingWidget dULCameraISOSettingWidget0) {
        return dULCameraISOSettingWidget0.msa;
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ISO[] arr_settingsDefinitions$ISO) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public boolean dXU() {
        return false;
    }

    private void ebe() {
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public BaseWidgetAppearances getWidgetAppearances() {
    }

    @Override  // dji.ui.base.BaseFrameLayout, dji.ui.base.DULWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    private void setAutoISO(boolean z) {
        ISO settingsDefinitions$ISO0 = z ? ISO.AUTO : this.mKg[this.msa.getProgress()];
        if(settingsDefinitions$ISO0 != null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$ISO0);
        }
    }
}

