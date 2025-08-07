package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.R.attr;
import androidx.appcompat.view.menu.ActionMenuItemView.PopupCallback;
import androidx.appcompat.view.menu.BaseMenuPresenter;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuPopupHelper;
import androidx.appcompat.view.menu.MenuPresenter.Callback;
import androidx.appcompat.view.menu.MenuView.ItemView;
import androidx.appcompat.view.menu.MenuView;
import androidx.appcompat.view.menu.ShowableListMenu;
import androidx.appcompat.view.menu.SubMenuBuilder;
import androidx.core.view.ActionProvider.SubUiVisibilityListener;

class ActionMenuPresenter extends BaseMenuPresenter implements SubUiVisibilityListener {
    class ActionButtonSubmenu extends MenuPopupHelper {
        final ActionMenuPresenter kV;

        public ActionButtonSubmenu(Context context0, SubMenuBuilder subMenuBuilder0, View view0) {
            super(context0, subMenuBuilder0, view0, false, attr.actionOverflowMenuStyle);
            if(!((MenuItemImpl)subMenuBuilder0.getItem()).Lllllllllll()) {
                View view1 = actionMenuPresenter0.kA == null ? ((View)ActionMenuPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(actionMenuPresenter0)) : actionMenuPresenter0.kA;
                this.setAnchorView(view1);
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(actionMenuPresenter0.kT);
        }

        @Override  // androidx.appcompat.view.menu.MenuPopupHelper
        public void onDismiss() {
        }
    }

    class ActionMenuPopupCallback extends PopupCallback {
        final ActionMenuPresenter kV;

        ActionMenuPopupCallback(ActionMenuPresenter actionMenuPresenter0) {
        }

        @Override  // androidx.appcompat.view.menu.ActionMenuItemView$PopupCallback
        public ShowableListMenu Sssssssssss() {
        }
    }

    class OpenOverflowRunnable implements Runnable {
        final ActionMenuPresenter kV;
        private OverflowPopup kW;

        public OpenOverflowRunnable(ActionMenuPresenter actionMenuPresenter0, OverflowPopup actionMenuPresenter$OverflowPopup0) {
        }

