package butterknife.internal;

import android.content.Context;
import android.content.res.Resources.NotFoundException;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import java.util.List;

public final class Utils {
    private static final TypedValue VALUE;

    static {
    }

    public static Object[] arrayFilteringNull(Object[] arr_object) {
    }

    public static Object castParam(Object object0, String s, int v, String s1, int v1, Class class0) {
    }

    public static Object castView(View view0, int v, String s, Class class0) {
    }

    public static Object findOptionalViewAsType(View view0, int v, String s, Class class0) {
        return Utils.castView(view0.findViewById(v), v, s, class0);
    }

    public static View findRequiredView(View view0, int v, String s) {
    }

    public static Object findRequiredViewAsType(View view0, int v, String s, Class class0) {
    }

    public static float getFloat(Context context0, int v) {
    }

    private static String getResourceEntryName(View view0, int v) {
    }

    public static Drawable getTintedDrawable(Context context0, int v, int v1) {
        if(context0.getTheme().resolveAttribute(v1, Utils.VALUE, true)) {
            Drawable drawable0 = DrawableCompat.Wwwwwwwww(ContextCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context0, v).mutate());
            DrawableCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(drawable0, ContextCompat.Wwwwwwwwwwwwwwwww(context0, Utils.VALUE.resourceId));
            return drawable0;
        }
        throw new Resources.NotFoundException("Required tint color attribute with name " + context0.getResources().getResourceEntryName(v1) + " and attribute ID " + v1 + " was not found.");
    }

    @SafeVarargs
    public static List listFilteringNull(Object[] arr_object) {
        return new ImmutableList(Utils.arrayFilteringNull(arr_object));
    }
}

