package androidx.core.app;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.view.View;
import java.util.List;
import java.util.Map;

public abstract class SharedElementCallback {
    public interface OnSharedElementsReadyListener {
        void onSharedElementsReady();
    }

    private Matrix Pr;
    private static final int Ps;
    private static final String Pt;
    private static final String Pu;
    private static final String Pv;

    private static Bitmap Wwwwwwwwwwwwwwww(Drawable drawable0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1, OnSharedElementsReadyListener sharedElementCallback$OnSharedElementsReadyListener0) {
    }

    public Parcelable onCaptureSharedElementSnapshot(View view0, Matrix matrix0, RectF rectF0) {
    }

    public View onCreateSnapshotView(Context context0, Parcelable parcelable0) {
    }

    public void onMapSharedElements(List list0, Map map0) {
    }

    public void onRejectSharedElements(List list0) {
    }

    public void onSharedElementEnd(List list0, List list1, List list2) {
    }

    public void onSharedElementStart(List list0, List list1, List list2) {
    }
}

