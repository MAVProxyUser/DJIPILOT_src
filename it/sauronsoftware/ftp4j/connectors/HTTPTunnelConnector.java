package it.sauronsoftware.ftp4j.connectors;

import it.sauronsoftware.ftp4j.FTPConnector;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.Socket;
import java.util.ArrayList;

public class HTTPTunnelConnector extends FTPConnector {
    private String nuX;
    private String nuY;
    private String proxyHost;
    private int proxyPort;

    public HTTPTunnelConnector(String s, int v) {
    }

    public HTTPTunnelConnector(String s, int v, String s1, String s2) {
    }

    @Override  // it.sauronsoftware.ftp4j.FTPConnector
    public Socket Illlll(String s, int v) throws IOException {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, v, true);
    }

    @Override  // it.sauronsoftware.ftp4j.FTPConnector
    public Socket Illllll(String s, int v) throws IOException {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, v, false);
    }

    private Socket Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, boolean z) throws IOException {
        InputStream inputStream0;
        OutputStream outputStream1;
        Socket socket0;
        byte[] arr_b = "\r\n".getBytes("UTF-8");
        OutputStream outputStream0 = null;
        if(z) {
            try {
                socket0 = this.Illlllll(this.proxyHost, this.proxyPort);
            }
            catch(IOException iOException0) {
                outputStream1 = null;
                inputStream0 = null;
                throw iOException0;
            }
            catch(Throwable throwable0) {
                socket0 = null;
                inputStream0 = null;
                goto label_70;
            }
        }
        else {
            socket0 = this.Illllllll(this.proxyHost, this.proxyPort);
        }
        try {
            inputStream0 = socket0.getInputStream();
        }
        catch(IOException iOException0) {
            inputStream0 = null;
            outputStream0 = socket0;
            outputStream1 = null;
            throw iOException0;
        }
        catch(Throwable throwable0) {
            inputStream0 = null;
            goto label_70;
        }
        try {
            outputStream0 = socket0.getOutputStream();
            outputStream0.write(("CONNECT " + s + ":" + v + " HTTP/1.1").getBytes("UTF-8"));
            outputStream0.write(arr_b);
            outputStream0.write(("Host: " + s + ":" + v).getBytes("UTF-8"));
            outputStream0.write(arr_b);
            if(this.nuX != null && this.nuY != null) {
                outputStream0.write(("Proxy-Authorization: Basic " + Base64.encode((this.nuX + ":" + this.nuY))).getBytes("UTF-8"));
                outputStream0.write(arr_b);
            }
            outputStream0.write(arr_b);
            outputStream0.flush();
            ArrayList arrayList0 = new ArrayList();
            BufferedReader bufferedReader0 = new BufferedReader(new InputStreamReader(inputStream0));
            for(String s1 = bufferedReader0.readLine(); s1 != null && s1.length() > 0; s1 = bufferedReader0.readLine()) {
                arrayList0.add(s1);
            }
            int v1 = arrayList0.size();
            if(v1 >= 1) {
                String s2 = (String)arrayList0.get(0);
                if((s2.startsWith("HTTP/")) && s2.length() >= 12) {
                    if(!"200".equals(s2.substring(9, 12))) {
                        StringBuffer stringBuffer0 = new StringBuffer();
                        stringBuffer0.append("HTTPTunnelConnector: connection failed\r\n");
                        stringBuffer0.append("Response received from the proxy:\r\n");
                        for(int v2 = 0; v2 < v1; ++v2) {
                            stringBuffer0.append(((String)arrayList0.get(v2)));
                            stringBuffer0.append("\r\n");
                        }
                        throw new IOException(stringBuffer0.toString());
                    }
                    return socket0;
                }
                throw new IOException("HTTPTunnelConnector: invalid proxy response");
            }
            throw new IOException("HTTPTunnelConnector: invalid proxy response");
        }
        catch(IOException iOException0) {
            goto label_63;
        }
        catch(Throwable throwable0) {
        }
        goto label_70;
    label_63:
        outputStream1 = outputStream0;
        outputStream0 = socket0;
        try {
            throw iOException0;
        }
        catch(Throwable throwable0) {
        }
        socket0 = outputStream0;
        outputStream0 = outputStream1;
    label_70:
        if(outputStream0 != null) {
            try {
                outputStream0.close();
            }
            catch(Throwable unused_ex) {
            }
        }
        if(inputStream0 != null) {
            try {
                inputStream0.close();
            }
            catch(Throwable unused_ex) {
            }
        }
        if(socket0 != null) {
            try {
                socket0.close();
            }
            catch(Throwable unused_ex) {
            }
        }
        throw throwable0;
    }
}

