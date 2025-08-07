package com.dji.scan.qr.camera;

import android.graphics.Rect;
import android.util.Log;
import com.dji.scan.qr.Size;
import java.util.Comparator;
import java.util.List;

public abstract class PreviewScalingStrategy {
    private static final String TAG;

    static {
    }

    public abstract Rect Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Size arg1, Size arg2);

    protected float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Size size0, Size size1) {
    }

    public List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, Size size0) {

        class com.dji.scan.qr.camera.PreviewScalingStrategy.1 implements Comparator {
            final Size hmg;
            final PreviewScalingStrategy hmi;

            com.dji.scan.qr.camera.PreviewScalingStrategy.1(Size size0) {
                PreviewScalingStrategy.this = previewScalingStrategy0;
                this.hmg = size0;
                super();
            }

            public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Size size0, Size size1) {
            }

            @Override
            public int compare(Object object0, Object object1) {
            }
        }

    }

    public Size Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, Size size0) {
        List list1 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0, size0);
        Log.i("PreviewScalingStrategy", "Viewfinder size: " + size0);
        Log.i("PreviewScalingStrategy", "Preview in order of preference: " + list1);
        return (Size)list1.get(0);
    }
}

