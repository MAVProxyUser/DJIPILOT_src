package org.apache.commons.net.ftp;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.Inet6Address;
import java.net.Socket;
import java.net.SocketException;
import java.util.ArrayList;
import org.apache.commons.net.util.Base64;

public class FTPHTTPClient extends FTPClient {
    private static final byte[] CRLF;
    private final Base64 base64;
    private final String proxyHost;
    private final String proxyPassword;
    private final int proxyPort;
    private final String proxyUsername;
    private String tunnelHost;

    static {
        FTPHTTPClient.CRLF = new byte[]{13, 10};
    }

    public FTPHTTPClient(String s, int v) {
        this(s, v, null, null);
    }

    public FTPHTTPClient(String s, int v, String s1, String s2) {
        this.base64 = new Base64();
        this.proxyHost = s;
        this.proxyPort = v;
        this.proxyUsername = s1;
        this.proxyPassword = s2;
        this.tunnelHost = null;
    }

    @Override  // org.apache.commons.net.ftp.FTPClient
    protected Socket _openDataConnection_(int v, String s) throws IOException {
    }

    @Override  // org.apache.commons.net.ftp.FTPClient
    protected Socket _openDataConnection_(String s, String s1) throws IOException {
        String s2;
        if(this.getDataConnectionMode() == 2) {
            boolean z = this.getRemoteAddress() instanceof Inet6Address;
            if(((this.isUseEPSVwithIPv4()) || (z)) && this.epsv() == 0xE5) {
                this._parseExtendedPassiveModeReply(((String)this._replyLines.get(0)));
                s2 = this.tunnelHost;
            }
            else {
                if(z) {
                    return null;
                }
                if(this.pasv() != 0xE3) {
                    return null;
                }
                this._parsePassiveModeReply(((String)this._replyLines.get(0)));
                s2 = this.getPassiveHost();
            }
            Socket socket0 = this._socketFactory_.createSocket(this.proxyHost, this.proxyPort);
            InputStream inputStream0 = socket0.getInputStream();
            OutputStream outputStream0 = socket0.getOutputStream();
            this.tunnelHandshake(s2, this.getPassivePort(), inputStream0, outputStream0);
            if(this.getRestartOffset() > 0L && !this.restart(this.getRestartOffset())) {
                socket0.close();
                return null;
            }
            if(!FTPReply.isPositivePreliminary(this.sendCommand(s, s1))) {
                socket0.close();
                return null;
            }
            return socket0;
        }
        throw new IllegalStateException("Only passive connection mode supported");
    }

    @Override  // org.apache.commons.net.SocketClient
    public void connect(String s, int v) throws SocketException, IOException {
    }

    private BufferedReader tunnelHandshake(String s, int v, InputStream inputStream0, OutputStream outputStream0) throws IOException, UnsupportedEncodingException {
        this.tunnelHost = s;
        outputStream0.write(("CONNECT " + s + ":" + v + " HTTP/1.1").getBytes("UTF-8"));
        outputStream0.write(FTPHTTPClient.CRLF);
        outputStream0.write(("Host: " + s + ":" + v).getBytes("UTF-8"));
        outputStream0.write(FTPHTTPClient.CRLF);
        if(this.proxyUsername != null && this.proxyPassword != null) {
            outputStream0.write(("Proxy-Authorization: Basic " + this.base64.encodeToString((this.proxyUsername + ":" + this.proxyPassword).getBytes("UTF-8"))).getBytes("UTF-8"));
        }
        outputStream0.write(FTPHTTPClient.CRLF);
        ArrayList arrayList0 = new ArrayList();
        BufferedReader bufferedReader0 = new BufferedReader(new InputStreamReader(inputStream0, this.getCharset()));
        for(String s1 = bufferedReader0.readLine(); s1 != null && s1.length() > 0; s1 = bufferedReader0.readLine()) {
            arrayList0.add(s1);
        }
        if(arrayList0.size() != 0) {
            String s2 = (String)arrayList0.get(0);
            if((s2.startsWith("HTTP/")) && s2.length() >= 12) {
                if(!"200".equals(s2.substring(9, 12))) {
                    StringBuilder stringBuilder0 = new StringBuilder();
                    stringBuilder0.append("HTTPTunnelConnector: connection failed\r\n");
                    stringBuilder0.append("Response received from the proxy:\r\n");
                    for(Object object0: arrayList0) {
                        stringBuilder0.append(((String)object0));
                        stringBuilder0.append("\r\n");
                    }
                    throw new IOException(stringBuilder0.toString());
                }
                return bufferedReader0;
            }
            throw new IOException("Invalid response from proxy: " + s2);
        }
        throw new IOException("No response from proxy");
    }
}

