package com.dji.industry.pilot.missionflight.library.widget;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class SelectTopView_ViewBinding implements Unbinder {
    private SelectTopView fAc;
    private View fAd;

    public SelectTopView_ViewBinding(SelectTopView selectTopView0) {
    }

    public SelectTopView_ViewBinding(SelectTopView selectTopView0, View view0) {

        class com.dji.industry.pilot.missionflight.library.widget.SelectTopView_ViewBinding.1 extends DebouncingOnClickListener {
            final SelectTopView fAe;
            final SelectTopView_ViewBinding fAf;

            com.dji.industry.pilot.missionflight.library.widget.SelectTopView_ViewBinding.1(SelectTopView selectTopView0) {
                SelectTopView_ViewBinding.this = selectTopView_ViewBinding0;
                this.fAe = selectTopView0;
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

