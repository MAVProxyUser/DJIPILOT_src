package it.sauronsoftware.ftp4j;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.ArrayList;
import javax.net.ssl.SSLSocketFactory;

public class FTPCommunicationChannel {
    private ArrayList ntD;
    private NVTASCIIWriter nuA;
    private Socket nux;
    private String nuy;
    private NVTASCIIReader nuz;

    public FTPCommunicationChannel(Socket socket0, String s) throws IOException {
    }

    public void CY(String s) throws IOException {
    }

    public void CZ(String s) throws IOException {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FTPCommunicationListener fTPCommunicationListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FTPCommunicationListener fTPCommunicationListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SSLSocketFactory sSLSocketFactory0) throws IOException {
        String s = this.nux.getInetAddress().getHostName();
        int v = this.nux.getPort();
        this.nux = sSLSocketFactory0.createSocket(this.nux, s, v, true);
        InputStream inputStream0 = this.nux.getInputStream();
        OutputStream outputStream0 = this.nux.getOutputStream();
        this.nuz = new NVTASCIIReader(inputStream0, this.nuy);
        this.nuA = new NVTASCIIWriter(outputStream0, this.nuy);
    }

    public void close() {
    }

    public FTPReply enE() throws IOException, FTPIllegalReplyException {
    }

    public FTPCommunicationListener[] eni() {
        int v = this.ntD.size();
        FTPCommunicationListener[] arr_fTPCommunicationListener = new FTPCommunicationListener[v];
        for(int v1 = 0; v1 < v; ++v1) {
            arr_fTPCommunicationListener[v1] = (FTPCommunicationListener)this.ntD.get(v1);
        }
        return arr_fTPCommunicationListener;
    }

    private String read() throws IOException {
        String s = this.nuz.readLine();
        if(s != null) {
            for(Object object0: this.ntD) {
                ((FTPCommunicationListener)object0).Db(s);
            }
            return s;
        }
        throw new IOException("FTPConnection closed");
    }
}

