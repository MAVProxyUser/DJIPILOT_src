package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources.NotFoundException;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;

class TintResources extends ResourcesWrapper {
    private final WeakReference tA;

    public TintResources(Context context0, Resources resources0) {
        super(resources0);
        this.tA = new WeakReference(context0);
    }

    @Override  // androidx.appcompat.widget.ResourcesWrapper
    public Drawable getDrawable(int v) throws Resources.NotFoundException {
    }
}

