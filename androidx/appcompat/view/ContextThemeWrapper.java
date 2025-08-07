package androidx.appcompat.view;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources.Theme;
import android.content.res.Resources;
import android.view.LayoutInflater;

public class ContextThemeWrapper extends ContextWrapper {
    private LayoutInflater QQOOOOOOOOO;
    private int fD;
    private Resources.Theme fE;
    private Configuration fF;
    private Resources mResources;

    public ContextThemeWrapper() {
    }

    public ContextThemeWrapper(Context context0, int v) {
    }

    public ContextThemeWrapper(Context context0, Resources.Theme resources$Theme0) {
    }

    private void OO00000() {
    }

    public int OO000000() {
        return this.fD;
    }

    private Resources OO0000000() {
    }

    public void applyOverrideConfiguration(Configuration configuration0) {
    }

    @Override  // android.content.ContextWrapper
    protected void attachBaseContext(Context context0) {
    }

    @Override  // android.content.ContextWrapper
    public AssetManager getAssets() {
        return this.getResources().getAssets();
    }

    @Override  // android.content.ContextWrapper
    public Resources getResources() {
    }

    @Override  // android.content.ContextWrapper
    public Object getSystemService(String s) {
    }

    @Override  // android.content.ContextWrapper
    public Resources.Theme getTheme() {
    }

    protected void onApplyThemeResource(Resources.Theme resources$Theme0, int v, boolean z) {
    }

    @Override  // android.content.ContextWrapper
    public void setTheme(int v) {
    }
}

