package dji.internal.geofeature.flyforbid;

public class FlySafeConfig {
    static class SingletonHolder {
        private static FlySafeConfig mInstance;

        static {
            SingletonHolder.mInstance = new FlySafeConfig(null);
        }

        static FlySafeConfig access$100() {
        }
    }

    public static final String AIRMAP_FILE_NAME;
    public static final String AIRMAP_FILE_UUID;
    public static final String DJI_FILE_NAME;
    public static final String DJI_FILE_UUID;
    public static final String ENCRYPT_PRECISE_LOCAL_DB_FILE_NAME;
    public static final String GEO_AES_KEY;
    public static final String HAVE_LOADED_LOCAL_PRECISE_DB;
    public static final String KEY_CUR_AIRMAP_FLYFORBID_VERSION;
    public static final String PRECISE_DATABASE_DB_NAME_NORMAL;
    public static final String SDK_SIGNATURE_KEY;

    private FlySafeConfig() {
    }

    FlySafeConfig(dji.internal.geofeature.flyforbid.FlySafeConfig.1 flySafeConfig$10) {
    }

    public static FlySafeConfig getInstance() {
    }

    class dji.internal.geofeature.flyforbid.FlySafeConfig.1 {
    }

}

