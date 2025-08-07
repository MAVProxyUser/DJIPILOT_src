package dji.ui.internal.camera;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import dji.common.camera.PhotoTimeLapseSettings;
import dji.common.camera.SettingsDefinitions.CameraColor;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.camera.SettingsDefinitions.FlatCameraMode;
import dji.common.camera.SettingsDefinitions.PhotoAEBCount;
import dji.common.camera.SettingsDefinitions.PhotoAspectRatio;
import dji.common.camera.SettingsDefinitions.PhotoBurstCount;
import dji.common.camera.SettingsDefinitions.PhotoFileFormat;
import dji.common.camera.SettingsDefinitions.PhotoPanoramaMode;
import dji.common.camera.SettingsDefinitions.PhotoTimeIntervalSettings;
import dji.common.camera.SettingsDefinitions.PictureStylePreset;
import dji.common.camera.SettingsDefinitions.ShootPhotoMode;
import dji.common.camera.SettingsDefinitions.WhiteBalancePreset;
import dji.common.camera.WhiteBalance;
import dji.internal.logics.CommonUtil;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;
import dji.ui.internal.advance.CameraResource;
import dji.ui.model.CameraSettingModel.Product;
import dji.ui.model.FunctionType;

public class DULCameraPhotoSettingListView extends DULCameraSettingListView {
    private CameraType jgb;
    private DJIKey mAh;
    private WhiteBalance mBn;
    private Product mGC;
    private DJIKey mGO;
    private DJIKey mGP;
    private DJIKey mGQ;
    private DJIKey mGR;
    private DJIKey mGS;
    private DJIKey mGT;
    private String[] mGU;
    private TypedArray mGV;
    private TypedArray mGW;
    private TypedArray mGX;
    private ShootPhotoMode mGY;
    private FlatCameraMode mGZ;
    private CameraKey mGr;
    private CameraKey mHa;
    private CameraKey mHb;
    private CameraKey mHc;
    private DJIKey mHd;
    private PhotoAspectRatio mHe;
    private PhotoFileFormat mHf;
    private PictureStylePreset mHg;
    private CameraColor mHh;
    private PhotoAspectRatio[] mHi;
    private PhotoFileFormat[] mHj;
    private CameraColor[] mHk;
    private WhiteBalancePreset[] mHl;
    private DJIKey myL;
    private DJIKey myM;
    private DJIKey myN;
    private DJIKey myO;
    private DJIKey myP;
    private PhotoTimeIntervalSettings myQ;
    private DJIKey myR;
    private PhotoAEBCount myS;
    private PhotoBurstCount myT;
    private PhotoTimeLapseSettings myU;
    private PhotoBurstCount myV;
    private PhotoPanoramaMode panoramaMode;

    public DULCameraPhotoSettingListView(Context context0) {
        super(context0, null, 0);
        this.mGY = ShootPhotoMode.SINGLE;
        this.mGZ = FlatCameraMode.PHOTO_SINGLE;
    }

    public DULCameraPhotoSettingListView(Context context0, AttributeSet attributeSet0) {
    }

    public DULCameraPhotoSettingListView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.internal.camera.DULCameraSettingListView
    public void Illlllllllllllll(View view0, int v) {
    }

