package com.dji.industry.pilot.manualflight.livevideo.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.common.camera.SettingsDefinitions.DisplayMode;
import dji.common.camera.SettingsDefinitions.MeteringMode;
import dji.common.product.Model;
import dji.keysdk.DJIKey;

public class AverageMeteringWidget extends AppCompatImageView implements View.OnClickListener, KeyView {
    private DisplayMode cKM;
    private Model dqS;
    private KeyPresenter drg;
    private DJIKey duy;
    private int dwT;
    private DJIKey fcE;
    private DJIKey fcF;
    private MeteringMode fcG;
    private boolean fcH;
    private DJIKey fcz;

    public AverageMeteringWidget(Context context0) {
    }

    public AverageMeteringWidget(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public AverageMeteringWidget(Context context0, AttributeSet attributeSet0, int v) {
    }

    private boolean Wwwwwwwwwwwwwwwwwww(Model model0) {
    }

    @Override  // android.widget.ImageView
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override  // android.view.View$OnClickListener
    public void onClick(View view0) {
        if(this.fcG == MeteringMode.SPOT) {
            if(this.fcH) {
                ToastBox.iT(0x7F110795);  // string:fpv_cant_metering_ae "AE locked. Metering disabled."
                return;
            }
            this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fcE, MeteringMode.AVERAGE).subscribe();
            return;
        }
        ToastBox.iT(0x7F110B98);  // string:fpv_toast_tap_to_spotmetering "Tap anywhere onscreen for spot metering"
    }

    @Override  // android.widget.ImageView
    protected void onDetachedFromWindow() {
    }

    public void setKeyIndex(int v) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }

    class com.dji.industry.pilot.manualflight.livevideo.widgets.AverageMeteringWidget.1 {
        static final int[] cZP;

        static {
            com.dji.industry.pilot.manualflight.livevideo.widgets.AverageMeteringWidget.1.cZP = new int[Model.values().length];
            try {
                com.dji.industry.pilot.manualflight.livevideo.widgets.AverageMeteringWidget.1.cZP[Model.MAVIC_2_ENTERPRISE_ADVANCED.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

