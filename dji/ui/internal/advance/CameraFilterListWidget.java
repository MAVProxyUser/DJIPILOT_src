package dji.ui.internal.advance;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import dji.common.camera.SettingsDefinitions.CameraColor;
import dji.common.error.DJIError;
import dji.keysdk.DJIKey;
import dji.keysdk.callback.SetCallback;
import dji.ui.R.array;
import dji.ui.base.ListViewWidget;

public class CameraFilterListWidget extends ListViewWidget {
    private static final String TAG;
    private int[] myh;
    private DJIKey myi;
    private DJIKey myj;
    private CameraColor myk;

    public CameraFilterListWidget(Context context0) {
    }

    public CameraFilterListWidget(Context context0, AttributeSet attributeSet0) {
    }

    public CameraFilterListWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void Illlllllllllllll(View view0, int v) {

        class dji.ui.internal.advance.CameraFilterListWidget.1 implements SetCallback {
            final CameraColor myl;
            final CameraFilterListWidget mym;

            dji.ui.internal.advance.CameraFilterListWidget.1(CameraFilterListWidget cameraFilterListWidget0, CameraColor settingsDefinitions$CameraColor0) {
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

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    private void dYN() {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
        super.initView(context0, attributeSet0, v);
        this.mtp = this.getResources().getStringArray(array.camera_filter_type);
        this.myh = this.getResources().getIntArray(array.camera_filter_default);
        this.Kkkkkkkkk(this.myh);
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }
}

