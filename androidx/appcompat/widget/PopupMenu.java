package androidx.appcompat.widget;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View.OnTouchListener;
import android.view.View;
import android.widget.ListView;
import android.widget.PopupWindow.OnDismissListener;
import androidx.appcompat.view.menu.MenuBuilder.Callback;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPopupHelper;
import androidx.appcompat.view.menu.ShowableListMenu;

public class PopupMenu {
    public interface OnDismissListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PopupMenu arg1);
    }

    public interface OnMenuItemClickListener {
        boolean onMenuItemClick(MenuItem arg1);
    }

    private final MenuBuilder dD;
    private final Context mContext;
    private final View pR;
    final MenuPopupHelper pS;
    OnMenuItemClickListener pT;
    OnDismissListener pU;
    private View.OnTouchListener pV;

    public PopupMenu(Context context0, View view0) {
    }

    public PopupMenu(Context context0, View view0, int v) {
    }

    public PopupMenu(Context context0, View view0, int v, int v1, int v2) {
        this.mContext = context0;
        this.pR = view0;
        this.dD = new MenuBuilder(context0);
        androidx.appcompat.widget.PopupMenu.1 popupMenu$10 = new Callback() {
            final PopupMenu pW;

            @Override  // androidx.appcompat.view.menu.MenuBuilder$Callback
            public boolean onMenuItemSelected(MenuBuilder menuBuilder0, MenuItem menuItem0) {
            }

            @Override  // androidx.appcompat.view.menu.MenuBuilder$Callback
            public void onMenuModeChange(MenuBuilder menuBuilder0) {
            }
        };
        this.dD.setCallback(popupMenu$10);
        this.pS = new MenuPopupHelper(context0, this.dD, view0, false, v1, v2);
        this.pS.setGravity(v);
        androidx.appcompat.widget.PopupMenu.2 popupMenu$20 = new PopupWindow.OnDismissListener() {
            final PopupMenu pW;

            @Override  // android.widget.PopupWindow$OnDismissListener
            public void onDismiss() {
            }
        };
        this.pS.setOnDismissListener(popupMenu$20);
    }

    ListView S() {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnDismissListener popupMenu$OnDismissListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMenuItemClickListener popupMenu$OnMenuItemClickListener0) {
        this.pT = popupMenu$OnMenuItemClickListener0;
    }

    public void dismiss() {
    }

    public View.OnTouchListener getDragToOpenListener() {

        class androidx.appcompat.widget.PopupMenu.3 extends ForwardingListener {
            final PopupMenu pW;

            androidx.appcompat.widget.PopupMenu.3(PopupMenu popupMenu0, View view0) {
            }

            @Override  // androidx.appcompat.widget.ForwardingListener
            protected boolean Ssssssssss() {
                this.pW.show();
                return true;
            }

            @Override  // androidx.appcompat.widget.ForwardingListener
            public ShowableListMenu Sssssssssss() {
            }

            @Override  // androidx.appcompat.widget.ForwardingListener
            protected boolean Xxxxxxx() {
            }
        }

    }

    public int getGravity() {
    }

    public Menu getMenu() {
    }

    public MenuInflater getMenuInflater() {
    }

    public void inflate(int v) {
    }

    public void setGravity(int v) {
    }

    public void show() {
    }
}

