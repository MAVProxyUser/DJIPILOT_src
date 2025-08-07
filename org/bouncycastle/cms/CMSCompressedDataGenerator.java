package org.bouncycastle.cms;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.asn1.BEROctetString;
import org.bouncycastle.asn1.cms.CMSObjectIdentifiers;
import org.bouncycastle.asn1.cms.CompressedData;
import org.bouncycastle.asn1.cms.ContentInfo;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.operator.OutputCompressor;

public class CMSCompressedDataGenerator {
    public static final String ZLIB;

    public CMSCompressedData generate(CMSTypedData cMSTypedData0, OutputCompressor outputCompressor0) throws CMSException {
        BEROctetString bEROctetString0;
        AlgorithmIdentifier algorithmIdentifier0;
        try {
            ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
            OutputStream outputStream0 = outputCompressor0.getOutputStream(byteArrayOutputStream0);
            cMSTypedData0.write(outputStream0);
            outputStream0.close();
            algorithmIdentifier0 = outputCompressor0.getAlgorithmIdentifier();
            bEROctetString0 = new BEROctetString(byteArrayOutputStream0.toByteArray());
        }
        catch(IOException iOException0) {
            throw new CMSException("exception encoding data.", iOException0);
        }
        CompressedData compressedData0 = new CompressedData(algorithmIdentifier0, new ContentInfo(cMSTypedData0.getContentType(), bEROctetString0));
        return new CMSCompressedData(new ContentInfo(CMSObjectIdentifiers.compressedData, compressedData0));
    }
}

