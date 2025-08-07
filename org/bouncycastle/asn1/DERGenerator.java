package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.OutputStream;

public abstract class DERGenerator extends ASN1Generator {
    private boolean _isExplicit;
    private int _tagNo;
    private boolean _tagged;

    protected DERGenerator(OutputStream outputStream0) {
        super(outputStream0);
        this._tagged = false;
    }

    public DERGenerator(OutputStream outputStream0, int v, boolean z) {
    }

    void writeDEREncoded(int v, byte[] arr_b) throws IOException {
    }

    void writeDEREncoded(OutputStream outputStream0, int v, byte[] arr_b) throws IOException {
    }

    private void writeLength(OutputStream outputStream0, int v) throws IOException {
        if(v > 0x7F) {
            int v1 = v;
            int v2;
            for(v2 = 1; true; ++v2) {
                v1 >>>= 8;
                if(v1 == 0) {
                    break;
                }
            }
            outputStream0.write(((int)(((byte)(v2 | 0x80)))));
            for(int v3 = (v2 - 1) * 8; v3 >= 0; v3 += -8) {
                outputStream0.write(((int)(((byte)(v >> v3)))));
            }
        }
        else {
            outputStream0.write(((int)(((byte)v))));
        }
    }
}

