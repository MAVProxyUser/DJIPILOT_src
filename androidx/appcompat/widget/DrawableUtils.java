package androidx.appcompat.widget;

import android.graphics.PorterDuff.Mode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.util.Log;
import androidx.core.graphics.drawable.DrawableCompat;
import java.lang.reflect.Field;

public class DrawableUtils {
    private static final String TAG;
    private static Class oA;
    private static final String oB;
    public static final Rect oz;

    static {
    }

    private static void Wwwwwwwwwwwwwwwwww(Drawable drawable0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwww(Drawable drawable0) {
    }

    static void Wwwwwwwwwwwwwwwwwwww(Drawable drawable0) {
        if(Build.VERSION.SDK_INT == 21 && ("android.graphics.drawable.VectorDrawable".equals(drawable0.getClass().getName()))) {
            DrawableUtils.Wwwwwwwwwwwwwwwwww(drawable0);
        }
    }

    public static Rect Wwwwwwwwwwwwwwwwwwwww(Drawable drawable0) {
        if(DrawableUtils.oA != null) {
            try {
                Drawable drawable1 = DrawableCompat.Wwwwwwww(drawable0);
                Object object0 = drawable1.getClass().getMethod("getOpticalInsets").invoke(drawable1);
                if(object0 != null) {
                    Rect rect0 = new Rect();
                    Field[] arr_field = DrawableUtils.oA.getFields();
                    int v = 0;
                    while(true) {
                        if(v >= arr_field.length) {
                            return rect0;
                        }
                        Field field0 = arr_field[v];
                        int v1 = -1;
                        switch(field0.getName()) {
                            case "bottom": {
                                v1 = 3;
                                break;
                            }
                            case "left": {
                                v1 = 0;
                                break;
                            }
                            case "right": {
                                v1 = 2;
                                break;
                            }
                            case "top": {
                                v1 = 1;
                            }
                        }
                        switch(v1) {
                            case 0: {
                                rect0.left = field0.getInt(object0);
                                ++v;
                                break;
                            }
                            case 1: {
                                rect0.top = field0.getInt(object0);
                                ++v;
                                break;
                            }
                            case 2: {
                                rect0.right = field0.getInt(object0);
                                ++v;
                                break;
                            }
                            case 3: {
                                rect0.bottom = field0.getInt(object0);
                                ++v;
                                break;
                            }
                            default: {
                                ++v;
                            }
                        }
                    }
                }
            }
            catch(Exception unused_ex) {
                Log.e("DrawableUtils", "Couldn\'t obtain the optical insets. Ignoring.");
            }
            return DrawableUtils.oz;
        }
        return DrawableUtils.oz;
    }

    public static PorterDuff.Mode parseTintMode(int v, PorterDuff.Mode porterDuff$Mode0) {
    }
}

