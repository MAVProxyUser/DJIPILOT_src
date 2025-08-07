package dji.ui.internal.camera;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;
import dji.ui.model.ListItem.ItemProperty;

public class DULCameraVideoSettingListViewForPayload extends DULCameraSettingListView {
    private static final ItemProperty[] mBJ;
    private DJIKey mxX;

    static {
    }

    public DULCameraVideoSettingListViewForPayload(Context context0) {
    }

    public DULCameraVideoSettingListViewForPayload(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0, 0);
    }

    public DULCameraVideoSettingListViewForPayload(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.internal.camera.DULCameraSettingListView
    public void Illlllllllllllll(View view0, int v) {
        this.eaF();
        this.eaG();
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
        this.mxX = CameraKey.create("CameraType", this.keyIndex);
        this.Wwwwwwwwwwwwwwwwwww(this.mxX);
    }

    @Override  // dji.ui.internal.camera.DULCameraSettingListView
    protected void dZZ() {
    }

    @Override  // dji.ui.internal.camera.DULCameraSettingListView
    protected void dZx() {
    }
}

