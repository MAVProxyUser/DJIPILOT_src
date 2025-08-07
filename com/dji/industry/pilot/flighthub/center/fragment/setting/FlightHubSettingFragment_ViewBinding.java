package com.dji.industry.pilot.flighthub.center.fragment.setting;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell;
import com.dji.industry.pandora.uikit.widget.cell.TextCell;

public class FlightHubSettingFragment_ViewBinding implements Unbinder {
    private FlightHubSettingFragment eyg;
    private View eyh;

    public FlightHubSettingFragment_ViewBinding(FlightHubSettingFragment flightHubSettingFragment0, View view0) {
        this.eyg = flightHubSettingFragment0;
        flightHubSettingFragment0.mOpenCloudSc = (SwitcherCell)Utils.findRequiredViewAsType(view0, 0x7F0A03D5, "field \'mOpenCloudSc\'", SwitcherCell.class);  // id:fh_open_cloud_sc
        flightHubSettingFragment0.mProductImg = (ImageView)Utils.findRequiredViewAsType(view0, 0x7F0A03CA, "field \'mProductImg\'", ImageView.class);  // id:fh_cloud_product_img
        flightHubSettingFragment0.mStatusImg = (ImageView)Utils.findRequiredViewAsType(view0, 0x7F0A03CB, "field \'mStatusImg\'", ImageView.class);  // id:fh_cloud_status_img
        flightHubSettingFragment0.mProductTv = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A03C5, "field \'mProductTv\'", TextView.class);  // id:fh_cloud_bind_product_tv
        flightHubSettingFragment0.mBindTipsTv = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A03C8, "field \'mBindTipsTv\'", TextView.class);  // id:fh_cloud_bind_tips_tv
        View view1 = Utils.findRequiredView(view0, 0x7F0A03C3, "field \'mBindBtn\' and method \'onBtnClick\'");  // id:fh_cloud_bind_btn
        flightHubSettingFragment0.mBindBtn = (Button)Utils.castView(view1, 0x7F0A03C3, "field \'mBindBtn\'", Button.class);  // id:fh_cloud_bind_btn
        this.eyh = view1;
        view1.setOnClickListener(new DebouncingOnClickListener(flightHubSettingFragment0) {
            final FlightHubSettingFragment eyi;
            final FlightHubSettingFragment_ViewBinding eyj;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        flightHubSettingFragment0.mUserNameTc = (TextCell)Utils.findRequiredViewAsType(view0, 0x7F0A03C2, "field \'mUserNameTc\'", TextCell.class);  // id:fh_cloud_account_user_name
        flightHubSettingFragment0.mPhoneTc = (TextCell)Utils.findRequiredViewAsType(view0, 0x7F0A03C0, "field \'mPhoneTc\'", TextCell.class);  // id:fh_cloud_account_phone
        flightHubSettingFragment0.mEmailTc = (TextCell)Utils.findRequiredViewAsType(view0, 0x7F0A03BF, "field \'mEmailTc\'", TextCell.class);  // id:fh_cloud_account_email
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

