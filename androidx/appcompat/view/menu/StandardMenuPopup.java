package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View.OnAttachStateChangeListener;
import android.view.View.OnKeyListener;
import android.view.View;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import android.view.ViewTreeObserver;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.ListView;
import android.widget.PopupWindow.OnDismissListener;
import androidx.appcompat.R.dimen;
import androidx.appcompat.widget.MenuPopupWindow;

final class StandardMenuPopup extends MenuPopup implements View.OnKeyListener, AdapterView.OnItemClickListener, PopupWindow.OnDismissListener, MenuPresenter {
    private boolean OO000000;
    private final MenuBuilder dD;
    private static final int hE;
    private final int hJ;
    private final int hK;
    private final boolean hL;
    final ViewTreeObserver.OnGlobalLayoutListener hP;
    private final View.OnAttachStateChangeListener hQ;
    private int hT;
    private View hU;
    View hV;
    private Callback ib;
    ViewTreeObserver ic;
    private PopupWindow.OnDismissListener ie;
    private final MenuAdapter jo;
    private final int jq;
    final MenuPopupWindow jr;
    private boolean js;
    private boolean jt;
    private int ju;
    private final Context mContext;

    static {
    }

    public StandardMenuPopup(Context context0, MenuBuilder menuBuilder0, View view0, int v, int v1, boolean z) {
        this.hP = new ViewTreeObserver.OnGlobalLayoutListener() {
            final StandardMenuPopup jv;

            @Override  // android.view.ViewTreeObserver$OnGlobalLayoutListener
            public void onGlobalLayout() {
            }
        };
        this.hQ = new View.OnAttachStateChangeListener() {
            final StandardMenuPopup jv;

            @Override  // android.view.View$OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view0) {
            }

            @Override  // android.view.View$OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view0) {
            }
        };
        this.hT = 0;
        this.mContext = context0;
        this.dD = menuBuilder0;
        this.hL = z;
        this.jo = new MenuAdapter(menuBuilder0, LayoutInflater.from(context0), this.hL, StandardMenuPopup.hE);
        this.hJ = v;
        this.hK = v1;
        Resources resources0 = context0.getResources();
        this.jq = Math.max(resources0.getDisplayMetrics().widthPixels / 2, resources0.getDimensionPixelSize(dimen.abc_config_prefDialogWidth));
        this.hU = view0;
        this.jr = new MenuPopupWindow(this.mContext, null, this.hJ, this.hK);
        menuBuilder0.addMenuPresenter(this, context0);
    }

    private boolean Llll() {
    }

    @Override  // androidx.appcompat.view.menu.MenuPopup
    public void Wwwwwwwwwwwww(boolean z) {
    }

    @Override  // androidx.appcompat.view.menu.MenuPopup
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuBuilder menuBuilder0) {
    }

    @Override  // androidx.appcompat.view.menu.ShowableListMenu
    public void dismiss() {
    }

    @Override  // androidx.appcompat.view.menu.MenuPresenter
    public boolean flagActionItems() {
        return false;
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
        this.hU = view0;
    }

    @Override  // androidx.appcompat.view.menu.MenuPresenter
    public void setCallback(Callback menuPresenter$Callback0) {
        this.ib = menuPresenter$Callback0;
    }

    @Override  // androidx.appcompat.view.menu.MenuPopup
    public void setForceShowIcon(boolean z) {
    }

    @Override  // androidx.appcompat.view.menu.MenuPopup
    public void setGravity(int v) {
    }

    @Override  // androidx.appcompat.view.menu.MenuPopup
    public void setHorizontalOffset(int v) {
    }

    @Override  // androidx.appcompat.view.menu.MenuPopup
    public void setOnDismissListener(PopupWindow.OnDismissListener popupWindow$OnDismissListener0) {
    }

    @Override  // androidx.appcompat.view.menu.MenuPopup
    public void setVerticalOffset(int v) {
    }

    @Override  // androidx.appcompat.view.menu.ShowableListMenu
    public void show() {
    }

    @Override  // androidx.appcompat.view.menu.MenuPresenter
    public void updateMenuView(boolean z) {
    }
}

