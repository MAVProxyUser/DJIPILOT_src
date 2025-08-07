package androidx.appcompat.app;

import android.content.res.Resources;
import android.util.Log;
import java.lang.reflect.Field;

class ResourcesFlusher {
    private static final String TAG;
    private static Field bS;
    private static boolean bT;
    private static Class bU;
    private static boolean bV;
    private static Field bW;
    private static boolean bX;
    private static Field bY;
    private static boolean bZ;

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resources resources0) {
        Object object1;
        if(!ResourcesFlusher.bZ) {
            try {
                ResourcesFlusher.bY = Resources.class.getDeclaredField("mResourcesImpl");
                ResourcesFlusher.bY.setAccessible(true);
            }
            catch(NoSuchFieldException noSuchFieldException0) {
                Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", noSuchFieldException0);
                ResourcesFlusher.bZ = true;
                goto label_11;
            }
            ResourcesFlusher.bZ = true;
        }
    label_11:
        Field field0 = ResourcesFlusher.bY;
        if(field0 == null) {
            return;
        }
        Object object0 = null;
        try {
            object1 = field0.get(resources0);
        }
        catch(IllegalAccessException illegalAccessException0) {
            Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", illegalAccessException0);
            object1 = null;
        }
        if(object1 == null) {
            return;
        }
        if(!ResourcesFlusher.bT) {
            try {
                ResourcesFlusher.bS = object1.getClass().getDeclaredField("mDrawableCache");
                ResourcesFlusher.bS.setAccessible(true);
            }
            catch(NoSuchFieldException noSuchFieldException1) {
                Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", noSuchFieldException1);
                ResourcesFlusher.bT = true;
                goto label_35;
            }
            ResourcesFlusher.bT = true;
        }
    label_35:
        Field field1 = ResourcesFlusher.bS;
        if(field1 != null) {
            try {
                object0 = field1.get(object1);
            }
            catch(IllegalAccessException illegalAccessException1) {
                Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", illegalAccessException1);
            }
        }
        if(object0 != null) {
            ResourcesFlusher.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(object0);
        }
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resources resources0) {
        if(!ResourcesFlusher.bT) {
            try {
                ResourcesFlusher.bS = Resources.class.getDeclaredField("mDrawableCache");
                ResourcesFlusher.bS.setAccessible(true);
            }
            catch(NoSuchFieldException noSuchFieldException0) {
                Log.e("ResourcesFlusher", "Could not retrieve Resources#mDrawableCache field", noSuchFieldException0);
                ResourcesFlusher.bT = true;
                goto label_11;
            }
            ResourcesFlusher.bT = true;
        }
    label_11:
        Object object0 = null;
        Field field0 = ResourcesFlusher.bS;
        if(field0 != null) {
            try {
                object0 = field0.get(resources0);
            }
            catch(IllegalAccessException illegalAccessException0) {
                Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mDrawableCache", illegalAccessException0);
            }
        }
        if(object0 == null) {
            return;
        }
        ResourcesFlusher.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(object0);
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resources resources0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Resources resources0) {
    }
}

