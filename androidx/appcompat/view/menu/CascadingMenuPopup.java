package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View.OnAttachStateChangeListener;
import android.view.View.OnKeyListener;
import android.view.View;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import android.view.ViewTreeObserver;
import android.widget.ListView;
import android.widget.PopupWindow.OnDismissListener;
import androidx.appcompat.R.dimen;
import androidx.appcompat.widget.MenuItemHoverListener;
import androidx.appcompat.widget.MenuPopupWindow;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;
import java.util.List;

final class CascadingMenuPopup extends MenuPopup implements View.OnKeyListener, PopupWindow.OnDismissListener, MenuPresenter {
    static class CascadingMenuInfo {
        public final MenuPopupWindow im;
        public final MenuBuilder menu;
        public final int position;

        public CascadingMenuInfo(MenuPopupWindow menuPopupWindow0, MenuBuilder menuBuilder0, int v) {
        }

        public ListView getListView() {
        }
    }

    public @interface HorizPosition {
    }

    private boolean OO000000;
    private static final int hE;
    static final int hF;
    static final int hG;
    static final int hH;
    private final int hI;
    private final int hJ;
    private final int hK;
    private final boolean hL;
    final Handler hM;
    private final List hN;
    final List hO;
    final ViewTreeObserver.OnGlobalLayoutListener hP;
    private final View.OnAttachStateChangeListener hQ;
    private final MenuItemHoverListener hR;
    private int hS;
    private int hT;
    private View hU;
    View hV;
    private boolean hW;
    private boolean hX;
    private int hY;
    private int hZ;
    private boolean ia;
    private Callback ib;
    ViewTreeObserver ic;
    private PopupWindow.OnDismissListener ie;
    boolean if;
    private final Context mContext;
    private int mLastPosition;

    static {
    }

