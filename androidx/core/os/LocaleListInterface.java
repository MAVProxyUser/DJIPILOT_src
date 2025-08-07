package androidx.core.os;

import java.util.Locale;

interface LocaleListInterface {
    Object gH();

    Locale get(int arg1);

    Locale getFirstMatch(String[] arg1);

    int indexOf(Locale arg1);

    boolean isEmpty();

    int size();

    String toLanguageTags();
}

