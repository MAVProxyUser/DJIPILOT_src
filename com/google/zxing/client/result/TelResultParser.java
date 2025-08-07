package com.google.zxing.client.result;

import com.google.zxing.Result;

public final class TelResultParser extends ResultParser {
    @Override  // com.google.zxing.client.result.ResultParser
    public ParsedResult parse(Result result0) {
    }

    public TelParsedResult parse(Result result0) {
        String s = TelResultParser.getMassagedText(result0);
        if(!s.startsWith("tel:") && !s.startsWith("TEL:")) {
            return null;
        }
        String s1 = s.startsWith("TEL:") ? "tel:" + s.substring(4) : s;
        int v = s.indexOf(0x3F, 4);
        return v >= 0 ? new TelParsedResult(s.substring(4, v), s1, null) : new TelParsedResult(s.substring(4), s1, null);
    }
}

