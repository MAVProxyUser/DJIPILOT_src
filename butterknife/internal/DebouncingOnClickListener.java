package butterknife.internal;

import android.view.View.OnClickListener;
import android.view.View;

public abstract class DebouncingOnClickListener implements View.OnClickListener {
    private static final Runnable ENABLE_AGAIN;
    static boolean enabled;

    static {
    }

    public abstract void doClick(View arg1);

    static void lambda$static$0() {
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
    }
}

