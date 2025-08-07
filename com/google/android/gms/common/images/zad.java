package com.google.android.gms.common.images;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import java.lang.ref.WeakReference;

public final class zad extends zaa {
    private WeakReference zand;

    public zad(OnImageLoadedListener imageManager$OnImageLoadedListener0, Uri uri0) {
    }

    @Override
    public final boolean equals(Object object0) {
    }

    @Override
    public final int hashCode() {
    }

    @Override  // com.google.android.gms.common.images.zaa
    protected final void zaa(Drawable drawable0, boolean z, boolean z1, boolean z2) {
        if(!z1) {
            OnImageLoadedListener imageManager$OnImageLoadedListener0 = (OnImageLoadedListener)this.zand.get();
            if(imageManager$OnImageLoadedListener0 != null) {
                imageManager$OnImageLoadedListener0.onImageLoaded(this.zamv.uri, drawable0, z2);
            }
        }
    }
}

