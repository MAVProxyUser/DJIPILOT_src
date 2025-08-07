package dji.ui.widget;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import dji.keysdk.DJIKey;
import dji.keysdk.ProductKey;

public class SecondaryFPVWidget extends FPVWidget {
    private boolean isConnected;
    private ProductKey mUK;
    private ProductKey mVe;

    public SecondaryFPVWidget(Context context0) {
    }

    public SecondaryFPVWidget(Context context0, AttributeSet attributeSet0) {
    }

    public SecondaryFPVWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.widget.FPVWidget
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(DJIKey dJIKey0) {
    }

    @Override  // dji.ui.widget.FPVWidget
    public void ajs() {
        this.mVe = this.mVe;
        this.mVe = ProductKey.create("ModelName");
        this.Wwwwwwwwwwwwwwwwwww(this.mVe);
    }

    @Override  // dji.ui.widget.FPVWidget
    public void initView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // dji.ui.widget.FPVWidget
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture0, int v, int v1) {
    }
}

