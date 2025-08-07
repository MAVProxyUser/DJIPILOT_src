package com.dji.industry.pilot.gdpr.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.CompoundButton.OnCheckedChangeListener;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ToggleButton;
import butterknife.ButterKnife;
import butterknife.Unbinder;
import com.dji.industry.pandora.uikit.layout.DividerRelativeLayout;

public class PrivacyAuthItemView extends DividerRelativeLayout implements View.OnClickListener, CompoundButton.OnCheckedChangeListener {
    public interface onAuthSwitchListener {
        void onValueChange(boolean arg1);
    }

    private PrivacyAuthDataItem eEh;
    private onAuthSwitchListener eEt;
    ImageView mArrowImageView;
    ToggleButton mAuthSwitch;
    TextView mContentTextView;
    ImageView mDescIconImageView;
    ImageView mDescImageView;
    TextView mTitleTextView;
    private Unbinder mUnbinder;
    private View mView;

    public PrivacyAuthItemView(Context context0) {
    }

    public PrivacyAuthItemView(Context context0, AttributeSet attributeSet0) {
    }

    public PrivacyAuthItemView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public PrivacyAuthItemView(Context context0, PrivacyAuthDataItem privacyAuthDataItem0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrivacyAuthDataItem privacyAuthDataItem0) {
    }

    public void gE(boolean z) {
    }

    public void gF(boolean z) {
    }

    private void initView() {
        this.mView = LayoutInflater.from(this.getContext()).inflate(0x7F0D0334, this, true);  // layout:view_auth_item
        this.mUnbinder = ButterKnife.bind(this, this.mView);
        this.setBottomDividerEnable(false);
        this.mArrowImageView.setOnClickListener(this);
        this.mTitleTextView.setOnClickListener(this);
    }

    @Override  // android.widget.CompoundButton$OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton0, boolean z) {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    public void setAuthListener(onAuthSwitchListener privacyAuthItemView$onAuthSwitchListener0) {
        this.eEt = privacyAuthItemView$onAuthSwitchListener0;
    }

    public void setSwitchEnable(boolean z) {
    }
}

