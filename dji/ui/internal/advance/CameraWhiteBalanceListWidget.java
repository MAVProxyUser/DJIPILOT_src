package dji.ui.internal.advance;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ExpandableListView;
import android.widget.TextView;
import dji.common.camera.SettingsDefinitions.CameraType;
import dji.common.camera.SettingsDefinitions.WhiteBalancePreset;
import dji.common.camera.WhiteBalance;
import dji.common.error.DJIError;
import dji.keysdk.DJIKey;
import dji.keysdk.KeyManager;
import dji.keysdk.callback.SetCallback;
import dji.ui.base.ExpandableListViewWidget;
import dji.ui.model.ExpandableChildListItem;
import dji.ui.model.ExpandableGroupListItem;
import java.util.List;

public class CameraWhiteBalanceListWidget extends ExpandableListViewWidget {
    private static final String TAG;
    private CameraType jgb;
    private static final String mBg;
    private int[] mBh;
    private DJIKey mBi;
    private DJIKey mBj;
    private DJIKey mBk;
    private int[] mBl;
    private ExpandableGroupListItem mBm;
    private WhiteBalance mBn;
    private DJIKey mxX;

    public CameraWhiteBalanceListWidget(Context context0) {
    }

    public CameraWhiteBalanceListWidget(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.jgb = CameraType.OTHER;
    }

    public CameraWhiteBalanceListWidget(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.jgb = CameraType.OTHER;
    }

    @Override  // dji.ui.base.HeaderTitleClient
    public void Wwwwwwwwww(TextView textView0) {
    }

    protected List Wwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int[] arr_v1) {
    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(int[] arr_v, int[] arr_v1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExpandableGroupListItem expandableGroupListItem0) {
        if(expandableGroupListItem0.mLe == WhiteBalancePreset.CUSTOM.value() && expandableGroupListItem0.mLg != null && expandableGroupListItem0.mLg.size() > 0 && this.mBn != null) {
            ExpandableChildListItem expandableChildListItem0 = (ExpandableChildListItem)expandableGroupListItem0.mLg.get(0);
            expandableChildListItem0.mKU = this.mBn.getColorTemperature();
        }
    }

    @Override  // dji.ui.base.ExpandableListViewWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExpandableGroupListItem expandableGroupListItem0, ExpandableChildListItem expandableChildListItem0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraWhiteBalanceListWidget cameraWhiteBalanceListWidget0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraWhiteBalanceListWidget cameraWhiteBalanceListWidget0, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraWhiteBalanceListWidget cameraWhiteBalanceListWidget0, int v, int v1, int v2) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.ExpandableListViewWidget
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExpandableListView expandableListView0, View view0, int v, long v1) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    private void dYN() {
    }

    protected void dv(int v, int v1) {
        if(KeyManager.getInstance() == null) {
            return;
        }
        if(this.mBh != null) {
            ExpandableGroupListItem expandableGroupListItem0 = this.mtk.TX(v);
            this.mtk.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(expandableGroupListItem0);
            WhiteBalancePreset settingsDefinitions$WhiteBalancePreset0 = WhiteBalancePreset.find(v);
            WhiteBalance whiteBalance0 = settingsDefinitions$WhiteBalancePreset0 == WhiteBalancePreset.CUSTOM ? new WhiteBalance(settingsDefinitions$WhiteBalancePreset0, v1) : new WhiteBalance(settingsDefinitions$WhiteBalancePreset0);
            KeyManager.getInstance().setValue(this.mBk, whiteBalance0, new SetCallback(v, v1) {
                final int mBo;
                final int mBp;
                final CameraWhiteBalanceListWidget mBq;

                @Override  // dji.keysdk.callback.SetCallback
                public void onFailure(DJIError dJIError0) {
                }

                @Override  // dji.keysdk.callback.SetCallback
                public void onSuccess() {
                    int v = CameraWhiteBalanceListWidget.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mBq);
                    CameraWhiteBalanceListWidget.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mBq, v, this.mBo, this.mBp);
                    CameraWhiteBalanceListWidget.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mBq, this.mBo);
                }
            });
        }
    }

    @Override  // dji.ui.base.ExpandableListViewWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }
}

