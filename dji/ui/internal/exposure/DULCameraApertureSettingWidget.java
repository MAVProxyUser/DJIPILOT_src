package dji.ui.internal.exposure;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import dji.common.camera.SettingsDefinitions.Aperture;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.camera.SettingsDefinitions.ExposureMode;
import dji.common.error.DJIError;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;
import dji.keysdk.callback.SetCallback;
import dji.log.DJILog;
import dji.thirdparty.spinnerwheel.AbstractWheel;
import dji.thirdparty.spinnerwheel.OnWheelChangedListener;
import dji.thirdparty.spinnerwheel.OnWheelScrollListener;
import dji.thirdparty.spinnerwheel.WheelHorizontalView;
import dji.ui.base.DULFrameLayoutWidget;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.model.base.DULWheelAdapter;
import dji.ui.model.widget.ApertureSettingAppearances;

public class DULCameraApertureSettingWidget extends DULFrameLayoutWidget implements OnWheelChangedListener, OnWheelScrollListener {
    private static final String TAG;
    private CameraKey mGr;
    private ApertureSettingAppearances mJA;
    private static final int mJl;
    private static final int mJm;
    private WheelHorizontalView mJn;
    private ImageView mJo;
    private Aperture mJp;
    private DULWheelAdapter mJq;
    private int mJr;
    private String[] mJs;
    private boolean mJt;
    private DJIKey mJu;
    private Object[] mJv;
    private DJIKey mJw;
    private DJIKey mJx;
    private ExposureMode mJy;
    private DJIKey mJz;
    private static final float msA;
    private static final float msB;
    private boolean mxY;

    public DULCameraApertureSettingWidget(Context context0) {
    }

    public DULCameraApertureSettingWidget(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0, 0);
        this.mJr = 0;
    }

    public DULCameraApertureSettingWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkk(Object[] arr_object) {
    }

    private void UT(int v) {

        class dji.ui.internal.exposure.DULCameraApertureSettingWidget.2 implements SetCallback {
            final DULCameraApertureSettingWidget mJB;
            final Aperture mJC;

            dji.ui.internal.exposure.DULCameraApertureSettingWidget.2(DULCameraApertureSettingWidget dULCameraApertureSettingWidget0, Aperture settingsDefinitions$Aperture0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
                DJILog.d("DULCameraApertureSettingWidget", "Camera Aperture " + this.mJC.name() + " set successfully", new Object[0]);
            }
        }

    }

    private boolean Wwwwwwwwwwww(CameraType settingsDefinitions$CameraType0) {
    }

    @Override  // dji.ui.base.DULFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Aperture settingsDefinitions$Aperture0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Aperture settingsDefinitions$Aperture0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULCameraApertureSettingWidget dULCameraApertureSettingWidget0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULCameraApertureSettingWidget dULCameraApertureSettingWidget0, CameraType settingsDefinitions$CameraType0) {
        return dULCameraApertureSettingWidget0.Wwwwwwwwwwww(settingsDefinitions$CameraType0);
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {

        class dji.ui.internal.exposure.DULCameraApertureSettingWidget.1 implements Runnable {
            final CameraType lXO;
            final DULCameraApertureSettingWidget mJB;

            dji.ui.internal.exposure.DULCameraApertureSettingWidget.1(CameraType settingsDefinitions$CameraType0) {
                DULCameraApertureSettingWidget.this = dULCameraApertureSettingWidget0;
                this.lXO = settingsDefinitions$CameraType0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public boolean dXU() {
    }

    private void eaT() {
    }

    private void eaU() {
    }

    private void eaV() {
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public BaseWidgetAppearances getWidgetAppearances() {
        if(this.mJA == null) {
            this.mJA = new ApertureSettingAppearances();
        }
        return this.mJA;
    }

    @Override  // dji.ui.base.BaseFrameLayout, dji.ui.base.DULWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.thirdparty.spinnerwheel.OnWheelChangedListener
    public void onChanged(AbstractWheel abstractWheel0, int v, int v1) {
    }

    @Override  // dji.thirdparty.spinnerwheel.OnWheelScrollListener
    public void onScrollingFinished(AbstractWheel abstractWheel0) {
    }

    @Override  // dji.thirdparty.spinnerwheel.OnWheelScrollListener
    public void onScrollingStarted(AbstractWheel abstractWheel0) {
    }

    private void wD(boolean z) {
    }
}

