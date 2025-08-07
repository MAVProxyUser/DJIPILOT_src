package com.amazonaws.services.s3.util;

import com.amazonaws.logging.Log;
import com.amazonaws.util.StringUtils;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;

public final class Mimetypes {
    public static final String MIMETYPE_GZIP;
    public static final String MIMETYPE_HTML;
    public static final String MIMETYPE_OCTET_STREAM;
    public static final String MIMETYPE_XML;
    private final HashMap extensionToMimetypeMap;
    private static final Log log;
    private static Mimetypes mimetypes;

    static {
    }

    public static Mimetypes getInstance() {
    }

    public String getMimetype(File file0) {
    }

    public String getMimetype(String s) {
    }

    public void loadAndReplaceMimetypes(InputStream inputStream0) throws IOException {
    }

    public void registerMimetype(String s, String s1) {
        String s2 = StringUtils.lowerCase(s);
        this.extensionToMimetypeMap.put(s2, s1);
    }
}

