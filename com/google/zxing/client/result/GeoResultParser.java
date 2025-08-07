package com.google.zxing.client.result;

import com.google.zxing.Result;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class GeoResultParser extends ResultParser {
    private static final Pattern GEO_URL_PATTERN;

    static {
    }

    public GeoParsedResult parse(Result result0) {
        double f3;
        double f2;
        double f1;
        double f;
        String s = GeoResultParser.getMassagedText(result0);
        Matcher matcher0 = GeoResultParser.GEO_URL_PATTERN.matcher(s);
        if(!matcher0.matches()) {
            return null;
        }
        String s1 = matcher0.group(4);
        try {
            f = Double.parseDouble(matcher0.group(1));
            if(f <= 90.0 && f >= -90.0) {
                f1 = Double.parseDouble(matcher0.group(2));
                if(f1 <= 180.0 && f1 >= -180.0) {
                    f2 = 0.0;
                    if(matcher0.group(3) == null) {
                        return new GeoParsedResult(f, f1, f2, s1);
                    }
                    f3 = Double.parseDouble(matcher0.group(3));
                    goto label_12;
                }
            }
        }
        catch(NumberFormatException unused_ex) {
        }
        return null;
    label_12:
        if((f3 < 0.0)) {
            return null;
        }
        f2 = f3;
        return new GeoParsedResult(f, f1, f2, s1);
    }

    @Override  // com.google.zxing.client.result.ResultParser
    public ParsedResult parse(Result result0) {
        return this.parse(result0);
    }
}

