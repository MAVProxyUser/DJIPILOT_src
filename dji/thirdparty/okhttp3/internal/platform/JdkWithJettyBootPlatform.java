package dji.thirdparty.okhttp3.internal.platform;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.List;
import javax.net.ssl.SSLSocket;

class JdkWithJettyBootPlatform extends Platform {
    static class JettyNegoProvider implements InvocationHandler {
        private final List protocols;
        String selected;
        boolean unsupported;

        JettyNegoProvider(List list0) {
        }

        @Override
        public Object invoke(Object object0, Method method0, Object[] arr_object) throws Throwable {
        }
    }

    private final Class clientProviderClass;
    private final Method getMethod;
    private final Method putMethod;
    private final Method removeMethod;
    private final Class serverProviderClass;

    JdkWithJettyBootPlatform(Method method0, Method method1, Method method2, Class class0, Class class1) {
        this.putMethod = method0;
        this.getMethod = method1;
        this.removeMethod = method2;
        this.clientProviderClass = class0;
        this.serverProviderClass = class1;
    }

    @Override  // dji.thirdparty.okhttp3.internal.platform.Platform
    public void afterHandshake(SSLSocket sSLSocket0) {
    }

    public static Platform buildIfSupported() {
    }

    @Override  // dji.thirdparty.okhttp3.internal.platform.Platform
    public void configureTlsExtensions(SSLSocket sSLSocket0, String s, List list0) {
    }

    @Override  // dji.thirdparty.okhttp3.internal.platform.Platform
    public String getSelectedProtocol(SSLSocket sSLSocket0) {
    }
}

