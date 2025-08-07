package androidx.core.os;

import android.os.Build.VERSION;
import android.os.LocaleList;
import java.util.Locale;

public final class LocaleListCompat {
    private static final LocaleListCompat Tl;
    private LocaleListInterface Tm;

    static {
    }

    private LocaleListCompat(LocaleListInterface localeListInterface0) {
    }

    static Locale Kkkkkkkkkkkkkkkkkkkk(String s) {
    }

    public static LocaleListCompat Kkkkkkkkkkkkkkkkkkkkk(String s) {
    }

    public static LocaleListCompat Wwwwwwwwwwwwww(Object object0) {
    }

    public static LocaleListCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocaleList localeList0) {
    }

    public static LocaleListCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Locale[] arr_locale) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public Object gD() {
    }

    public static LocaleListCompat gE() {
    }

    public static LocaleListCompat gF() {
        return Build.VERSION.SDK_INT < 24 ? LocaleListCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Locale[]{Locale.getDefault()}) : LocaleListCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocaleList.getAdjustedDefault());
    }

    public static LocaleListCompat gG() {
    }

    public Locale get(int v) {
    }

    public Locale getFirstMatch(String[] arr_s) {
    }

    @Override
    public int hashCode() {
    }

    public int indexOf(Locale locale0) {
        return this.Tm.indexOf(locale0);
    }

    public boolean isEmpty() {
    }

    public int size() {
    }

    public String toLanguageTags() {
    }

    @Override
    public String toString() {
    }
}

