package org.apache.commons.net.util;

import java.io.IOException;
import java.security.GeneralSecurityException;
import javax.net.ssl.KeyManager;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;

public class SSLContextUtils {
    public static SSLContext createSSLContext(String s, KeyManager keyManager0, TrustManager trustManager0) throws IOException {
    }

    public static SSLContext createSSLContext(String s, KeyManager[] arr_keyManager, TrustManager[] arr_trustManager) throws IOException {
        try {
            SSLContext sSLContext0 = SSLContext.getInstance(s);
            sSLContext0.init(arr_keyManager, arr_trustManager, null);
            return sSLContext0;
        }
        catch(GeneralSecurityException generalSecurityException0) {
            IOException iOException0 = new IOException("Could not initialize SSL context");
            iOException0.initCause(generalSecurityException0);
            throw iOException0;
        }
    }
}

