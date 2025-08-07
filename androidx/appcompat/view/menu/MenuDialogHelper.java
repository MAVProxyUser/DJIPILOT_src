package androidx.appcompat.view.menu;

import android.content.DialogInterface.OnClickListener;
import android.content.DialogInterface.OnDismissListener;
import android.content.DialogInterface.OnKeyListener;
import android.content.DialogInterface;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowManager.LayoutParams;
import androidx.appcompat.R.layout;
import androidx.appcompat.app.AlertDialog.Builder;
import androidx.appcompat.app.AlertDialog;

class MenuDialogHelper implements DialogInterface.OnClickListener, DialogInterface.OnDismissListener, DialogInterface.OnKeyListener, Callback {
    private MenuBuilder dD;
    private AlertDialog iO;
    ListMenuPresenter iP;
    private Callback ib;

    public MenuDialogHelper(MenuBuilder menuBuilder0) {
        this.dD = menuBuilder0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callback menuPresenter$Callback0) {
    }

    @Override  // androidx.appcompat.view.menu.MenuPresenter$Callback
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuBuilder menuBuilder0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IBinder iBinder0) {
        MenuBuilder menuBuilder0 = this.dD;
        Builder alertDialog$Builder0 = new Builder(menuBuilder0.getContext());
        this.iP = new ListMenuPresenter(alertDialog$Builder0.getContext(), layout.abc_list_menu_item_layout);
        this.iP.setCallback(this);
        this.dD.addMenuPresenter(this.iP);
        alertDialog$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iP.getAdapter(), this);
        View view0 = menuBuilder0.getHeaderView();
        if(view0 == null) {
            alertDialog$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(menuBuilder0.getHeaderIcon()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(menuBuilder0.getHeaderTitle());
        }
        else {
            alertDialog$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0);
        }
        alertDialog$Builder0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        this.iO = alertDialog$Builder0.Kkkkkkkkkkkkkkkkkkkkkkkkkk();
        this.iO.setOnDismissListener(this);
        WindowManager.LayoutParams windowManager$LayoutParams0 = this.iO.getWindow().getAttributes();
        windowManager$LayoutParams0.type = 1003;
        if(iBinder0 != null) {
            windowManager$LayoutParams0.token = iBinder0;
        }
        windowManager$LayoutParams0.flags |= 0x20000;
        this.iO.show();
    }

    public void dismiss() {
    }

    @Override  // android.content.DialogInterface$OnClickListener
    public void onClick(DialogInterface dialogInterface0, int v) {
    }

    @Override  // androidx.appcompat.view.menu.MenuPresenter$Callback
    public void onCloseMenu(MenuBuilder menuBuilder0, boolean z) {
    }

    @Override  // android.content.DialogInterface$OnDismissListener
    public void onDismiss(DialogInterface dialogInterface0) {
    }

    @Override  // android.content.DialogInterface$OnKeyListener
    public boolean onKey(DialogInterface dialogInterface0, int v, KeyEvent keyEvent0) {
    }
}

