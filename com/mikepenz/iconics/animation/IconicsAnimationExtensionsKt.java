package com.mikepenz.iconics.animation;

import android.view.View;
import com.mikepenz.iconics.IconicsDrawable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class IconicsAnimationExtensionsKt {
    public static final IconicsDrawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, IconicsDrawable iconicsDrawable0) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(view0, "$this$tryToEnableIconicsAnimation");
        if(((IconicsAnimatedDrawable)((iconicsDrawable0 instanceof IconicsAnimatedDrawable) ? iconicsDrawable0 : null)) != null) {
            ((IconicsAnimatedDrawable)iconicsDrawable0).bV(view0);
        }
        return iconicsDrawable0;
    }

    public static final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, IconicsDrawable[] arr_iconicsDrawable) {
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(view0, "$this$tryToEnableIconicsAnimation");
        Intrinsics.Wwwwwwwwwwwwwwwwwwwwww(arr_iconicsDrawable, "drawables");
        Collection collection0 = new ArrayList();
        for(int v = 0; v < arr_iconicsDrawable.length; ++v) {
            IconicsDrawable iconicsDrawable0 = arr_iconicsDrawable[v];
            if(!(iconicsDrawable0 instanceof IconicsAnimatedDrawable)) {
                iconicsDrawable0 = null;
            }
            if(((IconicsAnimatedDrawable)iconicsDrawable0) != null) {
                collection0.add(((IconicsAnimatedDrawable)iconicsDrawable0));
            }
        }
        for(Object object0: ((List)collection0)) {
            ((IconicsAnimatedDrawable)object0).bV(view0);
        }
    }
}

