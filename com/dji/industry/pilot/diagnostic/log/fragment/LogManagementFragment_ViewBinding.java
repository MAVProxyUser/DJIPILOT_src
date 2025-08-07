package com.dji.industry.pilot.diagnostic.log.fragment;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class LogManagementFragment_ViewBinding implements Unbinder {
    private LogManagementFragment dhE;
    private View dhF;
    private View dhG;
    private View dhH;
    private View dhI;

    public LogManagementFragment_ViewBinding(LogManagementFragment logManagementFragment0, View view0) {

        class com.dji.industry.pilot.diagnostic.log.fragment.LogManagementFragment_ViewBinding.1 extends DebouncingOnClickListener {
            final LogManagementFragment dhJ;
            final LogManagementFragment_ViewBinding dhK;

            com.dji.industry.pilot.diagnostic.log.fragment.LogManagementFragment_ViewBinding.1(LogManagementFragment_ViewBinding logManagementFragment_ViewBinding0, LogManagementFragment logManagementFragment0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.diagnostic.log.fragment.LogManagementFragment_ViewBinding.2 extends DebouncingOnClickListener {
            final LogManagementFragment dhJ;
            final LogManagementFragment_ViewBinding dhK;

            com.dji.industry.pilot.diagnostic.log.fragment.LogManagementFragment_ViewBinding.2(LogManagementFragment_ViewBinding logManagementFragment_ViewBinding0, LogManagementFragment logManagementFragment0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.dhJ.onClick(view0);
            }
        }


        class com.dji.industry.pilot.diagnostic.log.fragment.LogManagementFragment_ViewBinding.3 extends DebouncingOnClickListener {
            final LogManagementFragment dhJ;
            final LogManagementFragment_ViewBinding dhK;

            com.dji.industry.pilot.diagnostic.log.fragment.LogManagementFragment_ViewBinding.3(LogManagementFragment_ViewBinding logManagementFragment_ViewBinding0, LogManagementFragment logManagementFragment0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.dhJ.onClick(view0);
            }
        }


        class com.dji.industry.pilot.diagnostic.log.fragment.LogManagementFragment_ViewBinding.4 extends DebouncingOnClickListener {
            final LogManagementFragment dhJ;
            final LogManagementFragment_ViewBinding dhK;

            com.dji.industry.pilot.diagnostic.log.fragment.LogManagementFragment_ViewBinding.4(LogManagementFragment_ViewBinding logManagementFragment_ViewBinding0, LogManagementFragment logManagementFragment0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }

    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        LogManagementFragment logManagementFragment0 = this.dhE;
        if(logManagementFragment0 != null) {
            this.dhE = null;
            logManagementFragment0.mLogInfoRecyclerView = null;
            logManagementFragment0.mBottomLayout = null;
            logManagementFragment0.mTvSelectFileNum = null;
            logManagementFragment0.mTvSave2Local = null;
            logManagementFragment0.mTvUpload = null;
            logManagementFragment0.mErrorLayout = null;
            logManagementFragment0.mTvErrMsg = null;
            logManagementFragment0.mTvRetryload = null;
            logManagementFragment0.mLoading = null;
            logManagementFragment0.mTvLoadingTips = null;
            logManagementFragment0.mLoadingProgress = null;
            logManagementFragment0.mLoadingProgressBar = null;
            this.dhF.setOnClickListener(null);
            this.dhF = null;
            this.dhG.setOnClickListener(null);
            this.dhG = null;
            this.dhH.setOnClickListener(null);
            this.dhH = null;
            this.dhI.setOnClickListener(null);
            this.dhI = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

