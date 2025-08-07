package dji.ui.internal.camera;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import dji.common.camera.ResolutionAndFrameRate;
import dji.common.camera.SettingsDefinitions.VideoFileFormat;
import dji.common.camera.SettingsDefinitions.VideoFrameRate;
import dji.common.camera.SettingsDefinitions.VideoResolution;
import dji.internal.logics.CommonUtil;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;
import dji.log.DJILog;
import dji.ui.internal.advance.CameraResource;
import dji.ui.model.CameraSettingModel.Product;
import dji.ui.model.FunctionType;

public class DULThermalCameraVideoSettingListViewForXT2 extends DULCameraSettingListView {
    private Product mGC;
    protected ResolutionAndFrameRate[] mHy;
    protected DJIKey mIC;
    protected DJIKey mIE;
    protected DJIKey mIF;
    protected DJIKey mIG;
    protected DJIKey mIH;
    protected DJIKey mII;
    protected DJIKey mIJ;
    protected DJIKey mIK;
    private ResolutionAndFrameRate[] mIL;
    private ResolutionAndFrameRate mIM;
    private ResolutionAndFrameRate mIN;
    private VideoFileFormat mIO;
    private VideoFileFormat[] mIP;
    private VideoFileFormat mIQ;
    private VideoFileFormat[] mIR;
    private int mIf;
    protected DJIKey mxX;

    public DULThermalCameraVideoSettingListViewForXT2(Context context0) {
        super(context0, null, 0);
        this.mIf = 2;
    }

