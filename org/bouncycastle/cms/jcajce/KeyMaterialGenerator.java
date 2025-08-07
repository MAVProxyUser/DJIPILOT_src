package org.bouncycastle.cms.jcajce;

import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

interface KeyMaterialGenerator {
    byte[] generateKDFMaterial(AlgorithmIdentifier arg1, int arg2, byte[] arg3);
}

