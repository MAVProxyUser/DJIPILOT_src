package com.dji.scan.qr.camera;

import android.graphics.Rect;
import com.dji.scan.qr.Size;
import java.util.List;

public class DisplayConfiguration {
    private static final String TAG;
    private PreviewScalingStrategy hjZ;
    private Size hme;
    private boolean hmf;
    private int rotation;

    static {
    }

    public DisplayConfiguration(int v) {
    }

    public DisplayConfiguration(int v, Size size0) {
        this.hmf = false;
        this.hjZ = new FitCenterStrategy();
        this.rotation = v;
        this.hme = size0;
    }

    public Size Wwwwwwwwwwwwwwwwwwwwwww(List list0, boolean z) {
    }

    public Rect Wwwwwwwwwwwwwwwwwwwwwwwwwww(Size size0) {
    }

    public Size cbz() {
        return this.hme;
    }

    public PreviewScalingStrategy getPreviewScalingStrategy() {
    }

    public int getRotation() {
    }

    public Size mQ(boolean z) {
    }

    public void setPreviewScalingStrategy(PreviewScalingStrategy previewScalingStrategy0) {
        this.hjZ = previewScalingStrategy0;
    }
}

