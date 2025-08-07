package com.dji.industry.pilot.diagnostic.faq.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;

public class FaqSearchExpandPanel_ViewBinding implements Unbinder {
    private FaqSearchExpandPanel dbC;
    private View dbD;

    public FaqSearchExpandPanel_ViewBinding(FaqSearchExpandPanel faqSearchExpandPanel0) {
    }

    public FaqSearchExpandPanel_ViewBinding(FaqSearchExpandPanel faqSearchExpandPanel0, View view0) {
        this.dbC = faqSearchExpandPanel0;
        faqSearchExpandPanel0.mSearchBar = (EnhancedSearchView)Utils.findRequiredViewAsType(view0, 0x7F0A0C34, "field \'mSearchBar\'", EnhancedSearchView.class);  // id:search_bar
        faqSearchExpandPanel0.mRecyclerView = (RecyclerView)Utils.findRequiredViewAsType(view0, 0x7F0A0B59, "field \'mRecyclerView\'", RecyclerView.class);  // id:recycler_view
        View view1 = Utils.findRequiredView(view0, 0x7F0A0A4D, "field \'mPlaceHolder\' and method \'onClick\'");  // id:place_holder
        faqSearchExpandPanel0.mPlaceHolder = view1;
        this.dbD = view1;
        view1.setOnClickListener(new DebouncingOnClickListener(faqSearchExpandPanel0) {
            final FaqSearchExpandPanel dbE;
            final FaqSearchExpandPanel_ViewBinding dbF;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

