package androidx.core.content.res;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources.NotFoundException;
import android.content.res.Resources.Theme;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.Log;
import android.util.TypedValue;
import androidx.core.graphics.TypefaceCompat;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParserException;

public final class ResourcesCompat {
    public static abstract class FontCallback {
        public final void callbackFailAsync(int v, Handler handler0) {

            class androidx.core.content.res.ResourcesCompat.FontCallback.2 implements Runnable {
                final FontCallback QM;
                final int QN;

                androidx.core.content.res.ResourcesCompat.FontCallback.2(FontCallback resourcesCompat$FontCallback0, int v) {
                }

                @Override
                public void run() {
                }
            }

        }

        public final void callbackSuccessAsync(Typeface typeface0, Handler handler0) {

            class androidx.core.content.res.ResourcesCompat.FontCallback.1 implements Runnable {
                final Typeface QL;
                final FontCallback QM;

                androidx.core.content.res.ResourcesCompat.FontCallback.1(Typeface typeface0) {
                    FontCallback.this = resourcesCompat$FontCallback0;
                    this.QL = typeface0;
                    super();
                }

                @Override
                public void run() {
                }
            }

        }

        public abstract void onFontRetrievalFailed(int arg1);

        public abstract void onFontRetrieved(Typeface arg1);
    }

    public static final class ThemeCompat {
        static class ImplApi23 {
            private static final Object QO;
            private static Method QP;
            private static boolean QR;

            static {
                ImplApi23.QO = new Object();
            }

            static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resources.Theme resources$Theme0) {
                Object object0 = ImplApi23.QO;
                __monitor_enter(object0);
                if(!ImplApi23.QR) {
                    try {
                        ImplApi23.QP = Resources.Theme.class.getDeclaredMethod("rebase");
                        ImplApi23.QP.setAccessible(true);
                        goto label_10;
                    }
                    catch(NoSuchMethodException noSuchMethodException0) {
                        try {
                            Log.i("ResourcesCompat", "Failed to retrieve rebase() method", noSuchMethodException0);
                        label_10:
                            ImplApi23.QR = true;
                        }
                        catch(Throwable throwable0) {
                            goto label_25;
                        }
                    label_11:
                        if(ImplApi23.QP != null) {
                            try {
                                ImplApi23.QP.invoke(resources$Theme0);
                                goto label_22;
                            }
                            catch(IllegalAccessException illegalAccessException0) {
                            }
                            catch(InvocationTargetException illegalAccessException0) {
                            }
                            catch(Throwable throwable0) {
                                goto label_25;
                            }
                            try {
                                Log.i("ResourcesCompat", "Failed to invoke rebase() method via reflection", illegalAccessException0);
                                ImplApi23.QP = null;
                            label_22:
                                __monitor_exit(object0);
                                return;
                            label_25:
                                __monitor_exit(object0);
                                throw throwable0;
                            }
                            catch(Throwable throwable0) {
                                goto label_25;
                            }
                        }
                        goto label_22;
                    }
                    catch(Throwable throwable0) {
                        goto label_25;
                    }
                }
                goto label_11;
            }
        }

        static class ImplApi29 {
            static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resources.Theme resources$Theme0) {
            }
        }

        public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resources.Theme resources$Theme0) {
        }
    }

    public static final int ID_NULL;
    private static final String TAG;

    public static Typeface Wwwwwwwwwwwwwwww(Context context0, int v) throws Resources.NotFoundException {
    }

    public static ColorStateList Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resources resources0, int v, Resources.Theme resources$Theme0) throws Resources.NotFoundException {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resources resources0, int v, Resources.Theme resources$Theme0) throws Resources.NotFoundException {
    }

    public static Drawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resources resources0, int v, Resources.Theme resources$Theme0) throws Resources.NotFoundException {
    }

    public static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resources resources0, int v) {
    }

    public static Typeface Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v, TypedValue typedValue0, int v1, FontCallback resourcesCompat$FontCallback0) throws Resources.NotFoundException {
    }

    private static Typeface Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v, TypedValue typedValue0, int v1, FontCallback resourcesCompat$FontCallback0, Handler handler0, boolean z) {
    }

    private static Typeface Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Resources resources0, TypedValue typedValue0, int v, int v1, FontCallback resourcesCompat$FontCallback0, Handler handler0, boolean z) {
        if(typedValue0.string != null) {
            String s = typedValue0.string.toString();
            if(!s.startsWith("res/")) {
                if(resourcesCompat$FontCallback0 != null) {
                    resourcesCompat$FontCallback0.callbackFailAsync(-3, handler0);
                }
                return null;
            }
            Typeface typeface0 = TypefaceCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(resources0, v, v1);
            if(typeface0 != null) {
                if(resourcesCompat$FontCallback0 != null) {
                    resourcesCompat$FontCallback0.callbackSuccessAsync(typeface0, handler0);
                }
                return typeface0;
            }
            try {
                if(s.toLowerCase().endsWith(".xml")) {
                    FamilyResourceEntry fontResourcesParserCompat$FamilyResourceEntry0 = FontResourcesParserCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(resources0.getXml(v), resources0);
                    if(fontResourcesParserCompat$FamilyResourceEntry0 == null) {
                        Log.e("ResourcesCompat", "Failed to find font-family tag");
                        if(resourcesCompat$FontCallback0 != null) {
                            resourcesCompat$FontCallback0.callbackFailAsync(-3, handler0);
                        }
                        return null;
                    }
                    return TypefaceCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, fontResourcesParserCompat$FamilyResourceEntry0, resources0, v, v1, resourcesCompat$FontCallback0, handler0, z);
                }
                Typeface typeface1 = TypefaceCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, resources0, v, s, v1);
                if(resourcesCompat$FontCallback0 == null) {
                    return typeface1;
                }
                if(typeface1 != null) {
                    resourcesCompat$FontCallback0.callbackSuccessAsync(typeface1, handler0);
                    return typeface1;
                }
                resourcesCompat$FontCallback0.callbackFailAsync(-3, handler0);
                return null;
            }
            catch(XmlPullParserException xmlPullParserException0) {
                Log.e("ResourcesCompat", "Failed to parse xml resource " + s, xmlPullParserException0);
            }
            catch(IOException iOException0) {
                Log.e("ResourcesCompat", "Failed to read xml resource " + s, iOException0);
            }
            if(resourcesCompat$FontCallback0 != null) {
                resourcesCompat$FontCallback0.callbackFailAsync(-3, handler0);
            }
            return null;
        }
        throw new Resources.NotFoundException("Resource \"" + resources0.getResourceName(v) + "\" (" + Integer.toHexString(v) + ") is not a Font: " + typedValue0);
    }

    public static Drawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resources resources0, int v, int v1, Resources.Theme resources$Theme0) throws Resources.NotFoundException {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, int v, FontCallback resourcesCompat$FontCallback0, Handler handler0) throws Resources.NotFoundException {
    }
}

