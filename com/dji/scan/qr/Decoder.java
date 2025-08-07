package com.dji.scan.qr;

import com.google.zxing.BinaryBitmap;
import com.google.zxing.LuminanceSource;
import com.google.zxing.MultiFormatReader;
import com.google.zxing.Reader;
import com.google.zxing.Result;
import com.google.zxing.ResultPoint;
import com.google.zxing.ResultPointCallback;
import com.google.zxing.common.HybridBinarizer;
import java.util.ArrayList;
import java.util.List;

public class Decoder implements ResultPointCallback {
    private Reader hky;
    private List hkz;

    public Decoder(Reader reader0) {
    }

    protected BinaryBitmap Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LuminanceSource luminanceSource0) {
        return new BinaryBitmap(new HybridBinarizer(luminanceSource0));
    }

    public Result Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LuminanceSource luminanceSource0) {
    }

    protected Reader caF() {
    }

    public List caG() {
        return new ArrayList(this.hkz);
    }

    protected Result decode(BinaryBitmap binaryBitmap0) {
        Result result0;
        this.hkz.clear();
        try {
            result0 = (this.hky instanceof MultiFormatReader) ? ((MultiFormatReader)this.hky).decodeWithState(binaryBitmap0) : this.hky.decode(binaryBitmap0);
        }
        catch(Exception unused_ex) {
            result0 = null;
        }
        catch(Throwable throwable0) {
            this.hky.reset();
            throw throwable0;
        }
        this.hky.reset();
        return result0;
    }

    @Override  // com.google.zxing.ResultPointCallback
    public void foundPossibleResultPoint(ResultPoint resultPoint0) {
    }
}

