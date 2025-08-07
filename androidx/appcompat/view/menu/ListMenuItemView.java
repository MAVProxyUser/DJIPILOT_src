package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.AbsListView.SelectionBoundsAdjuster;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.appcompat.R.id;
import androidx.appcompat.R.layout;
import androidx.core.view.ViewCompat;

public class ListMenuItemView extends LinearLayout implements AbsListView.SelectionBoundsAdjuster, ItemView {
    private LayoutInflater QQOOOOOOOOO;
    private static final String TAG;
    private MenuItemImpl hk;
    private int iA;
    private Context iB;
    private boolean iC;
    private Drawable iD;
    private boolean iE;
    private int iF;
    private boolean ia;
    private RadioButton ir;
    private TextView iu;
    private ImageView iw;
    private ImageView ix;
    private LinearLayout iy;
    private Drawable iz;
    private CheckBox mCheckBox;
    private ImageView mIconView;
    private TextView mTitleView;

    public ListMenuItemView(Context context0, AttributeSet attributeSet0) {
    }

    public ListMenuItemView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Ooooooooooo() {
        this.mCheckBox = (CheckBox)this.getInflater().inflate(layout.abc_list_menu_item_checkbox, this, false);
        this.Wwwwwwwwwwwwwwwwwwwwww(this.mCheckBox);
    }

    private void Ss() {
    }

    private void Sss() {
    }

    private void Wwwwwwwwwwwwwwwwwwwwww(View view0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v) {
    }

    @Override  // android.widget.AbsListView$SelectionBoundsAdjuster
    public void adjustListItemSelectionBounds(Rect rect0) {
    }

    private LayoutInflater getInflater() {
    }

    @Override  // androidx.appcompat.view.menu.MenuView$ItemView
    public MenuItemImpl getItemData() {
    }

    @Override  // androidx.appcompat.view.menu.MenuView$ItemView
    public void initialize(MenuItemImpl menuItemImpl0, int v) {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        ViewCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, this.iz);
        this.mTitleView = (TextView)this.findViewById(id.title);
        int v = this.iA;
        if(v != -1) {
            this.mTitleView.setTextAppearance(this.iB, v);
        }
        this.iu = (TextView)this.findViewById(id.shortcut);
        this.iw = (ImageView)this.findViewById(id.submenuarrow);
        ImageView imageView0 = this.iw;
        if(imageView0 != null) {
            imageView0.setImageDrawable(this.iD);
        }
        this.ix = (ImageView)this.findViewById(id.group_divider);
        this.iy = (LinearLayout)this.findViewById(id.content);
    }

    @Override  // android.widget.LinearLayout
    protected void onMeasure(int v, int v1) {
    }

    @Override  // androidx.appcompat.view.menu.MenuView$ItemView
    public boolean prefersCondensedTitle() {
    }

    @Override  // androidx.appcompat.view.menu.MenuView$ItemView
    public void setCheckable(boolean z) {
    }

    @Override  // androidx.appcompat.view.menu.MenuView$ItemView
    public void setChecked(boolean z) {
        RadioButton radioButton0;
        if(this.hk.Ooo()) {
            if(this.ir == null) {
                this.Ss();
            }
            radioButton0 = this.ir;
        }
        else {
            if(this.mCheckBox == null) {
                this.Ooooooooooo();
            }
            radioButton0 = this.mCheckBox;
        }
        radioButton0.setChecked(z);
    }

    public void setForceShowIcon(boolean z) {
        this.ia = z;
        this.iC = z;
    }

    public void setGroupDividerEnabled(boolean z) {
    }

    @Override  // androidx.appcompat.view.menu.MenuView$ItemView
    public void setIcon(Drawable drawable0) {
        int v = (this.hk.shouldShowIcon()) || (this.ia) ? 1 : 0;
        if(v == 0 && !this.iC) {
            return;
        }
        if(this.mIconView == null && drawable0 == null && !this.iC) {
            return;
        }
        if(this.mIconView == null) {
            this.Sss();
        }
        if(drawable0 == null && !this.iC) {
            this.mIconView.setVisibility(8);
            return;
        }
        ImageView imageView0 = this.mIconView;
        if(v == 0) {
            drawable0 = null;
        }
        imageView0.setImageDrawable(drawable0);
        if(this.mIconView.getVisibility() != 0) {
            this.mIconView.setVisibility(0);
        }
    }

    @Override  // androidx.appcompat.view.menu.MenuView$ItemView
    public void setShortcut(boolean z, char c) {
    }

    private void setSubMenuArrowVisible(boolean z) {
    }

    @Override  // androidx.appcompat.view.menu.MenuView$ItemView
    public void setTitle(CharSequence charSequence0) {
    }

    @Override  // androidx.appcompat.view.menu.MenuView$ItemView
    public boolean showsIcon() {
    }
}

