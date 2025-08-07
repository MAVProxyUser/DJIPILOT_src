package androidx.core.util;

import android.os.Build.VERSION;
import java.util.Arrays;
import java.util.Objects;

public class ObjectsCompat {
    public static boolean equals(Object object0, Object object1) {
    }

    public static int hash(Object[] arr_object) {
        return Build.VERSION.SDK_INT < 19 ? Arrays.hashCode(arr_object) : Objects.hash(arr_object);
    }

    public static int hashCode(Object object0) {
    }
}

