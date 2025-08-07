package androidx.appcompat.app;

import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import androidx.appcompat.view.ActionMode.Callback;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.NavUtils;
import androidx.core.app.TaskStackBuilder.SupportParentable;
import androidx.core.app.TaskStackBuilder;
import androidx.fragment.app.FragmentActivity;

public class AppCompatActivity extends FragmentActivity implements DelegateProvider, AppCompatCallback, SupportParentable {
    private AppCompatDelegate mDelegate;
    private Resources mResources;
    private int mThemeId;

    @Override  // android.app.Activity
    public void addContentView(View view0, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
    }

    @Override  // android.app.Activity
    public void closeOptionsMenu() {
        ActionBar actionBar0 = this.getSupportActionBar();
        if((this.getWindow().hasFeature(0)) && (actionBar0 == null || !actionBar0.Wwwwwwwwwwwwwww())) {
            super.closeOptionsMenu();
        }
    }

    @Override  // androidx.core.app.ComponentActivity
    public boolean dispatchKeyEvent(KeyEvent keyEvent0) {
    }

    @Override  // android.app.Activity
    public View findViewById(int v) {
    }

    public AppCompatDelegate getDelegate() {
    }

    @Override  // androidx.appcompat.app.ActionBarDrawerToggle$DelegateProvider
    public Delegate getDrawerToggleDelegate() {
    }

    @Override  // android.app.Activity
    public MenuInflater getMenuInflater() {
    }

    @Override  // android.view.ContextThemeWrapper
    public Resources getResources() {
        return this.mResources == null ? super.getResources() : this.mResources;
    }

    public ActionBar getSupportActionBar() {
    }

    @Override  // androidx.core.app.TaskStackBuilder$SupportParentable
    public Intent getSupportParentActivityIntent() {
        return NavUtils.Wwwwwwwwwwwwwwwwwwwwww(this);
    }

    @Override  // android.app.Activity
    public void invalidateOptionsMenu() {
    }

    @Override  // androidx.fragment.app.FragmentActivity
    public void onConfigurationChanged(Configuration configuration0) {
    }

    @Override  // android.app.Activity
    public void onContentChanged() {
    }

    @Override  // androidx.fragment.app.FragmentActivity
    public void onCreate(Bundle bundle0) {
        AppCompatDelegate appCompatDelegate0 = this.getDelegate();
        appCompatDelegate0.Kkkkkkkkkkkkkkkkkkkkkkkk();
        appCompatDelegate0.onCreate(bundle0);
        if((appCompatDelegate0.Kkkkkkkkkkkkkkkkkkkkkk()) && this.mThemeId != 0) {
            if(Build.VERSION.SDK_INT >= 23) {
                this.onApplyThemeResource(this.getTheme(), this.mThemeId, false);
            }
            else {
                this.setTheme(this.mThemeId);
            }
        }
        super.onCreate(bundle0);
    }

    public void onCreateSupportNavigateUpTaskStack(TaskStackBuilder taskStackBuilder0) {
    }

    @Override  // androidx.fragment.app.FragmentActivity
    public void onDestroy() {
        super.onDestroy();
        this.getDelegate().onDestroy();
    }

    @Override  // android.app.Activity
    public boolean onKeyDown(int v, KeyEvent keyEvent0) {
        return this.performMenuItemShortcut(v, keyEvent0) ? true : super.onKeyDown(v, keyEvent0);
    }

    @Override  // androidx.fragment.app.FragmentActivity
    public final boolean onMenuItemSelected(int v, MenuItem menuItem0) {
    }

    @Override  // android.app.Activity
    public boolean onMenuOpened(int v, Menu menu0) {
        return super.onMenuOpened(v, menu0);
    }

    @Override  // androidx.fragment.app.FragmentActivity
    public void onPanelClosed(int v, Menu menu0) {
    }

    @Override  // android.app.Activity
    protected void onPostCreate(Bundle bundle0) {
        super.onPostCreate(bundle0);
        this.getDelegate().onPostCreate(bundle0);
    }

    @Override  // androidx.fragment.app.FragmentActivity
    public void onPostResume() {
    }

    public void onPrepareSupportNavigateUpTaskStack(TaskStackBuilder taskStackBuilder0) {
    }

    @Override  // androidx.fragment.app.FragmentActivity
    public void onSaveInstanceState(Bundle bundle0) {
    }

    @Override  // androidx.fragment.app.FragmentActivity
    public void onStart() {
    }

    @Override  // androidx.fragment.app.FragmentActivity
    public void onStop() {
    }

    @Override  // androidx.appcompat.app.AppCompatCallback
    public void onSupportActionModeFinished(ActionMode actionMode0) {
    }

    @Override  // androidx.appcompat.app.AppCompatCallback
    public void onSupportActionModeStarted(ActionMode actionMode0) {
    }

    @Deprecated
    public void onSupportContentChanged() {
    }

    public boolean onSupportNavigateUp() {
    }

    @Override  // android.app.Activity
    protected void onTitleChanged(CharSequence charSequence0, int v) {
    }

    @Override  // androidx.appcompat.app.AppCompatCallback
    public ActionMode onWindowStartingSupportActionMode(Callback actionMode$Callback0) {
    }

    @Override  // android.app.Activity
    public void openOptionsMenu() {
    }

    private boolean performMenuItemShortcut(int v, KeyEvent keyEvent0) {
    }

    @Override  // android.app.Activity
    public void setContentView(int v) {
    }

    @Override  // android.app.Activity
    public void setContentView(View view0) {
    }

    @Override  // android.app.Activity
    public void setContentView(View view0, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
    }

    public void setSupportActionBar(Toolbar toolbar0) {
    }

    public void setSupportProgress(int v) {
    }

    @Deprecated
    public void setSupportProgressBarIndeterminate(boolean z) {
    }

    public void setSupportProgressBarIndeterminateVisibility(boolean z) {
    }

    public void setSupportProgressBarVisibility(boolean z) {
    }

    @Override  // android.app.Activity
    public void setTheme(int v) {
    }

    public ActionMode startSupportActionMode(Callback actionMode$Callback0) {
    }

    @Override  // androidx.fragment.app.FragmentActivity
    public void supportInvalidateOptionsMenu() {
        this.getDelegate().invalidateOptionsMenu();
    }

    public void supportNavigateUpTo(Intent intent0) {
    }

    public boolean supportRequestWindowFeature(int v) {
        return this.getDelegate().requestWindowFeature(v);
    }

    public boolean supportShouldUpRecreateTask(Intent intent0) {
    }
}

