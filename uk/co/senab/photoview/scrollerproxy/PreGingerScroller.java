package uk.co.senab.photoview.scrollerproxy;

import android.content.Context;
import android.widget.Scroller;

public class PreGingerScroller extends ScrollerProxy {
    private final Scroller aVF;

    public PreGingerScroller(Context context0) {
    }

    @Override  // uk.co.senab.photoview.scrollerproxy.ScrollerProxy
    public boolean computeScrollOffset() {
    }

    @Override  // uk.co.senab.photoview.scrollerproxy.ScrollerProxy
    public void fling(int v, int v1, int v2, int v3, int v4, int v5, int v6, int v7, int v8, int v9) {
    }

    @Override  // uk.co.senab.photoview.scrollerproxy.ScrollerProxy
    public void forceFinished(boolean z) {
        this.aVF.forceFinished(z);
    }

    @Override  // uk.co.senab.photoview.scrollerproxy.ScrollerProxy
    public int getCurrX() {
        return this.aVF.getCurrX();
    }

    @Override  // uk.co.senab.photoview.scrollerproxy.ScrollerProxy
    public int getCurrY() {
    }

    @Override  // uk.co.senab.photoview.scrollerproxy.ScrollerProxy
    public boolean isFinished() {
    }
}

