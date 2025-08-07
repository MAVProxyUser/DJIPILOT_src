package com.google.zxing.client.result;

public final class GeoParsedResult extends ParsedResult {
    private final double altitude;
    private final double latitude;
    private final double longitude;
    private final String query;

    GeoParsedResult(double f, double f1, double f2, String s) {
    }

    public double getAltitude() {
    }

    @Override  // com.google.zxing.client.result.ParsedResult
    public String getDisplayResult() {
    }

    public String getGeoURI() {
    }

    public double getLatitude() {
    }

    public double getLongitude() {
    }

    public String getQuery() {
        return this.query;
    }
}

