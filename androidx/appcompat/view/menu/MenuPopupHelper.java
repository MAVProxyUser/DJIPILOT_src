package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.widget.ListView;
import android.widget.PopupWindow.OnDismissListener;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;

public class MenuPopupHelper implements MenuHelper {
    private final MenuBuilder dD;
    private final int hJ;
    private final int hK;
    private final boolean hL;
    private int hT;
    private View hU;
    private boolean ia;
    private Callback ib;
    private PopupWindow.OnDismissListener ie;
    private static final int jk;
    private MenuPopup jl;
    private final PopupWindow.OnDismissListener jm;
    private final Context mContext;

    public MenuPopupHelper(Context context0, MenuBuilder menuBuilder0) {
    }

    public MenuPopupHelper(Context context0, MenuBuilder menuBuilder0, View view0) {
    }

    public MenuPopupHelper(Context context0, MenuBuilder menuBuilder0, View view0, boolean z, int v) {
    }

    public MenuPopupHelper(Context context0, MenuBuilder menuBuilder0, View view0, boolean z, int v, int v1) {
        this.hT = 0x800003;
        this.jm = new PopupWindow.OnDismissListener() {
            final MenuPopupHelper jn;

            @Override  // android.widget.PopupWindow$OnDismissListener
            public void onDismiss() {
            }
        };
        this.mContext = context0;
        this.dD = menuBuilder0;
        this.hU = view0;
        this.hL = z;
        this.hJ = v;
        this.hK = v1;
    }

    private MenuPopup Lll() {
    }

    public boolean Llll() {
    }

    public MenuPopup Lllll() {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1) {
    }

    @Override  // androidx.appcompat.view.menu.MenuHelper
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callback menuPresenter$Callback0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, boolean z, boolean z1) {
        MenuPopup menuPopup0 = this.Lllll();
        menuPopup0.Wwwwwwwwwwwww(z1);
        if(z) {
            if((GravityCompat.getAbsoluteGravity(this.hT, ViewCompat.Kkkkkkkkkkkkkkkkkkkk(this.hU)) & 7) == 5) {
                v -= this.hU.getWidth();
            }
            menuPopup0.setHorizontalOffset(v);
            menuPopup0.setVerticalOffset(v1);
            int v2 = (int)(this.mContext.getResources().getDisplayMetrics().density * 48.0f / 2.0f);
            menuPopup0.setEpicenterBounds(new Rect(v - v2, v1 - v2, v + v2, v1 + v2));
        }
        menuPopup0.show();
    }

    @Override  // androidx.appcompat.view.menu.MenuHelper
    public void dismiss() {
        if(this.isShowing()) {
            this.jl.dismiss();
        }
    }

    public int getGravity() {
    }

    public ListView getListView() {
        return this.Lllll().getListView();
    }

    public boolean isShowing() {
    }

    protected void onDismiss() {
    }

    public void setAnchorView(View view0) {
    }

    public void setForceShowIcon(boolean z) {
        this.ia = z;
        MenuPopup menuPopup0 = this.jl;
        if(menuPopup0 != null) {
            menuPopup0.setForceShowIcon(z);
        }
    }

    public void setGravity(int v) {
        this.hT = v;
    }

    public void setOnDismissListener(PopupWindow.OnDismissListener popupWindow$OnDismissListener0) {
    }

    public void show() {
        if(this.Llll()) {
            return;
        }
        throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
    }
}

