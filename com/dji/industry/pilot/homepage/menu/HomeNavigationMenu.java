package com.dji.industry.pilot.homepage.menu;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.OnClick;
import com.dji.industry.pilot.common.event.SimpleEvent;
import com.hwangjr.rxbus.RxBus;
import com.mikepenz.iconics.view.IconicsImageView;
import com.zhy.autolayout.AutoRelativeLayout;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;

public class HomeNavigationMenu extends LinearLayout {
    public interface OnNavigationItemSelectedListener {
        boolean qf(int arg1);
    }

    private OnNavigationItemSelectedListener eHK;
    AutoRelativeLayout mAccessAuthLayout;
    View mAccountDivider;
    View mAccountSegmentView;
    ImageView mAvatarIconView;
    AutoRelativeLayout mDataProtectionLayout;
    IconicsImageView mLocalDataModeIv;
    TextView mLocalDataModeStatusTv;
    View mLocalDataModeView;
    AutoRelativeLayout mMyTeamAutoLayout;
    IconicsImageView mSignIconView;
    View mSignOutItem;
    TextView mSignTitleTv;
    AutoRelativeLayout mUploadLayout;
    IconicsImageView mUploadRecordIv;
    TextView mUploadRecordTv;
    TextView mUserInfoTv;
    TextView mVersionTv;

    public HomeNavigationMenu(Context context0) {
    }

    public HomeNavigationMenu(Context context0, AttributeSet attributeSet0) {
    }

    public HomeNavigationMenu(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void aA(View view0) {
    }

    public void aSY() {
    }

    public void aSZ() {
    }

    private void aTa() {
    }

    private void aTb() {
    }

    public void gU(boolean z) {
        if((z) && this.mUploadLayout.getVisibility() != 0) {
            this.mUploadLayout.setVisibility(0);
            return;
        }
        if(!z && this.mUploadLayout.getVisibility() == 0) {
            this.mUploadLayout.setVisibility(8);
        }
    }

    public void gV(boolean z) {
    }

    private Single gW(boolean z) {

        class com.dji.industry.pilot.homepage.menu.HomeNavigationMenu.1 implements SingleOnSubscribe {
            final boolean cPN;
            final HomeNavigationMenu eHL;

            com.dji.industry.pilot.homepage.menu.HomeNavigationMenu.1(boolean z) {
                HomeNavigationMenu.this = homeNavigationMenu0;
                this.cPN = z;
                super();
            }

            @Override  // io.reactivex.SingleOnSubscribe
            public void subscribe(SingleEmitter singleEmitter0) throws Exception {
            }
        }

    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
        try {
            RxBus.aWN().unregister(this);
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
        }
        super.onDetachedFromWindow();
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }

    @OnClick({0x7F0A0564, 0x7F0A056D, 0x7F0A0566, 0x7F0A055E, 0x7F0A0555, 0x7F0A056A, 0x7F0A0560, 0x7F0A0570, 0x7F0A055C, 0x7F0A0562, 0x7F0A055A, 0x7F0A0558, 0x7F0A0568})  // id:home_menu_list_offline_map
    public void onItemSelected(View view0) {
        OnNavigationItemSelectedListener homeNavigationMenu$OnNavigationItemSelectedListener0 = this.eHK;
        if(homeNavigationMenu$OnNavigationItemSelectedListener0 != null) {
            homeNavigationMenu$OnNavigationItemSelectedListener0.qf(view0.getId());
        }
        this.aA(view0);
    }

    public void onSignInEvent(SimpleEvent simpleEvent0) {
    }

    public void onSignOutEvent(SimpleEvent simpleEvent0) {
    }

    private void setAccountMenusVisible(boolean z) {
        int v = 0;
        this.mSignOutItem.setVisibility((z ? 0 : 8));
        this.mAccountDivider.setVisibility((z ? 0 : 8));
        View view0 = this.mAccountSegmentView;
        if(!z) {
            v = 8;
        }
        view0.setVisibility(v);
    }

    private void setLDMMenuStatus(boolean z) {
    }

    public void setNavigationItemSelectedListener(OnNavigationItemSelectedListener homeNavigationMenu$OnNavigationItemSelectedListener0) {
    }

    public void setUserInfo(String s) {
    }
}

