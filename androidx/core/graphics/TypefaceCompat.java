package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.os.Handler;
import androidx.collection.LruCache;
import androidx.core.content.res.FontResourcesParserCompat.FamilyResourceEntry;
import androidx.core.content.res.FontResourcesParserCompat.FontFamilyFilesResourceEntry;
import androidx.core.content.res.FontResourcesParserCompat.ProviderResourceEntry;
import androidx.core.content.res.ResourcesCompat.FontCallback;
import androidx.core.provider.FontsContractCompat.FontInfo;
import androidx.core.provider.FontsContractCompat;

public class TypefaceCompat {
    private static final TypefaceCompatBaseImpl Rt;
    private static final LruCache Ru;

    static {
    }

    public static Typeface Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Typeface typeface0, int v) {
    }

    private static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resources resources0, int v, int v1) {
    }

    public static Typeface Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Resources resources0, int v, String s, int v1) {
        Typeface typeface0 = TypefaceCompat.Rt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, resources0, v, s, v1);
        if(typeface0 != null) {
            String s1 = TypefaceCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(resources0, v, v1);
            TypefaceCompat.Ru.put(s1, typeface0);
        }
        return typeface0;
    }

    private static Typeface Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Typeface typeface0, int v) {
    }

    public static Typeface Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, CancellationSignal cancellationSignal0, FontInfo[] arr_fontsContractCompat$FontInfo, int v) {
    }

    public static Typeface Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, FamilyResourceEntry fontResourcesParserCompat$FamilyResourceEntry0, Resources resources0, int v, int v1, FontCallback resourcesCompat$FontCallback0, Handler handler0, boolean z) {
        Typeface typeface0;
        if((fontResourcesParserCompat$FamilyResourceEntry0 instanceof ProviderResourceEntry)) {
            boolean z1 = false;
            if(!z) {
                if(resourcesCompat$FontCallback0 == null) {
                    z1 = true;
                }
            }
            else if(((ProviderResourceEntry)fontResourcesParserCompat$FamilyResourceEntry0).fY() == 0) {
                z1 = true;
            }
            typeface0 = FontsContractCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, ((ProviderResourceEntry)fontResourcesParserCompat$FamilyResourceEntry0).fX(), resourcesCompat$FontCallback0, handler0, z1, (z ? ((ProviderResourceEntry)fontResourcesParserCompat$FamilyResourceEntry0).getTimeout() : -1), v1);
        }
        else {
            typeface0 = TypefaceCompat.Rt.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, ((FontFamilyFilesResourceEntry)fontResourcesParserCompat$FamilyResourceEntry0), resources0, v1);
            if(resourcesCompat$FontCallback0 != null) {
                if(typeface0 == null) {
                    resourcesCompat$FontCallback0.callbackFailAsync(-3, handler0);
                }
                else {
                    resourcesCompat$FontCallback0.callbackSuccessAsync(typeface0, handler0);
                }
            }
        }
        if(typeface0 != null) {
            String s = TypefaceCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(resources0, v, v1);
            TypefaceCompat.Ru.put(s, typeface0);
        }
        return typeface0;
    }

    public static Typeface Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resources resources0, int v, int v1) {
    }
}

