package dji.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import dji.common.camera.ResolutionAndFrameRate;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.PhotoFileFormat;
import dji.common.camera.SettingsDefinitions.VideoFrameRate;
import dji.common.camera.SettingsDefinitions.VideoResolution;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;
import dji.ui.R.string;
import dji.ui.base.DULFrameLayoutWidget;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.model.widget.FormatAndStorageAppearances;
import dji.ui.utils.DJICalculationUtil;

public class CameraConfigStorageWidget extends DULFrameLayoutWidget {
    private CameraMode jFg;
    private PhotoFileFormat mHf;
    private ResolutionAndFrameRate mHu;
    private TextView mUA;
    private TextView mUB;
    private TextView mUC;
    private CameraKey mUD;
    private CameraKey mUE;
    private CameraKey mUF;
    private CameraKey mUG;
    private int mUH;
    private long mUI;
    private FormatAndStorageAppearances mUJ;
    private CameraKey muI;

    public CameraConfigStorageWidget(Context context0) {
        this(context0, null, 0);
    }

    public CameraConfigStorageWidget(Context context0, AttributeSet attributeSet0) {
    }

    public CameraConfigStorageWidget(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.mHu = null;
        this.mUH = 0;
    }

    private String Vw(int v) {
        int[] arr_v = DJICalculationUtil.jl(v);
        return this.getContext().getString(string.videotime, new Object[]{((int)arr_v[2]), ((int)arr_v[1]), ((int)arr_v[0])});
    }

    @Override  // dji.ui.base.DULFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoResolution settingsDefinitions$VideoResolution0, VideoFrameRate settingsDefinitions$VideoFrameRate0) {
    }

    private String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoFileFormat settingsDefinitions$PhotoFileFormat0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public BaseWidgetAppearances getWidgetAppearances() {
    }

    @Override  // dji.ui.base.BaseFrameLayout, dji.ui.base.DULWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }
}

