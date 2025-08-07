package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.res.Resources;
import com.google.android.gms.common.R.string;

public class StringResourceValueReader {
    private final Resources zzeu;
    private final String zzev;

    public StringResourceValueReader(Context context0) {
        Preconditions.checkNotNull(context0);
        this.zzeu = context0.getResources();
        this.zzev = this.zzeu.getResourcePackageName(string.common_google_play_services_unknown_issue);
    }

    public String getString(String s) {
    }
}

