package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.accessibility.AccessibilityEvent;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.MenuBuilder.ItemInvoker;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuPresenter.Callback;
import androidx.appcompat.view.menu.MenuView;

public class ActionMenuView extends LinearLayoutCompat implements ItemInvoker, MenuView {
    public interface ActionMenuChildView {
        boolean QQO();

        boolean QQOO();
    }

    static class ActionMenuPresenterCallback implements Callback {
        @Override  // androidx.appcompat.view.menu.MenuPresenter$Callback
        public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuBuilder menuBuilder0) {
        }

        @Override  // androidx.appcompat.view.menu.MenuPresenter$Callback
        public void onCloseMenu(MenuBuilder menuBuilder0, boolean z) {
        }
    }

    public static class LayoutParams extends androidx.appcompat.widget.LinearLayoutCompat.LayoutParams {
        boolean expanded;
        public boolean li;
        public int lj;
        public int lk;
        public boolean ll;
        public boolean lm;

        public LayoutParams(int v, int v1) {
        }

        LayoutParams(int v, int v1, boolean z) {
        }

        public LayoutParams(Context context0, AttributeSet attributeSet0) {
        }

        public LayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        }

        public LayoutParams(LayoutParams actionMenuView$LayoutParams0) {
        }
    }

    class MenuBuilderCallback implements androidx.appcompat.view.menu.MenuBuilder.Callback {
        final ActionMenuView ln;

        MenuBuilderCallback(ActionMenuView actionMenuView0) {
        }

        @Override  // androidx.appcompat.view.menu.MenuBuilder$Callback
        public boolean onMenuItemSelected(MenuBuilder menuBuilder0, MenuItem menuItem0) {
        }

        @Override  // androidx.appcompat.view.menu.MenuBuilder$Callback
        public void onMenuModeChange(MenuBuilder menuBuilder0) {
        }
    }

    public interface OnMenuItemClickListener {
        boolean onMenuItemClick(MenuItem arg1);
    }

    private static final String TAG;
    private MenuBuilder dD;
    private boolean kD;
    private int kM;
    static final int lb;
    static final int lc;
    private ActionMenuPresenter ld;
    private boolean le;
    private int lf;
    private int lg;
    OnMenuItemClickListener lh;
    private Callback mActionMenuPresenterCallback;
    androidx.appcompat.view.menu.MenuBuilder.Callback mMenuBuilderCallback;
    private Context mPopupContext;
    private int mPopupTheme;

    public ActionMenuView(Context context0) {
    }

    public ActionMenuView(Context context0, AttributeSet attributeSet0) {
    }

    protected boolean Kkkkk(int v) {
    }

    public boolean Uuuuuuuuuuuu() {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1) {
        int v37;
        int v35;
        int v32;
        int v31;
        int v30;
        int v29;
        int v21;
        int v2 = View.MeasureSpec.getMode(v1);
        int v3 = View.MeasureSpec.getSize(v);
        int v4 = View.MeasureSpec.getSize(v1);
        int v5 = this.getPaddingLeft() + this.getPaddingRight();
        int v6 = this.getPaddingTop() + this.getPaddingBottom();
        int v7 = ActionMenuView.getChildMeasureSpec(v1, v6, -2);
        int v8 = v3 - v5;
        int v9 = this.kM;
        int v10 = v8 / v9;
        if(v10 == 0) {
            this.setMeasuredDimension(v8, 0);
            return;
        }
        int v11 = v9 + v8 % v9 / v10;
        int v12 = this.getChildCount();
        int v13 = v10;
        int v14 = 0;
        int v15 = 0;
        int v16 = 0;
        int v17 = 0;
        int v18 = 0;
        int v19 = 0;
        long v20 = 0L;
        while(v14 < v12) {
            View view0 = this.getChildAt(v14);
            if(view0.getVisibility() != 8) {
                if((view0 instanceof ActionMenuItemView)) {
                    v21 = v17 + 1;
                    view0.setPadding(this.lg, 0, this.lg, 0);
                }
                else {
                    v21 = v17 + 1;
                }
                LayoutParams actionMenuView$LayoutParams0 = (LayoutParams)view0.getLayoutParams();
                actionMenuView$LayoutParams0.expanded = false;
                actionMenuView$LayoutParams0.lk = 0;
                actionMenuView$LayoutParams0.lj = 0;
                actionMenuView$LayoutParams0.ll = false;
                actionMenuView$LayoutParams0.leftMargin = 0;
                actionMenuView$LayoutParams0.rightMargin = 0;
                actionMenuView$LayoutParams0.lm = ((view0 instanceof ActionMenuItemView)) && (((ActionMenuItemView)view0).hasText());
                int v22 = ActionMenuView.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, v11, (actionMenuView$LayoutParams0.li ? 1 : v13), v7, v6);
                int v23 = Math.max(v18, v22);
                if(actionMenuView$LayoutParams0.ll) {
                    ++v19;
                }
                if(actionMenuView$LayoutParams0.li) {
                    v16 = 1;
                }
                v13 -= v22;
                v15 = Math.max(v15, view0.getMeasuredHeight());
                if(v22 == 1) {
                    v20 |= (long)(1 << v14);
                    v15 = v15;
                }
                v18 = v23;
                v17 = v21;
            }
            ++v14;
            v4 = v4;
        }
        int v24 = 0;
        while(v19 > 0 && v13 > 0) {
            int v25 = 0x7FFFFFFF;
            int v26 = 0;
            int v27 = 0;
            long v28 = 0L;
            while(v26 < v12) {
                LayoutParams actionMenuView$LayoutParams1 = (LayoutParams)this.getChildAt(v26).getLayoutParams();
                if(actionMenuView$LayoutParams1.ll) {
                    if(actionMenuView$LayoutParams1.lj < v25) {
                        v25 = actionMenuView$LayoutParams1.lj;
                        v28 = 1L << v26;
                        v27 = 1;
                    }
                    else if(actionMenuView$LayoutParams1.lj == v25) {
                        v28 |= 1L << v26;
                        ++v27;
                    }
                }
                ++v26;
                v15 = v15;
                v24 = v24;
            }
            v29 = v24;
            v30 = v15;
            v20 |= v28;
            if(v27 > v13) {
                v31 = v2;
                v32 = v8;
                goto label_112;
            }
            int v33 = v25 + 1;
            int v34 = 0;
            while(v34 < v12) {
                View view1 = this.getChildAt(v34);
                LayoutParams actionMenuView$LayoutParams2 = (LayoutParams)view1.getLayoutParams();
                if((v28 & ((long)(1 << v34))) == 0L) {
                    if(actionMenuView$LayoutParams2.lj == v33) {
                        v20 |= (long)(1 << v34);
                    }
                    v35 = v33;
                }
                else {
                    if(v16 != 0 && v17 == 2 && (actionMenuView$LayoutParams2.lm) && v13 == 1) {
                        v35 = v33;
                        view1.setPadding(this.lg + v11, 0, this.lg, 0);
                    }
                    else {
                        v35 = v33;
                    }
                    ++actionMenuView$LayoutParams2.lj;
                    actionMenuView$LayoutParams2.expanded = true;
                    --v13;
                }
                ++v34;
                v2 = v2;
                v33 = v35;
                v8 = v8;
            }
            v15 = v30;
            v24 = 1;
        }
        v31 = v2;
        v32 = v8;
        v29 = v24;
        v30 = v15;
    label_112:
        int v36 = v16 != 0 || v17 != 1 ? 0 : 1;
        if(v13 > 0 && v20 != 0L && (v13 < v17 - 1 || v36 != 0 || v18 > 1)) {
            float f = (float)Long.bitCount(v20);
            if(v36 == 0) {
                v37 = 0;
                if(Long.compare(v20 & 1L, 0L) != 0 && !((LayoutParams)this.getChildAt(0).getLayoutParams()).lm) {
                    f -= 0.5f;
                }
                if((v20 & ((long)(1 << v12 - 1))) != 0L && !((LayoutParams)this.getChildAt(v12 - 1).getLayoutParams()).lm) {
                    f -= 0.5f;
                }
            }
            else {
                v37 = 0;
            }
            int v38 = f > 0.0f ? ((int)(((float)(v13 * v11)) / f)) : 0;
            for(int v39 = 0; v39 < v12; ++v39) {
                if((v20 & ((long)(1 << v39))) != 0L) {
                    View view2 = this.getChildAt(v39);
                    LayoutParams actionMenuView$LayoutParams3 = (LayoutParams)view2.getLayoutParams();
                    if((view2 instanceof ActionMenuItemView)) {
                        actionMenuView$LayoutParams3.lk = v38;
                        actionMenuView$LayoutParams3.expanded = true;
                        if(v39 == 0 && !actionMenuView$LayoutParams3.lm) {
                            actionMenuView$LayoutParams3.leftMargin = -v38 / 2;
                        }
                        v29 = 1;
                    }
                    else if(actionMenuView$LayoutParams3.li) {
                        actionMenuView$LayoutParams3.lk = v38;
                        actionMenuView$LayoutParams3.expanded = true;
                        actionMenuView$LayoutParams3.rightMargin = -v38 / 2;
                        v29 = 1;
                    }
                    else {
                        if(v39 != 0) {
                            actionMenuView$LayoutParams3.leftMargin = v38 / 2;
                        }
                        if(v39 != v12 - 1) {
                            actionMenuView$LayoutParams3.rightMargin = v38 / 2;
                        }
                    }
                }
            }
        }
        else {
            v37 = 0;
        }
        if(v29 != 0) {
            while(v37 < v12) {
                View view3 = this.getChildAt(v37);
                LayoutParams actionMenuView$LayoutParams4 = (LayoutParams)view3.getLayoutParams();
                if(actionMenuView$LayoutParams4.expanded) {
                    view3.measure(View.MeasureSpec.makeMeasureSpec(actionMenuView$LayoutParams4.lj * v11 + actionMenuView$LayoutParams4.lk, 0x40000000), v7);
                }
                ++v37;
            }
        }
        this.setMeasuredDimension(v32, (v31 == 0x40000000 ? v4 : v30));
    }

    public LayoutParams Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AttributeSet attributeSet0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, int v, int v1, int v2, int v3) {
    }

    protected LayoutParams Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
    }

    @Override  // androidx.appcompat.view.menu.MenuBuilder$ItemInvoker
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MenuItemImpl menuItemImpl0) {
    }

    public MenuBuilder Xxxx() {
    }

    public LayoutParams Xxxxx() {
    }

    protected LayoutParams Xxxxxx() {
    }

    @Override  // androidx.appcompat.widget.LinearLayoutCompat
    protected boolean checkLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
    }

    public void dismissPopupMenus() {
    }

    @Override  // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent0) {
    }

    @Override  // androidx.appcompat.widget.LinearLayoutCompat
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
    }

    @Override  // androidx.appcompat.widget.LinearLayoutCompat
    protected androidx.appcompat.widget.LinearLayoutCompat.LayoutParams generateDefaultLayoutParams() {
    }

    @Override  // androidx.appcompat.widget.LinearLayoutCompat
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
    }

    @Override  // androidx.appcompat.widget.LinearLayoutCompat
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(viewGroup$LayoutParams0);
    }

    @Override  // androidx.appcompat.widget.LinearLayoutCompat
    public androidx.appcompat.widget.LinearLayoutCompat.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
    }

    @Override  // androidx.appcompat.widget.LinearLayoutCompat
    protected androidx.appcompat.widget.LinearLayoutCompat.LayoutParams generateLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
    }

    public Menu getMenu() {
    }

    public Drawable getOverflowIcon() {
    }

    public int getPopupTheme() {
    }

    @Override  // androidx.appcompat.view.menu.MenuView
    public int getWindowAnimations() {
    }

    public boolean hideOverflowMenu() {
        return this.ld != null && (this.ld.hideOverflowMenu());
    }

    @Override  // androidx.appcompat.view.menu.MenuView
    public void initialize(MenuBuilder menuBuilder0) {
    }

    public boolean isOverflowMenuShowPending() {
    }

    public boolean isOverflowMenuShowing() {
    }

    @Override  // android.view.View
    public void onConfigurationChanged(Configuration configuration0) {
    }

    @Override  // android.view.ViewGroup
    public void onDetachedFromWindow() {
    }

    @Override  // androidx.appcompat.widget.LinearLayoutCompat
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
        int v24;
        int v23;
        int v16;
        int v15;
        if(!this.le) {
            super.onLayout(z, v, v1, v2, v3);
            return;
        }
        int v4 = this.getChildCount();
        int v5 = (v3 - v1) / 2;
        int v6 = this.getDividerWidth();
        int v7 = v2 - v;
        int v8 = v7 - this.getPaddingRight() - this.getPaddingLeft();
        boolean z1 = ViewUtils.isLayoutRtl(this);
        int v9 = v8;
        int v11 = 0;
        int v12 = 0;
        for(int v10 = 0; v10 < v4; ++v10) {
            View view0 = this.getChildAt(v10);
            if(view0.getVisibility() != 8) {
                LayoutParams actionMenuView$LayoutParams0 = (LayoutParams)view0.getLayoutParams();
                if(actionMenuView$LayoutParams0.li) {
                    int v13 = view0.getMeasuredWidth();
                    if(this.Kkkkk(v10)) {
                        v13 += v6;
                    }
                    int v14 = view0.getMeasuredHeight();
                    if(z1) {
                        v15 = this.getPaddingLeft() + actionMenuView$LayoutParams0.leftMargin;
                        v16 = v15 + v13;
                    }
                    else {
                        v16 = this.getWidth() - this.getPaddingRight() - actionMenuView$LayoutParams0.rightMargin;
                        v15 = v16 - v13;
                    }
                    int v17 = v5 - v14 / 2;
                    view0.layout(v15, v17, v16, v14 + v17);
                    v9 -= v13;
                    v11 = 1;
                }
                else {
                    v9 -= view0.getMeasuredWidth() + actionMenuView$LayoutParams0.leftMargin + actionMenuView$LayoutParams0.rightMargin;
                    this.Kkkkk(v10);
                    ++v12;
                }
            }
        }
        if(v4 == 1 && v11 == 0) {
            View view1 = this.getChildAt(0);
            int v18 = view1.getMeasuredWidth();
            int v19 = view1.getMeasuredHeight();
            int v20 = v7 / 2 - v18 / 2;
            int v21 = v5 - v19 / 2;
            view1.layout(v20, v21, v18 + v20, v19 + v21);
            return;
        }
        int v22 = v12 - (v11 ^ 1);
        if(v22 > 0) {
            v23 = v9 / v22;
            v24 = 0;
        }
        else {
            v24 = 0;
            v23 = 0;
        }
        int v25 = Math.max(0, v23);
        if(z1) {
            int v26 = this.getWidth() - this.getPaddingRight();
            while(v24 < v4) {
                View view2 = this.getChildAt(v24);
                LayoutParams actionMenuView$LayoutParams1 = (LayoutParams)view2.getLayoutParams();
                if(view2.getVisibility() != 8 && !actionMenuView$LayoutParams1.li) {
                    int v27 = v26 - actionMenuView$LayoutParams1.rightMargin;
                    int v28 = view2.getMeasuredWidth();
                    int v29 = view2.getMeasuredHeight();
                    int v30 = v5 - v29 / 2;
                    view2.layout(v27 - v28, v30, v27, v29 + v30);
                    v26 = v27 - (v28 + actionMenuView$LayoutParams1.leftMargin + v25);
                }
                ++v24;
            }
        }
        else {
            int v31 = this.getPaddingLeft();
            while(v24 < v4) {
                View view3 = this.getChildAt(v24);
                LayoutParams actionMenuView$LayoutParams2 = (LayoutParams)view3.getLayoutParams();
                if(view3.getVisibility() != 8 && !actionMenuView$LayoutParams2.li) {
                    int v32 = v31 + actionMenuView$LayoutParams2.leftMargin;
                    int v33 = view3.getMeasuredWidth();
                    int v34 = view3.getMeasuredHeight();
                    int v35 = v5 - v34 / 2;
                    view3.layout(v32, v35, v32 + v33, v34 + v35);
                    v31 = v32 + (v33 + actionMenuView$LayoutParams2.rightMargin + v25);
                }
                ++v24;
            }
        }
    }

    @Override  // androidx.appcompat.widget.LinearLayoutCompat
    protected void onMeasure(int v, int v1) {
    }

    public void setExpandedActionViewsExclusive(boolean z) {
    }

    public void setMenuCallbacks(Callback menuPresenter$Callback0, androidx.appcompat.view.menu.MenuBuilder.Callback menuBuilder$Callback0) {
    }

    public void setOnMenuItemClickListener(OnMenuItemClickListener actionMenuView$OnMenuItemClickListener0) {
    }

    public void setOverflowIcon(Drawable drawable0) {
    }

    public void setOverflowReserved(boolean z) {
    }

    public void setPopupTheme(int v) {
    }

    public void setPresenter(ActionMenuPresenter actionMenuPresenter0) {
        this.ld = actionMenuPresenter0;
        this.ld.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    public boolean showOverflowMenu() {
        return this.ld != null && (this.ld.showOverflowMenu());
    }
}

