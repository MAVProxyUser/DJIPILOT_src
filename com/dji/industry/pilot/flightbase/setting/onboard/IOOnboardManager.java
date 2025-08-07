package com.dji.industry.pilot.flightbase.setting.onboard;

import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.data.model.IOConfigOnBoard;
import com.dji.industry.pilot.data.model.IOStatesOnBoard;
import dji.common.product.Model;
import dji.keysdk.DJIKey;

public class IOOnboardManager implements KeyView {
    private static final String TAG;
    private Model dqS;
    private KeyPresenter dtQ;
    private IOConfigOnBoard eeL;
    private boolean eeM;
    private boolean eeN;
    private int eeO;
    private static IOOnboardManager eeP;
    private DJIKey eeQ;

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOStatesOnBoard iOStatesOnBoard0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOStatesOnBoard iOStatesOnBoard0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOConfigOnBoard iOConfigOnBoard0) {
    }

    private void aHS() {
    }

    public IOConfigOnBoard aHT() {
        return this.eeL;
    }

    public boolean aHU() {
    }

    public boolean aHV() {
    }

    public void fc(boolean z) {
    }

    public void fd(boolean z) {
    }

    public static IOOnboardManager getInstance() {
    }

    public IOStatesOnBoard oP(int v) {
        return v < 0 || (this.eeL == null || this.eeL.Ww().size() <= v) ? null : ((IOStatesOnBoard)this.eeL.Ww().get(v));
    }

    public void onDestroy() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

