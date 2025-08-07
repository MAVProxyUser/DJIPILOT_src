package androidx.appcompat.view.menu;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.AdapterView;
import android.widget.ListView;

public final class ExpandedMenuView extends ListView implements AdapterView.OnItemClickListener, ItemInvoker, MenuView {
    private MenuBuilder dD;
    private static final int[] io;
    private int iq;

    static {
    }

    public ExpandedMenuView(Context context0, AttributeSet attributeSet0) {
    }

    public ExpandedMenuView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // androidx.appcompat.view.menu.MenuBuilder$ItemInvoker
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuItemImpl menuItemImpl0) {
    }

    @Override  // androidx.appcompat.view.menu.MenuView
    public int getWindowAnimations() {
    }

    @Override  // androidx.appcompat.view.menu.MenuView
    public void initialize(MenuBuilder menuBuilder0) {
    }

    @Override  // android.widget.ListView
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.setChildrenDrawingCacheEnabled(false);
    }

    @Override  // android.widget.AdapterView$OnItemClickListener
    public void onItemClick(AdapterView adapterView0, View view0, int v, long v1) {
    }
}

