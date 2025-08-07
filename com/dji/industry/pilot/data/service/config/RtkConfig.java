package com.dji.industry.pilot.data.service.config;

public class RtkConfig extends BaseConfig {
    static class RtkSingletonHolder {
        private static RtkConfig cTs;

        static {
            RtkSingletonHolder.cTs = new RtkConfig();
        }

        static RtkConfig ajl() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ServerType extends Enum {
        public static final enum ServerType AGR;
        public static final enum ServerType PRODUCTION;
        public static final enum ServerType STAGING;
        public static final enum ServerType TESTING;
        private static final ServerType[] cTt;
        private int index;

        static {
        }

        private ServerType(String s, int v, int v1) {
        }

        public int value() {
        }

        public static ServerType valueOf(String s) {
            return (ServerType)Enum.valueOf(ServerType.class, s);
        }

        public static ServerType[] values() {
            return (ServerType[])ServerType.cTt.clone();
        }
    }

    public static final String URL_PATH;

    @Override  // com.dji.industry.pilot.data.service.config.BaseConfig
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ServiceTypeEnum baseConfig$ServiceTypeEnum0) {
    }

    @Override  // com.dji.industry.pilot.data.service.config.BaseConfig
    public String aiZ() {
    }

    @Override  // com.dji.industry.pilot.data.service.config.BaseConfig
    public ServiceTypeEnum ajb() {
    }

    public static RtkConfig getInstance() {
    }

    private native String getRtkUrl(int arg1) {
    }
}

