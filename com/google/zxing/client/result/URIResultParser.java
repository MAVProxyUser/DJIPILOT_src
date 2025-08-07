package com.google.zxing.client.result;

import com.google.zxing.Result;
import java.util.regex.Pattern;

public final class URIResultParser extends ResultParser {
    private static final Pattern URL_WITHOUT_PROTOCOL_PATTERN;
    private static final Pattern URL_WITH_PROTOCOL_PATTERN;

    static {
    }

    static boolean isBasicallyValidURI(String s) {
    }

    @Override  // com.google.zxing.client.result.ResultParser
    public ParsedResult parse(Result result0) {
    }

    public URIParsedResult parse(Result result0) {
    }
}

