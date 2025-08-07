package dji.ui.internal.advance;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import dji.common.camera.CameraStreamSettings;
import dji.common.camera.CameraVideoStreamSource;
import dji.keysdk.DJIKey;
import dji.ui.R.string;
import dji.ui.base.ListViewWidget;
import dji.ui.model.ListItem.ItemProperty;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CameraPhotoStreamList247Widget extends ListViewWidget {
    private static final int mzg;
    private static final int mzh;
    private static final int mzi;
    private Map mzj;
    private Map mzk;
    private static final int mzl;
    private static final ItemProperty[] mzm;
    private ItemProperty[] mzn;
    private int mzo;
    private DJIKey mzp;
    private CameraStreamSettings mzq;
    private List mzr;

    static {
    }

    public CameraPhotoStreamList247Widget(Context context0) {
    }

    public CameraPhotoStreamList247Widget(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0, 0);
        this.mzn = CameraPhotoStreamList247Widget.mzm;
        this.mzo = 3;
        this.mzr = new ArrayList();
    }

    public CameraPhotoStreamList247Widget(Context context0, AttributeSet attributeSet0, int v) {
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
            textView0.setText(this.getResources().getString(string.camera_stream_photo_storage));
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
    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void destroy() {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
        super.initView(context0, attributeSet0, v);
        this.mzj = new HashMap();
        Integer integer0 = (int)0;
        this.mzj.put(integer0, CameraVideoStreamSource.DEFAULT);
        Integer integer1 = (int)1;
        this.mzj.put(integer1, CameraVideoStreamSource.ZOOM);
        Integer integer2 = (int)2;
        this.mzj.put(integer2, CameraVideoStreamSource.INFRARED_THERMAL);
        this.mzk = new HashMap();
        this.mzk.put(CameraVideoStreamSource.DEFAULT, integer0);
        this.mzk.put(CameraVideoStreamSource.ZOOM, integer1);
        this.mzk.put(CameraVideoStreamSource.INFRARED_THERMAL, integer2);
    }

    private void setStreamSettingsValue(CameraStreamSettings cameraStreamSettings0) {
    }

    private void updateView(boolean z) {
        if(this.mtw != null && this.mzq != null && this.mzr != null) {
            this.mtw.TZ(0).setChecked(this.mzq.isRequestCurrentScreen());
            this.mtw.TZ(0).setEnabled(z);
            for(Object object0: this.mzr) {
                Integer integer0 = (Integer)this.mzk.get(((CameraVideoStreamSource)object0));
                if(integer0 == null || ((int)integer0) >= this.mtw.getItemCount()) {
                    continue;
                }
                this.mtw.TZ(integer0.intValue()).setChecked(true);
            }
            this.mtw.notifyDataSetChanged();
        }
    }
}

