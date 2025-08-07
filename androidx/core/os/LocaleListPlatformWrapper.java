package androidx.core.os;

import android.os.LocaleList;
import java.util.Locale;

final class LocaleListPlatformWrapper implements LocaleListInterface {
    private final LocaleList Tt;

    LocaleListPlatformWrapper(LocaleList localeList0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override  // androidx.core.os.LocaleListInterface
    public Object gH() {
        return this.Tt;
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
        return this.Tt.toString();
    }
}

