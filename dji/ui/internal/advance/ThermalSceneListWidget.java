package dji.ui.internal.advance;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import dji.common.bus.UXSDKEventBus;
import dji.common.camera.SettingsDefinitions.ThermalScene;
import dji.common.error.DJIError;
import dji.keysdk.DJIKey;
import dji.keysdk.callback.SetCallback;
import dji.thirdparty.rx.Scheduler;
import dji.thirdparty.rx.android.schedulers.AndroidSchedulers;
import dji.thirdparty.rx.functions.Action1;
import dji.thirdparty.rx.subscriptions.CompositeSubscription;
import dji.ui.base.ListViewWidget;
import dji.ui.internal.Events.MenuButtonEnableEvent;
import dji.ui.internal.Events.ThermalCameraSceneSettingPanelEvent;
import dji.ui.internal.Events.ThermalCameraSceneSettingWidgetEvent;

public class ThermalSceneListWidget extends ListViewWidget {
    private static final String TAG;
    boolean isVisible;
    private int[] mEt;
    private int[] mEu;
    protected DJIKey mEv;
    protected ThermalScene mEw;
    boolean mEx;
    protected CompositeSubscription subscription;

    public ThermalSceneListWidget(Context context0) {
    }

    public ThermalSceneListWidget(Context context0, AttributeSet attributeSet0) {
    }

    public ThermalSceneListWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void Illlllllllllllll(View view0, int v) {

        class dji.ui.internal.advance.ThermalSceneListWidget.2 implements SetCallback {
            final ThermalSceneListWidget mEy;
            final ThermalScene mEz;

            dji.ui.internal.advance.ThermalSceneListWidget.2(ThermalSceneListWidget thermalSceneListWidget0, ThermalScene settingsDefinitions$ThermalScene0) {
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

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalScene settingsDefinitions$ThermalScene0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalScene settingsDefinitions$ThermalScene0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    private void dYU() {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        CompositeSubscription compositeSubscription0 = this.subscription;
        Scheduler scheduler0 = AndroidSchedulers.mainThread();
        dji.ui.internal.advance.ThermalSceneListWidget.1 thermalSceneListWidget$10 = new Action1() {
            final ThermalSceneListWidget mEy;

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuButtonEnableEvent events$MenuButtonEnableEvent0) {
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        };
        compositeSubscription0.add(UXSDKEventBus.getInstance().register(MenuButtonEnableEvent.class).observeOn(scheduler0).subscribe(thermalSceneListWidget$10));
        this.mEx = true;
    }

    @Override  // dji.ui.base.ListViewWidget
    public void onDetachedFromWindow() {
        if(this.subscription != null && !this.subscription.isUnsubscribed()) {
            this.subscription.unsubscribe();
        }
        UXSDKEventBus.getInstance().post(new ThermalCameraSceneSettingPanelEvent(this.keyIndex, false));
        UXSDKEventBus.getInstance().post(new ThermalCameraSceneSettingWidgetEvent(this.keyIndex, false));
        super.onDetachedFromWindow();
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void onVisibilityChanged(View view0, int v) {
    }
}

