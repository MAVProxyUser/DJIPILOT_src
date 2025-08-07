package lecho.lib.hellocharts.model;

public class SelectedValue {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SelectedValueType extends Enum {
        public static final enum SelectedValueType COLUMN;
        public static final enum SelectedValueType LINE;
        public static final enum SelectedValueType NONE;
        private static final SelectedValueType[] nGE;

        static {
        }

        private SelectedValueType(String s, int v) {
        }

        public static SelectedValueType valueOf(String s) {
        }

        public static SelectedValueType[] values() {
        }
    }

    private int nGB;
    private int nGC;
    private SelectedValueType nGD;

    public SelectedValue() {
    }

    public SelectedValue(int v, int v1, SelectedValueType selectedValue$SelectedValueType0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, SelectedValueType selectedValue$SelectedValueType0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SelectedValueType selectedValue$SelectedValueType0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SelectedValue selectedValue0) {
    }

    public void ZV(int v) {
        this.nGB = v;
    }

    public void ZW(int v) {
    }

    public void clear() {
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null) {
            return false;
        }
        if(this.getClass() != object0.getClass()) {
            return false;
        }
        if(this.nGB != ((SelectedValue)object0).nGB) {
            return false;
        }
        return this.nGC != ((SelectedValue)object0).nGC ? false : this.nGD == ((SelectedValue)object0).nGD;
    }

    public int evZ() {
    }

    public int ewa() {
    }

    public SelectedValueType ewb() {
    }

    @Override
    public int hashCode() {
        int v = ((this.nGB + 0x1F) * 0x1F + this.nGC) * 0x1F;
        return this.nGD == null ? v : v + this.nGD.hashCode();
    }

    public boolean isSet() {
        return this.nGB >= 0 && this.nGC >= 0;
    }

    @Override
    public String toString() {
    }
}

