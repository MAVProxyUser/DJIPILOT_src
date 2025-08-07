package dji.common.battery;

import dji.common.batterybox.ChargerChBatteryState;

public class BatteryInfo {
    public static final class Builder {
        private int capacity;
        private ChargerChBatteryState chargerChBatteryState;

        static ChargerChBatteryState access$000(Builder batteryInfo$Builder0) {
        }

        static int access$100(Builder batteryInfo$Builder0) {
        }

        public BatteryInfo build() {
        }

        public Builder capacity(int v) {
        }

        public Builder chargerChBatteryState(ChargerChBatteryState chargerChBatteryState0) {
        }
    }

    public interface Callback {
        void onUpdate(BatteryInfo arg1);
    }

    private final int capacity;
    private final ChargerChBatteryState chargerChBatteryState;

    private BatteryInfo(Builder batteryInfo$Builder0) {
        this.chargerChBatteryState = Builder.access$000(batteryInfo$Builder0);
        this.capacity = Builder.access$100(batteryInfo$Builder0);
    }

    BatteryInfo(Builder batteryInfo$Builder0, dji.common.battery.BatteryInfo.1 batteryInfo$10) {
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 != null && this.getClass() == object0.getClass()) {
            return this.capacity != ((BatteryInfo)object0).capacity ? false : this.chargerChBatteryState == ((BatteryInfo)object0).chargerChBatteryState;
        }
        return false;
    }

    public int getCapacity() {
        return this.capacity;
    }

    public ChargerChBatteryState getChargerChBatteryState() {
        return this.chargerChBatteryState;
    }

    @Override
    public int hashCode() {
    }

    class dji.common.battery.BatteryInfo.1 {
    }

}

