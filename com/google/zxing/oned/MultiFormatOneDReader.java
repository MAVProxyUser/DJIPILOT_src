package com.google.zxing.oned;

import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.common.BitArray;
import java.util.Map;

public final class MultiFormatOneDReader extends OneDReader {
    private final OneDReader[] readers;

    public MultiFormatOneDReader(Map map0) {
    }

    @Override  // com.google.zxing.oned.OneDReader
    public Result decodeRow(int v, BitArray bitArray0, Map map0) throws NotFoundException {
    }

    @Override  // com.google.zxing.oned.OneDReader
    public void reset() {
        OneDReader[] arr_oneDReader = this.readers;
        for(int v = 0; v < arr_oneDReader.length; ++v) {
            arr_oneDReader[v].reset();
        }
    }
}

