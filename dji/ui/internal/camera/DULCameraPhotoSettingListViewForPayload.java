package dji.ui.internal.camera;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import dji.common.camera.PhotoTimeLapseSettings;
import dji.common.camera.SettingsDefinitions.PhotoBurstCount;
import dji.common.camera.SettingsDefinitions.PhotoTimeIntervalSettings;
import dji.common.camera.SettingsDefinitions.ShootPhotoMode;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;
import dji.ui.R.string;
import dji.ui.model.ListItem.ItemProperty;
import dji.ui.model.ListItem.ItemType;

public class DULCameraPhotoSettingListViewForPayload extends DULCameraSettingListView {
    public static final ItemProperty[] mBJ;
    private DJIKey mGO;
    private ShootPhotoMode mGY;
    private CameraKey mGr;
    private static final int mHm;
    private DJIKey myL;
    private DJIKey myN;
    private DJIKey myO;
    private PhotoTimeIntervalSettings myQ;
    private DJIKey myR;
    private PhotoBurstCount myT;
    private PhotoTimeLapseSettings myU;
    private PhotoBurstCount myV;

    static {
        DULCameraPhotoSettingListViewForPayload.mBJ = new ItemProperty[]{new ItemProperty(string.camera_photo_mode, ItemType.PARENT_TYPE)};
    }

    public DULCameraPhotoSettingListViewForPayload(Context context0) {
        super(context0, null, 0);
    }

    public DULCameraPhotoSettingListViewForPayload(Context context0, AttributeSet attributeSet0) {
    }

    public DULCameraPhotoSettingListViewForPayload(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
    }

    @Override  // dji.ui.internal.camera.DULCameraSettingListView
    public void Illlllllllllllll(View view0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShootPhotoMode settingsDefinitions$ShootPhotoMode0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    @Override  // dji.ui.internal.camera.DULCameraSettingListView
    protected void dZZ() {
        this.mBO = DULCameraPhotoSettingListViewForPayload.mBJ;
    }

    @Override  // dji.ui.internal.camera.DULCameraSettingListView
    protected void dZx() {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShootPhotoMode.SINGLE);
    }
}

