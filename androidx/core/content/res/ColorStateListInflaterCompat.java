package androidx.core.content.res;

import android.content.res.ColorStateList;
import android.content.res.Resources.Theme;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.Xml;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public final class ColorStateListInflaterCompat {
    private static int Wwwwwwwwwwwwww(int v, float f) {
        return v & 0xFFFFFF | Math.round(((float)Color.alpha(v)) * f) << 24;
    }

    private static ColorStateList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resources resources0, XmlPullParser xmlPullParser0, AttributeSet attributeSet0, Resources.Theme resources$Theme0) throws XmlPullParserException, IOException {
    }

    public static ColorStateList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resources resources0, int v, Resources.Theme resources$Theme0) {
    }

    public static ColorStateList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resources resources0, XmlPullParser xmlPullParser0, AttributeSet attributeSet0, Resources.Theme resources$Theme0) throws XmlPullParserException, IOException {
    }

    private static TypedArray Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resources resources0, Resources.Theme resources$Theme0, AttributeSet attributeSet0, int[] arr_v) {
    }

    public static ColorStateList createFromXml(Resources resources0, XmlPullParser xmlPullParser0, Resources.Theme resources$Theme0) throws XmlPullParserException, IOException {
        AttributeSet attributeSet0 = Xml.asAttributeSet(xmlPullParser0);
    alab1:
        while(true) {
            int v = xmlPullParser0.next();
            switch(v) {
                case 1: 
                case 2: {
                    break alab1;
                }
            }
        }
        if(v == 2) {
            return ColorStateListInflaterCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(resources0, xmlPullParser0, attributeSet0, resources$Theme0);
        }
        throw new XmlPullParserException("No start tag found");
    }
}

