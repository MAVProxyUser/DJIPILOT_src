package org.bouncycastle.tsp;

import java.io.IOException;
import java.math.BigInteger;
import java.util.Date;
import java.util.Set;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.DERBitString;
import org.bouncycastle.asn1.cmp.PKIStatusInfo;
import org.bouncycastle.asn1.cms.ContentInfo;
import org.bouncycastle.asn1.tsp.TimeStampResp;
import org.bouncycastle.asn1.x509.Extensions;

public class TimeStampResponseGenerator {
    class FailInfo extends DERBitString {
        FailInfo(TimeStampResponseGenerator timeStampResponseGenerator0, int v) {
        }
    }

    private Set acceptedAlgorithms;
    private Set acceptedExtensions;
    private Set acceptedPolicies;
    int failInfo;
    int status;
    ASN1EncodableVector statusStrings;
    private TimeStampTokenGenerator tokenGenerator;

    public TimeStampResponseGenerator(TimeStampTokenGenerator timeStampTokenGenerator0, Set set0) {
    }

    public TimeStampResponseGenerator(TimeStampTokenGenerator timeStampTokenGenerator0, Set set0, Set set1) {
    }

    public TimeStampResponseGenerator(TimeStampTokenGenerator timeStampTokenGenerator0, Set set0, Set set1, Set set2) {
        this.tokenGenerator = timeStampTokenGenerator0;
        this.acceptedAlgorithms = this.convert(set0);
        this.acceptedPolicies = this.convert(set1);
        this.acceptedExtensions = this.convert(set2);
        this.statusStrings = new ASN1EncodableVector();
    }

    private void addStatusString(String s) {
    }

    private Set convert(Set set0) {
    }

    public TimeStampResponse generate(TimeStampRequest timeStampRequest0, BigInteger bigInteger0, Date date0) throws TSPException {
    }

    public TimeStampResponse generateFailResponse(int v, int v1, String s) throws TSPException {
    }

    public TimeStampResponse generateGrantedResponse(TimeStampRequest timeStampRequest0, BigInteger bigInteger0, Date date0) throws TSPException {
    }

    public TimeStampResponse generateGrantedResponse(TimeStampRequest timeStampRequest0, BigInteger bigInteger0, Date date0, String s) throws TSPException {
    }

    public TimeStampResponse generateGrantedResponse(TimeStampRequest timeStampRequest0, BigInteger bigInteger0, Date date0, String s, Extensions extensions0) throws TSPException {
        ContentInfo contentInfo0;
        if(date0 != null) {
            timeStampRequest0.validate(this.acceptedAlgorithms, this.acceptedPolicies, this.acceptedExtensions);
            this.status = 0;
            this.statusStrings = new ASN1EncodableVector();
            if(s != null) {
                this.addStatusString(s);
            }
            PKIStatusInfo pKIStatusInfo0 = this.getPKIStatusInfo();
            try {
                contentInfo0 = this.tokenGenerator.generate(timeStampRequest0, bigInteger0, date0, extensions0).toCMSSignedData().toASN1Structure();
            }
            catch(TSPException tSPException0) {
                throw tSPException0;
            }
            catch(Exception exception0) {
                throw new TSPException("Timestamp token received cannot be converted to ContentInfo", exception0);
            }
            TimeStampResp timeStampResp0 = new TimeStampResp(pKIStatusInfo0, contentInfo0);
            try {
                return new TimeStampResponse(timeStampResp0);
            }
            catch(IOException unused_ex) {
                throw new TSPException("created badly formatted response!");
            }
        }
        throw new TSPValidationException("The time source is not available.", 0x200);
    }

    public TimeStampResponse generateRejectedResponse(Exception exception0) throws TSPException {
    }

    private PKIStatusInfo getPKIStatusInfo() {
    }

    private void setFailInfoField(int v) {
    }
}

