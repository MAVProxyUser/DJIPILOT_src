package com.dji.industry.pilot.homepage;

import android.view.View.OnLongClickListener;
import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class HomeActivity_ViewBinding implements Unbinder {
    private View eFA;
    private View eFB;
    private View eFC;
    private View eFD;
    private HomeActivity eFy;
    private View eFz;

    public HomeActivity_ViewBinding(HomeActivity homeActivity0) {
    }

    public HomeActivity_ViewBinding(HomeActivity homeActivity0, View view0) {

        class com.dji.industry.pilot.homepage.HomeActivity_ViewBinding.1 extends DebouncingOnClickListener {
            final HomeActivity eFE;
            final HomeActivity_ViewBinding eFF;

            com.dji.industry.pilot.homepage.HomeActivity_ViewBinding.1(HomeActivity_ViewBinding homeActivity_ViewBinding0, HomeActivity homeActivity0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.homepage.HomeActivity_ViewBinding.2 extends DebouncingOnClickListener {
            final HomeActivity eFE;
            final HomeActivity_ViewBinding eFF;

            com.dji.industry.pilot.homepage.HomeActivity_ViewBinding.2(HomeActivity homeActivity0) {
                HomeActivity_ViewBinding.this = homeActivity_ViewBinding0;
                this.eFE = homeActivity0;
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.eFE.showMenu();
            }
        }


        class com.dji.industry.pilot.homepage.HomeActivity_ViewBinding.3 implements View.OnLongClickListener {
            final HomeActivity eFE;
            final HomeActivity_ViewBinding eFF;

            com.dji.industry.pilot.homepage.HomeActivity_ViewBinding.3(HomeActivity_ViewBinding homeActivity_ViewBinding0, HomeActivity homeActivity0) {
            }

            @Override  // android.view.View$OnLongClickListener
            public boolean onLongClick(View view0) {
            }
        }


        class com.dji.industry.pilot.homepage.HomeActivity_ViewBinding.4 extends DebouncingOnClickListener {
            final HomeActivity eFE;
            final HomeActivity_ViewBinding eFF;

            com.dji.industry.pilot.homepage.HomeActivity_ViewBinding.4(HomeActivity_ViewBinding homeActivity_ViewBinding0, HomeActivity homeActivity0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.homepage.HomeActivity_ViewBinding.5 extends DebouncingOnClickListener {
            final HomeActivity eFE;
            final HomeActivity_ViewBinding eFF;

            com.dji.industry.pilot.homepage.HomeActivity_ViewBinding.5(HomeActivity homeActivity0) {
                HomeActivity_ViewBinding.this = homeActivity_ViewBinding0;
                this.eFE = homeActivity0;
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.homepage.HomeActivity_ViewBinding.6 extends DebouncingOnClickListener {
            final HomeActivity eFE;
            final HomeActivity_ViewBinding eFF;

            com.dji.industry.pilot.homepage.HomeActivity_ViewBinding.6(HomeActivity_ViewBinding homeActivity_ViewBinding0, HomeActivity homeActivity0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }

    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

