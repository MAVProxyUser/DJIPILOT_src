package org.bouncycastle.dvcs;

import java.io.OutputStream;
import org.bouncycastle.asn1.x509.DigestInfo;
import org.bouncycastle.operator.DigestCalculator;

public class MessageImprintBuilder {
    private final DigestCalculator digestCalculator;

    public MessageImprintBuilder(DigestCalculator digestCalculator0) {
    }

    public MessageImprint build(byte[] arr_b) throws DVCSException {
        try {
            OutputStream outputStream0 = this.digestCalculator.getOutputStream();
            outputStream0.write(arr_b);
            outputStream0.close();
            return new MessageImprint(new DigestInfo(this.digestCalculator.getAlgorithmIdentifier(), this.digestCalculator.getDigest()));
        }
        catch(Exception exception0) {
            throw new DVCSException("unable to build MessageImprint: " + exception0.getMessage(), exception0);
        }
    }
}

