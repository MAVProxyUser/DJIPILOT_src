package dji.thirdparty.okhttp3;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import javax.annotation.Nullable;

public abstract class EventListener {
    public interface Factory {
        EventListener create(Call arg1);
    }

    public static final EventListener NONE;

    static {
    }

    public void callEnd(Call call0) {
    }

    public void callFailed(Call call0, IOException iOException0) {
    }

    public void callStart(Call call0) {
    }

    public void connectEnd(Call call0, InetSocketAddress inetSocketAddress0, Proxy proxy0, Protocol protocol0) {
    }

    public void connectFailed(Call call0, InetSocketAddress inetSocketAddress0, Proxy proxy0, @Nullable Protocol protocol0, IOException iOException0) {
    }

    public void connectStart(Call call0, InetSocketAddress inetSocketAddress0, Proxy proxy0) {
    }

    public void connectionAcquired(Call call0, Connection connection0) {
    }

    public void connectionReleased(Call call0, Connection connection0) {
    }

    public void dnsEnd(Call call0, String s, List list0) {
    }

    public void dnsStart(Call call0, String s) {
    }

    static Factory factory(EventListener eventListener0) {

        class dji.thirdparty.okhttp3.EventListener.2 implements Factory {
            final EventListener val$listener;

            dji.thirdparty.okhttp3.EventListener.2(EventListener eventListener0) {
            }

            @Override  // dji.thirdparty.okhttp3.EventListener$Factory
            public EventListener create(Call call0) {
            }
        }

    }

    public void requestBodyEnd(Call call0, long v) {
    }

    public void requestBodyStart(Call call0) {
    }

    public void requestHeadersEnd(Call call0, Request request0) {
    }

    public void requestHeadersStart(Call call0) {
    }

    public void responseBodyEnd(Call call0, long v) {
    }

    public void responseBodyStart(Call call0) {
    }

    public void responseHeadersEnd(Call call0, Response response0) {
    }

    public void responseHeadersStart(Call call0) {
    }

    public void secureConnectEnd(Call call0, Handshake handshake0) {
    }

    public void secureConnectStart(Call call0) {
    }

    class dji.thirdparty.okhttp3.EventListener.1 extends EventListener {
    }

}