    private void UM(int v) {
        if(v < CameraResource.mzx.length) {
            this.Illl(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionType.INDEX_STYLE_LIST, this.mGC), v, CameraResource.mzx[v]);
        }
    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoAspectRatio settingsDefinitions$PhotoAspectRatio0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoFileFormat settingsDefinitions$PhotoFileFormat0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraColor settingsDefinitions$CameraColor0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WhiteBalancePreset settingsDefinitions$WhiteBalancePreset0, int v) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
        if(dJIKey0.equals(this.mGO)) {
            this.mGY = (ShootPhotoMode)object0;
            return;
        }
        if(dJIKey0.equals(this.mGP)) {
            this.mGZ = (FlatCameraMode)object0;
            return;
        }
        if(dJIKey0.equals(this.mGQ)) {
            this.mHe = (PhotoAspectRatio)object0;
            return;
        }
        if(dJIKey0.equals(this.mGR)) {
            this.mHf = (PhotoFileFormat)object0;
            return;
        }
        if(dJIKey0.equals(this.mGS)) {
            this.mBn = (WhiteBalance)object0;
            return;
        }
        if(dJIKey0.equals(this.mAh)) {
            this.mHg = (PictureStylePreset)object0;
            return;
        }
        if(dJIKey0.equals(this.mGT)) {
            this.mHh = (CameraColor)object0;
            return;
        }
        if(dJIKey0.equals(this.myL)) {
            this.myQ = (PhotoTimeIntervalSettings)object0;
            return;
        }
        if(dJIKey0.equals(this.myM)) {
            this.myS = (PhotoAEBCount)object0;
            return;
        }
        if(dJIKey0.equals(this.myN)) {
            this.myT = (PhotoBurstCount)object0;
            return;
        }
        if(dJIKey0.equals(this.myO)) {
            this.myV = (PhotoBurstCount)object0;
            return;
        }
        if(dJIKey0.equals(this.myR)) {
            this.myU = (PhotoTimeLapseSettings)object0;
            return;
        }
        if(dJIKey0.equals(this.myP)) {
            this.panoramaMode = (PhotoPanoramaMode)object0;
            return;
        }
        if(dJIKey0.equals(this.mHa)) {
            this.mHi = (PhotoAspectRatio[])object0;
            return;
        }
        if(dJIKey0.equals(this.mHb)) {
            this.mHj = (PhotoFileFormat[])object0;
            return;
        }
        if(dJIKey0.equals(this.mHc)) {
            this.mHk = (CameraColor[])object0;
            return;
        }
        if(dJIKey0.equals(this.mGr)) {
            this.jgb = (CameraType)object0;
            return;
        }
        if(dJIKey0.equals(this.mHd)) {
            this.mHl = (WhiteBalancePreset[])object0;
        }
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
        this.mGO = CameraKey.create("ShootPhotoMode", this.keyIndex);
        this.mGP = CameraKey.create("FlatCameraMode", this.keyIndex);
        this.mGQ = CameraKey.createLensKey("PhotoAspectRatio", this.keyIndex, this.lensIndex);
        this.mGR = CameraKey.createLensKey("PhotoFileFormat", this.keyIndex, this.lensIndex);
        this.mGS = CameraKey.createLensKey("WhiteBalance", this.keyIndex, this.lensIndex);
        this.mAh = CameraKey.create("PictureStylePreset", this.keyIndex);
        this.mGT = CameraKey.createLensKey("CameraColor", this.keyIndex, this.lensIndex);
        this.myL = CameraKey.createLensKey("PhotoTimeIntervalSettings", this.keyIndex, CommonUtil.getCurrentLensIndex(this.keyIndex));
        this.myM = CameraKey.create("PhotoAEBCount", this.keyIndex);
        this.myN = CameraKey.create("PhotoBurstCount", this.keyIndex);
        this.myO = CameraKey.create("PhotoRAWBurstCount", this.keyIndex);
        this.myR = CameraKey.create("PhotoTimeLapseSettings", this.keyIndex);
        this.myP = CameraKey.create("PhotoPanoramaMode", this.keyIndex);
        this.mHd = CameraKey.createLensKey("WhiteBalancePresentRange", this.keyIndex, this.lensIndex);
        this.mGr = CameraKey.create("CameraType", this.keyIndex);
        this.mHb = CameraKey.createLensKey("PhotoFileFormatRange", this.keyIndex, this.lensIndex);
        this.mHa = CameraKey.createLensKey("PhotoAspectRatioRange", this.keyIndex, this.lensIndex);
        this.mHc = CameraKey.createLensKey("cameraColorRange", this.keyIndex, this.lensIndex);
        this.Wwwwwwwwwwwwwwwwwww(this.mGO);
        this.Wwwwwwwwwwwwwwwwwww(this.mGP);
        this.Wwwwwwwwwwwwwwwwwww(this.mGQ);
        this.Wwwwwwwwwwwwwwwwwww(this.mGR);
        this.Wwwwwwwwwwwwwwwwwww(this.mGS);
        this.Wwwwwwwwwwwwwwwwwww(this.mAh);
        this.Wwwwwwwwwwwwwwwwwww(this.mGT);
        this.Wwwwwwwwwwwwwwwwwww(this.myL);
        this.Wwwwwwwwwwwwwwwwwww(this.myM);
        this.Wwwwwwwwwwwwwwwwwww(this.myN);
        this.Wwwwwwwwwwwwwwwwwww(this.myO);
        this.Wwwwwwwwwwwwwwwwwww(this.myR);
        this.Wwwwwwwwwwwwwwwwwww(this.myP);
        this.Wwwwwwwwwwwwwwwwwww(this.mHa);
        this.Wwwwwwwwwwwwwwwwwww(this.mHb);
        this.Wwwwwwwwwwwwwwwwwww(this.mHc);
        this.Wwwwwwwwwwwwwwwwwww(this.mHd);
        this.Wwwwwwwwwwwwwwwwwww(this.mGr);
    }

    @Override  // dji.ui.internal.camera.DULCameraSettingListView
    protected void dZZ() {
    }

    @Override  // dji.ui.internal.camera.DULCameraSettingListView
    protected void dZx() {
    }

    private void eaB() {
    }

    private void eaC() {
    }

    private void eaD() {
    }
}

