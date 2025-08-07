package dji.ui.internal.advance;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import dji.common.camera.SettingsDefinitions.PhotoAspectRatio;
import dji.common.error.DJIError;
import dji.keysdk.DJIKey;
import dji.keysdk.KeyManager;
import dji.keysdk.callback.SetCallback;
import dji.ui.base.ListViewWidget;
import dji.ui.model.ListItem;

public class CameraImageRatioListWidget extends ListViewWidget {
    private static final String TAG;
    private int[] myu;
    private DJIKey myv;
    private DJIKey myw;
    private PhotoAspectRatio myx;

    public CameraImageRatioListWidget(Context context0) {
    }

    public CameraImageRatioListWidget(Context context0, AttributeSet attributeSet0) {
    }

    public CameraImageRatioListWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void Illlllllllllllll(View view0, int v) {
        if(KeyManager.getInstance() == null) {
            return;
        }
        ListItem listItem0 = this.mtw.TZ(v);
        if(this.myu != null) {
            PhotoAspectRatio settingsDefinitions$PhotoAspectRatio0 = PhotoAspectRatio.find(listItem0.mLe);
            KeyManager.getInstance().setValue(this.myw, settingsDefinitions$PhotoAspectRatio0, new SetCallback(settingsDefinitions$PhotoAspectRatio0) {
                final PhotoAspectRatio myy;
                final CameraImageRatioListWidget myz;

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
    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
        if(dJIKey0.equals(this.myv)) {
            this.Kkkkkkkkk(this.myu);
            this.dYN();
            return;
        }
        if(dJIKey0.equals(this.myw)) {
            this.dYN();
        }
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    private void dYN() {
        if(this.myx != null) {
            int v = this.myx.value();
            int v1 = this.mtw.TY(v);
            this.mtw.onItemClick(v1);
        }
    }

    @Override  // dji.ui.base.ListViewWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }
}

