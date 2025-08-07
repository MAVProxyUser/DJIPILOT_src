package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.core.content.res.FontResourcesParserCompat.FontFamilyFilesResourceEntry;
import androidx.core.provider.FontsContractCompat.FontInfo;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;

public class TypefaceCompatApi26Impl extends TypefaceCompatApi21Impl {
    private static final String RF;
    private static final String RG;
    private static final String RH;
    private static final String RI;
    private static final int RJ;
    protected final Class RK;
    protected final Constructor RL;
    protected final Method RN;
    protected final Method RO;
    protected final Method RP;
    protected final Method RQ;
    protected final Method RR;
    private static final String Rv;
    private static final String Rx;
    private static final String TAG;

    public TypefaceCompatApi26Impl() {
        Method method5;
        Method method4;
        Method method3;
        Method method2;
        Method method1;
        Method method0;
        Constructor constructor0;
        Class class1;
        Class class0 = null;
        try {
            class1 = this.gl();
            constructor0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(class1);
            method0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(class1);
            method1 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(class1);
            method2 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(class1);
            method3 = this.Wwwwwwwwwwwwwwwwwwwwwwwwww(class1);
            method4 = this.Wwwwwwwwwwwwwwwwwwwwwwwww(class1);
        }
        catch(NoSuchMethodException | ClassNotFoundException classNotFoundException0) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class " + classNotFoundException0.getClass().getName(), classNotFoundException0);
            method5 = null;
            constructor0 = null;
            method0 = null;
            method1 = null;
            method2 = null;
            method3 = null;
            goto label_25;
        }
        method5 = method4;
        class0 = class1;
    label_25:
        this.RK = class0;
        this.RL = constructor0;
        this.RN = method0;
        this.RO = method1;
        this.RP = method2;
        this.RQ = method3;
        this.RR = method5;
    }

    private void Wwwwwwwwwwwwwwwww(Object object0) {
    }

    private boolean Wwwwwwwwwwwwwwwwww(Object object0) {
        try {
            return ((Boolean)this.RP.invoke(object0)).booleanValue();
        }
        catch(IllegalAccessException | InvocationTargetException unused_ex) {
            return false;
        }
    }

    protected Typeface Wwwwwwwwwwwwwwwwwww(Object object0) {
    }

    protected Method Wwwwwwwwwwwwwwwwwwwwwwwww(Class class0) throws NoSuchMethodException {
    }

    protected Method Wwwwwwwwwwwwwwwwwwwwwwwwww(Class class0) throws NoSuchMethodException {
    }

    protected Method Wwwwwwwwwwwwwwwwwwwwwwwwwww(Class class0) throws NoSuchMethodException {
    }

    protected Method Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Class class0) throws NoSuchMethodException {
        try {
            return class0.getMethod("addFontFromBuffer", ByteBuffer.class, Integer.TYPE, FontVariationAxis[].class, Integer.TYPE, Integer.TYPE);
        }
        catch(Exception unused_ex) {
            return class0.getMethod("addFontFromBuffer", ByteBuffer.class, Integer.TYPE, FontVariationAxis[].class, Integer.TYPE, Integer.TYPE);
        }
    }

    protected Method Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Class class0) throws NoSuchMethodException {
    }

    protected Constructor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Class class0) throws NoSuchMethodException {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Object object0, String s, int v, int v1, int v2, FontVariationAxis[] arr_fontVariationAxis) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, ByteBuffer byteBuffer0, int v, int v1, int v2) {
        try {
            return ((Boolean)this.RO.invoke(object0, byteBuffer0, v, null, v1, v2)).booleanValue();
        }
        catch(IllegalAccessException | InvocationTargetException unused_ex) {
            return false;
        }
    }

    @Override  // androidx.core.graphics.TypefaceCompatBaseImpl
    public Typeface Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Resources resources0, int v, String s, int v1) {
    }

    @Override  // androidx.core.graphics.TypefaceCompatApi21Impl
    public Typeface Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, CancellationSignal cancellationSignal0, FontInfo[] arr_fontsContractCompat$FontInfo, int v) {
    }

    @Override  // androidx.core.graphics.TypefaceCompatApi21Impl
    public Typeface Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, FontFamilyFilesResourceEntry fontResourcesParserCompat$FontFamilyFilesResourceEntry0, Resources resources0, int v) {
    }

    private Object gi() {
    }

    private boolean gk() {
    }

    protected Class gl() throws ClassNotFoundException {
    }
}

