package org.bouncycastle.cert.cmp;

import java.math.BigInteger;
import java.util.List;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.cmp.CertConfirmContent;
import org.bouncycastle.asn1.cmp.CertStatus;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.operator.DigestAlgorithmIdentifierFinder;
import org.bouncycastle.operator.DigestCalculator;
import org.bouncycastle.operator.DigestCalculatorProvider;
import org.bouncycastle.operator.OperatorCreationException;

public class CertificateConfirmationContentBuilder {
    private List acceptedCerts;
    private List acceptedReqIds;
    private DigestAlgorithmIdentifierFinder digestAlgFinder;

    public CertificateConfirmationContentBuilder() {
    }

    public CertificateConfirmationContentBuilder(DigestAlgorithmIdentifierFinder digestAlgorithmIdentifierFinder0) {
    }

    public CertificateConfirmationContentBuilder addAcceptedCertificate(X509CertificateHolder x509CertificateHolder0, BigInteger bigInteger0) {
    }

    public CertificateConfirmationContent build(DigestCalculatorProvider digestCalculatorProvider0) throws CMPException {
        DigestCalculator digestCalculator0;
        ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
        int v = 0;
        while(v != this.acceptedCerts.size()) {
            X509CertificateHolder x509CertificateHolder0 = (X509CertificateHolder)this.acceptedCerts.get(v);
            BigInteger bigInteger0 = (BigInteger)this.acceptedReqIds.get(v);
            AlgorithmIdentifier algorithmIdentifier0 = this.digestAlgFinder.find(x509CertificateHolder0.toASN1Structure().getSignatureAlgorithm());
            if(algorithmIdentifier0 != null) {
                try {
                    digestCalculator0 = digestCalculatorProvider0.get(algorithmIdentifier0);
                }
                catch(OperatorCreationException operatorCreationException0) {
                    throw new CMPException("unable to create digest: " + operatorCreationException0.getMessage(), operatorCreationException0);
                }
                CMPUtil.derEncodeToStream(x509CertificateHolder0.toASN1Structure(), digestCalculator0.getOutputStream());
                aSN1EncodableVector0.add(new CertStatus(digestCalculator0.getDigest(), bigInteger0));
                ++v;
                continue;
            }
            throw new CMPException("cannot find algorithm for digest from signature");
        }
        return new CertificateConfirmationContent(CertConfirmContent.getInstance(new DERSequence(aSN1EncodableVector0)), this.digestAlgFinder);
    }
}

