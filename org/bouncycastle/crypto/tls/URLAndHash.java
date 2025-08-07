package org.bouncycastle.crypto.tls;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.bouncycastle.util.Strings;

public class URLAndHash {
    protected byte[] sha1Hash;
    protected String url;

    public URLAndHash(String s, byte[] arr_b) {
    }

    public void encode(OutputStream outputStream0) throws IOException {
    }

    public byte[] getSHA1Hash() {
    }

    public String getURL() {
        return this.url;
    }

    public static URLAndHash parse(TlsContext tlsContext0, InputStream inputStream0) throws IOException {
        byte[] arr_b = TlsUtils.readOpaque16(inputStream0);
        if(arr_b.length >= 1) {
            String s = Strings.fromByteArray(arr_b);
            switch(TlsUtils.readUint8(inputStream0)) {
                case 0: {
                    if(!TlsUtils.isTLSv12(tlsContext0)) {
                        return new URLAndHash(s, null);
                    }
                    throw new TlsFatalAlert(0x2F);
                }
                case 1: {
                    break;
                }
                default: {
                    throw new TlsFatalAlert(0x2F);
                }
            }
            return new URLAndHash(s, TlsUtils.readFully(20, inputStream0));
        }
        throw new TlsFatalAlert(0x2F);
    }
}

