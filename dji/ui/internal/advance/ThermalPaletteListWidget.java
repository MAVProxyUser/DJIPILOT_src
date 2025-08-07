package dji.ui.internal.advance;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import dji.common.camera.SettingsDefinitions.ThermalPalette;
import dji.common.error.DJIError;
import dji.internal.logics.CommonUtil;
import dji.keysdk.DJIKey;
import dji.keysdk.KeyManager;
import dji.keysdk.callback.SetCallback;
import dji.log.DJILog;
import dji.ui.R.string;
import dji.ui.base.ListViewWidget;

public class ThermalPaletteListWidget extends ListViewWidget {
    private static final String TAG;
    private int[] mEh;
    private TypedArray mEi;
    protected DJIKey mEj;
    protected DJIKey mEk;
    protected ThermalPalette[] mEl;
    protected ThermalPalette mEm;
    protected DJIKey mxX;

    public ThermalPaletteListWidget(Context context0) {
        super(context0, null, 0);
    }

    public ThermalPaletteListWidget(Context context0, AttributeSet attributeSet0) {
    }

    public ThermalPaletteListWidget(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
    }

    @Override  // dji.ui.base.ListViewWidget
    public void Illlllllllllllll(View view0, int v) {
        ThermalPalette settingsDefinitions$ThermalPalette0;
        if(KeyManager.getInstance() == null) {
            return;
        }
        if(this.mEh != null) {
            if(CommonUtil.isXT2Camera(this.keyIndex)) {
                settingsDefinitions$ThermalPalette0 = ThermalPalette.find(v);
            }
            else {
                ThermalPalette[] arr_settingsDefinitions$ThermalPalette = this.mEl;
                settingsDefinitions$ThermalPalette0 = arr_settingsDefinitions$ThermalPalette != null && v <= arr_settingsDefinitions$ThermalPalette.length - 1 ? arr_settingsDefinitions$ThermalPalette[v] : ThermalPalette.find(v);
            }
            KeyManager.getInstance().setValue(this.mEj, settingsDefinitions$ThermalPalette0, new SetCallback(settingsDefinitions$ThermalPalette0) {
                final ThermalPalette mEn;
                final ThermalPaletteListWidget mEo;

                {
                    ThermalPaletteListWidget.this = thermalPaletteListWidget0;
                    this.mEn = settingsDefinitions$ThermalPalette0;
                    super();
                }

                @Override  // dji.keysdk.callback.SetCallback
                public void onFailure(DJIError dJIError0) {
                    DJILog.d("ThermalCameraListWidget", "Failed to set " + this.mEn.name(), new Object[0]);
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
            textView0.setText(string.thermal_camera_palette);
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

    private void dYU() {
    }

    private void fs(Object object0) {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }
}

