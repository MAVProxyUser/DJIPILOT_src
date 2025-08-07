package dji.ui.internal.advance;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import dji.common.camera.SettingsDefinitions.StorageLocation;
import dji.common.error.DJIError;
import dji.keysdk.DJIKey;
import dji.keysdk.callback.SetCallback;
import dji.ui.R.array;
import dji.ui.base.ListViewWidget;

public class CameraStorageLocationListWidget extends ListViewWidget {
    private int mAa;
    private boolean mAb;
    private boolean mAc;
    private boolean mAd;
    private int mAe;
    private DJIKey mzT;
    private DJIKey mzU;
    private DJIKey mzV;
    private DJIKey mzW;
    private DJIKey mzX;
    private DJIKey mzY;
    private int[] mzZ;
    private StorageLocation storageLocation;

    public CameraStorageLocationListWidget(Context context0) {
    }

    public CameraStorageLocationListWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void Illlllllllllllll(View view0, int v) {

        class dji.ui.internal.advance.CameraStorageLocationListWidget.1 implements SetCallback {
            final CameraStorageLocationListWidget mAf;

            dji.ui.internal.advance.CameraStorageLocationListWidget.1(CameraStorageLocationListWidget cameraStorageLocationListWidget0) {
            }

            @Override  // dji.keysdk.callback.SetCallback
            public void onFailure(DJIError dJIError0) {

                class dji.ui.internal.advance.CameraStorageLocationListWidget.1.1 implements Runnable {
                    final dji.ui.internal.advance.CameraStorageLocationListWidget.1 mAg;

                    dji.ui.internal.advance.CameraStorageLocationListWidget.1.1() {
                        dji.ui.internal.advance.CameraStorageLocationListWidget.1.this = cameraStorageLocationListWidget$10;
                        super();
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
    public void Kkkkkkkkk(int[] arr_v) {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void Wwwwwwwwww(TextView textView0) {
    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    static DJIKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraStorageLocationListWidget cameraStorageLocationListWidget0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    private void blO() {
    }

    private void dZk() {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
        super.initView(context0, attributeSet0, v);
        this.mtp = this.getResources().getStringArray(array.camera_storage_location_names);
        this.mzZ = this.getResources().getIntArray(array.camera_storage_location_values);
        this.Kkkkkkkkk(this.mzZ);
    }
}

