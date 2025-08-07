package com.google.zxing.oned;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.DecodeHintType;
import com.google.zxing.NotFoundException;
import com.google.zxing.Result;
import com.google.zxing.common.BitArray;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

public final class MultiFormatUPCEANReader extends OneDReader {
    private final UPCEANReader[] readers;

    public MultiFormatUPCEANReader(Map map0) {
        Collection collection0 = map0 == null ? null : ((Collection)map0.get(DecodeHintType.POSSIBLE_FORMATS));
        ArrayList arrayList0 = new ArrayList();
        if(collection0 != null) {
            if(collection0.contains(BarcodeFormat.EAN_13)) {
                arrayList0.add(new EAN13Reader());
            }
            else if(collection0.contains(BarcodeFormat.UPC_A)) {
                arrayList0.add(new UPCAReader());
            }
            if(collection0.contains(BarcodeFormat.EAN_8)) {
                arrayList0.add(new EAN8Reader());
            }
            if(collection0.contains(BarcodeFormat.UPC_E)) {
                arrayList0.add(new UPCEReader());
            }
        }
        if(arrayList0.isEmpty()) {
            arrayList0.add(new EAN13Reader());
            arrayList0.add(new EAN8Reader());
            arrayList0.add(new UPCEReader());
        }
        this.readers = (UPCEANReader[])arrayList0.toArray(new UPCEANReader[arrayList0.size()]);
    }

    @Override  // com.google.zxing.oned.OneDReader
    public Result decodeRow(int v, BitArray bitArray0, Map map0) throws NotFoundException {
    }

    @Override  // com.google.zxing.oned.OneDReader
    public void reset() {
    }
}

