package com.google.zxing.client.result;

import java.util.Map;

public final class ExpandedProductParsedResult extends ParsedResult {
    public static final String KILOGRAM;
    public static final String POUND;
    private final String bestBeforeDate;
    private final String expirationDate;
    private final String lotNumber;
    private final String packagingDate;
    private final String price;
    private final String priceCurrency;
    private final String priceIncrement;
    private final String productID;
    private final String productionDate;
    private final String rawText;
    private final String sscc;
    private final Map uncommonAIs;
    private final String weight;
    private final String weightIncrement;
    private final String weightType;

    public ExpandedProductParsedResult(String s, String s1, String s2, String s3, String s4, String s5, String s6, String s7, String s8, String s9, String s10, String s11, String s12, String s13, Map map0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    private static boolean equalsOrNull(Object object0, Object object1) {
    }

    public String getBestBeforeDate() {
    }

    @Override  // com.google.zxing.client.result.ParsedResult
    public String getDisplayResult() {
    }

    public String getExpirationDate() {
    }

    public String getLotNumber() {
    }

    public String getPackagingDate() {
        return this.packagingDate;
    }

    public String getPrice() {
    }

    public String getPriceCurrency() {
    }

    public String getPriceIncrement() {
    }

    public String getProductID() {
    }

    public String getProductionDate() {
    }

    public String getRawText() {
    }

    public String getSscc() {
        return this.sscc;
    }

    public Map getUncommonAIs() {
        return this.uncommonAIs;
    }

    public String getWeight() {
    }

    public String getWeightIncrement() {
    }

    public String getWeightType() {
    }

    @Override
    public int hashCode() {
    }

    private static int hashNotNull(Object object0) {
        return object0 == null ? 0 : object0.hashCode();
    }
}

