package com.google.zxing.client.result;

public final class ProductParsedResult extends ParsedResult {
    private final String normalizedProductID;
    private final String productID;

    ProductParsedResult(String s) {
        this(s, s);
    }

    ProductParsedResult(String s, String s1) {
    }

    @Override  // com.google.zxing.client.result.ParsedResult
    public String getDisplayResult() {
    }

    public String getNormalizedProductID() {
    }

    public String getProductID() {
    }
}