    public DULThermalCameraVideoSettingListViewForXT2(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0, 0);
        this.mIf = 2;
    }

    public DULThermalCameraVideoSettingListViewForXT2(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.internal.camera.DULCameraSettingListView
    public void Illlllllllllllll(View view0, int v) {
    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
        if(dJIKey0.equals(this.mIC)) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mIO);
            return;
        }
        if(dJIKey0.equals(this.mIE)) {
            VideoFileFormat[] arr_settingsDefinitions$VideoFileFormat = this.mIP;
            DJILog.d("LWF", "videoFormatRange " + arr_settingsDefinitions$VideoFileFormat.length, new Object[0]);
            if(arr_settingsDefinitions$VideoFileFormat.length == 1) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_settingsDefinitions$VideoFileFormat[0]);
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionType.INDEX_VIDEO_FORMAT, this.mGC, true), false, false);
                return;
            }
            this.Kkk(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionType.INDEX_VIDEO_FORMAT, this.mGC, true), true);
            return;
        }
        if(dJIKey0.equals(this.mIH)) {
            DJILog.d("LWF", "resolutionAndFrameRate " + this.mIM, new Object[0]);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mIM.getResolution(), this.mIM.getFrameRate());
            return;
        }
        if(dJIKey0.equals(this.mII)) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mIQ);
            return;
        }
        if(dJIKey0.equals(this.mIJ)) {
            DJILog.d("LWF", "videoSizeArray " + this.mIL.length, new Object[0]);
            ResolutionAndFrameRate[] arr_resolutionAndFrameRate = this.mIL;
            if(arr_resolutionAndFrameRate.length == 1) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_resolutionAndFrameRate[0].getResolution(), this.mIL[0].getFrameRate());
                this.Kkk(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionType.INDEX_VIDEO_SIZE, this.mGC, false), false);
                return;
            }
            this.Kkk(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionType.INDEX_VIDEO_SIZE, this.mGC, false), true);
            ResolutionAndFrameRate resolutionAndFrameRate0 = this.mIM;
            if(resolutionAndFrameRate0 != null) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(resolutionAndFrameRate0.getResolution(), this.mIM.getFrameRate());
                return;
            }
        }
        else {
            if(dJIKey0.equals(this.mIF)) {
                ResolutionAndFrameRate[] arr_resolutionAndFrameRate1 = this.mHy;
                if(arr_resolutionAndFrameRate1.length == 1) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_resolutionAndFrameRate1[0].getResolution(), this.mHy[0].getFrameRate());
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionType.INDEX_VIDEO_SIZE, this.mGC, true), false, false);
                    return;
                }
                this.Kkk(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionType.INDEX_VIDEO_SIZE, this.mGC, true), true);
                return;
            }
            if(dJIKey0.equals(this.mIG)) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mIN.getResolution(), this.mIN.getFrameRate());
                return;
            }
            if(dJIKey0.equals(this.mIK)) {
                VideoFileFormat[] arr_settingsDefinitions$VideoFileFormat1 = this.mIR;
                if(arr_settingsDefinitions$VideoFileFormat1 == null) {
                    return;
                }
                DJILog.d("LWF", "videoFormatRange " + arr_settingsDefinitions$VideoFileFormat1.length, new Object[0]);
                if(arr_settingsDefinitions$VideoFileFormat1.length == 1) {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_settingsDefinitions$VideoFileFormat1[0]);
                    this.Kkk(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionType.INDEX_VIDEO_FORMAT, this.mGC, false), false);
                    this.Kkk(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionType.INDEX_VIDEO_FORMAT, this.mGC, false), false);
                    return;
                }
                this.Kkk(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionType.INDEX_VIDEO_FORMAT, this.mGC, false), true);
                this.Kkk(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionType.INDEX_VIDEO_FORMAT, this.mGC, false), true);
            }
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoResolution settingsDefinitions$VideoResolution0, VideoFrameRate settingsDefinitions$VideoFrameRate0) {
        if(settingsDefinitions$VideoResolution0 != null && settingsDefinitions$VideoFrameRate0 != null) {
            int v = settingsDefinitions$VideoResolution0.value();
            int v1 = settingsDefinitions$VideoFrameRate0.value();
            int v2 = v >= CameraResource.mzC.length || v1 >= CameraResource.mzC[v].length ? 0 : CameraResource.mzC[v][v1];
            this.Illl(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionType.INDEX_VIDEO_SIZE, this.mGC, true), v, v2);
        }
    }

    private VideoFrameRate Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoResolution settingsDefinitions$VideoResolution0, VideoFrameRate settingsDefinitions$VideoFrameRate0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoResolution settingsDefinitions$VideoResolution0, VideoFrameRate settingsDefinitions$VideoFrameRate0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoFileFormat settingsDefinitions$VideoFileFormat0) {
        if(settingsDefinitions$VideoFileFormat0 == null) {
            return;
        }
        int v = settingsDefinitions$VideoFileFormat0.value();
        int v1 = v >= CameraResource.mzz.length ? 0 : CameraResource.mzz[v];
        this.Illl(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionType.INDEX_VIDEO_FORMAT, this.mGC, false), v, v1);
        this.Illl(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionType.INDEX_VIDEO_FORMAT, this.mGC, false), v, v1);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoFileFormat settingsDefinitions$VideoFileFormat0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
        this.mIf = CommonUtil.getIrLensIndex(this.keyIndex);
        this.mIG = CameraKey.createLensKey("ResolutionFrameRate", this.keyIndex, this.mIf);
        this.mIC = CameraKey.createLensKey("VideoFileFormat", this.keyIndex, this.mIf);
        this.mIF = CameraKey.createLensKey("VideoResolutionFrameRateRange", this.keyIndex, this.mIf);
        this.mIE = CameraKey.createLensKey("VideoFileFormatRange", this.keyIndex, this.mIf);
        this.Wwwwwwwwwwwwwwwwwww(this.mIG);
        this.Wwwwwwwwwwwwwwwwwww(this.mIC);
        this.Wwwwwwwwwwwwwwwwwww(this.mIF);
        this.Wwwwwwwwwwwwwwwwwww(this.mIE);
        if(this.lensIndex != this.mIf) {
            this.mIH = CameraKey.createLensKey("ResolutionFrameRate", this.keyIndex, this.lensIndex);
            this.mII = CameraKey.createLensKey("VideoFileFormat", this.keyIndex, this.lensIndex);
            this.mIJ = CameraKey.createLensKey("VideoResolutionFrameRateRange", this.keyIndex, this.lensIndex);
            this.mIK = CameraKey.createLensKey("VideoFileFormatRange", this.keyIndex, this.lensIndex);
            this.Wwwwwwwwwwwwwwwwwww(this.mIH);
            this.Wwwwwwwwwwwwwwwwwww(this.mII);
            this.Wwwwwwwwwwwwwwwwwww(this.mIJ);
            this.Wwwwwwwwwwwwwwwwwww(this.mIK);
        }
    }

    @Override  // dji.ui.internal.camera.DULCameraSettingListView
    protected void dZZ() {
    }

    @Override  // dji.ui.internal.camera.DULCameraSettingListView
    protected void dZx() {
    }
}

