package com.dji.industry.pilot.login.password;

import android.os.Bundle;
import android.text.Html;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import butterknife.ButterKnife;
import com.dji.industry.pilot.login.BaseLoginFragment;

public class PasswordFragment extends BaseLoginFragment {
    TextView mSignUpAgreement;

    public static PasswordFragment aXy() {
        return new PasswordFragment();
    }

    @Override  // com.dji.industry.pandora.uikit.BaseFragment
    public int getLayoutId() {
        return 0x7F0D0140;  // layout:fragment_pasword
    }

    @Override  // com.dji.industry.pilot.login.BaseLoginFragment
    public String getTitle() {
    }

    @Override  // com.dji.industry.pilot.common.AppFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        View view0 = super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        ButterKnife.bind(this, view0);
        String s = this.getString(0x7F111C71);  // string:sign_in_agreement_tips "By logging in, you agree to the <a href=\'file:///android_asset/htmls/en/terms_of_use.html\' 
                                                // style=\'text-decoration:none; color:#0000FF\'>User Agreement</a> and <a href=\'file:///android_asset/htmls/en/privacy_policy.html\' 
                                                // style=\'text-decoration:none; color:#0000FF\'>Privacy Policy</a>."
        this.mSignUpAgreement.setText(Html.fromHtml(s));
        this.mSignUpAgreement.setMovementMethod(LinkMovementMethod.getInstance());
        return view0;
    }
}

