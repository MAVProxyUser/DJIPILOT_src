package dji.thirdparty.okhttp3;

import java.util.List;

public interface CookieJar {
    public static final CookieJar NO_COOKIES;

    static {
    }

    List loadForRequest(HttpUrl arg1);

    void saveFromResponse(HttpUrl arg1, List arg2);

    class dji.thirdparty.okhttp3.CookieJar.1 implements CookieJar {
        @Override  // dji.thirdparty.okhttp3.CookieJar
        public List loadForRequest(HttpUrl httpUrl0) {
        }

        @Override  // dji.thirdparty.okhttp3.CookieJar
        public void saveFromResponse(HttpUrl httpUrl0, List list0) {
        }
    }

}

