package com.google.android.vending.licensing;

public class StrictPolicy implements Policy {
    private int mLastResponse;

    @Override  // com.google.android.vending.licensing.Policy
    public boolean allowAccess() {
    }

    @Override  // com.google.android.vending.licensing.Policy
    public void processServerResponse(int v, ResponseData responseData0) {
    }
}

