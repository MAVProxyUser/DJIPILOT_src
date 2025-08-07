package com.dji.industry.pilot.missionflight.library;

import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.dji.industry.pilot.missionflight.library.widget.SelectBottomView;
import com.dji.industry.pilot.missionflight.library.widget.SelectTopView;
import com.dji.industry.pilot.missionflight.waypoint.widget.MissionViewPager;
import com.google.android.material.tabs.TabLayout;

public class MissionLibraryActivity_ViewBinding implements Unbinder {
    private MissionLibraryActivity fyM;
    private View fyN;
    private View fyO;
    private View fyP;
    private View fyQ;

    public MissionLibraryActivity_ViewBinding(MissionLibraryActivity missionLibraryActivity0) {
    }

    public MissionLibraryActivity_ViewBinding(MissionLibraryActivity missionLibraryActivity0, View view0) {
        this.fyM = missionLibraryActivity0;
        missionLibraryActivity0.mToolBar = (ConstraintLayout)Utils.findRequiredViewAsType(view0, 0x7F0A0F91, "field \'mToolBar\'", ConstraintLayout.class);  // id:toolbar
        missionLibraryActivity0.mViewPager = (MissionViewPager)Utils.findRequiredViewAsType(view0, 0x7F0A08B8, "field \'mViewPager\'", MissionViewPager.class);  // id:mission_view_pager
        missionLibraryActivity0.mTabLayout = (TabLayout)Utils.findRequiredViewAsType(view0, 0x7F0A0EF7, "field \'mTabLayout\'", TabLayout.class);  // id:tab_layout
        missionLibraryActivity0.mSearchStub = (ViewStub)Utils.findRequiredViewAsType(view0, 0x7F0A0C3F, "field \'mSearchStub\'", ViewStub.class);  // id:search_stub
        missionLibraryActivity0.mSelectTopView = (SelectTopView)Utils.findRequiredViewAsType(view0, 0x7F0A0C56, "field \'mSelectTopView\'", SelectTopView.class);  // id:select_top_view
        missionLibraryActivity0.mSelectBottomView = (SelectBottomView)Utils.findRequiredViewAsType(view0, 0x7F0A0C4F, "field \'mSelectBottomView\'", SelectBottomView.class);  // id:select_bottom_view
        View view1 = Utils.findRequiredView(view0, 0x7F0A0C50, "field \'mSelectBtn\' and method \'onSelectClick\'");  // id:select_btn
        missionLibraryActivity0.mSelectBtn = (TextView)Utils.castView(view1, 0x7F0A0C50, "field \'mSelectBtn\'", TextView.class);  // id:select_btn
        this.fyN = view1;
        view1.setOnClickListener(new DebouncingOnClickListener(missionLibraryActivity0) {
            final MissionLibraryActivity fyR;
            final MissionLibraryActivity_ViewBinding fyS;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        View view2 = Utils.findRequiredView(view0, 0x7F0A03EB, "field \'mFilterBtn\' and method \'onFilterClick\'");  // id:filter_btn
        missionLibraryActivity0.mFilterBtn = (ImageView)Utils.castView(view2, 0x7F0A03EB, "field \'mFilterBtn\'", ImageView.class);  // id:filter_btn
        this.fyO = view2;
        view2.setOnClickListener(new DebouncingOnClickListener(missionLibraryActivity0) {
            final MissionLibraryActivity fyR;
            final MissionLibraryActivity_ViewBinding fyS;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        View view3 = Utils.findRequiredView(view0, 0x7F0A0C35, "field \'mSearchBtn\' and method \'onSearchClick\'");  // id:search_btn
        missionLibraryActivity0.mSearchBtn = (ImageView)Utils.castView(view3, 0x7F0A0C35, "field \'mSearchBtn\'", ImageView.class);  // id:search_btn
        this.fyP = view3;
        view3.setOnClickListener(new DebouncingOnClickListener(missionLibraryActivity0) {
            final MissionLibraryActivity fyR;
            final MissionLibraryActivity_ViewBinding fyS;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        View view4 = Utils.findRequiredView(view0, 0x7F0A0157, "method \'onBackClick\'");  // id:back_btn
        this.fyQ = view4;
        view4.setOnClickListener(new DebouncingOnClickListener(missionLibraryActivity0) {
            final MissionLibraryActivity fyR;
            final MissionLibraryActivity_ViewBinding fyS;

            {
                MissionLibraryActivity_ViewBinding.this = missionLibraryActivity_ViewBinding0;
                this.fyR = missionLibraryActivity0;
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

