package dji.midware.encryption.util;

public class SDKRegistration {
    private static SDKRegistration kKB;

    public static SDKRegistration getInstance() {
        SDKRegistration sDKRegistration0;
        Class class0 = SDKRegistration.class;
        synchronized(class0) {
            if(SDKRegistration.kKB == null) {
                SDKRegistration.kKB = new SDKRegistration();
            }
            sDKRegistration0 = SDKRegistration.kKB;
        }
        return sDKRegistration0;
    }

    public String x(String s, String s1) {
    }

    public String y(String s, String s1) {
    }
}

