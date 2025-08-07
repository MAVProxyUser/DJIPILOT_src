package com.google.android.gms.common.images;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import com.google.android.gms.common.internal.Asserts;
import java.lang.ref.WeakReference;

public final class zac extends zaa {
    private WeakReference zanc;

    public zac(ImageView imageView0, int v) {
    }

    public zac(ImageView imageView0, Uri uri0) {
        super(uri0, 0);
        Asserts.checkNotNull(imageView0);
        this.zanc = new WeakReference(imageView0);
    }

    @Override
    public final boolean equals(Object object0) {
    }

    @Override
    public final int hashCode() {
    }

    @Override  // com.google.android.gms.common.images.zaa
    protected final void zaa(Drawable drawable0, boolean z, boolean z1, boolean z2) {
    }
}

