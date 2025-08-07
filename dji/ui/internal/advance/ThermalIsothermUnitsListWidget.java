package dji.ui.internal.advance;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import dji.common.camera.SettingsDefinitions.ThermalIsothermUnit;
import dji.common.error.DJIError;
import dji.keysdk.DJIKey;
import dji.keysdk.callback.SetCallback;
import dji.ui.base.ListViewWidget;

public class ThermalIsothermUnitsListWidget extends ListViewWidget {
    private static final String TAG;
    private DJIKey mCJ;
    private ThermalIsothermUnit mCP;
    private int[] mDD;

    static {
    }

    public ThermalIsothermUnitsListWidget(Context context0) {
        this(context0, null);
    }

    public ThermalIsothermUnitsListWidget(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public ThermalIsothermUnitsListWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void Illlllllllllllll(View view0, int v) {

        class dji.ui.internal.advance.ThermalIsothermUnitsListWidget.1 implements SetCallback {
            final ThermalIsothermUnitsListWidget mDE;

            dji.ui.internal.advance.ThermalIsothermUnitsListWidget.1() {
                ThermalIsothermUnitsListWidget.this = thermalIsothermUnitsListWidget0;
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

    @Override  // dji.ui.base.ListViewWidget
    public void Wwwwwwwwww(TextView textView0) {
    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    static String access$000() {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }
}

