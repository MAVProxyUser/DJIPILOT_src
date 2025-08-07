package dji.ui.internal.exposure;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import dji.common.camera.SettingsDefinitions.ExposureCompensation;
import dji.common.camera.SettingsDefinitions.ExposureMode;
import dji.common.error.DJIError;
import dji.internal.logics.CommonUtil;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;
import dji.keysdk.callback.SetCallback;
import dji.ui.base.DULFrameLayoutWidget;
import dji.ui.internal.DULStripeView;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.model.widget.EVSettingAppearances;
import dji.ui.utils.CameraUtil;

public class DULCameraEVSettingWidget extends DULFrameLayoutWidget {
    private static final String TAG;
    private ExposureMode jFp;
    private TextView mJD;
    private ImageView mJE;
    private TextView mJF;
    private ImageView mJG;
    private DULStripeView mJH;
    private DJIKey mJI;
    private CameraKey mJJ;
    private ExposureCompensation mJK;
    private String[] mJL;
    private Object[] mJM;
    private int mJN;
    private TextView mJO;
    private DJIKey mJP;
    private EVSettingAppearances mJQ;
    private ExposureCompensation mJR;
    private boolean mJS;
    private DJIKey mJx;

    public DULCameraEVSettingWidget(Context context0) {
    }

    public DULCameraEVSettingWidget(Context context0, AttributeSet attributeSet0) {
    }

    public DULCameraEVSettingWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Kk(int v, boolean z) {

        class dji.ui.internal.exposure.DULCameraEVSettingWidget.4 implements SetCallback {
            final DULCameraEVSettingWidget mJT;
            final ExposureCompensation mJU;

            dji.ui.internal.exposure.DULCameraEVSettingWidget.4(ExposureCompensation settingsDefinitions$ExposureCompensation0) {
                DULCameraEVSettingWidget.this = dULCameraEVSettingWidget0;
                this.mJU = settingsDefinitions$ExposureCompensation0;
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

    private void Kkkkkkkkkkkkkkkkkkkkk(Object[] arr_object) {
        this.mJM = arr_object;
        String[] arr_s = new String[arr_object.length];
        for(int v = 0; v < arr_object.length; ++v) {
            arr_s[v] = CameraUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ExposureCompensation)arr_object[v]));
        }
        this.mJL = arr_s;
    }

    private void UU(int v) {
    }

    @Override  // dji.ui.base.DULFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULCameraEVSettingWidget dULCameraEVSettingWidget0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULCameraEVSettingWidget dULCameraEVSettingWidget0) {
        int v = dULCameraEVSettingWidget0.mJN;
        dULCameraEVSettingWidget0.mJN = v + 1;
        return v;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExposureMode settingsDefinitions$ExposureMode0) {
    }

    static String[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULCameraEVSettingWidget dULCameraEVSettingWidget0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExposureCompensation settingsDefinitions$ExposureCompensation0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULCameraEVSettingWidget dULCameraEVSettingWidget0) {
    }

    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExposureCompensation settingsDefinitions$ExposureCompensation0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULCameraEVSettingWidget dULCameraEVSettingWidget0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULCameraEVSettingWidget dULCameraEVSettingWidget0, int v) {
        dULCameraEVSettingWidget0.mJN = v;
        return v;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExposureMode settingsDefinitions$ExposureMode0, ExposureCompensation settingsDefinitions$ExposureCompensation0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULCameraEVSettingWidget dULCameraEVSettingWidget0, int v, boolean z) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    private void aEz() {
        if((CommonUtil.isGD610Camera(this.keyIndex)) && this.jFp == ExposureMode.PROGRAM) {
            this.setVisibility(8);
            return;
        }
        this.setVisibility(0);
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public boolean dXU() {
    }

    private void eaW() {
    }

    private void eaX() {
    }

    private void eaY() {
        dji.ui.internal.exposure.DULCameraEVSettingWidget.1 dULCameraEVSettingWidget$10 = new View.OnClickListener() {
            final DULCameraEVSettingWidget mJT;

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        };
        dji.ui.internal.exposure.DULCameraEVSettingWidget.2 dULCameraEVSettingWidget$20 = new View.OnClickListener() {
            final DULCameraEVSettingWidget mJT;

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        };
        dji.ui.internal.exposure.DULCameraEVSettingWidget.3 dULCameraEVSettingWidget$30 = new View.OnClickListener() {
            final DULCameraEVSettingWidget mJT;

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        };
        this.mJE.setOnClickListener(dULCameraEVSettingWidget$10);
        this.mJG.setOnClickListener(dULCameraEVSettingWidget$20);
        this.mJF.setOnClickListener(dULCameraEVSettingWidget$30);
    }

    private void eaZ() {
    }

    private void eba() {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mJK);
    }

    private void ebb() {
    }

    private void ebc() {
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public BaseWidgetAppearances getWidgetAppearances() {
        if(this.mJQ == null) {
            this.mJQ = new EVSettingAppearances();
        }
        return this.mJQ;
    }

    @Override  // dji.ui.base.BaseFrameLayout, dji.ui.base.DULWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void wE(boolean z) {
    }
}

