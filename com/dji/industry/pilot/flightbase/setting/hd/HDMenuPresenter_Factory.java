package com.dji.industry.pilot.flightbase.setting.hd;

import dagger.internal.Factory;
import javax.inject.Provider;

public final class HDMenuPresenter_Factory implements Factory {
    private final Provider csw;
    private final Provider csx;
    private final Provider dYM;
    private final Provider dsW;
    private final Provider dzy;

    public HDMenuPresenter_Factory(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4) {
        this.dsW = provider0;
        this.dYM = provider1;
        this.dzy = provider2;
        this.csw = provider3;
        this.csx = provider4;
    }

    public static HDMenuPresenter_Factory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4) {
    }

    public static HDMenuPresenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View hDMenuContract$View0) {
    }

    public HDMenuPresenter aGm() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
        return this.aGm();
    }
}

