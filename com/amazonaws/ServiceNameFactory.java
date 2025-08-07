package com.amazonaws;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
final class ServiceNameFactory extends Enum {
    private static final ServiceNameFactory[] $VALUES;

    static {
    }

    private ServiceNameFactory(String s, int v) {
        super(s, v);
    }

    static String getServiceName(String s) {
    }

    public static ServiceNameFactory valueOf(String s) {
        return (ServiceNameFactory)Enum.valueOf(ServiceNameFactory.class, s);
    }

    public static ServiceNameFactory[] values() {
    }
}

