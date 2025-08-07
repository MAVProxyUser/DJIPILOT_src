package dji.ui.internal.advance;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import dji.common.camera.CameraStreamSettings;
import dji.internal.logics.CommonUtil;
import dji.keysdk.DJIKey;
import dji.keysdk.KeyManager;
import dji.ui.R.string;
import dji.ui.base.ListViewWidget;
import dji.ui.model.ListItem.ItemProperty;
import java.util.ArrayList;
import java.util.List;

public class CameraVideoStreamListWidget extends ListViewWidget {
    private DJIKey mBf;
    private ItemProperty[] mzn;
    private int mzo;
    private CameraStreamSettings mzq;
    private List mzr;
    private static final int mzs;
    private static final int mzt;
    private static final ItemProperty[] mzu;
    private static final ItemProperty[] mzv;

    static {
    }

    public CameraVideoStreamListWidget(Context context0) {
    }

    public CameraVideoStreamListWidget(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0, 0);
        this.mzn = CameraVideoStreamListWidget.mzu;
        this.mzo = 3;
        this.mzr = new ArrayList();
    }

    public CameraVideoStreamListWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void Illlllllllllllll(View view0, int v) {
    }

    private List Kkkkk(int v, boolean z) {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void Wwwwwwwwww(TextView textView0) {
        super.Wwwwwwwwww(textView0);
        if(textView0 != null) {
            textView0.setText(this.getResources().getString(string.camera_stream_video_storage));
        }
    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    private void aLl() {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    private void bBJ() {
    }

    private void dYU() {
        if(CommonUtil.isGD610DualCamera(this.keyIndex)) {
            this.mzo = 3;
            this.mzn = CameraVideoStreamListWidget.mzu;
            return;
        }
        this.mzo = 4;
        this.mzn = CameraVideoStreamListWidget.mzv;
    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void destroy() {
        if(KeyManager.getInstance() != null) {
            KeyManager.getInstance().removeKey(this.mBf);
        }
        super.destroy();
    }

    @Override  // dji.ui.base.ListViewWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
        super.initView(context0, attributeSet0, v);
    }

    private void setStreamSettingsValue(CameraStreamSettings cameraStreamSettings0) {
    }

    private void updateView() {
    }
}

