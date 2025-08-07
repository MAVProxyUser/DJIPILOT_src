package com.dji.industry.pilot.upgrade2.firmware.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.dji.industry.pandora.utils.ConvertUtil;
import com.dji.industry.pandora.utils.RxUtils;
import com.dji.industry.pilot.upgrade2.model.UpElement.FirmwareInfo;
import com.dji.industry.pilot.upgrade2.model.UpElement;
import com.dji.industry.pilot.upgrade2.utils.UpgradeLog;
import com.dji.industry.pilot.upgrade2.utils.UpgradeResHelper;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import java.util.Locale;

public class FirmwareUpgradeSingleComponentView extends FirmwareUpgradeComponentView {
    private static final String TAG;
    private CompositeDisposable gBN;
    TextView mComponentTypeTv;
    FirmwareUpgradeReleaseNoteRetryView mFirmwareUpgradeReleaseNoteRetryView;
    TextView mReleaseNoteTv;
    ImageView mUpgradeIcon;
    TextView mVersionSizeTv;
    TextView mVersionTitleTv;
    TextView mVersionTv;

    static {
    }

    public FirmwareUpgradeSingleComponentView(Context context0) {
    }

    public FirmwareUpgradeSingleComponentView(Context context0, AttributeSet attributeSet0) {
    }

    public FirmwareUpgradeSingleComponentView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FirmwareInfo upElement$FirmwareInfo0) throws Exception {
        this.mReleaseNoteTv.setText((TextUtils.isEmpty(upElement$FirmwareInfo0.gBR) ? "Update log is empty." : upElement$FirmwareInfo0.gBR));
        String s = ConvertUtil.Illllllllllllllllllllllll(upElement$FirmwareInfo0.fileSize);
        this.mVersionTv.setText(String.format(Locale.US, "%s  %s", upElement$FirmwareInfo0.version, upElement$FirmwareInfo0.gBS));
        this.mVersionSizeTv.setText(s);
        this.mFirmwareUpgradeReleaseNoteRetryView.stopLoading();
        this.mVersionSizeTv.setVisibility(0);
        this.mReleaseNoteTv.setVisibility(0);
        this.mVersionTv.setVisibility(0);
        this.mVersionTitleTv.setVisibility(0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpElement upElement0, View view0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpElement upElement0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpElement upElement0, Throwable throwable0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.upgrade2.firmware.view.FirmwareUpgradeComponentView
    public void cX(List list0) {
        RxUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gBN);
        if(list0.size() > 0) {
            UpElement upElement0 = (UpElement)list0.get(0);
            if(upElement0.bMr()) {
                this.mVersionTv.setText((upElement0.getVersion() == null ? "N/A" : upElement0.getVersion()));
                this.mVersionSizeTv.setVisibility(8);
            }
            else {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(upElement0);
            }
            this.mUpgradeIcon.setImageResource(UpgradeResHelper.Wwwwwwwwwwwwwwwwwwwwwwww(upElement0.ahZ()));
            this.mComponentTypeTv.setText(UpgradeResHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwww(upElement0.getComponentType()));
            return;
        }
        UpgradeLog.LOGE(FirmwareUpgradeSingleComponentView.TAG, "showUpgradeElement upElementList size = 0");
    }

    public static void lambda$IcbfzeBkvRbz2S-1QuQbuWw-5uA(FirmwareUpgradeSingleComponentView firmwareUpgradeSingleComponentView0, FirmwareInfo upElement$FirmwareInfo0) {
    }

    public static void lambda$WUAxu_bYrV9CY2lHquGbhJtbNDM(FirmwareUpgradeSingleComponentView firmwareUpgradeSingleComponentView0, UpElement upElement0, Throwable throwable0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }
}

