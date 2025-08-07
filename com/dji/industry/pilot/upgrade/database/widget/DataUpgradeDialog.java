package com.dji.industry.pilot.upgrade.database.widget;

import android.content.Context;
import android.widget.CheckBox;
import android.widget.TextView;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.view.CommonAlertDialog;

public class DataUpgradeDialog extends CommonAlertDialog {
    private CheckBox mCheckBox;
    private Context mContext;
    private TextView mLeftBtn;
    private TextView mRightBtn;

    public DataUpgradeDialog(Context context0) {
        super(context0);
        this.mContext = context0;
        this.initView();
    }

    private void initView() {
        this.mLeftBtn = (TextView)this.dtP.findViewById(0x7F0A028B);  // id:common_alert_left_btn
        this.mLeftBtn.setTextColor(AndUtil.jb(0x7F0600EF));  // color:dic_color_c9_blue
        this.mLeftBtn.setText(0x7F11034B);  // string:dialog_left_ignore "Ignore"
        this.mRightBtn = (TextView)this.dtP.findViewById(0x7F0A028C);  // id:common_alert_right_btn
        this.mRightBtn.setTextColor(AndUtil.jb(0x7F0600EF));  // color:dic_color_c9_blue
        this.mRightBtn.setText(0x7F110356);  // string:dialog_right_upgrade "Update"
        this.mCheckBox = (CheckBox)this.dtP.findViewById(0x7F0A0287);  // id:common_alert_checkbox
        this.mCheckBox.setVisibility(8);
        this.setCanceledOnTouchOutside(false);
    }
}

