package org.bouncycastle.cms;

import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.cert.X509CertificateHolder;
import org.bouncycastle.operator.ContentVerifier;
import org.bouncycastle.operator.ContentVerifierProvider;
import org.bouncycastle.operator.DigestCalculator;
import org.bouncycastle.operator.DigestCalculatorProvider;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.SignatureAlgorithmIdentifierFinder;

public class SignerInformationVerifier {
    private DigestCalculatorProvider digestProvider;
    private SignatureAlgorithmIdentifierFinder sigAlgorithmFinder;
    private CMSSignatureAlgorithmNameGenerator sigNameGenerator;
    private ContentVerifierProvider verifierProvider;

    public SignerInformationVerifier(CMSSignatureAlgorithmNameGenerator cMSSignatureAlgorithmNameGenerator0, SignatureAlgorithmIdentifierFinder signatureAlgorithmIdentifierFinder0, ContentVerifierProvider contentVerifierProvider0, DigestCalculatorProvider digestCalculatorProvider0) {
    }

    public X509CertificateHolder getAssociatedCertificate() {
    }

    public ContentVerifier getContentVerifier(AlgorithmIdentifier algorithmIdentifier0, AlgorithmIdentifier algorithmIdentifier1) throws OperatorCreationException {
    }

    public DigestCalculator getDigestCalculator(AlgorithmIdentifier algorithmIdentifier0) throws OperatorCreationException {
    }

    public boolean hasAssociatedCertificate() {
    }
}

