package dji.ui.internal.advance;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatCheckBox;
import com.dji.mapkit.core.offlinemaps.OfflineMapToast;
import dji.common.camera.CameraStreamSettings;
import dji.common.camera.CameraVideoStreamSource;
import dji.common.camera.SettingsDefinitions.FlatCameraMode;
import dji.internal.logics.CommonUtil;
import dji.keysdk.DJIKey;
import dji.keysdk.KeyManager;
import dji.ui.R.string;
import dji.ui.adapter.RecyclerAdapter;
import dji.ui.base.ListViewWidget;
import dji.ui.list.ListCheckBoxItemView;
import dji.ui.model.ListItem.ItemProperty;
import dji.ui.model.ListItem;
import java.util.ArrayList;
import java.util.List;

public class CameraPhotoStreamListWidget extends ListViewWidget {
    private FlatCameraMode flatCameraMode;
    private ItemProperty[] mzn;
    private int mzo;
    private DJIKey mzp;
    private CameraStreamSettings mzq;
    private List mzr;
    private static final int mzs;
    private static final int mzt;
    private static final ItemProperty[] mzu;
    private static final ItemProperty[] mzv;
    private DJIKey mzw;

    static {
    }

    public CameraPhotoStreamListWidget(Context context0) {
    }

    public CameraPhotoStreamListWidget(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0, 0);
        this.mzn = CameraPhotoStreamListWidget.mzu;
        this.mzo = 3;
        this.mzr = new ArrayList();
    }

    public CameraPhotoStreamListWidget(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.mzn = CameraPhotoStreamListWidget.mzu;
        this.mzo = 3;
        this.mzr = new ArrayList();
    }

    @Override  // dji.ui.base.ListViewWidget
    public void Illlllllllllllll(View view0, int v) {
        super.Illlllllllllllll(view0, v);
        if((((view0 instanceof ListCheckBoxItemView)) || ((view0 instanceof AppCompatCheckBox))) && this.mzq != null && this.mzr != null) {
            int v1 = this.mtw.TZ(v).isChecked();
            if(this.mzq.isRequestCurrentScreen() + this.mzr.size() <= 1 && (v1)) {
                OfflineMapToast.Kkkkk(this.getContext(), string.camera_stream_photo_at_least);
                this.mtw.TZ(v).setChecked(true);
                this.mtw.notifyDataSetChanged();
                return;
            }
            this.mtw.TZ(v).setChecked(((boolean)(v1 ^ 1)));
            this.mtw.notifyItemChanged(v);
            this.mzq = v == 0 ? new CameraStreamSettings(((boolean)(v1 ^ 1)), this.mzr) : new CameraStreamSettings(this.mzq.isRequestCurrentScreen(), this.Kkkkk(v, ((boolean)(v1 ^ 1))));
            this.setStreamSettingsValue(this.mzq);
        }
    }

    private List Kkkkk(int v, boolean z) {
        this.dYU();
        List list0 = this.mzr;
        if(list0 != null && v >= 0 && v <= this.mzo - 1) {
            for(int v1 = 0; v1 < this.mzo; ++v1) {
                if(v1 == v) {
                    if(z) {
                        list0.add(CameraVideoStreamSource.find(v));
                        return list0;
                    }
                    list0.remove(CameraVideoStreamSource.find(v));
                    return list0;
                }
            }
            return list0;
        }
        return null;
    }

    @Override  // dji.ui.base.ListViewWidget
    public void Wwwwwwwwww(TextView textView0) {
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
        if(this.mtw == null) {
            this.mtw = new RecyclerAdapter(this);
        }
        else {
            this.mtw.clear();
        }
        for(int v = 0; v < this.mzn.length; ++v) {
            ListItem listItem0 = new ListItem();
            listItem0.setTitle(this.getContext().getResources().getString(this.mzn[v].mLA));
            listItem0.mLo = this.mzn[v].mLC;
            this.mtw.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(listItem0);
        }
        this.mtv.setAdapter(this.mtw);
        this.mtw.notifyDataSetChanged();
    }

    private void dYU() {
        if(CommonUtil.isGD610DualCamera(this.keyIndex)) {
            this.mzo = 3;
            this.mzn = CameraPhotoStreamListWidget.mzu;
            return;
        }
        this.mzo = 4;
        this.mzn = CameraPhotoStreamListWidget.mzv;
    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void destroy() {
        if(KeyManager.getInstance() != null) {
            KeyManager.getInstance().removeKey(this.mzp);
        }
        super.destroy();
    }

    @Override  // dji.ui.base.ListViewWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void setStreamSettingsValue(CameraStreamSettings cameraStreamSettings0) {
    }

    private void updateView(boolean z) {
        if(this.mtw != null && this.mzq != null && this.mzr != null) {
            this.mtw.TZ(0).setChecked(this.mzq.isRequestCurrentScreen());
            this.mtw.TZ(0).setEnabled(z);
            for(int v = 1; v < this.mzn.length; ++v) {
                for(int v1 = 0; v1 < this.mzr.size(); ++v1) {
                    if(v == ((CameraVideoStreamSource)this.mzr.get(v1)).value()) {
                        this.mtw.TZ(v).setChecked(true);
                    }
                }
                if(v <= this.mtw.getItemCount() - 1) {
                    this.mtw.TZ(v).setEnabled(z);
                }
            }
            this.mtw.notifyDataSetChanged();
        }
    }
}

