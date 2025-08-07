package androidx.versionedparcelable;

import android.os.Bundle;
import android.os.Parcelable;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;

public class ParcelUtils {
    private static final String aTQ;

    public static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle0, String s) {
    }

    public static VersionedParcelable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle0, String s) {
        try {
            Bundle bundle1 = (Bundle)bundle0.getParcelable(s);
            if(bundle1 == null) {
                return null;
            }
            bundle1.setClassLoader(ParcelUtils.class.getClassLoader());
            return ParcelUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bundle1.getParcelable("a"));
        }
        catch(RuntimeException unused_ex) {
            return null;
        }
    }

    public static VersionedParcelable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InputStream inputStream0) {
    }

    public static Parcelable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VersionedParcelable versionedParcelable0) {
    }

    public static VersionedParcelable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Parcelable parcelable0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle0, String s, VersionedParcelable versionedParcelable0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle0, String s, List list0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VersionedParcelable versionedParcelable0, OutputStream outputStream0) {
    }
}

