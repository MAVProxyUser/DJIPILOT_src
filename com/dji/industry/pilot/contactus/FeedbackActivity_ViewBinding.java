package com.dji.industry.pilot.contactus;

import android.view.View;
import androidx.appcompat.widget.Toolbar;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;

public class FeedbackActivity_ViewBinding implements Unbinder {
    private FeedbackActivity cCt;
    private View cCu;

    public FeedbackActivity_ViewBinding(FeedbackActivity feedbackActivity0) {
    }

    public FeedbackActivity_ViewBinding(FeedbackActivity feedbackActivity0, View view0) {
        this.cCt = feedbackActivity0;
        feedbackActivity0.mToolbar = (Toolbar)Utils.findRequiredViewAsType(view0, 0x7F0A0F91, "field \'mToolbar\'", Toolbar.class);  // id:toolbar
        View view1 = Utils.findRequiredView(view0, 0x7F0A03BA, "method \'onClickSubmit\'");  // id:feedback_submit
        this.cCu = view1;
        view1.setOnClickListener(new DebouncingOnClickListener(feedbackActivity0) {
            final FeedbackActivity cCv;
            final FeedbackActivity_ViewBinding cCw;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

