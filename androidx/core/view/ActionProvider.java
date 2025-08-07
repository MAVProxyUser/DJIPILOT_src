package androidx.core.view;

import android.content.Context;
import android.util.Log;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

public abstract class ActionProvider {
    public interface SubUiVisibilityListener {
        void Wwwwww(boolean arg1);
    }

    public interface VisibilityListener {
        void onActionProviderVisibilityChanged(boolean arg1);
    }

    private static final String TAG;
    private SubUiVisibilityListener WS;
    private VisibilityListener WT;
    private final Context mContext;

    public ActionProvider(Context context0) {
    }

    public void Ill(boolean z) {
        SubUiVisibilityListener actionProvider$SubUiVisibilityListener0 = this.WS;
        if(actionProvider$SubUiVisibilityListener0 != null) {
            actionProvider$SubUiVisibilityListener0.Wwwwww(z);
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SubUiVisibilityListener actionProvider$SubUiVisibilityListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VisibilityListener actionProvider$VisibilityListener0) {
        if(this.WT != null && actionProvider$VisibilityListener0 != null) {
            Log.w("ActionProvider(support)", "setVisibilityListener: Setting a new ActionProvider.VisibilityListener when one is already set. Are you reusing this " + this.getClass().getSimpleName() + " instance while it is still in use somewhere else?");
        }
        this.WT = actionProvider$VisibilityListener0;
    }

    public Context getContext() {
        return this.mContext;
    }

    public boolean hasSubMenu() {
    }

    public boolean isVisible() {
    }

    public abstract View onCreateActionView();

    public View onCreateActionView(MenuItem menuItem0) {
        return this.onCreateActionView();
    }

    public boolean onPerformDefaultAction() {
    }

    public void onPrepareSubMenu(SubMenu subMenu0) {
    }

    public boolean overridesItemVisibility() {
    }

    public void refreshVisibility() {
    }

    public void reset() {
    }
}

