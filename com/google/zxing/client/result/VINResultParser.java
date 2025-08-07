package com.google.zxing.client.result;

import com.google.zxing.Result;
import java.util.regex.Pattern;

public final class VINResultParser extends ResultParser {
    private static final Pattern AZ09;
    private static final Pattern IOQ;

    static {
    }

    private static char checkChar(int v) {
    }

    private static boolean checkChecksum(CharSequence charSequence0) {
    }

    private static String countryCode(CharSequence charSequence0) {
    }

    private static int modelYear(char c) {
    }

    @Override  // com.google.zxing.client.result.ResultParser
    public ParsedResult parse(Result result0) {
    }

    public VINParsedResult parse(Result result0) {
    }

    private static int vinCharValue(char c) {
    }

    private static int vinPositionWeight(int v) {
        if(v > 0 && v <= 7) {
            return 9 - v;
        }
        switch(v) {
            case 8: {
                return 10;
            }
            case 9: {
                return 0;
            }
            default: {
                if(v >= 10 && v <= 17) {
                    return 19 - v;
                }
                throw new IllegalArgumentException();
            }
        }
    }
}

