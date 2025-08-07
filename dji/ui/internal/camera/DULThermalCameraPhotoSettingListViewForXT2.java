package dji.ui.internal.camera;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.camera.SettingsDefinitions.FlatCameraMode;
import dji.common.camera.SettingsDefinitions.PhotoAEBCount;
import dji.common.camera.SettingsDefinitions.PhotoAspectRatio;
import dji.common.camera.SettingsDefinitions.PhotoBurstCount;
import dji.common.camera.SettingsDefinitions.PhotoFileFormat;
import dji.common.camera.SettingsDefinitions.PhotoPanoramaMode;
import dji.common.camera.SettingsDefinitions.PhotoTimeIntervalSettings;
import dji.common.camera.SettingsDefinitions.ShootPhotoMode;
import dji.internal.logics.CommonUtil;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;
import dji.keysdk.ProductKey;
import dji.ui.model.CameraSettingModel.Product;

public class DULThermalCameraPhotoSettingListViewForXT2 extends DULCameraSettingListView {
    private String firmwareVersion;
    private CameraType jgb;
    private Product mGC;
    protected DJIKey mGO;
    private TypedArray mGV;
    private ShootPhotoMode mGY;
    private PhotoAspectRatio[] mHi;
    private PhotoFileFormat[] mIA;
    private static final String mIB;
    private FlatCameraMode mIs;
    protected DJIKey mIt;
    protected DJIKey mIu;
    protected DJIKey mIv;
    private DJIKey mIw;
    private DJIKey mIx;
    private DJIKey mIy;
    private DJIKey mIz;
    private DJIKey mxX;
    private DJIKey myL;
    private DJIKey myM;
    private DJIKey myN;
    private DJIKey myP;
    private PhotoTimeIntervalSettings myQ;
    private DJIKey myR;
    private PhotoAEBCount myS;
    private PhotoBurstCount myT;
    private DJIKey myw;
    private PhotoPanoramaMode panoramaMode;

    public DULThermalCameraPhotoSettingListViewForXT2(Context context0) {
    }

    public DULThermalCameraPhotoSettingListViewForXT2(Context context0, AttributeSet attributeSet0) {
    }

    public DULThermalCameraPhotoSettingListViewForXT2(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.mGY = ShootPhotoMode.SINGLE;
        this.mIs = FlatCameraMode.PHOTO_SINGLE;
    }

    protected void IT() {
    }

    @Override  // dji.ui.internal.camera.DULCameraSettingListView
    public void Illlllllllllllll(View view0, int v) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mGC, v);
    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoAspectRatio settingsDefinitions$PhotoAspectRatio0, boolean z) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoFileFormat settingsDefinitions$PhotoFileFormat0, int v) {
        int v1 = settingsDefinitions$PhotoFileFormat0.value();
        if(v1 < this.mGV.length()) {
            this.Illl(v, v1, this.mGV.getResourceId(v1, 0));
        }
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
        int v = CommonUtil.getZoomLensIndex(this.keyIndex);
        this.mGO = CameraKey.create("ShootPhotoMode", v);
        this.mIt = CameraKey.create("FlatCameraMode", v);
        this.myL = CameraKey.createLensKey("PhotoTimeIntervalSettings", this.keyIndex, CommonUtil.getCurrentLensIndex(this.keyIndex));
        this.myM = CameraKey.create("PhotoAEBCount", v);
        this.myN = CameraKey.create("PhotoBurstCount", v);
        this.myR = CameraKey.create("PhotoTimeLapseSettings", v);
        this.mIv = CameraKey.createLensKey("PhotoFileFormat", this.keyIndex, v);
        this.myw = CameraKey.createLensKey("PhotoAspectRatio", this.keyIndex, v);
        this.myP = CameraKey.create("PhotoPanoramaMode", v);
        int v1 = CommonUtil.getIrLensIndex(this.keyIndex);
        this.mIu = CameraKey.createLensKey("PhotoFileFormat", this.keyIndex, v1);
        this.mxX = CameraKey.create("CameraType", v);
        this.mIx = CameraKey.createLensKey("PhotoFileFormatRange", this.keyIndex, v1);
        this.mIy = CameraKey.createLensKey("PhotoAspectRatioRange", this.keyIndex, v1);
        this.mIw = CameraKey.createLensKey("PhotoAspectRatio", this.keyIndex, v1);
        this.mIz = ProductKey.create("FirmwarePackageVersion");
        this.Wwwwwwwwwwwwwwwwwww(this.mGO);
        this.Wwwwwwwwwwwwwwwwwww(this.mIt);
        this.Wwwwwwwwwwwwwwwwwww(this.mIv);
        this.Wwwwwwwwwwwwwwwwwww(this.mIu);
        this.Wwwwwwwwwwwwwwwwwww(this.myL);
        this.Wwwwwwwwwwwwwwwwwww(this.myM);
        this.Wwwwwwwwwwwwwwwwwww(this.myN);
        this.Wwwwwwwwwwwwwwwwwww(this.myR);
        this.Wwwwwwwwwwwwwwwwwww(this.myw);
        this.Wwwwwwwwwwwwwwwwwww(this.mxX);
        this.Wwwwwwwwwwwwwwwwwww(this.mIx);
        this.Wwwwwwwwwwwwwwwwwww(this.mIy);
        this.Wwwwwwwwwwwwwwwwwww(this.myP);
        this.Wwwwwwwwwwwwwwwwwww(this.mIw);
        this.Wwwwwwwwwwwwwwwwwww(this.mIz);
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

    private void eaS() {
    }
}

