package com.google.zxing.client.result;

public final class ISBNParsedResult extends ParsedResult {
    private final String isbn;

    ISBNParsedResult(String s) {
        super(ParsedResultType.ISBN);
        this.isbn = s;
    }

    @Override  // com.google.zxing.client.result.ParsedResult
    public String getDisplayResult() {
    }

    public String getISBN() {
    }
}

