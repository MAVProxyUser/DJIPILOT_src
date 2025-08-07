package com.google.zxing.client.result;

public final class TelParsedResult extends ParsedResult {
    private final String number;
    private final String telURI;
    private final String title;

    public TelParsedResult(String s, String s1, String s2) {
    }

    @Override  // com.google.zxing.client.result.ParsedResult
    public String getDisplayResult() {
        StringBuilder stringBuilder0 = new StringBuilder(20);
        TelParsedResult.maybeAppend(this.number, stringBuilder0);
        TelParsedResult.maybeAppend(this.title, stringBuilder0);
        return stringBuilder0.toString();
    }

    public String getNumber() {
    }

    public String getTelURI() {
    }

    public String getTitle() {
    }
}

