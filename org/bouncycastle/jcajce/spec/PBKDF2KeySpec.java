package org.bouncycastle.jcajce.spec;

import javax.crypto.spec.PBEKeySpec;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class PBKDF2KeySpec extends PBEKeySpec {
    private static final AlgorithmIdentifier defaultPRF;
    private AlgorithmIdentifier prf;

    static {
    }

    public PBKDF2KeySpec(char[] arr_c, byte[] arr_b, int v, int v1, AlgorithmIdentifier algorithmIdentifier0) {
    }

    public AlgorithmIdentifier getPrf() {
    }

    public boolean isDefaultPrf() {
    }
}

