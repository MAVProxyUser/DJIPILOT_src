package com.dji.industry.pilot.flightbase.setting.rtk.item;

import com.dji.industry.pilot.injection.components.AppComponent;
import dagger.internal.Preconditions;

public final class DaggerRtkViewComponent implements RtkViewComponent {
    public static final class Builder {
        private AppComponent csZ;

        private Builder() {
        }

        Builder(com.dji.industry.pilot.flightbase.setting.rtk.item.DaggerRtkViewComponent.1 daggerRtkViewComponent$10) {
        }

        public Builder Kkkkkkkkkkkkkkkkkkk(AppComponent appComponent0) {
        }

        public RtkViewComponent aMX() {
            Preconditions.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.csZ, AppComponent.class);
            return new DaggerRtkViewComponent(this.csZ, null);
        }
    }

    private final AppComponent csZ;

    private DaggerRtkViewComponent(AppComponent appComponent0) {
    }

    DaggerRtkViewComponent(AppComponent appComponent0, com.dji.industry.pilot.flightbase.setting.rtk.item.DaggerRtkViewComponent.1 daggerRtkViewComponent$10) {
    }

    private RtkCoordinateSpinnerWidget Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkCoordinateSpinnerWidget rtkCoordinateSpinnerWidget0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rtk.item.RtkViewComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkCoordinateSpinnerWidget rtkCoordinateSpinnerWidget0) {
    }

    public static Builder aMW() {
    }

    class com.dji.industry.pilot.flightbase.setting.rtk.item.DaggerRtkViewComponent.1 {
    }

}

