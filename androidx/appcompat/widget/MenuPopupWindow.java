package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import androidx.appcompat.view.menu.ListMenuItemView;
import androidx.appcompat.view.menu.MenuAdapter;
import androidx.appcompat.view.menu.MenuBuilder;
import java.lang.reflect.Method;

public class MenuPopupWindow extends ListPopupWindow implements MenuItemHoverListener {
    public static class MenuDropDownListView extends DropDownListView {
        private MenuItemHoverListener pN;
        final int pO;
        final int pP;
        private MenuItem pQ;

        public MenuDropDownListView(Context context0, boolean z) {
        }

        public void R() {
        }

        @Override  // androidx.appcompat.widget.DropDownListView
        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, boolean z) {
            return super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, z);
        }

        @Override  // androidx.appcompat.widget.DropDownListView
        public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, int v2, int v3, int v4) {
        }

        @Override  // androidx.appcompat.widget.DropDownListView
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MotionEvent motionEvent0, int v) {
        }

        @Override  // androidx.appcompat.widget.DropDownListView
        public boolean hasFocus() {
        }

        @Override  // androidx.appcompat.widget.DropDownListView
        public boolean hasWindowFocus() {
        }

        @Override  // androidx.appcompat.widget.DropDownListView
        public boolean isFocused() {
        }

        @Override  // androidx.appcompat.widget.DropDownListView
        public boolean isInTouchMode() {
            return super.isInTouchMode();
        }

        @Override  // androidx.appcompat.widget.DropDownListView
        public boolean onHoverEvent(MotionEvent motionEvent0) {
        }

        @Override  // android.widget.ListView
        public boolean onKeyDown(int v, KeyEvent keyEvent0) {
            ListMenuItemView listMenuItemView0 = (ListMenuItemView)this.getSelectedView();
            if(listMenuItemView0 != null && v == this.pO) {
                if((listMenuItemView0.isEnabled()) && (listMenuItemView0.getItemData().hasSubMenu())) {
                    this.performItemClick(listMenuItemView0, this.getSelectedItemPosition(), this.getSelectedItemId());
                }
                return true;
            }
            if(listMenuItemView0 != null && v == this.pP) {
                this.setSelection(-1);
                ((MenuAdapter)this.getAdapter()).Ooooooo().close(false);
                return true;
            }
            return super.onKeyDown(v, keyEvent0);
        }

        @Override  // androidx.appcompat.widget.DropDownListView
        public boolean onTouchEvent(MotionEvent motionEvent0) {
        }

        public void setHoverListener(MenuItemHoverListener menuItemHoverListener0) {
            this.pN = menuItemHoverListener0;
        }

        @Override  // androidx.appcompat.widget.DropDownListView
        public void setSelector(Drawable drawable0) {
        }
    }

    private static final String TAG;
    private static Method pM;
    private MenuItemHoverListener pN;

    static {
    }

    public MenuPopupWindow(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    @Override  // androidx.appcompat.widget.MenuItemHoverListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuBuilder menuBuilder0, MenuItem menuItem0) {
    }

    @Override  // androidx.appcompat.widget.ListPopupWindow
    DropDownListView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, boolean z) {
    }

    @Override  // androidx.appcompat.widget.MenuItemHoverListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuBuilder menuBuilder0, MenuItem menuItem0) {
    }

    public void setEnterTransition(Object object0) {
    }

    public void setExitTransition(Object object0) {
    }

    public void setHoverListener(MenuItemHoverListener menuItemHoverListener0) {
    }

    public void setTouchModal(boolean z) {
    }
}

