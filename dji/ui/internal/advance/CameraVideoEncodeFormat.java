package dji.ui.internal.advance;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import dji.common.camera.SettingsDefinitions.VideoFileCompressionStandard;
import dji.common.error.DJIError;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;
import dji.keysdk.callback.SetCallback;
import dji.ui.base.ListViewWidget;

public class CameraVideoEncodeFormat extends ListViewWidget {
    private DJIKey mAH;
    private VideoFileCompressionStandard mAI;
    private int[] mzZ;

    public CameraVideoEncodeFormat(Context context0) {
        this(context0, null, 0);
    }

    public CameraVideoEncodeFormat(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void Illlllllllllllll(View view0, int v) {

        class dji.ui.internal.advance.CameraVideoEncodeFormat.1 implements SetCallback {
            final CameraVideoEncodeFormat mAJ;

            dji.ui.internal.advance.CameraVideoEncodeFormat.1(CameraVideoEncodeFormat cameraVideoEncodeFormat0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {

                class dji.ui.internal.advance.CameraVideoEncodeFormat.1.1 implements Runnable {
                    final dji.ui.internal.advance.CameraVideoEncodeFormat.1 mAK;

                    dji.ui.internal.advance.CameraVideoEncodeFormat.1.1(dji.ui.internal.advance.CameraVideoEncodeFormat.1 cameraVideoEncodeFormat$10) {
                    }

                    @Override
                    public void run() {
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

    static DJIKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraVideoEncodeFormat cameraVideoEncodeFormat0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
        this.mAH = CameraKey.create("VideoFileCompressionStandard", this.keyIndex);
        this.Wwwwwwwwwwwwwwwwwww(this.mAH);
    }

    @Override  // dji.ui.base.ListViewWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }
}

