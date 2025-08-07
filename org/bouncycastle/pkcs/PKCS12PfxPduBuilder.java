package org.bouncycastle.pkcs;

import java.io.IOException;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.DLSequence;
import org.bouncycastle.asn1.pkcs.ContentInfo;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.operator.OutputEncryptor;

public class PKCS12PfxPduBuilder {
    private ASN1EncodableVector dataVector;

    public PKCS12PfxPduBuilder addData(PKCS12SafeBag pKCS12SafeBag0) throws IOException {
        ASN1EncodableVector aSN1EncodableVector0 = this.dataVector;
        DEROctetString dEROctetString0 = new DEROctetString(new DLSequence(pKCS12SafeBag0.toASN1Structure()).getEncoded());
        aSN1EncodableVector0.add(new ContentInfo(PKCSObjectIdentifiers.data, dEROctetString0));
        return this;
    }

    private PKCS12PfxPduBuilder addEncryptedData(OutputEncryptor outputEncryptor0, ASN1Sequence aSN1Sequence0) throws IOException {
    }

    public PKCS12PfxPduBuilder addEncryptedData(OutputEncryptor outputEncryptor0, PKCS12SafeBag pKCS12SafeBag0) throws IOException {
    }

    public PKCS12PfxPduBuilder addEncryptedData(OutputEncryptor outputEncryptor0, PKCS12SafeBag[] arr_pKCS12SafeBag) throws IOException {
    }

    public PKCS12PfxPdu build(PKCS12MacCalculatorBuilder pKCS12MacCalculatorBuilder0, char[] arr_c) throws PKCSException {
    }
}

