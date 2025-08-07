package androidx.vectordrawable.graphics.drawable;

import android.content.Context;
import android.content.res.Resources.Theme;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.animation.Interpolator;
import org.xmlpull.v1.XmlPullParser;

public class PathInterpolatorCompat implements Interpolator {
    public static final double aSI;
    public static final int aSz;
    private static final float aaE;
    private float[] aaF;
    private float[] aaG;

    public PathInterpolatorCompat(Context context0, AttributeSet attributeSet0, XmlPullParser xmlPullParser0) {
    }

    public PathInterpolatorCompat(Resources resources0, Resources.Theme resources$Theme0, AttributeSet attributeSet0, XmlPullParser xmlPullParser0) {
    }

    private void Wwwwwwwww(float f, float f1) {
        Path path0 = new Path();
        path0.moveTo(0.0f, 0.0f);
        path0.quadTo(f, f1, 1.0f, 1.0f);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(path0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2, float f3) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Path path0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypedArray typedArray0, XmlPullParser xmlPullParser0) {
    }

    @Override  // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
    }
}

