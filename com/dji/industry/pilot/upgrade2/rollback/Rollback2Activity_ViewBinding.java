package com.dji.industry.pilot.upgrade2.rollback;

import android.view.View;
import android.widget.CompoundButton.OnCheckedChangeListener;
import android.widget.CompoundButton;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class Rollback2Activity_ViewBinding implements Unbinder {
    private Rollback2Activity gCg;
    private View gCh;
    private View gCi;
    private View gCj;
    private View gCk;

    public Rollback2Activity_ViewBinding(Rollback2Activity rollback2Activity0) {
    }

    public Rollback2Activity_ViewBinding(Rollback2Activity rollback2Activity0, View view0) {

        class com.dji.industry.pilot.upgrade2.rollback.Rollback2Activity_ViewBinding.1 extends DebouncingOnClickListener {
            final Rollback2Activity gCl;
            final Rollback2Activity_ViewBinding gCm;

            com.dji.industry.pilot.upgrade2.rollback.Rollback2Activity_ViewBinding.1(Rollback2Activity_ViewBinding rollback2Activity_ViewBinding0, Rollback2Activity rollback2Activity0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.upgrade2.rollback.Rollback2Activity_ViewBinding.2 extends DebouncingOnClickListener {
            final Rollback2Activity gCl;
            final Rollback2Activity_ViewBinding gCm;

            com.dji.industry.pilot.upgrade2.rollback.Rollback2Activity_ViewBinding.2(Rollback2Activity_ViewBinding rollback2Activity_ViewBinding0, Rollback2Activity rollback2Activity0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.gCl.onClickStartUpgrade(view0);
            }
        }


        class com.dji.industry.pilot.upgrade2.rollback.Rollback2Activity_ViewBinding.3 implements CompoundButton.OnCheckedChangeListener {
            final Rollback2Activity gCl;
            final Rollback2Activity_ViewBinding gCm;

            com.dji.industry.pilot.upgrade2.rollback.Rollback2Activity_ViewBinding.3(Rollback2Activity_ViewBinding rollback2Activity_ViewBinding0, Rollback2Activity rollback2Activity0) {
            }

            @Override  // android.widget.CompoundButton$OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton0, boolean z) {
            }
        }


        class com.dji.industry.pilot.upgrade2.rollback.Rollback2Activity_ViewBinding.4 extends DebouncingOnClickListener {
            final Rollback2Activity gCl;
            final Rollback2Activity_ViewBinding gCm;

            com.dji.industry.pilot.upgrade2.rollback.Rollback2Activity_ViewBinding.4(Rollback2Activity_ViewBinding rollback2Activity_ViewBinding0, Rollback2Activity rollback2Activity0) {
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

