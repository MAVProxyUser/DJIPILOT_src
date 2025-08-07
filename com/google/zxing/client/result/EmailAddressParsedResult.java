package com.google.zxing.client.result;

public final class EmailAddressParsedResult extends ParsedResult {
    private final String[] bccs;
    private final String body;
    private final String[] ccs;
    private final String subject;
    private final String[] tos;

    EmailAddressParsedResult(String s) {
    }

    EmailAddressParsedResult(String[] arr_s, String[] arr_s1, String[] arr_s2, String s, String s1) {
        super(ParsedResultType.EMAIL_ADDRESS);
        this.tos = arr_s;
        this.ccs = arr_s1;
        this.bccs = arr_s2;
        this.subject = s;
        this.body = s1;
    }

    public String[] getBCCs() {
        return this.bccs;
    }

    public String getBody() {
        return this.body;
    }

    public String[] getCCs() {
    }

    @Override  // com.google.zxing.client.result.ParsedResult
    public String getDisplayResult() {
    }

    public String getEmailAddress() {
    }

    public String getMailtoURI() {
    }

    public String getSubject() {
    }

    public String[] getTos() {
        return this.tos;
    }
}

