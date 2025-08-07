package com.dji.industry.pilot.manualflight;

import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.common.airlink.LightbridgeFrequencyBand;
import dji.common.product.Model;
import dji.keysdk.DJIKey;

public class SwitchFrequencyBtnActHandler implements KeyView {
    private DJIKey dLx;
    private boolean dYt;
    private DJIKey dZu;
    private DJIKey dZv;
    private Model dqS;
    private KeyPresenter drg;

    public void aZZ() {
    }

    private void ajs() {
    }

    private void bck() {
    }

    private void bcl() {
        LightbridgeFrequencyBand lightbridgeFrequencyBand0 = (LightbridgeFrequencyBand)this.drg.getValue(this.dZu);
        LightbridgeFrequencyBand[] arr_lightbridgeFrequencyBand = (LightbridgeFrequencyBand[])this.drg.getValue(this.dZv);
        if(arr_lightbridgeFrequencyBand != null && arr_lightbridgeFrequencyBand.length > 0) {
            for(int v = 0; v < arr_lightbridgeFrequencyBand.length; ++v) {
                if(arr_lightbridgeFrequencyBand[v] == lightbridgeFrequencyBand0) {
                    LightbridgeFrequencyBand lightbridgeFrequencyBand1 = arr_lightbridgeFrequencyBand[(v + 1) % arr_lightbridgeFrequencyBand.length];
                    if(lightbridgeFrequencyBand1 != lightbridgeFrequencyBand0) {
                        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dZu, lightbridgeFrequencyBand1).retry(2L).subscribe();
                    }
                }
            }
        }
    }

    public void register() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    public void unregister() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

