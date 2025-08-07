package org.bouncycastle.tsp;

import java.math.BigInteger;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.bouncycastle.asn1.ASN1GeneralizedTime;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.cms.AttributeTable;
import org.bouncycastle.asn1.ess.ESSCertID;
import org.bouncycastle.asn1.ess.ESSCertIDv2;
import org.bouncycastle.asn1.ess.SigningCertificateV2;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.x509.Extensions;
import org.bouncycastle.asn1.x509.GeneralName;
import org.bouncycastle.cms.CMSAttributeTableGenerationException;
import org.bouncycastle.cms.CMSAttributeTableGenerator;
import org.bouncycastle.cms.SignerInfoGenerator;
import org.bouncycastle.operator.DigestCalculator;
import org.bouncycastle.util.Store;

public class TimeStampTokenGenerator {
    public static final int R_MICROSECONDS;
    public static final int R_MILLISECONDS;
    public static final int R_SECONDS;
    public static final int R_TENTHS_OF_SECONDS;
    private int accuracyMicros;
    private int accuracyMillis;
    private int accuracySeconds;
    private List attrCerts;
    private List certs;
    private List crls;
    private Locale locale;
    boolean ordering;
    private Map otherRevoc;
    private int resolution;
    private SignerInfoGenerator signerInfoGen;
    GeneralName tsa;
    private ASN1ObjectIdentifier tsaPolicyOID;

    public TimeStampTokenGenerator(SignerInfoGenerator signerInfoGenerator0, DigestCalculator digestCalculator0, ASN1ObjectIdentifier aSN1ObjectIdentifier0) throws IllegalArgumentException, TSPException {
    }

    public TimeStampTokenGenerator(SignerInfoGenerator signerInfoGenerator0, DigestCalculator digestCalculator0, ASN1ObjectIdentifier aSN1ObjectIdentifier0, boolean z) throws IllegalArgumentException, TSPException {

        class org.bouncycastle.tsp.TimeStampTokenGenerator.1 implements CMSAttributeTableGenerator {
            final ESSCertID val$essCertid;
            final SignerInfoGenerator val$signerInfoGen;

            org.bouncycastle.tsp.TimeStampTokenGenerator.1(SignerInfoGenerator signerInfoGenerator0, ESSCertID eSSCertID0) {
                TimeStampTokenGenerator.this = timeStampTokenGenerator0;
                this.val$signerInfoGen = signerInfoGenerator0;
                this.val$essCertid = eSSCertID0;
                super();
            }

            @Override  // org.bouncycastle.cms.CMSAttributeTableGenerator
            public AttributeTable getAttributes(Map map0) throws CMSAttributeTableGenerationException {
            }
        }


        class org.bouncycastle.tsp.TimeStampTokenGenerator.2 implements CMSAttributeTableGenerator {
            final ESSCertIDv2 val$essCertid;
            final SignerInfoGenerator val$signerInfoGen;

            org.bouncycastle.tsp.TimeStampTokenGenerator.2(TimeStampTokenGenerator timeStampTokenGenerator0, SignerInfoGenerator signerInfoGenerator0, ESSCertIDv2 eSSCertIDv20) {
            }

            @Override  // org.bouncycastle.cms.CMSAttributeTableGenerator
            public AttributeTable getAttributes(Map map0) throws CMSAttributeTableGenerationException {
                AttributeTable attributeTable0 = this.val$signerInfoGen.getSignedAttributeTableGenerator().getAttributes(map0);
                if(attributeTable0.get(PKCSObjectIdentifiers.id_aa_signingCertificateV2) == null) {
                    SigningCertificateV2 signingCertificateV20 = new SigningCertificateV2(this.val$essCertid);
                    return attributeTable0.add(PKCSObjectIdentifiers.id_aa_signingCertificateV2, signingCertificateV20);
                }
                return attributeTable0;
            }
        }

    }

    public void addAttributeCertificates(Store store0) {
    }

    public void addCRLs(Store store0) {
    }

    public void addCertificates(Store store0) {
        this.certs.addAll(store0.getMatches(null));
    }

    public void addOtherRevocationInfo(ASN1ObjectIdentifier aSN1ObjectIdentifier0, Store store0) {
    }

    private ASN1GeneralizedTime createGeneralizedTime(Date date0) throws TSPException {
    }

    public TimeStampToken generate(TimeStampRequest timeStampRequest0, BigInteger bigInteger0, Date date0) throws TSPException {
        return this.generate(timeStampRequest0, bigInteger0, date0, null);
    }

    public TimeStampToken generate(TimeStampRequest timeStampRequest0, BigInteger bigInteger0, Date date0, Extensions extensions0) throws TSPException {
    }

    public void setAccuracyMicros(int v) {
    }

    public void setAccuracyMillis(int v) {
    }

    public void setAccuracySeconds(int v) {
    }

    public void setLocale(Locale locale0) {
    }

    public void setOrdering(boolean z) {
    }

    public void setResolution(int v) {
    }

    public void setTSA(GeneralName generalName0) {
    }
}

