package dji.ui.internal.advance;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import dji.common.bus.UXSDKEventBus;
import dji.keysdk.DJIKey;
import dji.ui.base.ListViewWidget;
import dji.ui.internal.Events.GridLineEvent;
import dji.ui.utils.UILibSharedPreferences;

public class CameraGridListWidget extends ListViewWidget {
    public static final String myn;

    public CameraGridListWidget(Context context0) {
    }

    public CameraGridListWidget(Context context0, AttributeSet attributeSet0) {
    }

    public CameraGridListWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void Illlllllllllllll(View view0, int v) {
        UXSDKEventBus.getInstance().post(new GridLineEvent(v, this.keyIndex));
        UILibSharedPreferences.Illlll(this.getContext(), v);
        this.mtw.onItemClick(v);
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

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    @Override  // dji.ui.base.ListViewWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }
}

