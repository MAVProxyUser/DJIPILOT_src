package com.google.zxing.client.result;

public final class WifiParsedResult extends ParsedResult {
    private final boolean hidden;
    private final String networkEncryption;
    private final String password;
    private final String ssid;

    public WifiParsedResult(String s, String s1, String s2) {
    }

    public WifiParsedResult(String s, String s1, String s2, boolean z) {
    }

    @Override  // com.google.zxing.client.result.ParsedResult
    public String getDisplayResult() {
        StringBuilder stringBuilder0 = new StringBuilder(80);
        WifiParsedResult.maybeAppend(this.ssid, stringBuilder0);
        WifiParsedResult.maybeAppend(this.networkEncryption, stringBuilder0);
        WifiParsedResult.maybeAppend(this.password, stringBuilder0);
        WifiParsedResult.maybeAppend(Boolean.toString(this.hidden), stringBuilder0);
        return stringBuilder0.toString();
    }

    public String getNetworkEncryption() {
    }

    public String getPassword() {
    }

    public String getSsid() {
    }

    public boolean isHidden() {
    }
}

