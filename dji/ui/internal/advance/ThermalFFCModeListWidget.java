package dji.ui.internal.advance;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import dji.common.camera.SettingsDefinitions.ThermalFFCMode;
import dji.common.error.DJIError;
import dji.keysdk.DJIKey;
import dji.keysdk.KeyManager;
import dji.keysdk.callback.SetCallback;
import dji.ui.R.array;
import dji.ui.R.string;
import dji.ui.base.ListViewWidget;

public class ThermalFFCModeListWidget extends ListViewWidget {
    private static final String TAG;
    private int[] mCj;
    protected DJIKey mCk;

    public ThermalFFCModeListWidget(Context context0) {
    }

    public ThermalFFCModeListWidget(Context context0, AttributeSet attributeSet0) {
    }

    public ThermalFFCModeListWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void Illlllllllllllll(View view0, int v) {
        if(KeyManager.getInstance() == null) {
            return;
        }
        int[] arr_v = this.mCj;
        if(arr_v != null) {
            ThermalFFCMode settingsDefinitions$ThermalFFCMode0 = ThermalFFCMode.find(arr_v[v]);
            KeyManager.getInstance().setValue(this.mCk, settingsDefinitions$ThermalFFCMode0, new SetCallback(settingsDefinitions$ThermalFFCMode0) {
                final ThermalFFCMode mCm;
                final ThermalFFCModeListWidget mCn;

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
            textView0.setText(string.thermal_camera_ffc_mode);
        }
    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
        if(dJIKey0.equals(this.mCk)) {
            this.mtw.onItemClick(this.mtx);
        }
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
        super.initView(context0, attributeSet0, v);
        this.mtp = this.getResources().getStringArray(array.thermal_camera_ffc_mode_name_array);
        this.mCj = this.getResources().getIntArray(array.thermal_camera_ffc_mode_value_array);
        this.Kkkkkkkkk(this.mCj);
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }
}

