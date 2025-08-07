package dji.ui.internal.advance;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import dji.common.error.DJIError;
import dji.common.flightcontroller.LEDsSettings.Builder;
import dji.common.flightcontroller.LEDsSettings;
import dji.keysdk.DJIKey;
import dji.keysdk.FlightControllerKey;
import dji.keysdk.KeyManager;
import dji.keysdk.callback.SetCallback;
import dji.thirdparty.rx.Observable.OnSubscribe;
import dji.thirdparty.rx.Observable;
import dji.thirdparty.rx.Subscriber;
import dji.ui.R.string;
import dji.ui.base.ListViewWidget;
import dji.ui.internal.DULSwitchButton;
import dji.ui.model.ListItem.ItemProperty;
import dji.ui.model.ListItem;

public class CameraSmartLEDListWidget extends ListViewWidget {
    private static final int mzD;
    private static final int mzE;
    private static final int mzF;
    private static final int mzG;
    private DJIKey mzH;
    private DJIKey mzI;
    private DJIKey mzJ;
    private DJIKey mzK;
    private LEDsSettings mzL;
    private LEDsSettings mzM;
    private boolean mzN;
    private boolean mzO;
    private boolean mzP;
    private boolean mzQ;
    static final ItemProperty[] mzn;

    static {
    }

    public CameraSmartLEDListWidget(Context context0) {
    }

    public CameraSmartLEDListWidget(Context context0, AttributeSet attributeSet0) {
    }

    public CameraSmartLEDListWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void Illlllllllllllll(View view0, int v) {
        super.Illlllllllllllll(view0, v);
        if((view0 instanceof DULSwitchButton)) {
            switch(v) {
                case 0: {
                    ListItem listItem0 = this.mtw.TZ(0);
                    listItem0.mLe = ((DULSwitchButton)view0).isChecked();
                    listItem0.setTitle(this.getResources().getString(string.camera_smart_led_switch));
                    this.mtw.notifyItemChanged(0);
                    Builder lEDsSettings$Builder0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mzL).frontLEDsOn(((DULSwitchButton)view0).isChecked()).rearLEDsOn(((DULSwitchButton)view0).isChecked());
                    if(!this.aCm()) {
                        lEDsSettings$Builder0.statusIndicatorOn(((DULSwitchButton)view0).isChecked());
                    }
                    LEDsSettings lEDsSettings0 = lEDsSettings$Builder0.build();
                    this.Wwwwwwwwwwwwwwwwwwwww(this.mzH, lEDsSettings0).subscribe();
                    return;
                }
                case 1: {
                    ListItem listItem1 = this.mtw.TZ(1);
                    listItem1.mLe = ((DULSwitchButton)view0).isChecked();
                    listItem1.setTitle(this.getResources().getString(string.camera_beacon_led_switch));
                    this.mtw.notifyItemChanged(1);
                    if(this.dZe()) {
                        LEDsSettings lEDsSettings1 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mzL).beaconsOn(((DULSwitchButton)view0).isChecked()).build();
                        this.Wwwwwwwwwwwwwwwwwwwww(this.mzH, lEDsSettings1).subscribe();
                        return;
                    }
                    this.Wwwwwwwwwwwwwwwwwwwww(this.mzI, Boolean.valueOf(((DULSwitchButton)view0).isChecked())).subscribe();
                    return;
                }
                case 2: {
                    this.mtw.TZ(2).mLe = ((DULSwitchButton)view0).isChecked();
                    this.mtw.notifyItemChanged(2);
                    LEDsSettings lEDsSettings2 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mzL).statusIndicatorOn(((DULSwitchButton)view0).isChecked()).build();
                    this.Wwwwwwwwwwwwwwwwwwwww(this.mzH, lEDsSettings2).subscribe();
                    return;
                }
                case 3: {
                    break;
                }
                default: {
                    return;
                }
            }
            LEDsSettings lEDsSettings3 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mzM).frontLEDsOn(((DULSwitchButton)view0).isChecked()).rearLEDsOn(((DULSwitchButton)view0).isChecked()).statusIndicatorOn(((DULSwitchButton)view0).isChecked()).beaconsOn(((DULSwitchButton)view0).isChecked()).build();
            this.Wwwwwwwwwwwwwwwwwwwww(this.mzJ, lEDsSettings3).subscribe();
            return;
        }
    }

    private void Kkkk(int v, boolean z) {
    }

    private void Kkkkkkkkkk(int v, String s) {
    }

    private boolean UC(int v) {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void Wwwwwwwwww(TextView textView0) {
    }

    protected Observable Wwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0, Object object0) {

        class dji.ui.internal.advance.CameraSmartLEDListWidget.1 implements OnSubscribe {
            final DJIKey cNT;
            final CameraSmartLEDListWidget mzR;
            final Object val$value;

            dji.ui.internal.advance.CameraSmartLEDListWidget.1(DJIKey dJIKey0, Object object0) {
                CameraSmartLEDListWidget.this = cameraSmartLEDListWidget0;
                this.cNT = dJIKey0;
                this.val$value = object0;
                super();
            }

            public void call(Subscriber subscriber0) {

                class dji.ui.internal.advance.CameraSmartLEDListWidget.1.1 implements SetCallback {
                    final dji.ui.internal.advance.CameraSmartLEDListWidget.1 mzS;
                    final Subscriber val$subscriber;

                    dji.ui.internal.advance.CameraSmartLEDListWidget.1.1(dji.ui.internal.advance.CameraSmartLEDListWidget.1 cameraSmartLEDListWidget$10, Subscriber subscriber0) {
                    }

                    @Override  // dji.keysdk.callback.SetCallback
                    public void onFailure(DJIError dJIError0) {
                    }

                    @Override  // dji.keysdk.callback.SetCallback
                    public void onSuccess() {
                    }
                }

            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
            }
        }

    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    private Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LEDsSettings lEDsSettings0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    private boolean aCm() {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    private void bBJ() {
    }

    private void dZd() {
    }

    private boolean dZe() {
        if(KeyManager.getInstance() != null) {
            FlightControllerKey flightControllerKey0 = FlightControllerKey.create("HasInternalBeaconLeds");
            return ((Boolean)KeyManager.getInstance().getValue(flightControllerKey0)) == Boolean.TRUE;
        }
        return false;
    }

    private void dZf() {
    }

    private void dZg() {
    }

    private void dZh() {
    }

    private boolean dZi() {
    }

    private void dZj() {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void setItemChecked(int v, boolean z) {
    }
}

