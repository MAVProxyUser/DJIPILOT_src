package org.bouncycastle.crypto.tls;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Vector;

public class CertificateURL {
    class ListBuffer16 extends ByteArrayOutputStream {
        ListBuffer16(CertificateURL certificateURL0) throws IOException {
        }

        void encodeTo(OutputStream outputStream0) throws IOException {
        }
    }

    protected short type;
    protected Vector urlAndHashList;

    public CertificateURL(short v, Vector vector0) {
    }

    public void encode(OutputStream outputStream0) throws IOException {
    }

    public short getType() {
    }

    public Vector getURLAndHashList() {
    }

    public static CertificateURL parse(TlsContext tlsContext0, InputStream inputStream0) throws IOException {
        int v = TlsUtils.readUint8(inputStream0);
        if(CertChainType.isValid(((short)v))) {
            int v1 = TlsUtils.readUint16(inputStream0);
            if(v1 >= 1) {
                ByteArrayInputStream byteArrayInputStream0 = new ByteArrayInputStream(TlsUtils.readFully(v1, inputStream0));
                Vector vector0 = new Vector();
                while(byteArrayInputStream0.available() > 0) {
                    vector0.addElement(URLAndHash.parse(tlsContext0, byteArrayInputStream0));
                }
                return new CertificateURL(((short)v), vector0);
            }
            throw new TlsFatalAlert(50);
        }
        throw new TlsFatalAlert(50);
    }
}

