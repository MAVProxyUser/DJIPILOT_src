package org.bouncycastle.openssl;

import java.io.IOException;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.util.io.pem.PemGenerationException;
import org.bouncycastle.util.io.pem.PemObject;
import org.bouncycastle.util.io.pem.PemObjectGenerator;

public class MiscPEMGenerator implements PemObjectGenerator {
    private static final ASN1ObjectIdentifier[] dsaOids;
    private final PEMEncryptor encryptor;
    private static final byte[] hexEncodingTable;
    private final Object obj;

    static {
    }

    public MiscPEMGenerator(Object object0) {
        this.obj = object0;
        this.encryptor = null;
    }

    public MiscPEMGenerator(Object object0, PEMEncryptor pEMEncryptor0) {
        this.obj = object0;
        this.encryptor = pEMEncryptor0;
    }

    private PemObject createPemObject(Object object0) throws IOException {
    }

    @Override  // org.bouncycastle.util.io.pem.PemObjectGenerator
    public PemObject generate() throws PemGenerationException {
    }

    private String getHexEncoded(byte[] arr_b) throws IOException {
    }
}

