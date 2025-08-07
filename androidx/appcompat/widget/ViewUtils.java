package androidx.appcompat.widget;

import android.graphics.Rect;
import android.os.Build.VERSION;
import android.util.Log;
import android.view.View;
import androidx.core.view.ViewCompat;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class ViewUtils {
    private static final String TAG;
    private static Method ux;

    static {
        if(Build.VERSION.SDK_INT >= 18) {
            try {
                ViewUtils.ux = View.class.getDeclaredMethod("computeFitSystemWindows", Rect.class, Rect.class);
                if(!ViewUtils.ux.isAccessible()) {
                    ViewUtils.ux.setAccessible(true);
                    return;
                }
            }
            catch(NoSuchMethodException unused_ex) {
                Log.d("ViewUtils", "Could not find method computeFitSystemWindows. Oh well.");
                return;
            }
        }
    }

    public static void Wwwwwwwwwwwwwww(View view0) {
        if(Build.VERSION.SDK_INT >= 16) {
            try {
                Method method0 = view0.getClass().getMethod("makeOptionalFitsSystemWindows");
                if(!method0.isAccessible()) {
                    method0.setAccessible(true);
                }
                method0.invoke(view0);
            }
            catch(NoSuchMethodException unused_ex) {
                Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
            }
            catch(InvocationTargetException invocationTargetException0) {
                Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", invocationTargetException0);
            }
            catch(IllegalAccessException illegalAccessException0) {
                Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", illegalAccessException0);
            }
            return;
        }
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, Rect rect0, Rect rect1) {
    }

    public static boolean isLayoutRtl(View view0) {
        return ViewCompat.Kkkkkkkkkkkkkkkkkkkk(view0) == 1;
    }
}

