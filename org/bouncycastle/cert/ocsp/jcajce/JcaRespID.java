package org.bouncycastle.cert.ocsp.jcajce;

import java.security.PublicKey;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.cert.ocsp.OCSPException;
import org.bouncycastle.cert.ocsp.RespID;
import org.bouncycastle.operator.DigestCalculator;

public class JcaRespID extends RespID {
    public JcaRespID(PublicKey publicKey0, DigestCalculator digestCalculator0) throws OCSPException {
    }

    public JcaRespID(X500Principal x500Principal0) {
    }
}

