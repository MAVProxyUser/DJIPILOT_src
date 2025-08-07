package androidx.coordinatorlayout.widget;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

public class ViewGroupUtils {
    private static final ThreadLocal IM;
    private static final ThreadLocal IQ;

    static {
    }

    public static void getDescendantRect(ViewGroup viewGroup0, View view0, Rect rect0) {
    }

    private static void offsetDescendantMatrix(ViewParent viewParent0, View view0, Matrix matrix0) {
    }

    static void offsetDescendantRect(ViewGroup viewGroup0, View view0, Rect rect0) {
        Matrix matrix0 = (Matrix)ViewGroupUtils.IM.get();
        if(matrix0 == null) {
            matrix0 = new Matrix();
            ViewGroupUtils.IM.set(matrix0);
        }
        else {
            matrix0.reset();
        }
        ViewGroupUtils.offsetDescendantMatrix(viewGroup0, view0, matrix0);
        RectF rectF0 = (RectF)ViewGroupUtils.IQ.get();
        if(rectF0 == null) {
            rectF0 = new RectF();
            ViewGroupUtils.IQ.set(rectF0);
        }
        rectF0.set(rect0);
        matrix0.mapRect(rectF0);
        rect0.set(((int)(rectF0.left + 0.5f)), ((int)(rectF0.top + 0.5f)), ((int)(rectF0.right + 0.5f)), ((int)(rectF0.bottom + 0.5f)));
    }
}

