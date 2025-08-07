package com.amazonaws.http.conn;

import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import com.amazonaws.metrics.AwsSdkMetrics;
import com.amazonaws.metrics.ServiceLatencyProvider;
import com.amazonaws.util.AWSServiceMetrics;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.apache.http.conn.ClientConnectionRequest;

class ClientConnectionRequestFactory {
    static class Handler implements InvocationHandler {
        private final ClientConnectionRequest orig;

        Handler(ClientConnectionRequest clientConnectionRequest0) {
            this.orig = clientConnectionRequest0;
        }

        @Override
        public Object invoke(Object object0, Method method0, Object[] arr_object) throws Throwable {
            Object object1;
            ServiceLatencyProvider serviceLatencyProvider0;
            try {
                if(!"getConnection".equals(method0.getName())) {
                    return method0.invoke(this.orig, arr_object);
                }
                serviceLatencyProvider0 = new ServiceLatencyProvider(AWSServiceMetrics.HttpClientGetConnectionTime);
            }
            catch(InvocationTargetException invocationTargetException0) {
                ClientConnectionRequestFactory.access$000().debug("", invocationTargetException0);
                throw invocationTargetException0.getCause();
            }
            try {
                object1 = method0.invoke(this.orig, arr_object);
                goto label_7;
            }
            catch(Throwable throwable0) {
            }
            try {
                AwsSdkMetrics.getServiceMetricCollector().collectLatency(serviceLatencyProvider0.endTiming());
                throw throwable0;
            label_7:
                AwsSdkMetrics.getServiceMetricCollector().collectLatency(serviceLatencyProvider0.endTiming());
                return object1;
            }
            catch(InvocationTargetException invocationTargetException0) {
            }
            ClientConnectionRequestFactory.access$000().debug("", invocationTargetException0);
            throw invocationTargetException0.getCause();
        }
    }

    private static final Class[] INTERFACES;
    private static final Log log;

    static {
        ClientConnectionRequestFactory.log = LogFactory.getLog(ClientConnectionRequestFactory.class);
        ClientConnectionRequestFactory.INTERFACES = new Class[]{ClientConnectionRequest.class, Wrapped.class};
    }

    static Log access$000() {
    }

    static ClientConnectionRequest wrap(ClientConnectionRequest clientConnectionRequest0) {
    }
}

