package com.google.zxing.client.result;

import com.google.zxing.Result;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

public final class SMSMMSResultParser extends ResultParser {
    private static void addNumberVia(Collection collection0, Collection collection1, String s) {
    }

    @Override  // com.google.zxing.client.result.ResultParser
    public ParsedResult parse(Result result0) {
        return this.parse(result0);
    }

    public SMSParsedResult parse(Result result0) {
        String s2;
        String s = SMSMMSResultParser.getMassagedText(result0);
        String s1 = null;
        if(!s.startsWith("sms:") && !s.startsWith("SMS:") && !s.startsWith("mms:") && !s.startsWith("MMS:")) {
            return null;
        }
        Map map0 = SMSMMSResultParser.parseNameValuePairs(s);
        int v = 0;
        if(map0 != null && !map0.isEmpty()) {
            s1 = (String)map0.get("subject");
            s2 = (String)map0.get("body");
            v = 1;
        }
        else {
            s2 = null;
        }
        int v1 = s.indexOf(0x3F, 4);
        String s3 = v1 < 0 || v == 0 ? s.substring(4) : s.substring(4, v1);
        int v2 = -1;
        ArrayList arrayList0 = new ArrayList(1);
        ArrayList arrayList1 = new ArrayList(1);
        while(true) {
            int v3 = s3.indexOf(44, v2 + 1);
            if(v3 <= v2) {
                break;
            }
            SMSMMSResultParser.addNumberVia(arrayList0, arrayList1, s3.substring(v2 + 1, v3));
            v2 = v3;
        }
        SMSMMSResultParser.addNumberVia(arrayList0, arrayList1, s3.substring(v2 + 1));
        return new SMSParsedResult(((String[])arrayList0.toArray(new String[arrayList0.size()])), ((String[])arrayList1.toArray(new String[arrayList1.size()])), s1, s2);
    }
}

