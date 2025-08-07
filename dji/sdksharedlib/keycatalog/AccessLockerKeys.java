package dji.sdksharedlib.keycatalog;

public class AccessLockerKeys extends DJISDKCacheKeys {
    public static final String ACCESS_LOCKER_STATE;
    public static final String ACCESS_LOCKER_USERNAME;
    public static final String ACCESS_LOCKER_VERSION;
    public static final String COMPONENT_KEY;
    public static final String FORMAT;
    public static final String FORMATTING_STATE;
    public static final String LOGIN;
    public static final String MODIFY_USER_ACCOUNT;
    public static final String RESET_USER_ACCOUNT;
    public static final String SET_UP_USER;

    public AccessLockerKeys(String s) {
        super(s);
    }

    @Override  // dji.sdksharedlib.keycatalog.DJISDKCacheKeys
    protected String dXt() {
        return "AccessLocker";
    }
}

