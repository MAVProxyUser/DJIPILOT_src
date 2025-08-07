package org.bouncycastle.crypto.tls;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Vector;

public class ServerNameList {
    protected Vector serverNameList;

    public ServerNameList(Vector vector0) {
    }

    private static short[] checkNameType(short[] arr_v, short v) {
    }

    public void encode(OutputStream outputStream0) throws IOException {
    }

    public Vector getServerNameList() {
    }

    public static ServerNameList parse(InputStream inputStream0) throws IOException {
        int v = TlsUtils.readUint16(inputStream0);
        if(v >= 1) {
            ByteArrayInputStream byteArrayInputStream0 = new ByteArrayInputStream(TlsUtils.readFully(v, inputStream0));
            short[] arr_v = new short[0];
            Vector vector0 = new Vector();
            while(byteArrayInputStream0.available() > 0) {
                ServerName serverName0 = ServerName.parse(byteArrayInputStream0);
                arr_v = ServerNameList.checkNameType(arr_v, serverName0.getNameType());
                if(arr_v != null) {
                    vector0.addElement(serverName0);
                    continue;
                }
                throw new TlsFatalAlert(0x2F);
            }
            return new ServerNameList(vector0);
        }
        throw new TlsFatalAlert(50);
    }
}

