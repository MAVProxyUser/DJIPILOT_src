package com.google.zxing.client.result;

public abstract class ParsedResult {
    private final ParsedResultType type;

    protected ParsedResult(ParsedResultType parsedResultType0) {
    }

    public abstract String getDisplayResult();

    public final ParsedResultType getType() {
        return this.type;
    }

    public static void maybeAppend(String s, StringBuilder stringBuilder0) {
    }

    public static void maybeAppend(String[] arr_s, StringBuilder stringBuilder0) {
    }

    @Override
    public final String toString() {
    }
}

