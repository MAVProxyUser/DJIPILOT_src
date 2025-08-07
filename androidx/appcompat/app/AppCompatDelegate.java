package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.Window;
import androidx.appcompat.view.ActionMode.Callback;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.widget.Toolbar;

public abstract class AppCompatDelegate {
    public @interface NightMode {
    }

    public static final int FEATURE_ACTION_MODE_OVERLAY;
    public static final int MODE_NIGHT_AUTO;
    public static final int MODE_NIGHT_NO;
    public static final int MODE_NIGHT_YES;
    static final String TAG;
    public static final int Uuuuuuu;
    public static final int Uuuuuuuu;
    private static int Uuuuuuuuu;
    static final int Uuuuuuuuuu;
    public static final int Uuuuuuuuuuu;

    static {
    }

    public static boolean Kkkkkkkkkkkkkkkkkkkk() {
    }

    public static int Kkkkkkkkkkkkkkkkkkkkk() {
    }

    public abstract boolean Kkkkkkkkkkkkkkkkkkkkkk();

    public abstract boolean Kkkkkkkkkkkkkkkkkkkkkkk();

    public abstract void Kkkkkkkkkkkkkkkkkkkkkkkk();

    public static void Www(int v) {
    }

    public abstract void Wwww(int arg1);

    public abstract boolean Wwwww(int arg1);

    public static void Wwwwwwwwwwwwwwwwwwwwwwww(boolean z) {
    }

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwww(boolean arg1);

    public static AppCompatDelegate Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Activity activity0, AppCompatCallback appCompatCallback0) {
    }

    public static AppCompatDelegate Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Dialog dialog0, AppCompatCallback appCompatCallback0) {
    }

    public static AppCompatDelegate Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, Window window0, AppCompatCallback appCompatCallback0) {
    }

    public abstract View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View arg1, String arg2, Context arg3, AttributeSet arg4);

    public abstract void addContentView(View arg1, ViewGroup.LayoutParams arg2);

    public abstract View findViewById(int arg1);

    public abstract Delegate getDrawerToggleDelegate();

    public abstract MenuInflater getMenuInflater();

    public abstract ActionBar getSupportActionBar();

    public abstract void invalidateOptionsMenu();

    public abstract void onConfigurationChanged(Configuration arg1);

    public abstract void onCreate(Bundle arg1);

    public abstract void onDestroy();

    public abstract void onPostCreate(Bundle arg1);

    public abstract void onPostResume();

    public abstract void onSaveInstanceState(Bundle arg1);

    public abstract void onStart();

    public abstract void onStop();

    public abstract boolean requestWindowFeature(int arg1);

    public abstract void setContentView(int arg1);

    public abstract void setContentView(View arg1);

    public abstract void setContentView(View arg1, ViewGroup.LayoutParams arg2);

    public abstract void setSupportActionBar(Toolbar arg1);

    public abstract void setTitle(CharSequence arg1);

    public abstract ActionMode startSupportActionMode(Callback arg1);
}

