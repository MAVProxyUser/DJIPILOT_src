package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import androidx.core.content.res.FontResourcesParserCompat.FontFamilyFilesResourceEntry;
import androidx.core.provider.FontsContractCompat.FontInfo;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;

class TypefaceCompatApi24Impl extends TypefaceCompatBaseImpl {
    private static final Method RA;
    private static final Method RB;
    private static final String Rv;
    private static final String Rw;
    private static final String Rx;
    private static final Class Ry;
    private static final Constructor Rz;
    private static final String TAG;

    static {
    }

    private static Typeface Wwwwwwwwwwwwwwwwwww(Object object0) {
        try {
            Object object1 = Array.newInstance(TypefaceCompatApi24Impl.Ry, 1);
            Array.set(object1, 0, object0);
            return (Typeface)TypefaceCompatApi24Impl.RB.invoke(null, object1);
        }
        catch(IllegalAccessException | InvocationTargetException unused_ex) {
            return null;
        }
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, ByteBuffer byteBuffer0, int v, int v1, boolean z) {
    }

    @Override  // androidx.core.graphics.TypefaceCompatBaseImpl
    public Typeface Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, CancellationSignal cancellationSignal0, FontInfo[] arr_fontsContractCompat$FontInfo, int v) {
    }

    @Override  // androidx.core.graphics.TypefaceCompatBaseImpl
    public Typeface Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, FontFamilyFilesResourceEntry fontResourcesParserCompat$FontFamilyFilesResourceEntry0, Resources resources0, int v) {
    }

    private static Object gi() {
    }

    public static boolean gj() {
    }
}

