package dji.ui.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.util.AttributeSet;
import dji.keysdk.DJIKey;
import dji.keysdk.ProductKey;
import dji.ui.base.OldFrameLayoutWidget;

public class ConnectionWidget extends OldFrameLayoutWidget {
    private Bitmap bitmap;
    private boolean isConnected;
    private ProductKey mUK;

    public ConnectionWidget(Context context0) {
    }

    public ConnectionWidget(Context context0, AttributeSet attributeSet0) {
    }

    public ConnectionWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    @Override  // dji.ui.base.DULWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, DJIKey dJIKey0) {
        if(dJIKey0 != null && (dJIKey0.equals(this.mUK)) && object0 != null && ((object0 instanceof Boolean))) {
            this.isConnected = ((Boolean)object0).booleanValue();
        }
    }

    @Override  // dji.ui.base.DULWidget
    public void ajs() {
    }

    @Override  // dji.ui.base.OldFrameLayoutWidget
    public boolean dXU() {
    }

    @Override  // dji.ui.base.DULWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
        this.setWillNotDraw(false);
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
    }
}

