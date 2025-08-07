package dji.internal.flyzone;

import java.util.List;

public class CountDownLandingModel {
    public interface Callback {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CountDownLandingModel arg1);
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Type extends Enum {
        public static final enum Type IN_AUTH_AREA_WITH_LICENSE;
        public static final enum Type NORMAL;
        private static final Type[] jxE;

        static {
        }

        private Type(String s, int v) {
        }

        public static Type valueOf(String s) {
        }

        public static Type[] values() {
            return (Type[])Type.jxE.clone();
        }
    }

    private int countDown;
    private List jxC;
    private Type jxD;

    public CountDownLandingModel(List list0, int v, Type countDownLandingModel$Type0) {
    }

    public int cZK() {
    }

    public Type cZL() {
        return this.jxD;
    }

    public List getFlyZoneInformationList() {
    }
}

