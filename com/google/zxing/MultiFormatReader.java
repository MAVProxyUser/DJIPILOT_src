package com.google.zxing;

import java.util.Map;

public final class MultiFormatReader implements Reader {
    private Map hints;
    private Reader[] readers;

    @Override  // com.google.zxing.Reader
    public Result decode(BinaryBitmap binaryBitmap0) throws NotFoundException {
    }

    @Override  // com.google.zxing.Reader
    public Result decode(BinaryBitmap binaryBitmap0, Map map0) throws NotFoundException {
        this.setHints(map0);
        return this.decodeInternal(binaryBitmap0);
    }

    private Result decodeInternal(BinaryBitmap binaryBitmap0) throws NotFoundException {
    }

    public Result decodeWithState(BinaryBitmap binaryBitmap0) throws NotFoundException {
    }

    @Override  // com.google.zxing.Reader
    public void reset() {
    }

    public void setHints(Map map0) {
    }
}

