package com.dji.industry.pilot.diagnostic.log.fragment;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class LogUploadResultFragment_ViewBinding implements Unbinder {
    private LogUploadResultFragment dio;
    private View dip;
    private View diq;

    public LogUploadResultFragment_ViewBinding(LogUploadResultFragment logUploadResultFragment0, View view0) {

        class com.dji.industry.pilot.diagnostic.log.fragment.LogUploadResultFragment_ViewBinding.1 extends DebouncingOnClickListener {
            final LogUploadResultFragment dis;
            final LogUploadResultFragment_ViewBinding dit;

            com.dji.industry.pilot.diagnostic.log.fragment.LogUploadResultFragment_ViewBinding.1(LogUploadResultFragment_ViewBinding logUploadResultFragment_ViewBinding0, LogUploadResultFragment logUploadResultFragment0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.dis.onClick(view0);
            }
        }


        class com.dji.industry.pilot.diagnostic.log.fragment.LogUploadResultFragment_ViewBinding.2 extends DebouncingOnClickListener {
            final LogUploadResultFragment dis;
            final LogUploadResultFragment_ViewBinding dit;

            com.dji.industry.pilot.diagnostic.log.fragment.LogUploadResultFragment_ViewBinding.2(LogUploadResultFragment_ViewBinding logUploadResultFragment_ViewBinding0, LogUploadResultFragment logUploadResultFragment0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.dis.onClick(view0);
            }
        }

    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

