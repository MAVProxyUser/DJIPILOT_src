package com.amazonaws.services.s3.internal;

import com.amazonaws.http.HttpResponse;
import com.amazonaws.logging.Log;
import java.util.Date;
import java.util.regex.Pattern;

public class ObjectRestoreHeaderHandler implements HeaderHandler {
    private static final Pattern DATE_PATTERN;
    private static final Pattern ONGOING_PATTERN;
    private static final Log log;

    static {
    }

    public void handle(ObjectRestoreResult objectRestoreResult0, HttpResponse httpResponse0) {
    }

    @Override  // com.amazonaws.services.s3.internal.HeaderHandler
    public void handle(Object object0, HttpResponse httpResponse0) {
    }

    private Boolean parseBoolean(String s) {
    }

    private Date parseDate(String s) {
    }
}

