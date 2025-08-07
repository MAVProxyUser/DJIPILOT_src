package androidx.transition;

import android.view.View;
import android.view.WindowId;

class WindowIdApi18 implements WindowIdImpl {
    private final WindowId aQK;

    WindowIdApi18(View view0) {
        this.aQK = view0.getWindowId();
    }

    @Override
    public boolean equals(Object object0) {
        return ((object0 instanceof WindowIdApi18)) && (((WindowIdApi18)object0).aQK.equals(this.aQK));
    }

    @Override
    public int hashCode() {
    }
}

