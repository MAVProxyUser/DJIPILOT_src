package androidx.appcompat.view;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.MenuBuilder.Callback;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.SubMenuBuilder;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

public class StandaloneActionMode extends ActionMode implements Callback {
    private ActionBarContextView cW;
    private MenuBuilder dD;
    private androidx.appcompat.view.ActionMode.Callback dE;
    private WeakReference dF;
    private boolean fG;
    private Context mContext;
    private boolean mFinished;

    public StandaloneActionMode(Context context0, ActionBarContextView actionBarContextView0, androidx.appcompat.view.ActionMode.Callback actionMode$Callback0, boolean z) {
    }

    @Override  // androidx.appcompat.view.ActionMode
    public boolean OO00000000() {
        return this.fG;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SubMenuBuilder subMenuBuilder0) {
    }

    @Override  // androidx.appcompat.view.ActionMode
    public void finish() {
    }

    @Override  // androidx.appcompat.view.ActionMode
    public View getCustomView() {
    }

    @Override  // androidx.appcompat.view.ActionMode
    public Menu getMenu() {
    }

    @Override  // androidx.appcompat.view.ActionMode
    public MenuInflater getMenuInflater() {
    }

    @Override  // androidx.appcompat.view.ActionMode
    public CharSequence getSubtitle() {
        return this.cW.getSubtitle();
    }

    @Override  // androidx.appcompat.view.ActionMode
    public CharSequence getTitle() {
    }

    @Override  // androidx.appcompat.view.ActionMode
    public void invalidate() {
    }

    @Override  // androidx.appcompat.view.ActionMode
    public boolean isTitleOptional() {
    }

    public void onCloseMenu(MenuBuilder menuBuilder0, boolean z) {
    }

    @Override  // androidx.appcompat.view.menu.MenuBuilder$Callback
    public boolean onMenuItemSelected(MenuBuilder menuBuilder0, MenuItem menuItem0) {
    }

    @Override  // androidx.appcompat.view.menu.MenuBuilder$Callback
    public void onMenuModeChange(MenuBuilder menuBuilder0) {
    }

    public boolean onSubMenuSelected(SubMenuBuilder subMenuBuilder0) {
    }

    @Override  // androidx.appcompat.view.ActionMode
    public void setCustomView(View view0) {
        this.cW.setCustomView(view0);
        this.dF = view0 == null ? null : new WeakReference(view0);
    }

    @Override  // androidx.appcompat.view.ActionMode
    public void setSubtitle(int v) {
        this.setSubtitle(this.mContext.getString(v));
    }

    @Override  // androidx.appcompat.view.ActionMode
    public void setSubtitle(CharSequence charSequence0) {
    }

    @Override  // androidx.appcompat.view.ActionMode
    public void setTitle(int v) {
    }

    @Override  // androidx.appcompat.view.ActionMode
    public void setTitle(CharSequence charSequence0) {
    }

    @Override  // androidx.appcompat.view.ActionMode
    public void setTitleOptionalHint(boolean z) {
    }
}

