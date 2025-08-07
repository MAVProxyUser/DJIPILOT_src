package com.dji.industry.pilot.manualflight.livevideo.widgets.thermal;

import android.view.View;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;

public class XT2MsxLevelWidget_ViewBinding implements Unbinder {
    private XT2MsxLevelWidget ftA;
    private View ftB;
    private View ftC;
    private View ftD;
    private View ftE;

    public XT2MsxLevelWidget_ViewBinding(XT2MsxLevelWidget xT2MsxLevelWidget0) {
        this(xT2MsxLevelWidget0, xT2MsxLevelWidget0);
    }

    public XT2MsxLevelWidget_ViewBinding(XT2MsxLevelWidget xT2MsxLevelWidget0, View view0) {
        this.ftA = xT2MsxLevelWidget0;
        View view1 = Utils.findRequiredView(view0, 0x7F0A1169, "field \'mOffBtn\' and method \'onClickLevelBtn\'");  // id:xt2_msx_level_off
        xT2MsxLevelWidget0.mOffBtn = (TextView)Utils.castView(view1, 0x7F0A1169, "field \'mOffBtn\'", TextView.class);  // id:xt2_msx_level_off
        this.ftB = view1;
        view1.setOnClickListener(new DebouncingOnClickListener(xT2MsxLevelWidget0) {
            final XT2MsxLevelWidget ftF;
            final XT2MsxLevelWidget_ViewBinding ftG;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.ftF.onClickLevelBtn(view0);
            }
        });
        View view2 = Utils.findRequiredView(view0, 0x7F0A1167, "field \'mLowBtn\' and method \'onClickLevelBtn\'");  // id:xt2_msx_level_low
        xT2MsxLevelWidget0.mLowBtn = (TextView)Utils.castView(view2, 0x7F0A1167, "field \'mLowBtn\'", TextView.class);  // id:xt2_msx_level_low
        this.ftC = view2;
        view2.setOnClickListener(new DebouncingOnClickListener(xT2MsxLevelWidget0) {
            final XT2MsxLevelWidget ftF;
            final XT2MsxLevelWidget_ViewBinding ftG;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        View view3 = Utils.findRequiredView(view0, 0x7F0A1168, "field \'mMidBtn\' and method \'onClickLevelBtn\'");  // id:xt2_msx_level_middle
        xT2MsxLevelWidget0.mMidBtn = (TextView)Utils.castView(view3, 0x7F0A1168, "field \'mMidBtn\'", TextView.class);  // id:xt2_msx_level_middle
        this.ftD = view3;
        view3.setOnClickListener(new DebouncingOnClickListener(xT2MsxLevelWidget0) {
            final XT2MsxLevelWidget ftF;
            final XT2MsxLevelWidget_ViewBinding ftG;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        View view4 = Utils.findRequiredView(view0, 0x7F0A1166, "field \'mHighBtn\' and method \'onClickLevelBtn\'");  // id:xt2_msx_level_high
        xT2MsxLevelWidget0.mHighBtn = (TextView)Utils.castView(view4, 0x7F0A1166, "field \'mHighBtn\'", TextView.class);  // id:xt2_msx_level_high
        this.ftE = view4;
        view4.setOnClickListener(new DebouncingOnClickListener(xT2MsxLevelWidget0) {
            final XT2MsxLevelWidget ftF;
            final XT2MsxLevelWidget_ViewBinding ftG;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

