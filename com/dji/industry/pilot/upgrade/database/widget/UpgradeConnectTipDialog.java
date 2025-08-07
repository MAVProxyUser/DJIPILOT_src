package com.dji.industry.pilot.upgrade.database.widget;

import android.content.Context;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import com.dji.industry.pandora.uikit.dialog.BaseDialog;
import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.common.product.Model;
import dji.dbox.upgrade.p4.constants.DJIUpDeviceType;
import dji.keysdk.DJIKey;
import dji.keysdk.ProductKey;

public class UpgradeConnectTipDialog extends BaseDialog implements View.OnClickListener, KeyView {
    private Model dqS;
    private KeyPresenter dtQ;
    private DJIKey dtR;
    private ImageView eyS;
    private DJIUpDeviceType gvp;
    private TextView mConfirmBtn;
    private TextView mContent;
    private TextView mTitle;

    public UpgradeConnectTipDialog(Context context0) {
        super(context0, 0x7F1200F1);  // style:LogDialog
        Window window0 = this.getWindow();
        if(window0 != null) {
            window0.getAttributes().dimAmount = 0.5f;
            window0.setGravity(17);
            window0.setFlags(-1, 2);
        }
        this.setCancelable(false);
        this.setContentView(0x7F0D00ED);  // layout:dialog_upgrade_connect_tip
        this.mTitle = (TextView)this.findViewById(0x7F0A0344);  // id:dialog_title
        this.mTitle.setText(0x7F111FFC);  // string:upgrade_tip_link_title "Connect your device as indicated."
        this.mConfirmBtn = (TextView)this.findViewById(0x7F0A02CA);  // id:confirm_button
        this.mConfirmBtn.setText(0x7F1100E4);  // string:app_confirm "OK"
        this.mConfirmBtn.setOnClickListener(this);
        this.mContent = (TextView)this.findViewById(0x7F0A033C);  // id:dialog_content
        this.mContent.setText(0x7F111FF7);  // string:upgrade_tip_link_content "Please connect your mobile device to your aircraft, 
                                            // and turn on the update switch next to the port."
        this.eyS = (ImageView)this.findViewById(0x7F0A0341);  // id:dialog_img
        this.eyS.setBackgroundColor(0);
        this.eyS.setBackground(null);
        this.eyS.setBackgroundResource(0x7F0809CF);  // drawable:upgrade_m200_connect_img
        this.dtQ = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).UP().UN();
        this.dtR = ProductKey.create("ModelName");
        this.dtQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dtR);
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public int QC() {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpDeviceType dJIUpDeviceType0) {
    }

    @Override  // android.app.Dialog
    public void onAttachedToWindow() {
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
    }

    @Override  // android.app.Dialog
    public void onDetachedFromWindow() {
    }

    @Override  // com.dji.industry.pandora.uikit.dialog.BaseDialog
    public void show() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

