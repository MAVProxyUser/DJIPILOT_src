package com.dji.industry.pilot.diagnostic.log.activity;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class LogActivity_ViewBinding implements Unbinder {
    private LogActivity dgn;
    private View dgo;
    private View dgp;

    public LogActivity_ViewBinding(LogActivity logActivity0) {
        this(logActivity0, logActivity0.getWindow().getDecorView());
    }

    public LogActivity_ViewBinding(LogActivity logActivity0, View view0) {

        class com.dji.industry.pilot.diagnostic.log.activity.LogActivity_ViewBinding.1 extends DebouncingOnClickListener {
            final LogActivity dgq;
            final LogActivity_ViewBinding dgr;

            com.dji.industry.pilot.diagnostic.log.activity.LogActivity_ViewBinding.1(LogActivity_ViewBinding logActivity_ViewBinding0, LogActivity logActivity0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.diagnostic.log.activity.LogActivity_ViewBinding.2 extends DebouncingOnClickListener {
            final LogActivity dgq;
            final LogActivity_ViewBinding dgr;

            com.dji.industry.pilot.diagnostic.log.activity.LogActivity_ViewBinding.2(LogActivity logActivity0) {
                LogActivity_ViewBinding.this = logActivity_ViewBinding0;
                this.dgq = logActivity0;
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }

    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        LogActivity logActivity0 = this.dgn;
        if(logActivity0 != null) {
            this.dgn = null;
            logActivity0.mAction = null;
            logActivity0.mLogMngrNotSupportTipTv = null;
            this.dgo.setOnClickListener(null);
            this.dgo = null;
            this.dgp.setOnClickListener(null);
            this.dgp = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

