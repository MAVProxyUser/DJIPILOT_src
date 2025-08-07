package com.dji.industry.pilot.view;

import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;

public class CommonProgressDialog_ViewBinding implements Unbinder {
    private CommonProgressDialog gGP;
    private View gGQ;

    public CommonProgressDialog_ViewBinding(CommonProgressDialog commonProgressDialog0) {
    }

    public CommonProgressDialog_ViewBinding(CommonProgressDialog commonProgressDialog0, View view0) {
        this.gGP = commonProgressDialog0;
        commonProgressDialog0.mProgressBar = (ProgressBar)Utils.findRequiredViewAsType(view0, 0x7F0A0361, "field \'mProgressBar\'", ProgressBar.class);  // id:dlg_seekbar_progress
        commonProgressDialog0.mTitleTv = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0363, "field \'mTitleTv\'", TextView.class);  // id:dlg_seekbar_title
        commonProgressDialog0.mLeftTip = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0360, "field \'mLeftTip\'", TextView.class);  // id:dlg_seekbar_left_tip
        commonProgressDialog0.mRightTip = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0362, "field \'mRightTip\'", TextView.class);  // id:dlg_seekbar_right_tip
        View view1 = Utils.findRequiredView(view0, 0x7F0A035F, "method \'onClickClose\'");  // id:dlg_seekbar_close
        this.gGQ = view1;
        view1.setOnClickListener(new DebouncingOnClickListener(commonProgressDialog0) {
            final CommonProgressDialog gGR;
            final CommonProgressDialog_ViewBinding gGS;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

