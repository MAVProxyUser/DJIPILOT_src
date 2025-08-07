package com.google.zxing.qrcode.decoder;

import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.common.DecoderResult;
import com.google.zxing.common.reedsolomon.GenericGF;
import com.google.zxing.common.reedsolomon.ReedSolomonDecoder;
import java.util.Map;

public final class Decoder {
    private final ReedSolomonDecoder rsDecoder;

    public Decoder() {
        this.rsDecoder = new ReedSolomonDecoder(GenericGF.QR_CODE_FIELD_256);
    }

    private void correctErrors(byte[] arr_b, int v) throws ChecksumException {
    }

    private DecoderResult decode(BitMatrixParser bitMatrixParser0, Map map0) throws FormatException, ChecksumException {
    }

    public DecoderResult decode(BitMatrix bitMatrix0) throws ChecksumException, FormatException {
    }

    public DecoderResult decode(BitMatrix bitMatrix0, Map map0) throws FormatException, ChecksumException {
        BitMatrixParser bitMatrixParser0 = new BitMatrixParser(bitMatrix0);
        FormatException formatException0 = null;
        try {
            return this.decode(bitMatrixParser0, map0);
        }
        catch(FormatException formatException1) {
            checksumException0 = null;
            formatException0 = formatException1;
        }
        catch(ChecksumException checksumException0) {
        }
        try {
            bitMatrixParser0.remask();
            bitMatrixParser0.setMirror(true);
            bitMatrixParser0.readVersion();
            bitMatrixParser0.readFormatInformation();
            bitMatrixParser0.mirror();
            DecoderResult decoderResult0 = this.decode(bitMatrixParser0, map0);
            decoderResult0.setOther(new QRCodeDecoderMetaData(true));
            return decoderResult0;
        }
        catch(ChecksumException | FormatException formatException2) {
            if(formatException0 == null) {
                if(checksumException0 != null) {
                    throw checksumException0;
                }
                throw formatException2;
            }
            throw formatException0;
        }
    }

    public DecoderResult decode(boolean[][] arr2_z) throws ChecksumException, FormatException {
    }

    public DecoderResult decode(boolean[][] arr2_z, Map map0) throws ChecksumException, FormatException {
    }
}

