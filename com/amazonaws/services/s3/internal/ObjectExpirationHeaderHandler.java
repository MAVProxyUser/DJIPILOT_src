package com.amazonaws.services.s3.internal;

import com.amazonaws.http.HttpResponse;
import com.amazonaws.logging.Log;
import java.util.Date;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ObjectExpirationHeaderHandler implements HeaderHandler {
    private static final Pattern DATE_PATTERN;
    private static final Pattern RULE_PATTERN;
    private static final Log log;

    static {
    }

    public void handle(ObjectExpirationResult objectExpirationResult0, HttpResponse httpResponse0) {
        String s = (String)httpResponse0.getHeaders().get("x-amz-expiration");
        if(s != null) {
            objectExpirationResult0.setExpirationTime(this.parseDate(s));
            objectExpirationResult0.setExpirationTimeRuleId(this.parseRuleId(s));
        }
    }

    @Override  // com.amazonaws.services.s3.internal.HeaderHandler
    public void handle(Object object0, HttpResponse httpResponse0) {
    }

    private Date parseDate(String s) {
        Matcher matcher0 = ObjectExpirationHeaderHandler.DATE_PATTERN.matcher(s);
        if(matcher0.find()) {
            String s1 = matcher0.group(1);
            try {
                return ServiceUtils.parseRfc822Date(s1);
            }
            catch(Exception exception0) {
                ObjectExpirationHeaderHandler.log.warn("Error parsing expiry-date from x-amz-expiration header.", exception0);
            }
        }
        return null;
    }

    private String parseRuleId(String s) {
    }
}

