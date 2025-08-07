package com.dji.industry.pilot.homepage.setting.clearcache;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class ClearCacheActivity_ViewBinding implements Unbinder {
    private ClearCacheActivity eLl;
    private View eLm;

    public ClearCacheActivity_ViewBinding(ClearCacheActivity clearCacheActivity0) {
    }

    public ClearCacheActivity_ViewBinding(ClearCacheActivity clearCacheActivity0, View view0) {

        class com.dji.industry.pilot.homepage.setting.clearcache.ClearCacheActivity_ViewBinding.1 extends DebouncingOnClickListener {
            final ClearCacheActivity eLn;
            final ClearCacheActivity_ViewBinding eLo;

            com.dji.industry.pilot.homepage.setting.clearcache.ClearCacheActivity_ViewBinding.1(ClearCacheActivity clearCacheActivity0) {
                ClearCacheActivity_ViewBinding.this = clearCacheActivity_ViewBinding0;
                this.eLn = clearCacheActivity0;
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

