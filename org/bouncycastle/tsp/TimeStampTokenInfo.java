package org.bouncycastle.tsp;

import java.io.IOException;
import java.math.BigInteger;
import java.text.ParseException;
import java.util.Date;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.tsp.Accuracy;
import org.bouncycastle.asn1.tsp.TSTInfo;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.asn1.x509.Extensions;
import org.bouncycastle.asn1.x509.GeneralName;

public class TimeStampTokenInfo {
    Date genTime;
    TSTInfo tstInfo;

    TimeStampTokenInfo(TSTInfo tSTInfo0) throws TSPException, IOException {
        this.tstInfo = tSTInfo0;
        try {
            this.genTime = tSTInfo0.getGenTime().getDate();
            return;
        }
        catch(ParseException unused_ex) {
            throw new TSPException("unable to parse genTime field");
        }
    }

    public Accuracy getAccuracy() {
    }

    public byte[] getEncoded() throws IOException {
    }

    public Extensions getExtensions() {
    }

    public Date getGenTime() {
    }

    public GenTimeAccuracy getGenTimeAccuracy() {
    }

    public AlgorithmIdentifier getHashAlgorithm() {
    }

    public ASN1ObjectIdentifier getMessageImprintAlgOID() {
    }

    public byte[] getMessageImprintDigest() {
    }

    public BigInteger getNonce() {
    }

    public ASN1ObjectIdentifier getPolicy() {
    }

    public BigInteger getSerialNumber() {
    }

    public GeneralName getTsa() {
        return this.tstInfo.getTsa();
    }

    public boolean isOrdered() {
    }

    public TSTInfo toASN1Structure() {
        return this.tstInfo;
    }

    public TSTInfo toTSTInfo() {
        return this.tstInfo;
    }
}

