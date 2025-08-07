package dji.ui.internal.advance;

import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import dji.common.camera.SettingsDefinitions.AntiFlickerFrequency;
import dji.common.error.DJIError;
import dji.keysdk.DJIKey;
import dji.keysdk.callback.SetCallback;
import dji.ui.base.ListViewWidget;
import dji.ui.internal.SlidingDialog.OnEventListener;
import dji.ui.internal.SlidingDialog;

public class CameraAntiFlickerListWidget extends ListViewWidget {
    private static final String TAG;
    private int[] mxU;
    private DJIKey mxV;
    private DJIKey mxW;
    private DJIKey mxX;
    private boolean mxY;
    private AntiFlickerFrequency mxZ;
    private AntiFlickerFrequency mya;
    private SlidingDialog myb;

    public CameraAntiFlickerListWidget(Context context0) {
    }

    public CameraAntiFlickerListWidget(Context context0, AttributeSet attributeSet0) {
    }

    public CameraAntiFlickerListWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void BS(String s) {

        class dji.ui.internal.advance.CameraAntiFlickerListWidget.1 implements OnEventListener {
            final CameraAntiFlickerListWidget myc;

            dji.ui.internal.advance.CameraAntiFlickerListWidget.1() {
                CameraAntiFlickerListWidget.this = cameraAntiFlickerListWidget0;
                super();
            }

            @Override  // dji.ui.internal.SlidingDialog$OnEventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, int v) {
            }

            @Override  // dji.ui.internal.SlidingDialog$OnEventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, int v) {
                dialogInterface0.dismiss();
                CameraAntiFlickerListWidget.this.dYO();
            }

            @Override  // dji.ui.internal.SlidingDialog$OnEventListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DialogInterface dialogInterface0, boolean z, int v) {
            }
        }

    }

    @Override  // dji.ui.base.ListViewWidget
    public void Illlllllllllllll(View view0, int v) {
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
        if(this.mxZ != null) {
            int v = this.mxZ.value();
            int v1 = this.mtw.TY(v);
            this.mtw.onItemClick(v1);
        }
    }

    private void dYO() {

        class dji.ui.internal.advance.CameraAntiFlickerListWidget.2 implements SetCallback {
            final CameraAntiFlickerListWidget myc;

            dji.ui.internal.advance.CameraAntiFlickerListWidget.2() {
                CameraAntiFlickerListWidget.this = cameraAntiFlickerListWidget0;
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
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }
}

