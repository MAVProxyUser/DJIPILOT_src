package com.amazonaws.util;

import com.amazonaws.ClientConfiguration;
import com.amazonaws.Request;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.util.regex.Pattern;

public class HttpUtils {
    private static final Pattern DECODED_CHARACTERS_PATTERN;
    private static final String DEFAULT_ENCODING;
    private static final Pattern ENCODED_CHARACTERS_PATTERN;
    private static final int HTTP_STATUS_OK;
    private static final int PORT_HTTP;
    private static final int PORT_HTTPS;

    static {
    }

    public static String appendUri(String s, String s1) {
    }

    public static String appendUri(String s, String s1, boolean z) {
    }

    public static String encodeParameters(Request request0) {
    }

    public static InputStream fetchFile(URI uRI0, ClientConfiguration clientConfiguration0) throws IOException {
    }

    static int getConnectionTimeout(ClientConfiguration clientConfiguration0) {
        return clientConfiguration0 == null ? 15000 : clientConfiguration0.getConnectionTimeout();
    }

    static int getSocketTimeout(ClientConfiguration clientConfiguration0) {
    }

    static String getUserAgent(ClientConfiguration clientConfiguration0) {
    }

    public static boolean isUsingNonDefaultPort(URI uRI0) {
    }

    public static String urlDecode(String s) {
    }

    public static String urlEncode(String s, boolean z) {
    }

    public static boolean usePayloadForQueryParameters(Request request0) {
    }
}

