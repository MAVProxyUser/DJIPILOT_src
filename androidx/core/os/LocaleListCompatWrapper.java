package androidx.core.os;

import java.util.Collection;
import java.util.Locale;

final class LocaleListCompatWrapper implements LocaleListInterface {
    private final Locale[] Tn;
    private final String To;
    private static final Locale[] Tp;
    private static final Locale Tq;
    private static final Locale Tr;
    private static final Locale Ts;

    static {
    }

    LocaleListCompatWrapper(Locale[] arr_locale) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Locale locale0) {
    }

    private Locale Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0, boolean z) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Locale locale0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0, boolean z) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Locale locale0, Locale locale1) {
    }

    private static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Locale locale0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StringBuilder stringBuilder0, Locale locale0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override  // androidx.core.os.LocaleListInterface
    public Object gH() {
    }

    @Override  // androidx.core.os.LocaleListInterface
    public Locale get(int v) {
    }

    @Override  // androidx.core.os.LocaleListInterface
    public Locale getFirstMatch(String[] arr_s) {
    }

    @Override
    public int hashCode() {
    }

    @Override  // androidx.core.os.LocaleListInterface
    public int indexOf(Locale locale0) {
        for(int v = 0; true; ++v) {
            Locale[] arr_locale = this.Tn;
            if(v >= arr_locale.length) {
                return -1;
            }
            if(arr_locale[v].equals(locale0)) {
                return v;
            }
        }
        return -1;
    }

    @Override  // androidx.core.os.LocaleListInterface
    public boolean isEmpty() {
    }

    @Override  // androidx.core.os.LocaleListInterface
    public int size() {
    }

    @Override  // androidx.core.os.LocaleListInterface
    public String toLanguageTags() {
    }

    @Override
    public String toString() {
    }
}

