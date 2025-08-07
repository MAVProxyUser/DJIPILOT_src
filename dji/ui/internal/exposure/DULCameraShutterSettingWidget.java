package dji.ui.internal.exposure;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import dji.common.camera.SettingsDefinitions.ExposureMode;
import dji.common.camera.SettingsDefinitions.ShutterSpeed;
import dji.common.error.DJIError;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;
import dji.keysdk.callback.SetCallback;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.functions.Action1;
import dji.thirdparty.rx.schedulers.Schedulers;
import dji.thirdparty.spinnerwheel.AbstractWheel;
import dji.thirdparty.spinnerwheel.OnWheelChangedListener;
import dji.thirdparty.spinnerwheel.OnWheelScrollListener;
import dji.thirdparty.spinnerwheel.WheelHorizontalView;
import dji.ui.base.DULFrameLayoutWidget;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.model.base.DULWheelAdapter;
import dji.ui.model.widget.ShutterSettingAppearances;
import java.util.concurrent.atomic.AtomicBoolean;

public class DULCameraShutterSettingWidget extends DULFrameLayoutWidget implements OnWheelChangedListener, OnWheelScrollListener {
    class DULShutterWheelAdapter extends DULWheelAdapter {
        final DULCameraShutterSettingWidget mKA;

        public DULShutterWheelAdapter(DULCameraShutterSettingWidget dULCameraShutterSettingWidget0, Context context0, String[] arr_s) {
        }

        @Override  // dji.ui.model.base.DULWheelAdapter
        public CharSequence getItemText(int v) {
        }
    }

    private static final String TAG;
    private AtomicBoolean canSendCommand;
    private ExposureMode jFp;
    private CameraKey mGs;
    private static final int mJl;
    private static final int mJm;
    private ImageView mJo;
    private boolean mJt;
    private DJIKey mKe;
    private ShutterSettingAppearances mKq;
    private WheelHorizontalView mKr;
    private DJIKey mKs;
    private ShutterSpeed mKt;
    private DULShutterWheelAdapter mKu;
    private int mKv;
    private Object[] mKw;
    private String[] mKx;
    private CameraKey mKy;
    private static final float msA;
    private static final float msB;

    public DULCameraShutterSettingWidget(Context context0) {
    }

    public DULCameraShutterSettingWidget(Context context0, AttributeSet attributeSet0) {
    }

    public DULCameraShutterSettingWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Kkkkkkkkkkkkkkkkkkkk(Object[] arr_object) {
        this.mKw = arr_object;
        String[] arr_s = new String[arr_object.length];
        for(int v = 0; v < arr_object.length; ++v) {
            arr_s[v] = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ShutterSpeed)arr_object[v]));
        }
        this.mKx = arr_s;
    }

    private void UV(int v) {

        class dji.ui.internal.exposure.DULCameraShutterSettingWidget.2 implements SetCallback {
            final DULCameraShutterSettingWidget mKA;

            dji.ui.internal.exposure.DULCameraShutterSettingWidget.2(DULCameraShutterSettingWidget dULCameraShutterSettingWidget0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.ui.base.DULFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShutterSpeed settingsDefinitions$ShutterSpeed0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShutterSpeed settingsDefinitions$ShutterSpeed0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULCameraShutterSettingWidget dULCameraShutterSettingWidget0) {
        dULCameraShutterSettingWidget0.ebg();
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShutterSpeed settingsDefinitions$ShutterSpeed0) {
    }

    static AtomicBoolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULCameraShutterSettingWidget dULCameraShutterSettingWidget0) {
        return dULCameraShutterSettingWidget0.canSendCommand;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULCameraShutterSettingWidget dULCameraShutterSettingWidget0, int v) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    private void eaU() {
    }

    private void ebf() {
    }

    private void ebg() {
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public BaseWidgetAppearances getWidgetAppearances() {
    }

    @Override  // dji.ui.base.BaseFrameLayout, dji.ui.base.DULWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.thirdparty.spinnerwheel.OnWheelChangedListener
    public void onChanged(AbstractWheel abstractWheel0, int v, int v1) {
    }

    @Override  // dji.thirdparty.spinnerwheel.OnWheelScrollListener
    public void onScrollingFinished(AbstractWheel abstractWheel0) {
        this.mJt = false;
        dji.ui.internal.exposure.DULCameraShutterSettingWidget.1 dULCameraShutterSettingWidget$10 = new Action1(abstractWheel0) {
            final DULCameraShutterSettingWidget mKA;
            final AbstractWheel mKz;

            public void call(Boolean boolean0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        };
        Observable.just(Boolean.valueOf(true)).subscribeOn(Schedulers.computation()).subscribe(dULCameraShutterSettingWidget$10);
    }

    @Override  // dji.thirdparty.spinnerwheel.OnWheelScrollListener
    public void onScrollingStarted(AbstractWheel abstractWheel0) {
        this.mJt = true;
    }
}

