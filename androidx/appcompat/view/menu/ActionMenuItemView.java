package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View.OnClickListener;
import android.view.View;
import androidx.appcompat.widget.ActionMenuView.ActionMenuChildView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.ForwardingListener;
import androidx.appcompat.widget.TooltipCompat;

public class ActionMenuItemView extends AppCompatTextView implements View.OnClickListener, ItemView, ActionMenuChildView {
    class ActionMenuItemForwardingListener extends ForwardingListener {
        final ActionMenuItemView hu;

        public ActionMenuItemForwardingListener(ActionMenuItemView actionMenuItemView0) {
        }

        @Override  // androidx.appcompat.widget.ForwardingListener
        public boolean Ssssssssss() {
        }

        @Override  // androidx.appcompat.widget.ForwardingListener
        public ShowableListMenu Sssssssssss() {
        }
    }

    public static abstract class PopupCallback {
        public abstract ShowableListMenu Sssssssssss();
    }

    private Drawable O0000000;
    private static final String TAG;
    MenuItemImpl hk;
    ItemInvoker hl;
    private ForwardingListener hm;
    PopupCallback hn;
    private boolean ho;
    private boolean hp;
    private int hq;
    private int hr;
    private static final int hs;
    private int ht;
    private CharSequence mTitle;

    public ActionMenuItemView(Context context0) {
    }

    public ActionMenuItemView(Context context0, AttributeSet attributeSet0) {
    }

    public ActionMenuItemView(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // androidx.appcompat.widget.ActionMenuView$ActionMenuChildView
    public boolean QQO() {
    }

    @Override  // androidx.appcompat.widget.ActionMenuView$ActionMenuChildView
    public boolean QQOO() {
    }

    private void QQOOO() {
        int v = 1;
        int v1 = TextUtils.isEmpty(this.mTitle) ^ 1;
        if(this.O0000000 != null && (!this.hk.Llllllll() || !this.ho && !this.hp)) {
            v = 0;
        }
        int v2 = v1 & v;
        CharSequence charSequence0 = null;
        this.setText((v2 == 0 ? null : this.mTitle));
        CharSequence charSequence1 = this.hk.getContentDescription();
        if(TextUtils.isEmpty(charSequence1)) {
            this.setContentDescription((v2 == 0 ? this.hk.getTitle() : null));
        }
        else {
            this.setContentDescription(charSequence1);
        }
        CharSequence charSequence2 = this.hk.getTooltipText();
        if(TextUtils.isEmpty(charSequence2)) {
            if(v2 == 0) {
                charSequence0 = this.hk.getTitle();
            }
            TooltipCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, charSequence0);
            return;
        }
        TooltipCompat.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, charSequence2);
    }

    private boolean QQOOOO() {
    }

    @Override  // androidx.appcompat.view.menu.MenuView$ItemView
    public MenuItemImpl getItemData() {
    }

    public boolean hasText() {
    }

    @Override  // androidx.appcompat.view.menu.MenuView$ItemView
    public void initialize(MenuItemImpl menuItemImpl0, int v) {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // android.widget.TextView
    public void onConfigurationChanged(Configuration configuration0) {
    }

    @Override  // androidx.appcompat.widget.AppCompatTextView
    public void onMeasure(int v, int v1) {
    }

    @Override  // android.widget.TextView
    public void onRestoreInstanceState(Parcelable parcelable0) {
    }

    @Override  // android.widget.TextView
    public boolean onTouchEvent(MotionEvent motionEvent0) {
    }

    @Override  // androidx.appcompat.view.menu.MenuView$ItemView
    public boolean prefersCondensedTitle() {
    }

    @Override  // androidx.appcompat.view.menu.MenuView$ItemView
    public void setCheckable(boolean z) {
    }

    @Override  // androidx.appcompat.view.menu.MenuView$ItemView
    public void setChecked(boolean z) {
    }

    public void setExpandedFormat(boolean z) {
    }

    @Override  // androidx.appcompat.view.menu.MenuView$ItemView
    public void setIcon(Drawable drawable0) {
    }

    public void setItemInvoker(ItemInvoker menuBuilder$ItemInvoker0) {
    }

    @Override  // android.widget.TextView
    public void setPadding(int v, int v1, int v2, int v3) {
        this.hr = v;
        super.setPadding(v, v1, v2, v3);
    }

    public void setPopupCallback(PopupCallback actionMenuItemView$PopupCallback0) {
    }

    @Override  // androidx.appcompat.view.menu.MenuView$ItemView
    public void setShortcut(boolean z, char c) {
    }

    @Override  // androidx.appcompat.view.menu.MenuView$ItemView
    public void setTitle(CharSequence charSequence0) {
    }

    @Override  // androidx.appcompat.view.menu.MenuView$ItemView
    public boolean showsIcon() {
    }
}

