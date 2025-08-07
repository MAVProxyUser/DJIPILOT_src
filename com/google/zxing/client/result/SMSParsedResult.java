package com.google.zxing.client.result;

public final class SMSParsedResult extends ParsedResult {
    private final String body;
    private final String[] numbers;
    private final String subject;
    private final String[] vias;

    public SMSParsedResult(String s, String s1, String s2, String s3) {
    }

    public SMSParsedResult(String[] arr_s, String[] arr_s1, String s, String s1) {
    }

    public String getBody() {
    }

    @Override  // com.google.zxing.client.result.ParsedResult
    public String getDisplayResult() {
    }

    public String[] getNumbers() {
    }

    public String getSMSURI() {
    }

    public String getSubject() {
    }

    public String[] getVias() {
    }
}

