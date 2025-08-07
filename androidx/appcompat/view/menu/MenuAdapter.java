package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;

public class MenuAdapter extends BaseAdapter {
    private final LayoutInflater QQOOOOOOOOO;
    private final boolean hL;
    private final int hz;
    private int iL;
    MenuBuilder iN;
    private boolean ia;

    public MenuAdapter(MenuBuilder menuBuilder0, LayoutInflater layoutInflater0, boolean z, int v) {
        this.iL = -1;
        this.hL = z;
        this.QQOOOOOOOOO = layoutInflater0;
        this.iN = menuBuilder0;
        this.hz = v;
        this.Ooooooooo();
    }

    public MenuItemImpl Kkkkkkkkkk(int v) {
        ArrayList arrayList0 = this.hL ? this.iN.getNonActionItems() : this.iN.getVisibleItems();
        if(this.iL >= 0 && v >= this.iL) {
            ++v;
        }
        return (MenuItemImpl)arrayList0.get(v);
    }

    public MenuBuilder Ooooooo() {
    }

    public boolean Oooooooo() {
    }

    void Ooooooooo() {
        MenuItemImpl menuItemImpl0 = this.iN.getExpandedItem();
        if(menuItemImpl0 != null) {
            ArrayList arrayList0 = this.iN.getNonActionItems();
            int v = arrayList0.size();
            for(int v1 = 0; v1 < v; ++v1) {
                if(((MenuItemImpl)arrayList0.get(v1)) == menuItemImpl0) {
                    this.iL = v1;
                    return;
                }
            }
        }
        this.iL = -1;
    }

    @Override  // android.widget.Adapter
    public int getCount() {
        ArrayList arrayList0 = this.hL ? this.iN.getNonActionItems() : this.iN.getVisibleItems();
        return this.iL >= 0 ? arrayList0.size() - 1 : arrayList0.size();
    }

    @Override  // android.widget.Adapter
    public Object getItem(int v) {
    }

    @Override  // android.widget.Adapter
    public long getItemId(int v) {
        return (long)v;
    }

    @Override  // android.widget.Adapter
    public View getView(int v, View view0, ViewGroup viewGroup0) {
    }

    @Override  // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
    }

    public void setForceShowIcon(boolean z) {
    }
}

