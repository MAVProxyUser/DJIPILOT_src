package org.bouncycastle.cms.jcajce;

import java.io.IOException;
import org.bouncycastle.asn1.cms.ecc.ECCCMSSharedInfo;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.util.Pack;

class RFC5753KeyMaterialGenerator implements KeyMaterialGenerator {
    @Override  // org.bouncycastle.cms.jcajce.KeyMaterialGenerator
    public byte[] generateKDFMaterial(AlgorithmIdentifier algorithmIdentifier0, int v, byte[] arr_b) {
        ECCCMSSharedInfo eCCCMSSharedInfo0 = new ECCCMSSharedInfo(algorithmIdentifier0, arr_b, Pack.intToBigEndian(v));
        try {
            return eCCCMSSharedInfo0.getEncoded("DER");
        }
        catch(IOException iOException0) {
            throw new IllegalStateException("Unable to create KDF material: " + iOException0);
        }
    }
}

