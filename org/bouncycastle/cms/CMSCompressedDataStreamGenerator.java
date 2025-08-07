package org.bouncycastle.cms;

import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.BERSequenceGenerator;
import org.bouncycastle.operator.OutputCompressor;

public class CMSCompressedDataStreamGenerator {
    class CmsCompressedOutputStream extends OutputStream {
        private BERSequenceGenerator _cGen;
        private BERSequenceGenerator _eiGen;
        private OutputStream _out;
        private BERSequenceGenerator _sGen;

        CmsCompressedOutputStream(OutputStream outputStream0, BERSequenceGenerator bERSequenceGenerator0, BERSequenceGenerator bERSequenceGenerator1, BERSequenceGenerator bERSequenceGenerator2) {
            this._out = outputStream0;
            this._sGen = bERSequenceGenerator0;
            this._cGen = bERSequenceGenerator1;
            this._eiGen = bERSequenceGenerator2;
        }

        @Override
        public void close() throws IOException {
        }

        @Override
        public void write(int v) throws IOException {
            this._out.write(v);
        }

        @Override
        public void write(byte[] arr_b) throws IOException {
        }

        @Override
        public void write(byte[] arr_b, int v, int v1) throws IOException {
        }
    }

    public static final String ZLIB;
    private int _bufferSize;

    public OutputStream open(OutputStream outputStream0, OutputCompressor outputCompressor0) throws IOException {
    }

    public OutputStream open(ASN1ObjectIdentifier aSN1ObjectIdentifier0, OutputStream outputStream0, OutputCompressor outputCompressor0) throws IOException {
    }

    public void setBufferSize(int v) {
    }
}

