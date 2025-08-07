package org.bouncycastle.est.jcajce;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import org.bouncycastle.est.ESTClient;
import org.bouncycastle.est.ESTClientSourceProvider;
import org.bouncycastle.est.ESTException;
import org.bouncycastle.est.ESTRequest;
import org.bouncycastle.est.ESTResponse;

class DefaultESTClient implements ESTClient {
    class PrintingOutputStream extends OutputStream {
        private final OutputStream tgt;

        public PrintingOutputStream(DefaultESTClient defaultESTClient0, OutputStream outputStream0) {
        }

        @Override
        public void write(int v) throws IOException {
        }
    }

    private static byte[] CRLF;
    private final ESTClientSourceProvider sslSocketProvider;
    private static final Charset utf8;

    static {
    }

    public DefaultESTClient(ESTClientSourceProvider eSTClientSourceProvider0) {
    }

    @Override  // org.bouncycastle.est.ESTClient
    public ESTResponse doRequest(ESTRequest eSTRequest0) throws IOException {
        ESTResponse eSTResponse0;
        int v = 15;
        while(true) {
            eSTResponse0 = this.performRequest(eSTRequest0);
            ESTRequest eSTRequest1 = this.redirectURL(eSTResponse0);
            if(eSTRequest1 == null) {
                break;
            }
            --v;
            if(v <= 0) {
                break;
            }
            eSTRequest0 = eSTRequest1;
        }
        if(v != 0) {
            return eSTResponse0;
        }
        throw new ESTException("Too many redirects..");
    }

    public ESTResponse performRequest(ESTRequest eSTRequest0) throws IOException {
    }

    protected ESTRequest redirectURL(ESTResponse eSTResponse0) throws IOException {
    }

    private static void writeLine(OutputStream outputStream0, String s) throws IOException {
    }
}

