package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import androidx.core.content.res.FontResourcesParserCompat.FontFamilyFilesResourceEntry;
import androidx.core.provider.FontsContractCompat.FontInfo;
import java.io.File;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

class TypefaceCompatApi21Impl extends TypefaceCompatBaseImpl {
    private static Method RA;
    private static Method RB;
    private static boolean RE;
    private static final String Rv;
    private static final String Rw;
    private static final String Rx;
    private static Class Ry;
    private static Constructor Rz;
    private static final String TAG;

    static {
    }

    private static Typeface Wwwwwwwwwwwwwwwwwww(Object object0) {
        TypefaceCompatApi21Impl.init();
        try {
            Object object1 = Array.newInstance(TypefaceCompatApi21Impl.Ry, 1);
            Array.set(object1, 0, object0);
            return (Typeface)TypefaceCompatApi21Impl.RB.invoke(null, object1);
        }
        catch(InvocationTargetException | IllegalAccessException illegalAccessException0) {
            throw new RuntimeException(illegalAccessException0);
        }
    }

    private File Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ParcelFileDescriptor parcelFileDescriptor0) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, String s, int v, boolean z) {
    }

    @Override  // androidx.core.graphics.TypefaceCompatBaseImpl
    public Typeface Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, CancellationSignal cancellationSignal0, FontInfo[] arr_fontsContractCompat$FontInfo, int v) {
    }

    @Override  // androidx.core.graphics.TypefaceCompatBaseImpl
    public Typeface Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, FontFamilyFilesResourceEntry fontResourcesParserCompat$FontFamilyFilesResourceEntry0, Resources resources0, int v) {
    }

    private static Object gi() {
    }

    private static void init() {
    }
}

