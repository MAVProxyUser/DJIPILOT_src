package com.dji.industry.pilot.homepage.setting.about.fragment;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class AboutFragment_ViewBinding implements Unbinder {
    private AboutFragment eKQ;
    private View eKR;
    private View eKS;
    private View eKT;
    private View eKU;

    public AboutFragment_ViewBinding(AboutFragment aboutFragment0, View view0) {

        class com.dji.industry.pilot.homepage.setting.about.fragment.AboutFragment_ViewBinding.1 extends DebouncingOnClickListener {
            final AboutFragment eKV;
            final AboutFragment_ViewBinding eKW;

            com.dji.industry.pilot.homepage.setting.about.fragment.AboutFragment_ViewBinding.1(AboutFragment_ViewBinding aboutFragment_ViewBinding0, AboutFragment aboutFragment0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.eKV.checkUpgrade();
            }
        }


        class com.dji.industry.pilot.homepage.setting.about.fragment.AboutFragment_ViewBinding.2 extends DebouncingOnClickListener {
            final AboutFragment eKV;
            final AboutFragment_ViewBinding eKW;

            com.dji.industry.pilot.homepage.setting.about.fragment.AboutFragment_ViewBinding.2(AboutFragment_ViewBinding aboutFragment_ViewBinding0, AboutFragment aboutFragment0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.homepage.setting.about.fragment.AboutFragment_ViewBinding.3 extends DebouncingOnClickListener {
            final AboutFragment eKV;
            final AboutFragment_ViewBinding eKW;

            com.dji.industry.pilot.homepage.setting.about.fragment.AboutFragment_ViewBinding.3(AboutFragment_ViewBinding aboutFragment_ViewBinding0, AboutFragment aboutFragment0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.homepage.setting.about.fragment.AboutFragment_ViewBinding.4 extends DebouncingOnClickListener {
            final AboutFragment eKV;
            final AboutFragment_ViewBinding eKW;

            com.dji.industry.pilot.homepage.setting.about.fragment.AboutFragment_ViewBinding.4(AboutFragment aboutFragment0) {
                AboutFragment_ViewBinding.this = aboutFragment_ViewBinding0;
                this.eKV = aboutFragment0;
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

