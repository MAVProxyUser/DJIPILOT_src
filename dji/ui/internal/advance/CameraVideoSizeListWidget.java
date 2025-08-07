package dji.ui.internal.advance;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ExpandableListView;
import android.widget.TextView;
import dji.common.camera.ResolutionAndFrameRate;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.camera.SettingsDefinitions.VideoFrameRate;
import dji.common.camera.SettingsDefinitions.VideoResolution;
import dji.common.error.DJIError;
import dji.keysdk.DJIKey;
import dji.keysdk.callback.SetCallback;
import dji.log.DJILog;
import dji.ui.R.string;
import dji.ui.base.ExpandableListViewWidget;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class CameraVideoSizeListWidget extends ExpandableListViewWidget {
    private static final String TAG;
    private CameraMode jFg;
    private CameraType jgb;
    private Map mAR;
    private DJIKey mAS;
    private DJIKey mAT;
    private DJIKey mAU;
    private ResolutionAndFrameRate mAV;
    private DJIKey mxX;

    public CameraVideoSizeListWidget(Context context0) {
    }

    public CameraVideoSizeListWidget(Context context0, AttributeSet attributeSet0) {
    }

    public CameraVideoSizeListWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Kkkkkkkk(int[] arr_v) {
    }

    private int[] Kkkkkkkkkkkkkkkkkkkkkkkk(Map map0) {

        class dji.ui.internal.advance.CameraVideoSizeListWidget.1 implements Comparator {
            final CameraVideoSizeListWidget mAW;

            dji.ui.internal.advance.CameraVideoSizeListWidget.1(CameraVideoSizeListWidget cameraVideoSizeListWidget0) {
            }

            @Override
            public int compare(Object object0, Object object1) {
                return object0.toString().compareTo(object1.toString());
            }
        }

    }

    @Override  // dji.ui.base.HeaderTitleClient
    public void Wwwwwwwwww(TextView textView0) {
        if(textView0 != null) {
            textView0.setText(string.camera_video_size_name);
        }
    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResolutionAndFrameRate resolutionAndFrameRate0) {
    }

    private int[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoResolution settingsDefinitions$VideoResolution0, VideoFrameRate settingsDefinitions$VideoFrameRate0) {

        class dji.ui.internal.advance.CameraVideoSizeListWidget.2 implements SetCallback {
            final CameraVideoSizeListWidget mAW;
            final ResolutionAndFrameRate mAX;
            final ResolutionAndFrameRate mAY;

            dji.ui.internal.advance.CameraVideoSizeListWidget.2(CameraVideoSizeListWidget cameraVideoSizeListWidget0, ResolutionAndFrameRate resolutionAndFrameRate0, ResolutionAndFrameRate resolutionAndFrameRate1) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {
                DJILog.d("DULCameraVideoSizeListWidget", "Failed to set " + this.mAX, new Object[0]);
                DJILog.d("DULCameraVideoSizeListWidget", "Camera setting to origin " + this.mAY, new Object[0]);
                dji.ui.internal.advance.CameraVideoSizeListWidget.2.2 cameraVideoSizeListWidget$2$20 = new Runnable() {
                    final dji.ui.internal.advance.CameraVideoSizeListWidget.2 mAZ;

                    {
                        dji.ui.internal.advance.CameraVideoSizeListWidget.2.this = cameraVideoSizeListWidget$20;
                        super();
                    }

                    @Override
                    public void run() {
                    }
                };
                this.mAW.post(cameraVideoSizeListWidget$2$20);
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onSuccess() {
                DJILog.d("DULCameraVideoSizeListWidget", "Camera setting " + this.mAX + " successfully", new Object[0]);
                dji.ui.internal.advance.CameraVideoSizeListWidget.2.1 cameraVideoSizeListWidget$2$10 = new Runnable() {
                    final dji.ui.internal.advance.CameraVideoSizeListWidget.2 mAZ;

                    @Override
                    public void run() {
                    }
                };
                this.mAW.post(cameraVideoSizeListWidget$2$10);
            }
        }

    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.ExpandableListViewWidget
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExpandableListView expandableListView0, View view0, int v, long v1) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    private void bBJ() {
        this.mtn = 0x7FFFFFFF;
        this.mto = 0x7FFFFFFF;
        this.mtk.gp(this.dZt());
        if(this.mtr != null && (this.mtr.isShown())) {
            this.mtr.setVisibility(8);
        }
    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public float dXV() {
    }

    public void dYN() {
    }

    protected List dZt() {
    }

    private void dZu() {
    }

    private void dZv() {
    }

    @Override  // dji.ui.base.ExpandableListViewWidget
    public void fr(Object object0) {
    }

    @Override  // dji.ui.base.ExpandableListViewWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }
}

