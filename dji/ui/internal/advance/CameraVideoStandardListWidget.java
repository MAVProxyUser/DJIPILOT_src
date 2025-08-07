package dji.ui.internal.advance;

import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import dji.common.camera.SettingsDefinitions.VideoStandard;
import dji.common.error.DJIError;
import dji.keysdk.DJIKey;
import dji.keysdk.callback.SetCallback;
import dji.ui.base.ListViewWidget;
import dji.ui.internal.SlidingDialog.OnEventListener;
import dji.ui.internal.SlidingDialog;

public class CameraVideoStandardListWidget extends ListViewWidget {
    private static final String TAG;
    private DJIKey mBa;
    private int[] mBb;
    private SlidingDialog mBc;
    private int mtx;

    public CameraVideoStandardListWidget(Context context0) {
    }

    public CameraVideoStandardListWidget(Context context0, AttributeSet attributeSet0) {
    }

    public CameraVideoStandardListWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Illlllllllllll(String s, int v) {

        class dji.ui.internal.advance.CameraVideoStandardListWidget.1 implements OnEventListener {
            final CameraVideoStandardListWidget mBd;
            final int val$index;

            dji.ui.internal.advance.CameraVideoStandardListWidget.1(CameraVideoStandardListWidget cameraVideoStandardListWidget0, int v) {
            }

            @Override  // dji.ui.internal.SlidingDialog$OnEventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, int v) {
            }

            @Override  // dji.ui.internal.SlidingDialog$OnEventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, int v) {
            }

            @Override  // dji.ui.internal.SlidingDialog$OnEventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, boolean z, int v) {
            }
        }

    }

    @Override  // dji.ui.base.ListViewWidget
    public void Illlllllllllllll(View view0, int v) {
    }

    private void UH(int v) {

        class dji.ui.internal.advance.CameraVideoStandardListWidget.2 implements SetCallback {
            final CameraVideoStandardListWidget mBd;
            final VideoStandard mBe;

            dji.ui.internal.advance.CameraVideoStandardListWidget.2(VideoStandard settingsDefinitions$VideoStandard0) {
                CameraVideoStandardListWidget.this = cameraVideoStandardListWidget0;
                this.mBe = settingsDefinitions$VideoStandard0;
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

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraVideoStandardListWidget cameraVideoStandardListWidget0, int v) {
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

