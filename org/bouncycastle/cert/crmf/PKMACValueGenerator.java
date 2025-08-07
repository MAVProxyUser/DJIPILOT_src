package org.bouncycastle.cert.crmf;

import java.io.IOException;
import java.io.OutputStream;
import org.bouncycastle.asn1.DERBitString;
import org.bouncycastle.asn1.crmf.PKMACValue;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.operator.MacCalculator;

class PKMACValueGenerator {
    private PKMACBuilder builder;

    public PKMACValueGenerator(PKMACBuilder pKMACBuilder0) {
    }

    public PKMACValue generate(char[] arr_c, SubjectPublicKeyInfo subjectPublicKeyInfo0) throws CRMFException {
        MacCalculator macCalculator0 = this.builder.build(arr_c);
        OutputStream outputStream0 = macCalculator0.getOutputStream();
        try {
            outputStream0.write(subjectPublicKeyInfo0.getEncoded("DER"));
            outputStream0.close();
            return new PKMACValue(macCalculator0.getAlgorithmIdentifier(), new DERBitString(macCalculator0.getMac()));
        }
        catch(IOException iOException0) {
            throw new CRMFException("exception encoding mac input: " + iOException0.getMessage(), iOException0);
        }
    }
}

