package androidx.core.content.res;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.Xml;
import androidx.core.R.styleable;
import androidx.core.provider.FontRequest;
import java.io.IOException;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public class FontResourcesParserCompat {
    public interface FamilyResourceEntry {
    }

    public @interface FetchStrategy {
    }

    public static final class FontFamilyFilesResourceEntry implements FamilyResourceEntry {
        private final FontFileResourceEntry[] Qy;

        public FontFamilyFilesResourceEntry(FontFileResourceEntry[] arr_fontResourcesParserCompat$FontFileResourceEntry) {
        }

        public FontFileResourceEntry[] fU() {
            return this.Qy;
        }
    }

    public static final class FontFileResourceEntry {
        private boolean QA;
        private String QB;
        private int QC;
        private int QD;
        private int Qz;
        private final String mFileName;

        public FontFileResourceEntry(String s, int v, boolean z, String s1, int v1, int v2) {
        }

        public String fV() {
        }

        public int fW() {
        }

        public String getFileName() {
        }

        public int getTtcIndex() {
        }

        public int getWeight() {
        }

        public boolean isItalic() {
        }
    }

    public static final class ProviderResourceEntry implements FamilyResourceEntry {
        private final FontRequest QE;
        private final int QF;
        private final int QG;

        public ProviderResourceEntry(FontRequest fontRequest0, int v, int v1) {
        }

        public FontRequest fX() {
        }

        public int fY() {
        }

        public int getTimeout() {
        }
    }

    private static final int ITALIC;
    private static final int Qt;
    public static final int Qu;
    public static final int Qv;
    public static final int Qw;
    private static final int Qx;

    private static List Wwwwwwwwwwwwwwwwwwwwwwwwwwww(String[] arr_s) {
    }

    private static FontFileResourceEntry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XmlPullParser xmlPullParser0, Resources resources0) throws XmlPullParserException, IOException {
        TypedArray typedArray0 = resources0.obtainAttributes(Xml.asAttributeSet(xmlPullParser0), styleable.FontFamilyFont);
        int v = typedArray0.getInt((typedArray0.hasValue(styleable.FontFamilyFont_fontWeight) ? styleable.FontFamilyFont_fontWeight : styleable.FontFamilyFont_android_fontWeight), 400);
        boolean z = 1 == typedArray0.getInt((typedArray0.hasValue(styleable.FontFamilyFont_fontStyle) ? styleable.FontFamilyFont_fontStyle : styleable.FontFamilyFont_android_fontStyle), 0);
        int v1 = typedArray0.hasValue(styleable.FontFamilyFont_ttcIndex) ? styleable.FontFamilyFont_ttcIndex : styleable.FontFamilyFont_android_ttcIndex;
        String s = typedArray0.getString((typedArray0.hasValue(styleable.FontFamilyFont_fontVariationSettings) ? styleable.FontFamilyFont_fontVariationSettings : styleable.FontFamilyFont_android_fontVariationSettings));
        int v2 = typedArray0.getInt(v1, 0);
        int v3 = typedArray0.hasValue(styleable.FontFamilyFont_font) ? styleable.FontFamilyFont_font : styleable.FontFamilyFont_android_font;
        int v4 = typedArray0.getResourceId(v3, 0);
        String s1 = typedArray0.getString(v3);
        typedArray0.recycle();
        while(xmlPullParser0.next() != 3) {
            FontResourcesParserCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(xmlPullParser0);
        }
        return new FontFileResourceEntry(s1, v, z, s, v2, v4);
    }

    private static FamilyResourceEntry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XmlPullParser xmlPullParser0, Resources resources0) throws XmlPullParserException, IOException {
    }

    private static FamilyResourceEntry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XmlPullParser xmlPullParser0, Resources resources0) throws XmlPullParserException, IOException {
    }

    public static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resources resources0, int v) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TypedArray typedArray0, int v) {
    }

    public static FamilyResourceEntry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XmlPullParser xmlPullParser0, Resources resources0) throws XmlPullParserException, IOException {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(XmlPullParser xmlPullParser0) throws XmlPullParserException, IOException {
    }
}

