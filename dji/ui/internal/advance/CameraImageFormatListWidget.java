package dji.ui.internal.advance;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import dji.common.camera.SettingsDefinitions.PhotoFileFormat;
import dji.common.error.DJIError;
import dji.keysdk.DJIKey;
import dji.keysdk.callback.SetCallback;
import dji.log.DJILog;
import dji.ui.base.ListViewWidget;

public class CameraImageFormatListWidget extends ListViewWidget {
    private static final String TAG;
    private int[] myo;
    private DJIKey myp;
    private DJIKey myq;
    private PhotoFileFormat myr;

    public CameraImageFormatListWidget(Context context0) {
    }

    public CameraImageFormatListWidget(Context context0, AttributeSet attributeSet0) {
    }

    public CameraImageFormatListWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void Illlllllllllllll(View view0, int v) {

        class dji.ui.internal.advance.CameraImageFormatListWidget.1 implements SetCallback {
            final PhotoFileFormat mys;
            final CameraImageFormatListWidget myt;

            dji.ui.internal.advance.CameraImageFormatListWidget.1(PhotoFileFormat settingsDefinitions$PhotoFileFormat0) {
                CameraImageFormatListWidget.this = cameraImageFormatListWidget0;
                this.mys = settingsDefinitions$PhotoFileFormat0;
                super();
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
                DJILog.d("CameraImageFormatListWidget", "Camera setting " + this.mys.name() + " successfully", new Object[0]);
            }
        }

    }

    @Override  // dji.ui.base.ListViewWidget
    public void Wwwwwwwwww(TextView textView0) {
    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoFileFormat[] arr_settingsDefinitions$PhotoFileFormat) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
        if(dJIKey0.equals(this.myq)) {
            this.myr = (PhotoFileFormat)object0;
            return;
        }
        if(dJIKey0.equals(this.myp)) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((PhotoFileFormat[])object0));
        }
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    private void dYN() {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private boolean isThermalCamera() {
    }
}

