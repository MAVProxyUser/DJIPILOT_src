package it.sauronsoftware.ftp4j.connectors;

import it.sauronsoftware.ftp4j.FTPConnector;
import java.io.IOException;
import java.io.InputStream;
import java.net.Socket;

public class SOCKS4Connector extends FTPConnector {
    private String nuZ;
    private int nva;
    private String nvb;

    public SOCKS4Connector(String s, int v) {
    }

    public SOCKS4Connector(String s, int v, String s1) {
    }

    @Override  // it.sauronsoftware.ftp4j.FTPConnector
    public Socket Illlll(String s, int v) throws IOException {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, v, true);
    }

    @Override  // it.sauronsoftware.ftp4j.FTPConnector
    public Socket Illllll(String s, int v) throws IOException {
    }

    private int Kkkkkkkkkkkkkkkkkkkkkkkkk(InputStream inputStream0) throws IOException {
        int v = inputStream0.read();
        if(v >= 0) {
            return v;
        }
        throw new IOException("SOCKS4Connector: connection closed by the proxy");
    }

    private Socket Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, boolean z) throws IOException {
    }
}

