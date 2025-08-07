package dji.ui.internal.advance;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import dji.common.error.DJIError;
import dji.keysdk.DJIKey;
import dji.keysdk.callback.SetCallback;
import dji.ui.base.ListViewWidget;

public class CameraFileIndexListWidget extends ListViewWidget {
    private static final String TAG;
    private int[] myd;
    private DJIKey mye;
    private int myf;

    public CameraFileIndexListWidget(Context context0) {
    }

    public CameraFileIndexListWidget(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0, 0);
    }

    public CameraFileIndexListWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void Illlllllllllllll(View view0, int v) {

        class dji.ui.internal.advance.CameraFileIndexListWidget.1 implements SetCallback {
            final CameraFileIndexListWidget myg;

            dji.ui.internal.advance.CameraFileIndexListWidget.1(CameraFileIndexListWidget cameraFileIndexListWidget0) {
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

    static DJIKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraFileIndexListWidget cameraFileIndexListWidget0) {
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
}

