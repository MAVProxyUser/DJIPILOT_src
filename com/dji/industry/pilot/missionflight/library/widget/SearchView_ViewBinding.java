package com.dji.industry.pilot.missionflight.library.widget;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class SearchView_ViewBinding implements Unbinder {
    private View dbw;
    private SearchView fzQ;

    public SearchView_ViewBinding(SearchView searchView0) {
    }

    public SearchView_ViewBinding(SearchView searchView0, View view0) {

        class com.dji.industry.pilot.missionflight.library.widget.SearchView_ViewBinding.1 extends DebouncingOnClickListener {
            final SearchView fzR;
            final SearchView_ViewBinding fzS;

            com.dji.industry.pilot.missionflight.library.widget.SearchView_ViewBinding.1(SearchView_ViewBinding searchView_ViewBinding0, SearchView searchView0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.fzR.onCancel();
            }
        }

    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

