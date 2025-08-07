package dji.ui.internal.camera;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.camera.SettingsDefinitions.FlatCameraMode;
import dji.common.camera.SettingsDefinitions.PhotoAEBCount;
import dji.common.camera.SettingsDefinitions.PhotoBurstCount;
import dji.common.camera.SettingsDefinitions.PhotoFileFormat;
import dji.common.camera.SettingsDefinitions.PhotoTimeIntervalSettings;
import dji.common.camera.SettingsDefinitions.ShootPhotoMode;
import dji.keysdk.DJIKey;
import dji.ui.model.CameraSettingModel.Product;

public class DULThermalCameraPhotoSettingListView extends DULCameraSettingListView {
    private CameraType jgb;
    private Product mGC;
    protected DJIKey mGO;
    private DJIKey mGP;
    protected DJIKey mGR;
    private TypedArray mGV;
    private ShootPhotoMode mGY;
    private FlatCameraMode mIs;
    private DJIKey mxX;
    private DJIKey myL;
    private DJIKey myM;
    private DJIKey myN;
    private PhotoTimeIntervalSettings myQ;
    private DJIKey myR;
    private PhotoAEBCount myS;
    private PhotoBurstCount myT;

    public DULThermalCameraPhotoSettingListView(Context context0) {
    }

    public DULThermalCameraPhotoSettingListView(Context context0, AttributeSet attributeSet0) {
    }

    public DULThermalCameraPhotoSettingListView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.mGY = ShootPhotoMode.SINGLE;
        this.mIs = FlatCameraMode.PHOTO_SINGLE;
    }

    protected void IT() {
    }

    @Override  // dji.ui.internal.camera.DULCameraSettingListView
    public void Illlllllllllllll(View view0, int v) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoFileFormat settingsDefinitions$PhotoFileFormat0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    @Override  // dji.ui.internal.camera.DULCameraSettingListView
    protected void dZZ() {
    }

    @Override  // dji.ui.internal.camera.DULCameraSettingListView
    protected void dZx() {
    }

    private void eaC() {
    }

    private void eaR() {
    }
}

