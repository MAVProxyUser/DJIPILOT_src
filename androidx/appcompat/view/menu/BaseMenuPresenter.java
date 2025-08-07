package androidx.appcompat.view.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

public abstract class BaseMenuPresenter implements MenuPresenter {
    protected LayoutInflater QQOOOOOOOOO;
    public MenuBuilder dD;
    public MenuView hA;
    protected Context hv;
    protected LayoutInflater hw;
    private Callback hx;
    private int hy;
    private int hz;
    protected Context mContext;
    private int mId;

    public BaseMenuPresenter(Context context0, int v, int v1) {
    }

    public Callback Sssssssss() {
    }

    public ItemView Wwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0) {
        return (ItemView)this.hw.inflate(this.hz, viewGroup0, false);
    }

    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, int v) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v) {
    }

    public View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuItemImpl menuItemImpl0, View view0, ViewGroup viewGroup0) {
    }

    public abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuItemImpl arg1, ItemView arg2);

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, MenuItemImpl menuItemImpl0) {
    }

    @Override  // androidx.appcompat.view.menu.MenuPresenter
    public boolean collapseItemActionView(MenuBuilder menuBuilder0, MenuItemImpl menuItemImpl0) {
    }

    @Override  // androidx.appcompat.view.menu.MenuPresenter
    public boolean expandItemActionView(MenuBuilder menuBuilder0, MenuItemImpl menuItemImpl0) {
        return false;
    }

    @Override  // androidx.appcompat.view.menu.MenuPresenter
    public boolean flagActionItems() {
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

    @Override  // androidx.appcompat.view.menu.MenuPresenter
    public boolean onSubMenuSelected(SubMenuBuilder subMenuBuilder0) {
    }

    @Override  // androidx.appcompat.view.menu.MenuPresenter
    public void setCallback(Callback menuPresenter$Callback0) {
    }

    public void setId(int v) {
    }

    @Override  // androidx.appcompat.view.menu.MenuPresenter
    public void updateMenuView(boolean z) {
        ViewGroup viewGroup0 = (ViewGroup)this.hA;
        if(viewGroup0 == null) {
            return;
        }
        MenuBuilder menuBuilder0 = this.dD;
        int v = 0;
        if(menuBuilder0 != null) {
            menuBuilder0.flagActionItems();
            ArrayList arrayList0 = this.dD.getVisibleItems();
            int v1 = arrayList0.size();
            int v3 = 0;
            for(int v2 = 0; v2 < v1; ++v2) {
                MenuItemImpl menuItemImpl0 = (MenuItemImpl)arrayList0.get(v2);
                if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v3, menuItemImpl0)) {
                    View view0 = viewGroup0.getChildAt(v3);
                    MenuItemImpl menuItemImpl1 = (view0 instanceof ItemView) ? ((ItemView)view0).getItemData() : null;
                    View view1 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(menuItemImpl0, view0, viewGroup0);
                    if(menuItemImpl0 != menuItemImpl1) {
                        view1.setPressed(false);
                        view1.jumpDrawablesToCurrentState();
                    }
                    if(view1 != view0) {
                        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view1, v3);
                    }
                    ++v3;
                }
            }
            v = v3;
        }
        while(v < viewGroup0.getChildCount()) {
            if(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(viewGroup0, v)) {
                continue;
            }
            ++v;
        }
    }
}

