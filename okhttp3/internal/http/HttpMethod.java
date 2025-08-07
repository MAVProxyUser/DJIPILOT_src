package okhttp3.internal.http;

public final class HttpMethod {
    public static boolean invalidatesCache(String s) {
    }

    public static boolean permitsRequestBody(String s) {
        return !s.equals("GET") && !s.equals("HEAD");
    }

    public static boolean redirectsToGet(String s) {
        return s.equals("PROPFIND") ^ 1;
    }

    public static boolean redirectsWithBody(String s) {
    }

    public static boolean requiresRequestBody(String s) {
    }
}

