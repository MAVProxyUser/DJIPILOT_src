package androidx.core.content.res;

import android.content.res.Resources.Theme;
import android.content.res.Resources;
import android.graphics.Shader.TileMode;
import android.graphics.Shader;
import android.util.AttributeSet;
import java.io.IOException;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

final class GradientColorInflaterCompat {
    static final class ColorStops {
        final float[] QK;
        final int[] mColors;

        ColorStops(int v, int v1) {
        }

        ColorStops(int v, int v1, int v2) {
            this.mColors = new int[]{v, v1, v2};
            this.QK = new float[]{0.0f, 0.5f, 1.0f};
        }

        ColorStops(List list0, List list1) {
            int v = list0.size();
            this.mColors = new int[v];
            this.QK = new float[v];
            for(int v1 = 0; v1 < v; ++v1) {
                this.mColors[v1] = (int)(((Integer)list0.get(v1)));
                this.QK[v1] = (float)(((Float)list1.get(v1)));
            }
        }
    }

    private static final int QH;
    private static final int QI;
    private static final int QJ;

    private static ColorStops Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resources resources0, XmlPullParser xmlPullParser0, AttributeSet attributeSet0, Resources.Theme resources$Theme0) throws XmlPullParserException, IOException {
    }

    static Shader Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resources resources0, XmlPullParser xmlPullParser0, AttributeSet attributeSet0, Resources.Theme resources$Theme0) throws IOException, XmlPullParserException {
    }

    static Shader Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resources resources0, XmlPullParser xmlPullParser0, Resources.Theme resources$Theme0) throws XmlPullParserException, IOException {
    }

    private static ColorStops Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ColorStops gradientColorInflaterCompat$ColorStops0, int v, int v1, boolean z, int v2) {
    }

    private static Shader.TileMode Xxxxxxxx(int v) {
        switch(v) {
            case 1: {
                return Shader.TileMode.REPEAT;
            }
            case 2: {
                return Shader.TileMode.MIRROR;
            }
            default: {
                return Shader.TileMode.CLAMP;
            }
        }
    }
}

