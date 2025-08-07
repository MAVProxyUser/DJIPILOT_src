package dji.ui.panel;

import android.content.Context;
import android.util.AttributeSet;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.error.DJIError;
import dji.keysdk.callback.GetCallback;
import dji.thirdparty.rx.functions.Action1;
import dji.ui.base.BaseFrameLayout;
import dji.ui.internal.Events.CameraSettingExposurePanelControlEvent;
import dji.ui.model.base.BaseWidgetAppearances;

public class CameraSettingExposurePanel extends BaseFrameLayout {
    protected int keyIndex;
    protected int lensIndex;
    protected boolean msJ;
    private BaseWidgetAppearances msQ;

    public CameraSettingExposurePanel(Context context0) {
    }

    public CameraSettingExposurePanel(Context context0, AttributeSet attributeSet0) {
    }

    public CameraSettingExposurePanel(Context context0, AttributeSet attributeSet0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraSettingExposurePanel cameraSettingExposurePanel0) {
    }

    static BaseWidgetAppearances Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraSettingExposurePanel cameraSettingExposurePanel0) {
    }

    protected void ebZ() {
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public BaseWidgetAppearances getWidgetAppearances() {
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {

        class dji.ui.panel.CameraSettingExposurePanel.2 implements GetCallback {
            final CameraSettingExposurePanel mQI;

            dji.ui.panel.CameraSettingExposurePanel.2(CameraSettingExposurePanel cameraSettingExposurePanel0) {
            }

            @Override  // dji.keysdk.callback.GetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.GetCallback
            public void onSuccess(Object object0) {

                class dji.ui.panel.CameraSettingExposurePanel.2.1 implements Runnable {
                    final CameraType mQJ;
                    final dji.ui.panel.CameraSettingExposurePanel.2 mQK;

                    dji.ui.panel.CameraSettingExposurePanel.2.1(dji.ui.panel.CameraSettingExposurePanel.2 cameraSettingExposurePanel$20, CameraType settingsDefinitions$CameraType0) {
                    }

                    @Override
                    public void run() {
                    }
                }

            }
        }


        class dji.ui.panel.CameraSettingExposurePanel.1 implements Action1 {
            final CameraSettingExposurePanel mQI;

            dji.ui.panel.CameraSettingExposurePanel.1(CameraSettingExposurePanel cameraSettingExposurePanel0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwww(CameraSettingExposurePanelControlEvent events$CameraSettingExposurePanelControlEvent0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    public void setKeyIndex(int v) {
    }
}

