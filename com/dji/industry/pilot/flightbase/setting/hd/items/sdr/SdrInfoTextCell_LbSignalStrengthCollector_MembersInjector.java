package com.dji.industry.pilot.flightbase.setting.hd.items.sdr;

import com.dji.industry.pilot.domain.repository.AirLinkRepository;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class SdrInfoTextCell_LbSignalStrengthCollector_MembersInjector implements MembersInjector {
    private final Provider edo;

    public SdrInfoTextCell_LbSignalStrengthCollector_MembersInjector(Provider provider0) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0) {
        return new SdrInfoTextCell_LbSignalStrengthCollector_MembersInjector(provider0);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LbSignalStrengthCollector sdrInfoTextCell$LbSignalStrengthCollector0, AirLinkRepository airLinkRepository0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LbSignalStrengthCollector sdrInfoTextCell$LbSignalStrengthCollector0) {
        SdrInfoTextCell_LbSignalStrengthCollector_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(sdrInfoTextCell$LbSignalStrengthCollector0, ((AirLinkRepository)this.edo.get()));
    }
}

