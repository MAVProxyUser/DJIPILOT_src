package dji.ui.internal.advance;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import dji.common.camera.SettingsDefinitions.DisplayMode;
import dji.common.camera.SettingsDefinitions.PIPPosition;
import dji.common.error.DJIError;
import dji.keysdk.DJIKey;
import dji.keysdk.callback.SetCallback;
import dji.ui.base.ListViewWidget;

public class ThermalPIPModeListWidget extends ListViewWidget {
    private DJIKey ftJ;
    private DJIKey ftK;
    private DisplayMode ftU;
    private int[] mEd;
    private int mtx;
    private PIPPosition muL;

    public ThermalPIPModeListWidget(Context context0) {
    }

    public ThermalPIPModeListWidget(Context context0, AttributeSet attributeSet0) {
    }

    public ThermalPIPModeListWidget(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
    }

    @Override  // dji.ui.base.ListViewWidget
    public void Illlllllllllllll(View view0, int v) {

        class dji.ui.internal.advance.ThermalPIPModeListWidget.1 implements SetCallback {
            final PIPPosition mEe;
            final ThermalPIPModeListWidget mEf;

            dji.ui.internal.advance.ThermalPIPModeListWidget.1(ThermalPIPModeListWidget thermalPIPModeListWidget0, PIPPosition settingsDefinitions$PIPPosition0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {

                class dji.ui.internal.advance.ThermalPIPModeListWidget.1.1 implements Runnable {
                    final dji.ui.internal.advance.ThermalPIPModeListWidget.1 mEg;

                    dji.ui.internal.advance.ThermalPIPModeListWidget.1.1(dji.ui.internal.advance.ThermalPIPModeListWidget.1 thermalPIPModeListWidget$10) {
                    }

                    @Override
                    public void run() {
                        this.mEg.mEf.dZL();
                    }
                }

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

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalPIPModeListWidget thermalPIPModeListWidget0, int v) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
        if(dJIKey0.equals(this.ftJ)) {
            this.ftU = (DisplayMode)object0;
        }
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    private void dZL() {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }
}

