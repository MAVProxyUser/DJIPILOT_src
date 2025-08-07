package dji.common.gimbal;

import java.util.Arrays;

public class BothControlGimbals {
    public static final class Builder {
        private int[] controlGimbals;
        private boolean isBothControl;

        public static Builder aBothControlGimbals() {
        }

        public BothControlGimbals build() {
            BothControlGimbals bothControlGimbals0 = new BothControlGimbals();
            int[] arr_v = this.controlGimbals;
            if(arr_v != null) {
                Arrays.sort(arr_v);
            }
            BothControlGimbals.access$002(bothControlGimbals0, this.controlGimbals);
            BothControlGimbals.access$102(bothControlGimbals0, this.isBothControl);
            return bothControlGimbals0;
        }

        public Builder controlGimbals(int[] arr_v) {
        }

        public Builder isBothControl(boolean z) {
        }
    }

    private int[] controlGimbals;
    private boolean isBothControl;

    static int[] access$002(BothControlGimbals bothControlGimbals0, int[] arr_v) {
    }

    static boolean access$102(BothControlGimbals bothControlGimbals0, boolean z) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public int[] getCtrlGimbals() {
        return this.controlGimbals;
    }

    @Override
    public int hashCode() {
        return this.isBothControl * 0x1F + Arrays.hashCode(this.controlGimbals);
    }

    public boolean isBothControl() {
    }
}

