package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import androidx.core.content.res.FontResourcesParserCompat.FontFamilyFilesResourceEntry;
import androidx.core.content.res.FontResourcesParserCompat.FontFileResourceEntry;
import androidx.core.provider.FontsContractCompat.FontInfo;
import java.io.InputStream;
import java.util.concurrent.ConcurrentHashMap;

class TypefaceCompatBaseImpl {
    interface StyleExtractor {
        int Wwwwwwwwwwwwwww(Object arg1);

        boolean Wwwwwwwwwwwwwwww(Object arg1);
    }

    private static final int RU;
    private ConcurrentHashMap RV;
    private static final String TAG;

    FontFamilyFilesResourceEntry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Typeface typeface0) {
        long v = TypefaceCompatBaseImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(typeface0);
        return v == 0L ? null : ((FontFamilyFilesResourceEntry)this.RV.get(Long.valueOf(v)));
    }

    private static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Typeface typeface0) {
    }

    private FontFileResourceEntry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FontFamilyFilesResourceEntry fontResourcesParserCompat$FontFamilyFilesResourceEntry0, int v) {

        class androidx.core.graphics.TypefaceCompatBaseImpl.2 implements StyleExtractor {
            final TypefaceCompatBaseImpl RX;

            androidx.core.graphics.TypefaceCompatBaseImpl.2(TypefaceCompatBaseImpl typefaceCompatBaseImpl0) {
            }

            @Override  // androidx.core.graphics.TypefaceCompatBaseImpl$StyleExtractor
            public int Wwwwwwwwwwwwwww(Object object0) {
            }

            @Override  // androidx.core.graphics.TypefaceCompatBaseImpl$StyleExtractor
            public boolean Wwwwwwwwwwwwwwww(Object object0) {
            }

            public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FontFileResourceEntry fontResourcesParserCompat$FontFileResourceEntry0) {
            }

            public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FontFileResourceEntry fontResourcesParserCompat$FontFileResourceEntry0) {
            }
        }

    }

    private static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, int v, StyleExtractor typefaceCompatBaseImpl$StyleExtractor0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Typeface typeface0, FontFamilyFilesResourceEntry fontResourcesParserCompat$FontFamilyFilesResourceEntry0) {
    }

    public Typeface Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Resources resources0, int v, String s, int v1) {
    }

    public Typeface Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, CancellationSignal cancellationSignal0, FontInfo[] arr_fontsContractCompat$FontInfo, int v) {
    }

    public Typeface Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, FontFamilyFilesResourceEntry fontResourcesParserCompat$FontFamilyFilesResourceEntry0, Resources resources0, int v) {
    }

    protected Typeface Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, InputStream inputStream0) {
    }

    protected FontInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FontInfo[] arr_fontsContractCompat$FontInfo, int v) {

        class androidx.core.graphics.TypefaceCompatBaseImpl.1 implements StyleExtractor {
            final TypefaceCompatBaseImpl RX;

            androidx.core.graphics.TypefaceCompatBaseImpl.1() {
                TypefaceCompatBaseImpl.this = typefaceCompatBaseImpl0;
                super();
            }

            @Override  // androidx.core.graphics.TypefaceCompatBaseImpl$StyleExtractor
            public int Wwwwwwwwwwwwwww(Object object0) {
            }

            @Override  // androidx.core.graphics.TypefaceCompatBaseImpl$StyleExtractor
            public boolean Wwwwwwwwwwwwwwww(Object object0) {
            }

            public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FontInfo fontsContractCompat$FontInfo0) {
            }

            public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FontInfo fontsContractCompat$FontInfo0) {
            }
        }

    }
}

