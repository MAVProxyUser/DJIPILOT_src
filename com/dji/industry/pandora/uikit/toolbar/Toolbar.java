package com.dji.industry.pandora.uikit.toolbar;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode.Callback;
import android.view.ActionMode;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem.OnMenuItemClickListener;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout.LayoutParams;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.dji.industry.pandora.R.dimen;
import com.dji.industry.pandora.R.id;
import com.dji.industry.pandora.R.layout;
import com.dji.industry.pandora.uikit.menu.ActionMenu;
import com.dji.industry.pandora.uikit.menu.ActionMenuItem;
import java.util.HashMap;
import java.util.Map;

public class Toolbar extends FrameLayout implements ActionModeDelegate {
    public interface OnPrepareOptionsMenuListener {
        void onPrepareOptionsMenu(Menu arg1);
    }

    private MenuInflater Xxxxxxx;
    private ActionMenu ceS;
    private Map ceV;
    private LinearLayout cmT;
    private ViewGroup cmU;
    private FrameLayout cmV;
    private TextView cmW;
    private MenuItem.OnMenuItemClickListener cmX;
    private OnPrepareOptionsMenuListener cmY;
    private ActionMenuItem cmZ;
    private ActionMode.Callback cna;
    private ActionMode cnb;
    private int cnc;
    private ImageView mBackBtn;
    private TextView mTitleView;

    public Toolbar(Context context0) {
    }

    public Toolbar(Context context0, AttributeSet attributeSet0) {
    }

    public Toolbar(Context context0, AttributeSet attributeSet0, int v) {
    }

    public Toolbar(Context context0, AttributeSet attributeSet0, int v, int v1) {
        super(context0, attributeSet0, v, v1);
        this.ceV = new HashMap();
        this.OO000000000(context0);
    }

    private void E(View view0) {
    }

    private void OO000000000(Context context0) {
    }

    private void Qn() {
    }

    @Override  // com.dji.industry.pandora.uikit.toolbar.ActionModeDelegate
    public void SN() {
        this.cmU.setVisibility(0);
        this.cmV.setVisibility(8);
        ActionMode.Callback actionMode$Callback0 = this.cna;
        if(actionMode$Callback0 != null) {
            actionMode$Callback0.onDestroyActionMode(this.cnb);
            this.cnb = null;
        }
    }

    private void SO() {
        ActionMode.Callback actionMode$Callback0 = this.cna;
        if(actionMode$Callback0 != null) {
            if(!actionMode$Callback0.onCreateActionMode(this.cnb, this.cnb.getMenu())) {
                return;
            }
            LinearLayout linearLayout0 = (LinearLayout)this.findViewById(id.action_mode_left_menu_item_container);
            LinearLayout linearLayout1 = (LinearLayout)this.findViewById(id.action_mode_right_menu_item_container);
            linearLayout0.removeAllViews();
            linearLayout1.removeAllViews();
            this.cmW.setText("");
            this.cna.onPrepareActionMode(this.cnb, this.cnb.getMenu());
            for(int v = 0; true; ++v) {
                int v1 = 8;
                if(v >= this.cnb.getMenu().size()) {
                    break;
                }
                MenuItem menuItem0 = this.cnb.getMenu().getItem(v);
                if(menuItem0.getTitle() != null) {
                    TextView textView0 = (TextView)LayoutInflater.from(this.getContext()).inflate(layout.action_menu_text_item, null);
                    textView0.setText(menuItem0.getTitle());
                    textView0.setClickable(true);
                    textView0.setEnabled(menuItem0.isEnabled());
                    if(menuItem0.isVisible()) {
                        v1 = 0;
                    }
                    textView0.setVisibility(v1);
                    textView0.setOnClickListener(new -..Lambda.Toolbar.TZ8Eo3UjC3yDauqJqlTB-sMSgLw(this, menuItem0));
                    LinearLayout.LayoutParams linearLayout$LayoutParams0 = new LinearLayout.LayoutParams(-2, this.getResources().getDimensionPixelSize(dimen.toolbar_menu_size));
                    linearLayout$LayoutParams0.gravity = 16;
                    if(v == 0) {
                        linearLayout$LayoutParams0.leftMargin = this.getResources().getDimensionPixelSize(dimen.toolbar_menu_margin);
                        linearLayout0.addView(textView0, linearLayout$LayoutParams0);
                    }
                    else {
                        linearLayout$LayoutParams0.rightMargin = this.getResources().getDimensionPixelSize(dimen.toolbar_menu_margin);
                        linearLayout1.addView(textView0, linearLayout$LayoutParams0);
                    }
                }
            }
            this.cmU.setVisibility(8);
            this.cmV.setVisibility(0);
        }
    }

    public View Wwwwwwwwwwwwwwwwwww(MenuItem menuItem0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuItem menuItem0, View view0) {
        MenuItem.OnMenuItemClickListener menuItem$OnMenuItemClickListener0 = this.cmX;
        if(menuItem$OnMenuItemClickListener0 != null) {
            menuItem$OnMenuItemClickListener0.onMenuItemClick(menuItem0);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuItem menuItem0, View view0) {
        MenuItem.OnMenuItemClickListener menuItem$OnMenuItemClickListener0 = this.cmX;
        if(menuItem$OnMenuItemClickListener0 != null) {
            menuItem$OnMenuItemClickListener0.onMenuItemClick(menuItem0);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuItem menuItem0, View view0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PopupWindow popupWindow0, int v) {
    }

    private MenuInflater getMenuInflater() {
        if(this.Xxxxxxx == null) {
            this.Xxxxxxx = new MenuInflater(this.getContext());
        }
        return this.Xxxxxxx;
    }

    public TextView getTitleView() {
    }

    private void iH(int v) {
    }

    public void invalidateOptionsMenu() {
    }

    public static void lambda$Fuh6pY3zxCbLD-IPANGpUyBYx0A(Toolbar toolbar0, MenuItem menuItem0, View view0) {
    }

    public static void lambda$TZ8Eo3UjC3yDauqJqlTB-sMSgLw(Toolbar toolbar0, MenuItem menuItem0, View view0) {
    }

    public static void lambda$Uq3NCona6ORcNcLV5PYa_uPHGI8(Toolbar toolbar0, MenuItem menuItem0, View view0) {
        toolbar0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(menuItem0, view0);
    }

    public static void lambda$plmQLMCTXybE_AXC9w0rSJnulwo(Toolbar toolbar0, View view0) {
    }

    @Override  // com.dji.industry.pandora.uikit.toolbar.ActionModeDelegate
    public void setActionModeTitle(CharSequence charSequence0) {
    }

    public void setBackIconDrawable(Drawable drawable0) {
    }

    public void setBackIconResource(int v) {
    }

    public void setMenuRes(int v) {
    }

    public void setOnMenuItemListener(MenuItem.OnMenuItemClickListener menuItem$OnMenuItemClickListener0) {
    }

    public void setOnPrepareOptionsMenuListener(OnPrepareOptionsMenuListener toolbar$OnPrepareOptionsMenuListener0) {
    }

    public void setTitle(int v) {
    }

    public void setTitle(String s) {
    }

    @Override  // android.view.View
    public ActionMode startActionMode(ActionMode.Callback actionMode$Callback0) {
        ActionMode actionMode0 = this.cnb;
        if(actionMode0 != null) {
            return actionMode0;
        }
        this.cnb = new ActionModeImpl(this.getContext(), this);
        this.cna = actionMode$Callback0;
        this.SO();
        return this.cnb;
    }
}

