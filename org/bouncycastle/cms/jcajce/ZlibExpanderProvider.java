package org.bouncycastle.cms.jcajce;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.operator.InputExpander;
import org.bouncycastle.operator.InputExpanderProvider;
import org.bouncycastle.util.io.StreamOverflowException;

public class ZlibExpanderProvider implements InputExpanderProvider {
    static class LimitedInputStream extends FilterInputStream {
        private long remaining;

        public LimitedInputStream(InputStream inputStream0, long v) {
            super(inputStream0);
            this.remaining = v;
        }

        @Override
        public int read() throws IOException {
            if(this.remaining >= 0L) {
                int v = this.in.read();
                if(v >= 0) {
                    long v1 = this.remaining - 1L;
                    this.remaining = v1;
                    if(v1 < 0L) {
                        throw new StreamOverflowException("expanded byte limit exceeded");
                    }
                }
                return v;
            }
            throw new StreamOverflowException("expanded byte limit exceeded");
        }

        @Override
        public int read(byte[] arr_b, int v, int v1) throws IOException {
            if(v1 < 1) {
                return super.read(arr_b, v, v1);
            }
            long v2 = this.remaining;
            if(v2 < 1L) {
                this.read();
                return -1;
            }
            if(v2 <= ((long)v1)) {
                v1 = (int)v2;
            }
            int v3 = this.in.read(arr_b, v, v1);
            if(v3 > 0) {
                this.remaining -= (long)v3;
            }
            return v3;
        }
    }

    private final long limit;

    public ZlibExpanderProvider() {
        this.limit = -1L;
    }

    public ZlibExpanderProvider(long v) {
    }

    static long access$000(ZlibExpanderProvider zlibExpanderProvider0) {
    }

    @Override  // org.bouncycastle.operator.InputExpanderProvider
    public InputExpander get(AlgorithmIdentifier algorithmIdentifier0) {

        class org.bouncycastle.cms.jcajce.ZlibExpanderProvider.1 implements InputExpander {
            final AlgorithmIdentifier val$algorithm;

            org.bouncycastle.cms.jcajce.ZlibExpanderProvider.1(ZlibExpanderProvider zlibExpanderProvider0, AlgorithmIdentifier algorithmIdentifier0) {
            }

            @Override  // org.bouncycastle.operator.InputExpander
            public AlgorithmIdentifier getAlgorithmIdentifier() {
            }

            @Override  // org.bouncycastle.operator.InputExpander
            public InputStream getInputStream(InputStream inputStream0) {
            }
        }

    }
}

