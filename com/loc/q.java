package com.loc;

import android.net.Uri;
import android.text.TextUtils;

public abstract class q extends az {
    @Override  // com.loc.az
    public final boolean g() {
    }

    @Override  // com.loc.az
    public String h() {
        if(TextUtils.isEmpty(this.c())) {
            return this.c();
        }
        String s = this.c();
        Uri uri0 = Uri.parse(s);
        return uri0.getAuthority().startsWith("dualstack-") ? s : uri0.buildUpon().authority("dualstack-" + uri0.getAuthority()).build().toString();
    }
}

