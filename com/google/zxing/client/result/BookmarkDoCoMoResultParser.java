package com.google.zxing.client.result;

import com.google.zxing.Result;

public final class BookmarkDoCoMoResultParser extends AbstractDoCoMoResultParser {
    @Override  // com.google.zxing.client.result.ResultParser
    public ParsedResult parse(Result result0) {
        return this.parse(result0);
    }

    public URIParsedResult parse(Result result0) {
        String s = result0.getText();
        if(!s.startsWith("MEBKM:")) {
            return null;
        }
        String s1 = BookmarkDoCoMoResultParser.matchSingleDoCoMoPrefixedField("TITLE:", s, true);
        String[] arr_s = BookmarkDoCoMoResultParser.matchDoCoMoPrefixedField("URL:", s, true);
        if(arr_s == null) {
            return null;
        }
        String s2 = arr_s[0];
        return URIResultParser.isBasicallyValidURI(s2) ? new URIParsedResult(s2, s1) : null;
    }
}

