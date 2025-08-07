package dji.thirdparty.okhttp3.internal.platform;

import dji.thirdparty.okhttp3.internal.Util;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

final class Jdk9Platform extends Platform {
    final Method getProtocolMethod;
    final Method setProtocolMethod;

    Jdk9Platform(Method method0, Method method1) {
    }

    public static Jdk9Platform buildIfSupported() {
    }

    @Override  // dji.thirdparty.okhttp3.internal.platform.Platform
    public void configureTlsExtensions(SSLSocket sSLSocket0, String s, List list0) {
    }

    @Override  // dji.thirdparty.okhttp3.internal.platform.Platform
    @Nullable
    public String getSelectedProtocol(SSLSocket sSLSocket0) {
        try {
            String s = (String)this.getProtocolMethod.invoke(sSLSocket0);
            if(s != null) {
                return s.equals("") ? null : s;
            }
        }
        catch(InvocationTargetException | IllegalAccessException illegalAccessException0) {
            throw Util.assertionError("unable to get selected protocols", illegalAccessException0);
        }
        return null;
    }

    @Override  // dji.thirdparty.okhttp3.internal.platform.Platform
    public X509TrustManager trustManager(SSLSocketFactory sSLSocketFactory0) {
    }
}

