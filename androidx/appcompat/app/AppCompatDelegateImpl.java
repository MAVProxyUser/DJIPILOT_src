package androidx.appcompat.app;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.content.res.Resources.NotFoundException;
import android.content.res.Resources.Theme;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable.ClassLoaderCreator;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ActionMode.Callback;
import android.view.KeyEvent;
import android.view.LayoutInflater.Factory2;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window.Callback;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.R.attr;
import androidx.appcompat.R.id;
import androidx.appcompat.R.layout;
import androidx.appcompat.R.style;
import androidx.appcompat.R.styleable;
import androidx.appcompat.view.ActionMode;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.appcompat.view.WindowCallbackWrapper;
import androidx.appcompat.view.menu.ListMenuPresenter;
import androidx.appcompat.view.menu.MenuBuilder.Callback;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ContentFrameLayout.OnAttachListener;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.DecorContentParent;
import androidx.appcompat.widget.FitWindowsViewGroup.OnFitSystemWindowsListener;
import androidx.appcompat.widget.FitWindowsViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ViewUtils;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.view.ViewPropertyAnimatorListenerAdapter;
import androidx.core.view.WindowInsetsCompat;
import java.util.List;

class AppCompatDelegateImpl extends AppCompatDelegate implements LayoutInflater.Factory2, Callback {
    class ActionBarDrawableToggleImpl implements Delegate {
        final AppCompatDelegateImpl Mm;

        ActionBarDrawableToggleImpl(AppCompatDelegateImpl appCompatDelegateImpl0) {
        }

        @Override  // androidx.appcompat.app.ActionBarDrawerToggle$Delegate
        public boolean Wwwwww() {
        }

        @Override  // androidx.appcompat.app.ActionBarDrawerToggle$Delegate
        public Context Wwwwwww() {
        }

        @Override  // androidx.appcompat.app.ActionBarDrawerToggle$Delegate
        public Drawable Wwwwwwww() {
        }

        @Override  // androidx.appcompat.app.ActionBarDrawerToggle$Delegate
        public void Wwwwwwwwwwwwww(int v) {
        }

