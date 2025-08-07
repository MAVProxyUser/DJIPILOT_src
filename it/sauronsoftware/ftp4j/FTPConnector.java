package it.sauronsoftware.ftp4j;

import java.io.IOException;
import java.net.Socket;

public abstract class FTPConnector {
    protected int connectionTimeout;
    protected int nuB;
    private boolean nuC;
    private Socket nuD;
    private SocketProvider nuc;
    protected int readTimeout;

    protected FTPConnector() {
    }

    protected FTPConnector(boolean z) {
        this.connectionTimeout = 10;
        this.readTimeout = 10;
        this.nuB = 10;
        String s = System.getProperty("ftp4j.passiveDataTransfer.useSuggestedAddress");
        if(!"true".equalsIgnoreCase(s) && !"yes".equalsIgnoreCase(s) && !"1".equals(s)) {
            if(!"false".equalsIgnoreCase(s) && !"no".equalsIgnoreCase(s) && !"0".equals(s)) {
                this.nuC = z;
                return;
            }
            this.nuC = false;
            return;
        }
        this.nuC = true;
    }

    public abstract Socket Illlll(String arg1, int arg2) throws IOException;

    public abstract Socket Illllll(String arg1, int arg2) throws IOException;

    protected Socket Illlllll(String s, int v) throws IOException {
    }

    protected Socket Illllllll(String s, int v) throws IOException {
    }

    public void WR(int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SocketProvider socketProvider0) {
    }

    boolean enF() {
    }

    public void enG() {
    }

    public void setConnectionTimeout(int v) {
    }

    public void setReadTimeout(int v) {
    }

    public void xk(boolean z) {
    }
}