    public CascadingMenuPopup(Context context0, View view0, int v, int v1, boolean z) {
        this.hN = new ArrayList();
        this.hO = new ArrayList();
        this.hP = new ViewTreeObserver.OnGlobalLayoutListener() {
            final CascadingMenuPopup ig;

            @Override  // android.view.ViewTreeObserver$OnGlobalLayoutListener
            public void onGlobalLayout() {
                if((this.ig.isShowing()) && this.ig.hO.size() > 0 && !((CascadingMenuInfo)this.ig.hO.get(0)).im.isModal()) {
                    View view0 = this.ig.hV;
                    if(view0 != null && (view0.isShown())) {
                        for(Object object0: this.ig.hO) {
                            ((CascadingMenuInfo)object0).im.show();
                        }
                    }
                    else {
                        this.ig.dismiss();
                    }
                }
            }
        };
        this.hQ = new View.OnAttachStateChangeListener() {
            final CascadingMenuPopup ig;

            {
                CascadingMenuPopup.this = cascadingMenuPopup0;
                super();
            }

            @Override  // android.view.View$OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view0) {
            }

            @Override  // android.view.View$OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view0) {
                if(CascadingMenuPopup.this.ic != null) {
                    if(!CascadingMenuPopup.this.ic.isAlive()) {
                        CascadingMenuPopup.this.ic = view0.getViewTreeObserver();
                    }
                    CascadingMenuPopup.this.ic.removeGlobalOnLayoutListener(CascadingMenuPopup.this.hP);
                }
                view0.removeOnAttachStateChangeListener(this);
            }
        };
        this.hR = new MenuItemHoverListener() {
            final CascadingMenuPopup ig;

            @Override  // androidx.appcompat.widget.MenuItemHoverListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuBuilder menuBuilder0, MenuItem menuItem0) {

                class androidx.appcompat.view.menu.CascadingMenuPopup.3.1 implements Runnable {
                    final CascadingMenuInfo ih;
                    final MenuItem ij;
                    final MenuBuilder ik;
                    final androidx.appcompat.view.menu.CascadingMenuPopup.3 il;

                    androidx.appcompat.view.menu.CascadingMenuPopup.3.1(androidx.appcompat.view.menu.CascadingMenuPopup.3 cascadingMenuPopup$30, CascadingMenuInfo cascadingMenuPopup$CascadingMenuInfo0, MenuItem menuItem0, MenuBuilder menuBuilder0) {
                    }

                    @Override
                    public void run() {
                    }
                }

            }

            @Override  // androidx.appcompat.widget.MenuItemHoverListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuBuilder menuBuilder0, MenuItem menuItem0) {
                this.ig.hM.removeCallbacksAndMessages(menuBuilder0);
            }
        };
        this.hS = 0;
        this.hT = 0;
        this.mContext = context0;
        this.hU = view0;
        this.hJ = v;
        this.hK = v1;
        this.hL = z;
        this.ia = false;
        this.mLastPosition = this.Sssss();
        Resources resources0 = context0.getResources();
        this.hI = Math.max(resources0.getDisplayMetrics().widthPixels / 2, resources0.getDimensionPixelSize(dimen.abc_config_prefDialogWidth));
        this.hM = new Handler();
    }

    private int Kkkkkkkkkkkk(int v) {
    }

    @Override  // androidx.appcompat.view.menu.MenuPopup
    protected boolean Ssss() {
    }

    private int Sssss() {
    }

    private MenuPopupWindow Ssssss() {
    }

    @Override  // androidx.appcompat.view.menu.MenuPopup
    public void Wwwwwwwwwwwww(boolean z) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuBuilder menuBuilder0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuBuilder menuBuilder0) {
    }

    @Override  // androidx.appcompat.view.menu.MenuPopup
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuBuilder menuBuilder0) {
    }

    private MenuItem Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuBuilder menuBuilder0, MenuBuilder menuBuilder1) {
        int v = menuBuilder0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            MenuItem menuItem0 = menuBuilder0.getItem(v1);
            if((menuItem0.hasSubMenu()) && menuBuilder1 == menuItem0.getSubMenu()) {
                return menuItem0;
            }
        }
        return null;
    }

    private View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CascadingMenuInfo cascadingMenuPopup$CascadingMenuInfo0, MenuBuilder menuBuilder0) {
    }

    @Override  // androidx.appcompat.view.menu.ShowableListMenu
    public void dismiss() {
    }

    @Override  // androidx.appcompat.view.menu.MenuPresenter
    public boolean flagActionItems() {
    }

    @Override  // androidx.appcompat.view.menu.ShowableListMenu
    public ListView getListView() {
    }

    @Override  // androidx.appcompat.view.menu.ShowableListMenu
    public boolean isShowing() {
    }

    @Override  // androidx.appcompat.view.menu.MenuPresenter
    public void onCloseMenu(MenuBuilder menuBuilder0, boolean z) {
    }

    @Override  // android.widget.PopupWindow$OnDismissListener
    public void onDismiss() {
    }

    @Override  // android.view.View$OnKeyListener
    public boolean onKey(View view0, int v, KeyEvent keyEvent0) {
    }

    @Override  // androidx.appcompat.view.menu.MenuPresenter
    public void onRestoreInstanceState(Parcelable parcelable0) {
    }

    @Override  // androidx.appcompat.view.menu.MenuPresenter
    public Parcelable onSaveInstanceState() {
    }

    @Override  // androidx.appcompat.view.menu.MenuPresenter
    public boolean onSubMenuSelected(SubMenuBuilder subMenuBuilder0) {
    }

    @Override  // androidx.appcompat.view.menu.MenuPopup
    public void setAnchorView(View view0) {
    }

    @Override  // androidx.appcompat.view.menu.MenuPresenter
    public void setCallback(Callback menuPresenter$Callback0) {
    }

    @Override  // androidx.appcompat.view.menu.MenuPopup
    public void setForceShowIcon(boolean z) {
    }

    @Override  // androidx.appcompat.view.menu.MenuPopup
    public void setGravity(int v) {
        if(this.hS != v) {
            this.hS = v;
            this.hT = GravityCompat.getAbsoluteGravity(v, ViewCompat.Kkkkkkkkkkkkkkkkkkkk(this.hU));
        }
    }

    @Override  // androidx.appcompat.view.menu.MenuPopup
    public void setHorizontalOffset(int v) {
    }

    @Override  // androidx.appcompat.view.menu.MenuPopup
    public void setOnDismissListener(PopupWindow.OnDismissListener popupWindow$OnDismissListener0) {
    }

    @Override  // androidx.appcompat.view.menu.MenuPopup
    public void setVerticalOffset(int v) {
        this.hX = true;
        this.hZ = v;
    }

    @Override  // androidx.appcompat.view.menu.ShowableListMenu
    public void show() {
    }

    @Override  // androidx.appcompat.view.menu.MenuPresenter
    public void updateMenuView(boolean z) {
        for(Object object0: this.hO) {
            CascadingMenuPopup.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((CascadingMenuInfo)object0).getListView().getAdapter()).notifyDataSetChanged();
        }
    }
}

