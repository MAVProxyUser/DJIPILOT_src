package com.amazonaws.http.conn;

import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import org.apache.http.conn.ClientConnectionManager;

public class ClientConnectionManagerFactory {
    static class Handler implements InvocationHandler {
        private final ClientConnectionManager orig;

        Handler(ClientConnectionManager clientConnectionManager0) {
        }

        @Override
        public Object invoke(Object object0, Method method0, Object[] arr_object) throws Throwable {
        }
    }

    private static final Log log;

    static {
        ClientConnectionManagerFactory.log = LogFactory.getLog(ClientConnectionManagerFactory.class);
    }

    static Log access$000() {
    }

    public static ClientConnectionManager wrap(ClientConnectionManager clientConnectionManager0) {
        if(!(clientConnectionManager0 instanceof Wrapped)) {
            Handler clientConnectionManagerFactory$Handler0 = new Handler(clientConnectionManager0);
            return (ClientConnectionManager)Proxy.newProxyInstance(ClientConnectionManagerFactory.class.getClassLoader(), new Class[]{ClientConnectionManager.class, Wrapped.class}, clientConnectionManagerFactory$Handler0);
        }
        throw new IllegalArgumentException();
    }
}

