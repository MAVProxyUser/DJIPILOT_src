package com.mikepenz.iconics.animation;

import android.view.View;
import androidx.core.view.ViewCompat;
import java.lang.ref.WeakReference;

public final class IconicsAnimatedDrawable.Runner.listener.1.onViewAttachedToWindow.1 implements Runnable {
    final IconicsAnimatedDrawable.Runner.listener.1 iuL;
    final View iuM;

    IconicsAnimatedDrawable.Runner.listener.1.onViewAttachedToWindow.1(IconicsAnimatedDrawable.Runner.listener.1 iconicsAnimatedDrawable$Runner$listener$10, View view0) {
        this.iuL = iconicsAnimatedDrawable$Runner$listener$10;
        this.iuM = view0;
        super();
    }

    @Override
    public void run() {
        if(Runner.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iuL.iuK)) {
            WeakReference weakReference0 = Runner.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iuL.iuK);
            if((weakReference0 == null ? null : ((View)weakReference0.get())) != null) {
                IconicsAnimatedDrawable iconicsAnimatedDrawable0 = Runner.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iuL.iuK);
                if(iconicsAnimatedDrawable0 != null) {
                    this.iuM.invalidateDrawable(iconicsAnimatedDrawable0);
                    ViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iuM, this);
                }
            }
        }
    }
}

