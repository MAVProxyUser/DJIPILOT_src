package com.dji.industry.pilot.diagnostic.faq.fragment;

import android.view.View;
import butterknife.Unbinder;

public class FaqListFragment_ViewBinding implements Unbinder {
    private FaqListFragment daU;

    public FaqListFragment_ViewBinding(FaqListFragment faqListFragment0, View view0) {
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        FaqListFragment faqListFragment0 = this.daU;
        if(faqListFragment0 != null) {
            this.daU = null;
            faqListFragment0.mModuleRecyclerView = null;
            faqListFragment0.mFaqRecyclerView = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

