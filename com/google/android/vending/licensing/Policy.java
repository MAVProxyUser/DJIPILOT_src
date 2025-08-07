package com.google.android.vending.licensing;

public interface Policy {
    public static final int LICENSED;
    public static final int NOT_LICENSED;
    public static final int RETRY;

    boolean allowAccess();

    void processServerResponse(int arg1, ResponseData arg2);
}

