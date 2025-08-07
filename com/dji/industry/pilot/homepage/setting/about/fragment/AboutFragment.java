package com.dji.industry.pilot.homepage.setting.about.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import butterknife.OnClick;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pandora.utils.NetworkUtil;
import com.dji.industry.pilot.common.AppFragment;
import com.dji.industry.pilot.common.WebviewActivity;
import com.dji.industry.pilot.domain.model.AppUpgrade;
import com.dji.industry.pilot.homepage.upgrade.UpgradeDialog;
import com.dji.industry.pilot.utils.PermissionUtils;
import com.dji.industry.pilot.utils.UrlUtils;

public class AboutFragment extends AppFragment implements View {
    private FragmentManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
    private static int eKK;
    public static final int eKL;
    public static final int eKM;
    Presenter eKN;
    private AppUpgrade eKO;
    private AboutWebFragment eKP;
    TextView mAppVersionTv;
    AboutTextCell mCheckUpdateCell;
    TextView mCopyrightWater;
    AboutTextCell mUpdateLogCell;

    private void Llllllllll(String s, String s1) {
    }

    private void Lllllllllll(String s, String s1) {
        this.startActivity(WebviewActivity.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), s, s1));
    }

    private void M(Boolean boolean0) throws Exception {
        if(boolean0.booleanValue()) {
            new UpgradeDialog(this.getActivity(), this.eKO).show();
            return;
        }
        PermissionUtils.eW("没有存储权限，无法自升级");
    }

    @Override  // com.dji.industry.pilot.homepage.setting.about.fragment.AboutContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppUpgrade appUpgrade0) {
    }

    @Override  // com.dji.industry.pilot.homepage.setting.about.fragment.AboutContract$View
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppUpgrade appUpgrade0) {
    }

    private void amQ() {
    }

    @OnClick({0x7F0A024E})  // id:check_upgrade
    public void checkUpgrade() {
        if(!NetworkUtil.isNetworkAvailable(this.getContext())) {
            ToastBox.iT(0x7F111854);  // string:setting_common_db_check_no_network "Please check your network connection."
            this.eKO = null;
            return;
        }
        if(this.eKO != null && (this.eKO.isUpdate())) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eKO);
            return;
        }
        this.hb(true);
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
    }

    private void hb(boolean z) {
        this.hc(z);
    }

    private void hc(boolean z) {
    }

    public static void lambda$V_6CZ08C7zxRy5qMTyYMqJfvkzk(AboutFragment aboutFragment0, Boolean boolean0) {
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public android.view.View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public void onDestroyView() {
    }

    public static AboutFragment qn(int v) {
    }

    @OnClick({0x7F0A0F2A, 0x7F0A0F29, 0x7F0A1049})  // id:terms_of_use
    public void startTargetActivity(android.view.View view0) {
        if(AboutFragment.eKK == 1) {
            if(0x7F0A0F2A == view0.getId()) {  // id:terms_of_use
                this.Llllllllll(AndUtil.iY(0x7F111038), UrlUtils.bOU());  // string:home_settings_about_info_terms "Terms of Use"
                return;
            }
            if(0x7F0A0F29 == view0.getId()) {  // id:terms_of_privacy
                this.Llllllllll(AndUtil.iY(0x7F111037), UrlUtils.bOX());  // string:home_settings_about_info_privacy "Privacy Policy"
                return;
            }
            if(0x7F0A1049 == view0.getId()) {  // id:update_log
                this.Llllllllll(AndUtil.iY(0x7F11103A), UrlUtils.bOZ() + "?deviceType=pad");  // string:home_settings_about_info_update_log "Update Logs"
                return;
            }
        }
        else {
            if(0x7F0A0F2A == view0.getId()) {  // id:terms_of_use
                this.Lllllllllll(this.getString(0x7F111024), UrlUtils.bOU());  // string:home_menu_title_protocol "Terms of Use"
                return;
            }
            if(0x7F0A0F29 == view0.getId()) {  // id:terms_of_privacy
                this.Lllllllllll(this.getString(0x7F111037), UrlUtils.bOX());  // string:home_settings_about_info_privacy "Privacy Policy"
                return;
            }
            if(0x7F0A1049 == view0.getId()) {  // id:update_log
                this.Lllllllllll(this.getString(0x7F11103A), UrlUtils.bOZ() + "?deviceType=phone");  // string:home_settings_about_info_update_log "Update Logs"
            }
        }
    }
}

