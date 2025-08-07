package it.sauronsoftware.ftp4j.connectors;

import it.sauronsoftware.ftp4j.FTPConnector;
import java.io.IOException;
import java.net.Socket;

public class FTPProxyConnector extends FTPConnector {
    public static int nuV;
    public static int nuW;
    private String nuX;
    private String nuY;
    private String proxyHost;
    private int proxyPort;
    public int style;

    static {
    }

    public FTPProxyConnector(String s, int v) {
    }

    public FTPProxyConnector(String s, int v, String s1, String s2) {
    }

    @Override  // it.sauronsoftware.ftp4j.FTPConnector
    public Socket Illlll(String s, int v) throws IOException {
        return this.Illlllll(s, v);
    }

    @Override  // it.sauronsoftware.ftp4j.FTPConnector
    public Socket Illllll(String s, int v) throws IOException {
    }

    public void ck(int v) {
    }
}

