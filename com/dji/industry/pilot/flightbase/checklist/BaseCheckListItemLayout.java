package com.dji.industry.pilot.flightbase.checklist;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;

public abstract class BaseCheckListItemLayout extends RelativeLayout {
    protected boolean dsK;
    protected boolean dsL;
    private Disposable dsM;
    protected CompositeDisposable mCompositeDisposable;
    protected RelativeLayout mDividerRl;
    protected TextView mFormatTv;
    protected ImageView mLogoIv;
    protected ImageView mRightArrowIv;
    protected TextView mStatusTv;
    protected TextView mTitleTv;

    public BaseCheckListItemLayout(Context context0) {
        this(context0, null);
    }

    public BaseCheckListItemLayout(Context context0, AttributeSet attributeSet0) {
    }

    public BaseCheckListItemLayout(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, AttributeSet attributeSet0, int v) {
    }

    public void ase() {
    }

    public void asf() {
    }

    private void asg() {
    }

    public static void lambda$inLvlPNSxpsADc7LTiJccN3eUvo(BaseCheckListItemLayout baseCheckListItemLayout0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void setFormatClickable(boolean z) {
    }
}

