package dji.ui.internal.camera;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import dji.common.camera.ResolutionAndFrameRate;
import dji.common.camera.SettingsDefinitions.CameraColor;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.camera.SettingsDefinitions.PictureStylePreset;
import dji.common.camera.SettingsDefinitions.VideoFileCompressionStandard;
import dji.common.camera.SettingsDefinitions.VideoFileFormat;
import dji.common.camera.SettingsDefinitions.VideoFrameRate;
import dji.common.camera.SettingsDefinitions.VideoResolution;
import dji.common.camera.SettingsDefinitions.VideoStandard;
import dji.common.camera.SettingsDefinitions.WhiteBalancePreset;
import dji.common.camera.WhiteBalance;
import dji.keysdk.DJIKey;
import dji.ui.model.CameraSettingModel.Product;
import dji.ui.model.FunctionType;

public class DULCameraVideoSettingListView extends DULCameraSettingListView {
    private CameraType jgb;
    private DJIKey mAH;
    private VideoFileCompressionStandard mAI;
    private DJIKey mAM;
    private DJIKey mAN;
    private DJIKey mAh;
    private DJIKey mBa;
    private WhiteBalance mBn;
    private Product mGC;
    private DJIKey mGS;
    private DJIKey mGT;
    private String[] mGU;
    private TypedArray mGX;
    private VideoFileCompressionStandard mHA;
    private DJIKey mHd;
    private CameraColor mHh;
    private CameraColor[] mHk;
    private WhiteBalancePreset[] mHl;
    private DJIKey mHq;
    private DJIKey mHr;
    private DJIKey mHs;
    private DJIKey mHt;
    private ResolutionAndFrameRate mHu;
    private VideoFileFormat mHv;
    private VideoStandard mHw;
    private PictureStylePreset mHx;
    private ResolutionAndFrameRate[] mHy;
    private VideoFileFormat[] mHz;
    private DJIKey mxX;
    private VideoStandard[] videoStandardRange;

    public DULCameraVideoSettingListView(Context context0) {
    }

    public DULCameraVideoSettingListView(Context context0, AttributeSet attributeSet0) {
    }

    public DULCameraVideoSettingListView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.internal.camera.DULCameraSettingListView
    public void Illlllllllllllll(View view0, int v) {
    }

    private void UM(int v) {
    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoResolution settingsDefinitions$VideoResolution0, VideoFrameRate settingsDefinitions$VideoFrameRate0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraColor settingsDefinitions$CameraColor0) {
        if(settingsDefinitions$CameraColor0 == null) {
            return;
        }
        int v = settingsDefinitions$CameraColor0.value();
        if(this.mGU != null && v <= this.mGU.length - 1) {
            this.Illl(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionType.INDEX_FILTER_LIST, this.mGC), v, 0);
            this.mtw.TZ(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FunctionType.INDEX_FILTER_LIST, this.mGC)).setValue(this.mGU[v]);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WhiteBalancePreset settingsDefinitions$WhiteBalancePreset0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoFileCompressionStandard settingsDefinitions$VideoFileCompressionStandard0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoFileFormat settingsDefinitions$VideoFileFormat0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoStandard settingsDefinitions$VideoStandard0) {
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
}

