package dji.ui.internal.advance;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import dji.common.camera.SettingsDefinitions.VideoFileFormat;
import dji.common.error.DJIError;
import dji.keysdk.DJIKey;
import dji.keysdk.KeyManager;
import dji.keysdk.callback.SetCallback;
import dji.log.DJILog;
import dji.ui.base.ListViewWidget;
import dji.ui.model.ListItem;

public class CameraVideoFormatListWidget extends ListViewWidget {
    private static final String TAG;
    private int[] mAL;
    private DJIKey mAM;
    private DJIKey mAN;
    private VideoFileFormat mAO;

    public CameraVideoFormatListWidget(Context context0) {
    }

    public CameraVideoFormatListWidget(Context context0, AttributeSet attributeSet0) {
    }

    public CameraVideoFormatListWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void Illlllllllllllll(View view0, int v) {
        if(KeyManager.getInstance() == null) {
            return;
        }
        ListItem listItem0 = this.mtw.TZ(v);
        if(this.mAL != null) {
            VideoFileFormat settingsDefinitions$VideoFileFormat0 = VideoFileFormat.find(listItem0.mLe);
            KeyManager.getInstance().setValue(this.mAN, settingsDefinitions$VideoFileFormat0, new SetCallback(settingsDefinitions$VideoFileFormat0) {
                final VideoFileFormat mAP;
                final CameraVideoFormatListWidget mAQ;

                @Override  // dji.keysdk.callback.SetCallback
                public void onFailure(DJIError dJIError0) {
                }

                @Override  // dji.keysdk.callback.SetCallback
                public void onSuccess() {
                    DJILog.d("DULCameraVideoFormatListWidget", "Camera setting " + this.mAP.name() + " successfully", new Object[0]);
                }
            });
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
    }
}

