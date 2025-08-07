package dji.ui.internal.advance;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import dji.common.camera.SettingsDefinitions.ThermalROI;
import dji.common.error.DJIError;
import dji.keysdk.DJIKey;
import dji.keysdk.KeyManager;
import dji.keysdk.callback.SetCallback;
import dji.ui.R.string;
import dji.ui.base.ListViewWidget;

public class ThermalROIListWidget extends ListViewWidget {
    private static final String TAG;
    private int[] mEp;
    protected DJIKey mEq;

    public ThermalROIListWidget(Context context0) {
        super(context0, null, 0);
    }

    public ThermalROIListWidget(Context context0, AttributeSet attributeSet0) {
    }

    public ThermalROIListWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void Illlllllllllllll(View view0, int v) {
        if(KeyManager.getInstance() == null) {
            return;
        }
        int[] arr_v = this.mEp;
        if(arr_v != null) {
            ThermalROI settingsDefinitions$ThermalROI0 = ThermalROI.find(arr_v[v]);
            KeyManager.getInstance().setValue(this.mEq, settingsDefinitions$ThermalROI0, new SetCallback(settingsDefinitions$ThermalROI0) {
                final ThermalROI mEr;
                final ThermalROIListWidget mEs;

                @Override  // dji.keysdk.callback.SetCallback
                public void onFailure(DJIError dJIError0) {
                }

                @Override  // dji.keysdk.callback.SetCallback
                public void onSuccess() {
                }
            });
        }
    }

    @Override  // dji.ui.base.ListViewWidget
    public void Wwwwwwwwww(TextView textView0) {
        if(textView0 != null) {
            textView0.setText(string.thermal_camera_roi);
        }
    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }
}

