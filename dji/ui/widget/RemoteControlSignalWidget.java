package dji.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.TextView;
import dji.common.remotecontroller.RCMode;
import dji.keysdk.AirLinkKey;
import dji.keysdk.DJIKey;
import dji.midware.data.model.P3.DataGetPushMultiRcAuthOwnerStatus.RCModeChannel;
import dji.ui.base.DULFrameLayoutWidget;
import dji.ui.model.base.BaseWidgetAppearances;
import dji.ui.model.widget.RCSignalWidgetAppearances;

public class RemoteControlSignalWidget extends DULFrameLayoutWidget {
    private DJIKey mGv;
    private ImageView mWO;
    private TextView mWP;
    private int mWQ;
    private AirLinkKey mWR;
    private AirLinkKey mWS;
    private AirLinkKey mWT;
    private DJIKey mWU;
    private DJIKey mWV;
    private RCModeChannel mWW;
    private boolean mWX;
    private BaseWidgetAppearances msQ;
    private RCMode rcMode;

    public RemoteControlSignalWidget(Context context0, AttributeSet attributeSet0) {
    }

    @Override  // dji.ui.base.DULFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    private void ecL() {
    }

    @Override  // dji.ui.base.BaseFrameLayout
    public BaseWidgetAppearances getWidgetAppearances() {
        if(this.msQ == null) {
            this.msQ = new RCSignalWidgetAppearances();
        }
        return this.msQ;
    }

    @Override  // dji.ui.base.BaseFrameLayout, dji.ui.base.DULWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void onRemoteControllerSignalStrengthChange(int v) {
    }

    class dji.ui.widget.RemoteControlSignalWidget.1 {
        static final int[] cQd;

        static {
        }
    }

}

