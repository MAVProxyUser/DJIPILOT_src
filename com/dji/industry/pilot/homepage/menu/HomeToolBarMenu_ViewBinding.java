package com.dji.industry.pilot.homepage.menu;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;

public class HomeToolBarMenu_ViewBinding implements Unbinder {
    private HomeToolBarMenu eIe;
    private View eIf;
    private View eIg;
    private View eIh;
    private View eIi;
    private View eIj;
    private View eIk;
    private View eIl;

    public HomeToolBarMenu_ViewBinding(HomeToolBarMenu homeToolBarMenu0) {
    }

    public HomeToolBarMenu_ViewBinding(HomeToolBarMenu homeToolBarMenu0, View view0) {
        this.eIe = homeToolBarMenu0;
        View view1 = Utils.findRequiredView(view0, 0x7F0A058B, "method \'onClickMenuListItem\'");  // id:home_toolbar_menu_offline_map
        this.eIf = view1;
        view1.setOnClickListener(new DebouncingOnClickListener(homeToolBarMenu0) {
            final HomeToolBarMenu eIm;
            final HomeToolBarMenu_ViewBinding eIn;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        View view2 = Utils.findRequiredView(view0, 0x7F0A0589, "method \'onClickMenuListItem\'");  // id:home_toolbar_menu_flight_record
        this.eIg = view2;
        view2.setOnClickListener(new DebouncingOnClickListener(homeToolBarMenu0) {
            final HomeToolBarMenu eIm;
            final HomeToolBarMenu_ViewBinding eIn;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        View view3 = Utils.findRequiredView(view0, 0x7F0A058D, "method \'onClickMenuListItem\'");  // id:home_toolbar_menu_unlock_zones
        this.eIh = view3;
        view3.setOnClickListener(new DebouncingOnClickListener(homeToolBarMenu0) {
            final HomeToolBarMenu eIm;
            final HomeToolBarMenu_ViewBinding eIn;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.eIm.onClickMenuListItem(view0);
            }
        });
        View view4 = Utils.findRequiredView(view0, 0x7F0A058A, "method \'onClickMenuListItem\'");  // id:home_toolbar_menu_industry_worry_free
        this.eIi = view4;
        view4.setOnClickListener(new DebouncingOnClickListener(homeToolBarMenu0) {
            final HomeToolBarMenu eIm;
            final HomeToolBarMenu_ViewBinding eIn;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        View view5 = Utils.findRequiredView(view0, 0x7F0A0588, "method \'onClickMenuListItem\'");  // id:home_toolbar_menu_faq
        this.eIj = view5;
        view5.setOnClickListener(new DebouncingOnClickListener(homeToolBarMenu0) {
            final HomeToolBarMenu eIm;
            final HomeToolBarMenu_ViewBinding eIn;

            {
                HomeToolBarMenu_ViewBinding.this = homeToolBarMenu_ViewBinding0;
                this.eIm = homeToolBarMenu0;
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        View view6 = Utils.findRequiredView(view0, 0x7F0A058C, "method \'onClickMenuListItem\'");  // id:home_toolbar_menu_settings
        this.eIk = view6;
        view6.setOnClickListener(new DebouncingOnClickListener(homeToolBarMenu0) {
            final HomeToolBarMenu eIm;
            final HomeToolBarMenu_ViewBinding eIn;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        View view7 = Utils.findRequiredView(view0, 0x7F0A0587, "method \'onClickMenuListItem\'");  // id:home_toolbar_menu_all_app
        this.eIl = view7;
        view7.setOnClickListener(new DebouncingOnClickListener(homeToolBarMenu0) {
            final HomeToolBarMenu eIm;
            final HomeToolBarMenu_ViewBinding eIn;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

