package com.dji.industry.pilot.flightbase.flyzone.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.Unbinder;
import java.util.List;

public class NfzAlertView extends FrameLayout implements View.OnClickListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Type extends Enum {
        public static final enum Type EnhanceWarningZone;
        public static final enum Type Expired;
        public static final enum Type InAuthorizationZone;
        public static final enum Type InRestrictedZone;
        public static final enum Type NearAuthorizationZone;
        public static final enum Type NearHeightLimitZone;
        public static final enum Type NearRestrictedZone;
        public static final enum Type NeedActive;
        public static final enum Type NoLicense;
        public static final enum Type OpenAuthorizationLicenseNeedLand;
        public static final enum Type OutsideWhiteListZone;
        public static final enum Type PhoneInAuthorizationZone;
        private static final Type[] dAF;

        static {
        }

        private Type(String s, int v) {
        }

        public static Type valueOf(String s) {
        }

        public static Type[] values() {
        }
    }

    protected List dAD;
    protected Type dAE;
    protected TextView mAlertContentTv;
    protected TextView mAlertTitleTv;
    protected TextView mGotoDescTv;
    protected ImageView mIconView;
    protected TextView mLeftBtn;
    protected TextView mRightBtn;
    private Unbinder mUnbinder;

    public NfzAlertView(Context context0) {
    }

    public NfzAlertView(Context context0, AttributeSet attributeSet0) {
    }

    public NfzAlertView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public NfzAlertView(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    public List getFlyZoneInformationList() {
    }

    protected String getRedFlyZoneNames() {
    }

    public Type getViewType() {
        return this.dAE;
    }

    protected String getYellowFlyZoneNames() {
    }

    protected void init(Context context0) {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void setContent(String s) {
    }

    public void setFlyZoneInformationList(List list0) {
    }

    public void setViewType(Type nfzAlertView$Type0) {
        this.dAE = nfzAlertView$Type0;
    }
}

