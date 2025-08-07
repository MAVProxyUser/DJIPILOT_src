package dji.common.remotecontroller;

public class ChargeRemaining {
    public interface Callback {
        void onUpdate(ChargeRemaining arg1);
    }

    private boolean isCharging;
    private int remainingChargeInPercent;
    private int remainingChargeInmAh;

    public ChargeRemaining(int v, int v1) {
    }

    public ChargeRemaining(int v, int v1, boolean z) {
        this.remainingChargeInmAh = v;
        this.remainingChargeInPercent = v1;
        this.isCharging = z;
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int getRemainingChargeInPercent() {
    }

    public int getRemainingChargeInmAh() {
    }

    @Override
    public int hashCode() {
    }

    public boolean isCharging() {
    }
}

