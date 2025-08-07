package dji.internal.logics;

import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import java.util.ArrayList;

public class SalesStrategicLogic implements DJIParamAccessListener {
    static final class HOLDER {
        private static SalesStrategicLogic instance;

        static {
        }
    }

    public static final class SalesStrategy {
        public static final class Builder {
            int allowToFlyAreaNumbers;
            ArrayList areaCodes;
            StrategyAreaCode currentAreaCode;
            boolean isSupported;
            boolean isTakeOffAllowed;
            int strategy;
            int version;

            public Builder allowToFlyAreaNumbers(int v) {
                this.allowToFlyAreaNumbers = v;
                return this;
            }

            public Builder areaCodes(ArrayList arrayList0) {
            }

            public SalesStrategy build() {
                return new SalesStrategy(this, null);
            }

            public Builder currentAreaCode(int v) {
            }

            public Builder isSupported(boolean z) {
            }

            public Builder isTakeOffAllowed(boolean z) {
            }

            public Builder strategy(int v) {
            }

            public Builder version(int v) {
                this.version = v;
                return this;
            }
        }

        int allowToFlyAreaNumbers;
        ArrayList areaCodes;
        StrategyAreaCode currentAreaCode;
        boolean isSupported;
        boolean isTakeOffAllowed;
        int strategy;
        int version;

        private SalesStrategy(Builder salesStrategicLogic$SalesStrategy$Builder0) {
        }

        SalesStrategy(Builder salesStrategicLogic$SalesStrategy$Builder0, dji.internal.logics.SalesStrategicLogic.1 salesStrategicLogic$10) {
        }

        public int getAllowToFlyAreaNumbers() {
            return this.allowToFlyAreaNumbers;
        }

        public ArrayList getAreaCodes() {
        }

        public StrategyAreaCode getCurrentAreaCode() {
        }

        public int getStrategy() {
        }

        public int getVersion() {
        }

        public boolean isTakeOffAllowed() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class StrategyAreaCode extends Enum {
        private static final StrategyAreaCode[] $VALUES;
        public static final enum StrategyAreaCode DJI_AREA_CODE_ASIA_PACIFIC;
        public static final enum StrategyAreaCode DJI_AREA_CODE_CHN_MAIN_LAND;
        public static final enum StrategyAreaCode DJI_AREA_CODE_GLOBAL;
        public static final enum StrategyAreaCode DJI_AREA_CODE_GLOBAL_CHN;
        public static final enum StrategyAreaCode DJI_AREA_CODE_JPN;
        public static final enum StrategyAreaCode DJI_AREA_CODE_KOR;
        public static final enum StrategyAreaCode DJI_AREA_CODE_PRK;
        public static final enum StrategyAreaCode DJI_AREA_CODE_TWN;
        public static final enum StrategyAreaCode DJI_AREA_CODE_UNKNOWN;
        private final int mValue;

        static {
        }

        private StrategyAreaCode(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static StrategyAreaCode find(int v) {
        }

        public int value() {
        }

        public static StrategyAreaCode valueOf(String s) {
        }

        public static StrategyAreaCode[] values() {
        }
    }

    private SalesStrategy salesStrategy;

    private SalesStrategicLogic() {
    }

    SalesStrategicLogic(dji.internal.logics.SalesStrategicLogic.1 salesStrategicLogic$10) {
    }

    public void destroy() {
    }

    public static SalesStrategicLogic getInstance() {
        return HOLDER.instance;
    }

    private void getListenKeyValue() {
    }

    public void init() {
    }

    @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
        this.salesStrategy = (SalesStrategy)CacheHelper.AG("SalesStrategy");
    }

    class dji.internal.logics.SalesStrategicLogic.1 {
    }

}

