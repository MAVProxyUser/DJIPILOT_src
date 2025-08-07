package androidx.appcompat.view.menu;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;

public class ListMenuPresenter implements AdapterView.OnItemClickListener, MenuPresenter {
    class MenuAdapter extends BaseAdapter {
        private int iL;
        final ListMenuPresenter iM;

        public MenuAdapter(ListMenuPresenter listMenuPresenter0) {
        }

        public MenuItemImpl Kkkkkkkkkk(int v) {
        }

        void Ooooooooo() {
        }

        @Override  // android.widget.Adapter
        public int getCount() {
            int v = this.iM.dD.getNonActionItems().size() - this.iM.iH;
            return this.iL >= 0 ? v - 1 : v;
        }

        @Override  // android.widget.Adapter
        public Object getItem(int v) {
        }

        @Override  // android.widget.Adapter
        public long getItemId(int v) {
        }

        @Override  // android.widget.Adapter
        public View getView(int v, View view0, ViewGroup viewGroup0) {
        }

        @Override  // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
        }
    }

    LayoutInflater QQOOOOOOOOO;
    private static final String TAG;
    MenuBuilder dD;
    private Callback hx;
    int hz;
    ExpandedMenuView iG;
    int iH;
    int iI;
    MenuAdapter iJ;
    public static final String iK;
    Context mContext;
    private int mId;

    public ListMenuPresenter(int v, int v1) {
        this.hz = v;
        this.iI = v1;
    }

    public ListMenuPresenter(Context context0, int v) {
    }

    public void Kkkkkkkkkkk(int v) {
    }

    int Oooooooooo() {
    }

    @Override  // androidx.appcompat.view.menu.MenuPresenter
    public boolean collapseItemActionView(MenuBuilder menuBuilder0, MenuItemImpl menuItemImpl0) {
    }

    @Override  // androidx.appcompat.view.menu.MenuPresenter
    public boolean expandItemActionView(MenuBuilder menuBuilder0, MenuItemImpl menuItemImpl0) {
    }

    @Override  // androidx.appcompat.view.menu.MenuPresenter
    public boolean flagActionItems() {
    }

    public ListAdapter getAdapter() {
    }

    @Override  // androidx.appcompat.view.menu.MenuPresenter
    public int getId() {
    }

    @Override  // androidx.appcompat.view.menu.MenuPresenter
    public MenuView getMenuView(ViewGroup viewGroup0) {
    }

    @Override  // androidx.appcompat.view.menu.MenuPresenter
    public void initForMenu(Context context0, MenuBuilder menuBuilder0) {
    }

    @Override  // androidx.appcompat.view.menu.MenuPresenter
    public void onCloseMenu(MenuBuilder menuBuilder0, boolean z) {
    }

    @Override  // android.widget.AdapterView$OnItemClickListener
    public void onItemClick(AdapterView adapterView0, View view0, int v, long v1) {
    }

    @Override  // androidx.appcompat.view.menu.MenuPresenter
    public void onRestoreInstanceState(Parcelable parcelable0) {
    }

    @Override  // androidx.appcompat.view.menu.MenuPresenter
    public Parcelable onSaveInstanceState() {
    }

    @Override  // androidx.appcompat.view.menu.MenuPresenter
    public boolean onSubMenuSelected(SubMenuBuilder subMenuBuilder0) {
        if(!subMenuBuilder0.hasVisibleItems()) {
            return false;
        }
        new MenuDialogHelper(subMenuBuilder0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null);
        Callback menuPresenter$Callback0 = this.hx;
        if(menuPresenter$Callback0 != null) {
            menuPresenter$Callback0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(subMenuBuilder0);
        }
        return true;
    }

    public void restoreHierarchyState(Bundle bundle0) {
    }

    public void saveHierarchyState(Bundle bundle0) {
    }

    @Override  // androidx.appcompat.view.menu.MenuPresenter
    public void setCallback(Callback menuPresenter$Callback0) {
        this.hx = menuPresenter$Callback0;
    }

    public void setId(int v) {
    }

    @Override  // androidx.appcompat.view.menu.MenuPresenter
    public void updateMenuView(boolean z) {
    }
}