        @Override
        public void run() {
            if(ActionMenuPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.kV) != null) {
                ActionMenuPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.kV).changeMenuMode();
            }
            View view0 = (View)ActionMenuPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.kV);
            if(view0 != null && view0.getWindowToken() != null && (this.kW.Llll())) {
                this.kV.kP = this.kW;
            }
            this.kV.kR = null;
        }
    }

    class OverflowMenuButton extends AppCompatImageView implements ActionMenuChildView {
        final ActionMenuPresenter kV;
        private final float[] kX;

        public OverflowMenuButton(ActionMenuPresenter actionMenuPresenter0, Context context0) {

            class androidx.appcompat.widget.ActionMenuPresenter.OverflowMenuButton.1 extends ForwardingListener {
                final ActionMenuPresenter kY;
                final OverflowMenuButton kZ;

                androidx.appcompat.widget.ActionMenuPresenter.OverflowMenuButton.1(OverflowMenuButton actionMenuPresenter$OverflowMenuButton0, View view0, ActionMenuPresenter actionMenuPresenter0) {
                }

                @Override  // androidx.appcompat.widget.ForwardingListener
                public boolean Ssssssssss() {
                }

                @Override  // androidx.appcompat.widget.ForwardingListener
                public ShowableListMenu Sssssssssss() {
                }

                @Override  // androidx.appcompat.widget.ForwardingListener
                public boolean Xxxxxxx() {
                }
            }

        }

        @Override  // androidx.appcompat.widget.ActionMenuView$ActionMenuChildView
        public boolean QQO() {
        }

        @Override  // androidx.appcompat.widget.ActionMenuView$ActionMenuChildView
        public boolean QQOO() {
        }

        @Override  // android.view.View
        public boolean performClick() {
            if(super.performClick()) {
                return true;
            }
            this.playSoundEffect(0);
            this.kV.showOverflowMenu();
            return true;
        }

        @Override  // android.widget.ImageView
        protected boolean setFrame(int v, int v1, int v2, int v3) {
        }
    }

    class OverflowPopup extends MenuPopupHelper {
        final ActionMenuPresenter kV;

        public OverflowPopup(Context context0, MenuBuilder menuBuilder0, View view0, boolean z) {
            super(context0, menuBuilder0, view0, z, attr.actionOverflowMenuStyle);
            this.setGravity(0x800005);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(actionMenuPresenter0.kT);
        }

        @Override  // androidx.appcompat.view.menu.MenuPopupHelper
        public void onDismiss() {
        }
    }

    class PopupPresenterCallback implements Callback {
        final ActionMenuPresenter kV;

        PopupPresenterCallback(ActionMenuPresenter actionMenuPresenter0) {
        }

        @Override  // androidx.appcompat.view.menu.MenuPresenter$Callback
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuBuilder menuBuilder0) {
        }

        @Override  // androidx.appcompat.view.menu.MenuPresenter$Callback
        public void onCloseMenu(MenuBuilder menuBuilder0, boolean z) {
        }
    }

    static class SavedState implements Parcelable {
        public static final Parcelable.Creator CREATOR;
        public int la;

        static {
        }

        SavedState() {
        }

        SavedState(Parcel parcel0) {
        }

        @Override  // android.os.Parcelable
        public int describeContents() {
        }

        @Override  // android.os.Parcelable
        public void writeToParcel(Parcel parcel0, int v) {
            parcel0.writeInt(this.la);
        }

        final class androidx.appcompat.widget.ActionMenuPresenter.SavedState.1 implements Parcelable.Creator {
            androidx.appcompat.widget.ActionMenuPresenter.SavedState.1() {
                super();
            }

            public SavedState[] Kkkkkk(int v) {
            }

            public SavedState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object createFromParcel(Parcel parcel0) {
            }

            @Override  // android.os.Parcelable$Creator
            public Object[] newArray(int v) {
            }
        }

    }

    private static final String TAG;
    OverflowMenuButton kA;
    private Drawable kB;
    private boolean kC;
    private boolean kD;
    private boolean kE;
    private int kF;
    private int kG;
    private int kH;
    private boolean kI;
    private boolean kJ;
    private boolean kK;
    private boolean kL;
    private int kM;
    private final SparseBooleanArray kN;
    private View kO;
    OverflowPopup kP;
    ActionButtonSubmenu kQ;
    OpenOverflowRunnable kR;
    private ActionMenuPopupCallback kS;
    final PopupPresenterCallback kT;
    int kU;

    public ActionMenuPresenter(Context context0) {
    }

    public void Kkkkkkk(int v) {
        this.kH = v;
        this.kI = true;
    }

    public boolean Uuuuuuuuuuuu() {
    }

    @Override  // androidx.core.view.ActionProvider$SubUiVisibilityListener
    public void Wwwwww(boolean z) {
    }

    public void Wwwwwww(boolean z) {
    }

    static MenuView Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionMenuPresenter actionMenuPresenter0) {
    }

    static MenuBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionMenuPresenter actionMenuPresenter0) {
    }

    static MenuBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionMenuPresenter actionMenuPresenter0) {
    }

    @Override  // androidx.appcompat.view.menu.BaseMenuPresenter
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v) {
    }

    private View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuItem menuItem0) {
    }

    static MenuView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionMenuPresenter actionMenuPresenter0) {
    }

    static MenuBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionMenuPresenter actionMenuPresenter0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, boolean z) {
    }

    static MenuBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionMenuPresenter actionMenuPresenter0) {
    }

    @Override  // androidx.appcompat.view.menu.BaseMenuPresenter
    public View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuItemImpl menuItemImpl0, View view0, ViewGroup viewGroup0) {
    }

    @Override  // androidx.appcompat.view.menu.BaseMenuPresenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuItemImpl menuItemImpl0, ItemView menuView$ItemView0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionMenuView actionMenuView0) {
    }

    @Override  // androidx.appcompat.view.menu.BaseMenuPresenter
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, MenuItemImpl menuItemImpl0) {
    }

    public boolean Xxxxxxxx() {
    }

    public boolean Xxxxxxxxx() {
    }

    @Override  // androidx.appcompat.view.menu.BaseMenuPresenter
    public boolean flagActionItems() {
    }

    @Override  // androidx.appcompat.view.menu.BaseMenuPresenter
    public MenuView getMenuView(ViewGroup viewGroup0) {
    }

    public Drawable getOverflowIcon() {
    }

    public boolean hideOverflowMenu() {
    }

    @Override  // androidx.appcompat.view.menu.BaseMenuPresenter
    public void initForMenu(Context context0, MenuBuilder menuBuilder0) {
    }

    public boolean isOverflowMenuShowPending() {
        return this.kR != null || (this.isOverflowMenuShowing());
    }

    public boolean isOverflowMenuShowing() {
    }

    @Override  // androidx.appcompat.view.menu.BaseMenuPresenter
    public void onCloseMenu(MenuBuilder menuBuilder0, boolean z) {
    }

    public void onConfigurationChanged(Configuration configuration0) {
    }

    @Override  // androidx.appcompat.view.menu.MenuPresenter
    public void onRestoreInstanceState(Parcelable parcelable0) {
    }

    @Override  // androidx.appcompat.view.menu.MenuPresenter
    public Parcelable onSaveInstanceState() {
    }

    @Override  // androidx.appcompat.view.menu.BaseMenuPresenter
    public boolean onSubMenuSelected(SubMenuBuilder subMenuBuilder0) {
    }

    public void setExpandedActionViewsExclusive(boolean z) {
    }

    public void setOverflowIcon(Drawable drawable0) {
    }

    public boolean showOverflowMenu() {
        if((this.kD) && !this.isOverflowMenuShowing() && this.dD != null && this.hA != null && this.kR == null && !this.dD.getNonActionItems().isEmpty()) {
            this.kR = new OpenOverflowRunnable(this, new OverflowPopup(this, this.mContext, this.dD, this.kA, true));
            ((View)this.hA).post(this.kR);
            super.onSubMenuSelected(null);
            return true;
        }
        return false;
    }

    @Override  // androidx.appcompat.view.menu.BaseMenuPresenter
    public void updateMenuView(boolean z) {
    }
}

