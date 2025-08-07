package com.dji.industry.pilot.homepage.menu;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import dji.internal.logics.CommonUtil;

public class HomeToolBarMenu extends FrameLayout {
    public interface HomeToolBarMenuItemListener {
        void onToolBarMenuItemClicked(int arg1);
    }

    private HomeToolBarMenuItemListener eIc;
    private Unbinder eId;

    public HomeToolBarMenu(Context context0) {
    }

    public HomeToolBarMenu(Context context0, AttributeSet attributeSet0) {
    }

    public HomeToolBarMenu(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.eId = ButterKnife.bind(this);
        this.findViewById(0x7F0A0588).setVisibility((CommonUtil.isPM430Platform() ? 0 : 8));  // id:home_toolbar_menu_faq
    }

    public void onClickMenuListItem(View view0) {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
        Unbinder unbinder0 = this.eId;
        if(unbinder0 != null) {
            unbinder0.unbind();
            this.eId = null;
        }
        super.onDetachedFromWindow();
    }

    public void setHomeToolBarMenuItemListener(HomeToolBarMenuItemListener homeToolBarMenu$HomeToolBarMenuItemListener0) {
    }
}