        @Override  // androidx.appcompat.app.ActionBarDrawerToggle$Delegate
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Drawable drawable0, int v) {
        }
    }

    final class ActionMenuPresenterCallback implements androidx.appcompat.view.menu.MenuPresenter.Callback {
        final AppCompatDelegateImpl Mm;

        ActionMenuPresenterCallback(AppCompatDelegateImpl appCompatDelegateImpl0) {
        }

        @Override  // androidx.appcompat.view.menu.MenuPresenter$Callback
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuBuilder menuBuilder0) {
            Window.Callback window$Callback0 = this.Mm.Kkkkkkkkkkkkkkkkkk();
            if(window$Callback0 != null) {
                window$Callback0.onMenuOpened(108, menuBuilder0);
            }
            return true;
        }

        @Override  // androidx.appcompat.view.menu.MenuPresenter$Callback
        public void onCloseMenu(MenuBuilder menuBuilder0, boolean z) {
        }
    }

    class ActionModeCallbackWrapperV9 implements androidx.appcompat.view.ActionMode.Callback {
        final AppCompatDelegateImpl Mm;
        private androidx.appcompat.view.ActionMode.Callback tooSimple;

        public ActionModeCallbackWrapperV9(AppCompatDelegateImpl appCompatDelegateImpl0, androidx.appcompat.view.ActionMode.Callback actionMode$Callback0) {
        }

        @Override  // androidx.appcompat.view.ActionMode$Callback
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionMode actionMode0, Menu menu0) {
            return this.tooSimple.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(actionMode0, menu0);
        }

        @Override  // androidx.appcompat.view.ActionMode$Callback
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionMode actionMode0) {

            class androidx.appcompat.app.AppCompatDelegateImpl.ActionModeCallbackWrapperV9.1 extends ViewPropertyAnimatorListenerAdapter {
                final ActionModeCallbackWrapperV9 sometimesNaive;

                androidx.appcompat.app.AppCompatDelegateImpl.ActionModeCallbackWrapperV9.1(ActionModeCallbackWrapperV9 appCompatDelegateImpl$ActionModeCallbackWrapperV90) {
                }

                @Override  // androidx.core.view.ViewPropertyAnimatorListenerAdapter
                public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(View view0) {
                }
            }

        }

        @Override  // androidx.appcompat.view.ActionMode$Callback
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionMode actionMode0, Menu menu0) {
        }

        @Override  // androidx.appcompat.view.ActionMode$Callback
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionMode actionMode0, MenuItem menuItem0) {
        }
    }

    class AppCompatWindowCallback extends WindowCallbackWrapper {
        final AppCompatDelegateImpl Mm;

        AppCompatWindowCallback(Window.Callback window$Callback0) {
            super(window$Callback0);
        }

        final android.view.ActionMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionMode.Callback actionMode$Callback0) {
        }

        @Override  // androidx.appcompat.view.WindowCallbackWrapper
        public boolean dispatchKeyEvent(KeyEvent keyEvent0) {
        }

        @Override  // androidx.appcompat.view.WindowCallbackWrapper
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent0) {
        }

        @Override  // androidx.appcompat.view.WindowCallbackWrapper
        public void onContentChanged() {
        }

        @Override  // androidx.appcompat.view.WindowCallbackWrapper
        public boolean onCreatePanelMenu(int v, Menu menu0) {
            return v != 0 || ((menu0 instanceof MenuBuilder)) ? super.onCreatePanelMenu(v, menu0) : false;
        }

        @Override  // androidx.appcompat.view.WindowCallbackWrapper
        public boolean onMenuOpened(int v, Menu menu0) {
        }

        @Override  // androidx.appcompat.view.WindowCallbackWrapper
        public void onPanelClosed(int v, Menu menu0) {
            super.onPanelClosed(v, menu0);
            AppCompatDelegateImpl.this.Kkkkkkkkkkkkkkkkkkkkkkkkkk(v);
        }

        @Override  // androidx.appcompat.view.WindowCallbackWrapper
        public boolean onPreparePanel(int v, View view0, Menu menu0) {
        }

        @Override  // androidx.appcompat.view.WindowCallbackWrapper
        public void onProvideKeyboardShortcuts(List list0, Menu menu0, int v) {
        }

        @Override  // androidx.appcompat.view.WindowCallbackWrapper
        public android.view.ActionMode onWindowStartingActionMode(ActionMode.Callback actionMode$Callback0) {
            if(Build.VERSION.SDK_INT >= 23) {
                return null;
            }
            return AppCompatDelegateImpl.this.Kkkkkkkkkkkkkkkkkkkkkkk() ? this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(actionMode$Callback0) : super.onWindowStartingActionMode(actionMode$Callback0);
        }

        @Override  // androidx.appcompat.view.WindowCallbackWrapper
        public android.view.ActionMode onWindowStartingActionMode(ActionMode.Callback actionMode$Callback0, int v) {
        }
    }

    final class AutoNightModeManager {
        final AppCompatDelegateImpl Mm;
        private TwilightManager bt;
        private boolean bu;
        private BroadcastReceiver bv;
        private IntentFilter bw;

        AutoNightModeManager(AppCompatDelegateImpl appCompatDelegateImpl0, TwilightManager twilightManager0) {
        }

        void Kk() {
            boolean z = this.bt.Illllllllllllllllllllll();
            if(z != this.bu) {
                this.bu = z;
                this.Mm.Kkkkkkkkkkkkkkkkkkkkkk();
            }
        }

        int Kkk() {
        }

        void cleanup() {
            if(this.bv != null) {
                this.Mm.mContext.unregisterReceiver(this.bv);
                this.bv = null;
            }
        }

        void setup() {

            class androidx.appcompat.app.AppCompatDelegateImpl.AutoNightModeManager.1 extends BroadcastReceiver {
                final AutoNightModeManager bx;

                androidx.appcompat.app.AppCompatDelegateImpl.AutoNightModeManager.1(AutoNightModeManager appCompatDelegateImpl$AutoNightModeManager0) {
                }

                @Override  // android.content.BroadcastReceiver
                public void onReceive(Context context0, Intent intent0) {
                    this.bx.Kk();
                }
            }

        }
    }

    class ListMenuDecorView extends ContentFrameLayout {
        final AppCompatDelegateImpl Mm;

        public ListMenuDecorView(AppCompatDelegateImpl appCompatDelegateImpl0, Context context0) {
        }

        private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1) {
        }

        @Override  // android.view.ViewGroup
        public boolean dispatchKeyEvent(KeyEvent keyEvent0) {
        }

        @Override  // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent0) {
        }

        @Override  // android.view.View
        public void setBackgroundResource(int v) {
        }
    }

    public static final class PanelFeatureState {
        static class SavedState implements Parcelable {
            public static final Parcelable.Creator CREATOR;
            int by;
            boolean isOpen;
            Bundle menuState;

            static {
                SavedState.CREATOR = new Parcelable.ClassLoaderCreator() {
                    public SavedState[] Kkkkkkkkkkkkkkkkkkk(int v) {
                        return new SavedState[v];
                    }

                    public SavedState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Parcel parcel0) {
                        return SavedState.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(parcel0, null);
                    }

                    public SavedState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Parcel parcel0, ClassLoader classLoader0) {
                    }

                    @Override  // android.os.Parcelable$Creator
                    public Object createFromParcel(Parcel parcel0) {
                    }

                    @Override  // android.os.Parcelable$ClassLoaderCreator
                    public Object createFromParcel(Parcel parcel0, ClassLoader classLoader0) {
                    }

                    @Override  // android.os.Parcelable$Creator
                    public Object[] newArray(int v) {
                    }
                };
            }

            static SavedState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Parcel parcel0, ClassLoader classLoader0) {
            }

            @Override  // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            @Override  // android.os.Parcelable
            public void writeToParcel(Parcel parcel0, int v) {
            }
        }

        View bA;
        View bB;
        ListMenuPresenter bC;
        Context bD;
        boolean bE;
        boolean bF;
        public boolean bG;
        boolean bH;
        boolean bI;
        boolean bJ;
        Bundle bK;
        Bundle bL;
        int background;
        int by;
        ViewGroup bz;
        int gravity;
        boolean isOpen;
        MenuBuilder menu;
        int windowAnimations;
        int x;
        int y;

        PanelFeatureState(int v) {
        }

        void Illllllllllllllllllllllllll() {
        }

        public void Illlllllllllllllllllllllllll() {
        }

        public boolean Illllllllllllllllllllllllllll() {
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuBuilder menuBuilder0) {
            MenuBuilder menuBuilder1 = this.menu;
            if(menuBuilder0 == menuBuilder1) {
                return;
            }
            if(menuBuilder1 != null) {
                menuBuilder1.removeMenuPresenter(this.bC);
            }
            this.menu = menuBuilder0;
            if(menuBuilder0 != null) {
                ListMenuPresenter listMenuPresenter0 = this.bC;
                if(listMenuPresenter0 != null) {
                    menuBuilder0.addMenuPresenter(listMenuPresenter0);
                }
            }
        }

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0) {
            TypedValue typedValue0 = new TypedValue();
            Resources.Theme resources$Theme0 = context0.getResources().newTheme();
            resources$Theme0.setTo(context0.getTheme());
            resources$Theme0.resolveAttribute(attr.actionBarPopupTheme, typedValue0, true);
            if(typedValue0.resourceId != 0) {
                resources$Theme0.applyStyle(typedValue0.resourceId, true);
            }
            resources$Theme0.resolveAttribute(attr.panelMenuListTheme, typedValue0, true);
            if(typedValue0.resourceId == 0) {
                resources$Theme0.applyStyle(style.Theme_AppCompat_CompactMenu, true);
            }
            else {
                resources$Theme0.applyStyle(typedValue0.resourceId, true);
            }
            ContextThemeWrapper contextThemeWrapper0 = new ContextThemeWrapper(context0, 0);
            contextThemeWrapper0.getTheme().setTo(resources$Theme0);
            this.bD = contextThemeWrapper0;
            TypedArray typedArray0 = contextThemeWrapper0.obtainStyledAttributes(styleable.AppCompatTheme);
            this.background = typedArray0.getResourceId(styleable.AppCompatTheme_panelBackground, 0);
            this.windowAnimations = typedArray0.getResourceId(styleable.AppCompatTheme_android_windowAnimationStyle, 0);
            typedArray0.recycle();
        }

        MenuView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(androidx.appcompat.view.menu.MenuPresenter.Callback menuPresenter$Callback0) {
        }

        void onRestoreInstanceState(Parcelable parcelable0) {
        }

        Parcelable onSaveInstanceState() {
        }
    }

    final class PanelMenuPresenterCallback implements androidx.appcompat.view.menu.MenuPresenter.Callback {
        final AppCompatDelegateImpl Mm;

        PanelMenuPresenterCallback(AppCompatDelegateImpl appCompatDelegateImpl0) {
        }

        @Override  // androidx.appcompat.view.menu.MenuPresenter$Callback
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuBuilder menuBuilder0) {
        }

        @Override  // androidx.appcompat.view.menu.MenuPresenter$Callback
        public void onCloseMenu(MenuBuilder menuBuilder0, boolean z) {
        }
    }

    private int Cc;
    boolean Ccc;
    private boolean Cccc;
    private PanelFeatureState Ccccc;
    private PanelFeatureState[] Cccccc;
    private boolean Ccccccc;
    boolean Cccccccc;
    boolean Ccccccccc;
    boolean Cccccccccc;
    boolean Ccccccccccc;
    private static final boolean DEBUG;
    final Window Illllllllllll;
    private AppCompatViewInflater Mmmm;
    private Rect Mmmmm;
    private boolean Mmmmmm;
    private final Runnable Mmmmmmm;
    int Mmmmmmmm;
    boolean Mmmmmmmmm;
    private AutoNightModeManager Mmmmmmmmmm;
    private boolean Mmmmmmmmmmm;
    static final String Uu;
    private static boolean Uuu;
    private static final int[] Uuuu;
    private static final String Uuuuu;
    private static final boolean Uuuuuu;
    ActionBarContextView Xx;
    ActionMode Xxx;
    private PanelMenuPresenterCallback Xxxx;
    private ActionMenuPresenterCallback Xxxxx;
    private DecorContentParent Xxxxxx;
    MenuInflater Xxxxxxx;
    ActionBar Xxxxxxxx;
    final AppCompatCallback Xxxxxxxxx;
    final Window.Callback Xxxxxxxxxx;
    final Window.Callback Xxxxxxxxxxx;
    boolean Zz;
    private boolean Zzz;
    private boolean Zzzz;
    private View Zzzzz;
    private ViewGroup Zzzzzz;
    private boolean Zzzzzzz;
    private boolean Zzzzzzzz;
    ViewPropertyAnimatorCompat Zzzzzzzzz;
    Runnable Zzzzzzzzzz;
    PopupWindow Zzzzzzzzzzz;
    final Context mContext;
    private Rect mTempRect2;
    private CharSequence mTitle;
    private TextView mTitleView;

    static {
        AppCompatDelegateImpl.Uuuuuu = Build.VERSION.SDK_INT < 21;
        AppCompatDelegateImpl.Uuuu = new int[]{0x1010054};
        if((AppCompatDelegateImpl.Uuuuuu) && !AppCompatDelegateImpl.Uuu) {
            Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler(Thread.getDefaultUncaughtExceptionHandler()) {
                final Thread.UncaughtExceptionHandler Mmm;

                private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0) {
                }

                @Override
                public void uncaughtException(Thread thread0, Throwable throwable0) {
                    if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(throwable0)) {
                        Resources.NotFoundException resources$NotFoundException0 = new Resources.NotFoundException(throwable0.getMessage() + ". If the resource you are trying to use is a vector resource, you may be referencing it in an unsupported way. See AppCompatDelegate.setCompatVectorFromResourcesEnabled() for more info.");
                        resources$NotFoundException0.initCause(throwable0.getCause());
                        resources$NotFoundException0.setStackTrace(throwable0.getStackTrace());
                        this.Mmm.uncaughtException(thread0, resources$NotFoundException0);
                        return;
                    }
                    this.Mmm.uncaughtException(thread0, throwable0);
                }
            });
            AppCompatDelegateImpl.Uuu = true;
        }
    }

    AppCompatDelegateImpl(Context context0, Window window0, AppCompatCallback appCompatCallback0) {
    }

    private boolean Kkkkk() {
    }

    final AutoNightModeManager Kkkkkk() {
    }

    private void Kkkkkkk() {
    }

    void Kkkkkkkk() {
    }

    ViewGroup Kkkkkkkkk() {
        return this.Zzzzzz;
    }

    private void Kkkkkkkkkk() {
    }

    boolean Kkkkkkkkkkk() {
    }

    void Kkkkkkkkkkkk() {
    }

    final boolean Kkkkkkkkkkkkk() {
    }

    private void Kkkkkkkkkkkkkk() {
        ContentFrameLayout contentFrameLayout0 = (ContentFrameLayout)this.Zzzzzz.findViewById(0x1020002);
        View view0 = this.Illllllllllll.getDecorView();
        contentFrameLayout0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0.getPaddingLeft(), view0.getPaddingTop(), view0.getPaddingRight(), view0.getPaddingBottom());
        TypedArray typedArray0 = this.mContext.obtainStyledAttributes(styleable.AppCompatTheme);
        TypedValue typedValue0 = contentFrameLayout0.getMinWidthMajor();
        typedArray0.getValue(styleable.AppCompatTheme_windowMinWidthMajor, typedValue0);
        TypedValue typedValue1 = contentFrameLayout0.getMinWidthMinor();
        typedArray0.getValue(styleable.AppCompatTheme_windowMinWidthMinor, typedValue1);
        if(typedArray0.hasValue(styleable.AppCompatTheme_windowFixedWidthMajor)) {
            TypedValue typedValue2 = contentFrameLayout0.getFixedWidthMajor();
            typedArray0.getValue(styleable.AppCompatTheme_windowFixedWidthMajor, typedValue2);
        }
        if(typedArray0.hasValue(styleable.AppCompatTheme_windowFixedWidthMinor)) {
            TypedValue typedValue3 = contentFrameLayout0.getFixedWidthMinor();
            typedArray0.getValue(styleable.AppCompatTheme_windowFixedWidthMinor, typedValue3);
        }
        if(typedArray0.hasValue(styleable.AppCompatTheme_windowFixedHeightMajor)) {
            TypedValue typedValue4 = contentFrameLayout0.getFixedHeightMajor();
            typedArray0.getValue(styleable.AppCompatTheme_windowFixedHeightMajor, typedValue4);
        }
        if(typedArray0.hasValue(styleable.AppCompatTheme_windowFixedHeightMinor)) {
            TypedValue typedValue5 = contentFrameLayout0.getFixedHeightMinor();
            typedArray0.getValue(styleable.AppCompatTheme_windowFixedHeightMinor, typedValue5);
        }
        typedArray0.recycle();
        contentFrameLayout0.requestLayout();
    }

    private ViewGroup Kkkkkkkkkkkkkkk() {
        ViewGroup viewGroup0;
        TypedArray typedArray0 = this.mContext.obtainStyledAttributes(styleable.AppCompatTheme);
        if(typedArray0.hasValue(styleable.AppCompatTheme_windowActionBar)) {
            if(typedArray0.getBoolean(styleable.AppCompatTheme_windowNoTitle, false)) {
                this.requestWindowFeature(1);
            }
            else if(typedArray0.getBoolean(styleable.AppCompatTheme_windowActionBar, false)) {
                this.requestWindowFeature(108);
            }
            if(typedArray0.getBoolean(styleable.AppCompatTheme_windowActionBarOverlay, false)) {
                this.requestWindowFeature(109);
            }
            if(typedArray0.getBoolean(styleable.AppCompatTheme_windowActionModeOverlay, false)) {
                this.requestWindowFeature(10);
            }
            this.Ccccccccc = typedArray0.getBoolean(styleable.AppCompatTheme_android_windowIsFloating, false);
            typedArray0.recycle();
            this.Illllllllllll.getDecorView();
            LayoutInflater layoutInflater0 = LayoutInflater.from(this.mContext);
            if(this.Cccccccc) {
                viewGroup0 = this.Cccccccccc ? ((ViewGroup)layoutInflater0.inflate(layout.abc_screen_simple_overlay_action_mode, null)) : ((ViewGroup)layoutInflater0.inflate(layout.abc_screen_simple, null));
                if(Build.VERSION.SDK_INT >= 21) {
                    ViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(viewGroup0, new OnApplyWindowInsetsListener() {
                        final AppCompatDelegateImpl Mm;

                        @Override  // androidx.core.view.OnApplyWindowInsetsListener
                        public WindowInsetsCompat onApplyWindowInsets(View view0, WindowInsetsCompat windowInsetsCompat0) {
                        }
                    });
                }
                else {
                    ((FitWindowsViewGroup)viewGroup0).setOnFitSystemWindowsListener(new OnFitSystemWindowsListener() {
                        final AppCompatDelegateImpl Mm;

                        @Override  // androidx.appcompat.widget.FitWindowsViewGroup$OnFitSystemWindowsListener
                        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rect rect0) {
                        }
                    });
                }
            }
            else if(this.Ccccccccc) {
                viewGroup0 = (ViewGroup)layoutInflater0.inflate(layout.abc_dialog_title_material, null);
                this.Ccccccccccc = false;
                this.Zz = false;
            }
            else if(this.Zz) {
                TypedValue typedValue0 = new TypedValue();
                this.mContext.getTheme().resolveAttribute(attr.actionBarTheme, typedValue0, true);
                Context context0 = typedValue0.resourceId == 0 ? this.mContext : new ContextThemeWrapper(this.mContext, typedValue0.resourceId);
                viewGroup0 = (ViewGroup)LayoutInflater.from(context0).inflate(layout.abc_screen_toolbar, null);
                this.Xxxxxx = (DecorContentParent)viewGroup0.findViewById(id.decor_content_parent);
                this.Xxxxxx.setWindowCallback(this.Kkkkkkkkkkkkkkkkkk());
                if(this.Ccccccccccc) {
                    this.Xxxxxx.Kkkkkkkk(109);
                }
                if(this.Zzzz) {
                    this.Xxxxxx.Kkkkkkkk(2);
                }
                if(this.Zzz) {
                    this.Xxxxxx.Kkkkkkkk(5);
                }
            }
            else {
                viewGroup0 = null;
            }
            if(viewGroup0 != null) {
                if(this.Xxxxxx == null) {
                    this.mTitleView = (TextView)viewGroup0.findViewById(id.title);
                }
                ViewUtils.Wwwwwwwwwwwwwww(viewGroup0);
                ContentFrameLayout contentFrameLayout0 = (ContentFrameLayout)viewGroup0.findViewById(id.action_bar_activity_content);
                ViewGroup viewGroup1 = (ViewGroup)this.Illllllllllll.findViewById(0x1020002);
                if(viewGroup1 != null) {
                    while(viewGroup1.getChildCount() > 0) {
                        View view0 = viewGroup1.getChildAt(0);
                        viewGroup1.removeViewAt(0);
                        contentFrameLayout0.addView(view0);
                    }
                    viewGroup1.setId(-1);
                    contentFrameLayout0.setId(0x1020002);
                    if((viewGroup1 instanceof FrameLayout)) {
                        ((FrameLayout)viewGroup1).setForeground(null);
                    }
                }
                this.Illllllllllll.setContentView(viewGroup0);
                contentFrameLayout0.setAttachListener(new OnAttachListener() {
                    final AppCompatDelegateImpl Mm;

                    @Override  // androidx.appcompat.widget.ContentFrameLayout$OnAttachListener
                    public void Kkkk() {
                    }

                    @Override  // androidx.appcompat.widget.ContentFrameLayout$OnAttachListener
                    public void onDetachedFromWindow() {
                    }
                });
                return viewGroup0;
            }
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.Zz + ", windowActionBarOverlay: " + this.Ccccccccccc + ", android:windowIsFloating: " + this.Ccccccccc + ", windowActionModeOverlay: " + this.Cccccccccc + ", windowNoTitle: " + this.Cccccccc + " }");
        }
        typedArray0.recycle();
        throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
    }

    private void Kkkkkkkkkkkkkkkk() {
    }

    private void Kkkkkkkkkkkkkkkkk() {
    }

    final Window.Callback Kkkkkkkkkkkkkkkkkk() {
        return this.Illllllllllll.getCallback();
    }

    final ActionBar Kkkkkkkkkkkkkkkkkkk() {
    }

    private boolean Kkkkkkkkkkkkkkkkkkkk(int v) {
    }

    int Kkkkkkkkkkkkkkkkkkkkk(int v) {
    }

    private int Kkkkkkkkkkkkkkkkkkkkkk(int v) {
    }

    @Override  // androidx.appcompat.app.AppCompatDelegate
    public boolean Kkkkkkkkkkkkkkkkkkkkkk() {
    }

    int Kkkkkkkkkkkkkkkkkkkkkkk(int v) {
    }

    @Override  // androidx.appcompat.app.AppCompatDelegate
    public boolean Kkkkkkkkkkkkkkkkkkkkkkk() {
        return this.Zzzzzzzz;
    }

    @Override  // androidx.appcompat.app.AppCompatDelegate
    public void Kkkkkkkkkkkkkkkkkkkkkkkk() {
    }

    void Kkkkkkkkkkkkkkkkkkkkkkkk(int v) {
        PanelFeatureState appCompatDelegateImpl$PanelFeatureState0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, true);
        if(appCompatDelegateImpl$PanelFeatureState0.menu != null) {
            Bundle bundle0 = new Bundle();
            appCompatDelegateImpl$PanelFeatureState0.menu.saveActionViewStates(bundle0);
            if(bundle0.size() > 0) {
                appCompatDelegateImpl$PanelFeatureState0.bL = bundle0;
            }
            appCompatDelegateImpl$PanelFeatureState0.menu.stopDispatchingItemsChanged();
            appCompatDelegateImpl$PanelFeatureState0.menu.clear();
        }
        appCompatDelegateImpl$PanelFeatureState0.bI = true;
        appCompatDelegateImpl$PanelFeatureState0.bH = true;
        switch(v) {
            case 0: 
            case 108: {
                break;
            }
            default: {
                return;
            }
        }
        if(this.Xxxxxx != null) {
            PanelFeatureState appCompatDelegateImpl$PanelFeatureState1 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0, false);
            if(appCompatDelegateImpl$PanelFeatureState1 != null) {
                appCompatDelegateImpl$PanelFeatureState1.bE = false;
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(appCompatDelegateImpl$PanelFeatureState1, null);
            }
        }
    }

    void Kkkkkkkkkkkkkkkkkkkkkkkkk(int v) {
        if(v == 108) {
            ActionBar actionBar0 = this.getSupportActionBar();
            if(actionBar0 != null) {
                actionBar0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(true);
            }
        }
    }

    void Kkkkkkkkkkkkkkkkkkkkkkkkkk(int v) {
    }

    @Override  // androidx.appcompat.app.AppCompatDelegate
    public void Wwww(int v) {
    }

    @Override  // androidx.appcompat.app.AppCompatDelegate
    public boolean Wwwww(int v) {
    }

    final Context Wwwwwww() {
        ActionBar actionBar0 = this.getSupportActionBar();
        Context context0 = actionBar0 == null ? null : actionBar0.getThemedContext();
        return context0 == null ? this.mContext : context0;
    }

    @Override  // androidx.appcompat.app.AppCompatDelegate
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(boolean z) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PanelFeatureState appCompatDelegateImpl$PanelFeatureState0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, KeyEvent keyEvent0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PanelFeatureState appCompatDelegateImpl$PanelFeatureState0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PanelFeatureState appCompatDelegateImpl$PanelFeatureState0, KeyEvent keyEvent0) {
    }

    ActionMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(androidx.appcompat.view.ActionMode.Callback actionMode$Callback0) {

        class androidx.appcompat.app.AppCompatDelegateImpl.6 implements Runnable {
            final AppCompatDelegateImpl Mm;

            androidx.appcompat.app.AppCompatDelegateImpl.6(AppCompatDelegateImpl appCompatDelegateImpl0) {
            }

            @Override
            public void run() {

                class androidx.appcompat.app.AppCompatDelegateImpl.6.1 extends ViewPropertyAnimatorListenerAdapter {
                    final androidx.appcompat.app.AppCompatDelegateImpl.6 tooYoung;

                    androidx.appcompat.app.AppCompatDelegateImpl.6.1(androidx.appcompat.app.AppCompatDelegateImpl.6 appCompatDelegateImpl$60) {
                    }

                    @Override  // androidx.core.view.ViewPropertyAnimatorListenerAdapter
                    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(View view0) {
                        this.tooYoung.Mm.Xx.setAlpha(1.0f);
                        this.tooYoung.Mm.Zzzzzzzzz.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null);
                        this.tooYoung.Mm.Zzzzzzzzz = null;
                    }

                    @Override  // androidx.core.view.ViewPropertyAnimatorListenerAdapter
                    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0) {
                    }
                }

            }
        }


        class androidx.appcompat.app.AppCompatDelegateImpl.7 extends ViewPropertyAnimatorListenerAdapter {
            final AppCompatDelegateImpl Mm;

            androidx.appcompat.app.AppCompatDelegateImpl.7(AppCompatDelegateImpl appCompatDelegateImpl0) {
            }

            @Override  // androidx.core.view.ViewPropertyAnimatorListenerAdapter
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(View view0) {
            }

            @Override  // androidx.core.view.ViewPropertyAnimatorListenerAdapter
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PanelFeatureState appCompatDelegateImpl$PanelFeatureState0, KeyEvent keyEvent0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuBuilder menuBuilder0, boolean z) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, KeyEvent keyEvent0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewParent viewParent0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PanelFeatureState appCompatDelegateImpl$PanelFeatureState0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PanelFeatureState appCompatDelegateImpl$PanelFeatureState0, int v, KeyEvent keyEvent0, int v1) {
    }

    @Override  // androidx.appcompat.app.AppCompatDelegate
    public View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, String s, Context context0, AttributeSet attributeSet0) {
    }

    protected PanelFeatureState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, boolean z) {
    }

    PanelFeatureState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Menu menu0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, PanelFeatureState appCompatDelegateImpl$PanelFeatureState0, Menu menu0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PanelFeatureState appCompatDelegateImpl$PanelFeatureState0, boolean z) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuBuilder menuBuilder0) {
    }

    @Override  // androidx.appcompat.app.AppCompatDelegate
    public void addContentView(View view0, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
    }

    void closePanel(int v) {
    }

    boolean dispatchKeyEvent(KeyEvent keyEvent0) {
    }

    @Override  // androidx.appcompat.app.AppCompatDelegate
    public View findViewById(int v) {
    }

    @Override  // androidx.appcompat.app.AppCompatDelegate
    public final Delegate getDrawerToggleDelegate() {
    }

    @Override  // androidx.appcompat.app.AppCompatDelegate
    public MenuInflater getMenuInflater() {
    }

    private int getNightMode() {
    }

    @Override  // androidx.appcompat.app.AppCompatDelegate
    public ActionBar getSupportActionBar() {
    }

    final CharSequence getTitle() {
    }

    @Override  // androidx.appcompat.app.AppCompatDelegate
    public void invalidateOptionsMenu() {
    }

    private void invalidatePanelMenu(int v) {
    }

    @Override  // androidx.appcompat.app.AppCompatDelegate
    public void onConfigurationChanged(Configuration configuration0) {
    }

    @Override  // androidx.appcompat.app.AppCompatDelegate
    public void onCreate(Bundle bundle0) {
    }

    @Override  // android.view.LayoutInflater$Factory2
    public final View onCreateView(View view0, String s, Context context0, AttributeSet attributeSet0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, s, context0, attributeSet0);
    }

    @Override  // android.view.LayoutInflater$Factory
    public View onCreateView(String s, Context context0, AttributeSet attributeSet0) {
        return this.onCreateView(null, s, context0, attributeSet0);
    }

    @Override  // androidx.appcompat.app.AppCompatDelegate
    public void onDestroy() {
    }

    boolean onKeyDown(int v, KeyEvent keyEvent0) {
    }

    boolean onKeyShortcut(int v, KeyEvent keyEvent0) {
    }

    boolean onKeyUp(int v, KeyEvent keyEvent0) {
    }

    @Override  // androidx.appcompat.view.menu.MenuBuilder$Callback
    public boolean onMenuItemSelected(MenuBuilder menuBuilder0, MenuItem menuItem0) {
    }

    @Override  // androidx.appcompat.view.menu.MenuBuilder$Callback
    public void onMenuModeChange(MenuBuilder menuBuilder0) {
    }

    @Override  // androidx.appcompat.app.AppCompatDelegate
    public void onPostCreate(Bundle bundle0) {
    }

    @Override  // androidx.appcompat.app.AppCompatDelegate
    public void onPostResume() {
    }

    @Override  // androidx.appcompat.app.AppCompatDelegate
    public void onSaveInstanceState(Bundle bundle0) {
    }

    @Override  // androidx.appcompat.app.AppCompatDelegate
    public void onStart() {
    }

    @Override  // androidx.appcompat.app.AppCompatDelegate
    public void onStop() {
    }

    @Override  // androidx.appcompat.app.AppCompatDelegate
    public boolean requestWindowFeature(int v) {
    }

    @Override  // androidx.appcompat.app.AppCompatDelegate
    public void setContentView(int v) {
    }

    @Override  // androidx.appcompat.app.AppCompatDelegate
    public void setContentView(View view0) {
    }

    @Override  // androidx.appcompat.app.AppCompatDelegate
    public void setContentView(View view0, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        this.Kkkkkkkkkkkkkkkk();
        ViewGroup viewGroup0 = (ViewGroup)this.Zzzzzz.findViewById(0x1020002);
        viewGroup0.removeAllViews();
        viewGroup0.addView(view0, viewGroup$LayoutParams0);
        this.Xxxxxxxxxxx.onContentChanged();
    }

    @Override  // androidx.appcompat.app.AppCompatDelegate
    public void setSupportActionBar(Toolbar toolbar0) {
    }

    @Override  // androidx.appcompat.app.AppCompatDelegate
    public final void setTitle(CharSequence charSequence0) {
        this.mTitle = charSequence0;
        DecorContentParent decorContentParent0 = this.Xxxxxx;
        if(decorContentParent0 != null) {
            decorContentParent0.setWindowTitle(charSequence0);
            return;
        }
        if(this.Kkkkkkkkkkkkkkkkkkk() != null) {
            this.Kkkkkkkkkkkkkkkkkkk().setWindowTitle(charSequence0);
            return;
        }
        TextView textView0 = this.mTitleView;
        if(textView0 != null) {
            textView0.setText(charSequence0);
        }
    }

    @Override  // androidx.appcompat.app.AppCompatDelegate
    public ActionMode startSupportActionMode(androidx.appcompat.view.ActionMode.Callback actionMode$Callback0) {
    }

    class androidx.appcompat.app.AppCompatDelegateImpl.2 implements Runnable {
        final AppCompatDelegateImpl Mm;

        androidx.appcompat.app.AppCompatDelegateImpl.2(AppCompatDelegateImpl appCompatDelegateImpl0) {
        }

        @Override
        public void run() {
        }
    }

}

