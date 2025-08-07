package org.bouncycastle.cms;

import java.io.InputStream;
import org.bouncycastle.operator.InputExpanderProvider;

public class CMSCompressedDataParser extends CMSContentInfoParser {
    public CMSCompressedDataParser(InputStream inputStream0) throws CMSException {
        super(inputStream0);
    }

    public CMSCompressedDataParser(byte[] arr_b) throws CMSException {
    }

    public CMSTypedStream getContent(InputExpanderProvider inputExpanderProvider0) throws CMSException {
    }
}

