package androidx.appcompat.widget;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources.Theme;
import android.content.res.Resources;
import java.util.ArrayList;

public class TintContextWrapper extends ContextWrapper {
    private final Resources.Theme fE;
    private final Resources mResources;
    private static final Object ty;
    private static ArrayList tz;

    static {
    }

    private TintContextWrapper(Context context0) {
        super(context0);
        if(VectorEnabledTintResources.aE()) {
            this.mResources = new VectorEnabledTintResources(this, context0.getResources());
            this.fE = this.mResources.newTheme();
            Resources.Theme resources$Theme0 = context0.getTheme();
            this.fE.setTo(resources$Theme0);
            return;
        }
        this.mResources = new TintResources(this, context0.getResources());
        this.fE = null;
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwww(Context context0) {
    }

    public static Context Wwwwwwwwwwwwwwwwwwwwwww(Context context0) {
    }

    @Override  // android.content.ContextWrapper
    public AssetManager getAssets() {
    }

    @Override  // android.content.ContextWrapper
    public Resources getResources() {
        return this.mResources;
    }

    @Override  // android.content.ContextWrapper
    public Resources.Theme getTheme() {
    }

    @Override  // android.content.ContextWrapper
    public void setTheme(int v) {
        Resources.Theme resources$Theme0 = this.fE;
        if(resources$Theme0 == null) {
            super.setTheme(v);
            return;
        }
        resources$Theme0.applyStyle(v, true);
    }
}

