package org.bouncycastle.dvcs;

import java.math.BigInteger;
import java.util.Date;
import org.bouncycastle.asn1.dvcs.DVCSRequestInformation;
import org.bouncycastle.asn1.dvcs.DVCSTime;
import org.bouncycastle.asn1.x509.GeneralNames;
import org.bouncycastle.asn1.x509.PolicyInformation;
import org.bouncycastle.tsp.TimeStampToken;

public class DVCSRequestInfo {
    private DVCSRequestInformation data;

    public DVCSRequestInfo(DVCSRequestInformation dVCSRequestInformation0) {
    }

    public DVCSRequestInfo(byte[] arr_b) {
    }

    private static boolean clientEqualsServer(Object object0, Object object1) {
    }

    public GeneralNames getDVCSNames() {
        return this.data.getDVCS();
    }

    public GeneralNames getDataLocations() {
    }

    public BigInteger getNonce() {
    }

    public PolicyInformation getRequestPolicy() {
    }

    public Date getRequestTime() throws DVCSParsingException {
        DVCSTime dVCSTime0 = this.data.getRequestTime();
        if(dVCSTime0 == null) {
            return null;
        }
        try {
            return dVCSTime0.getGenTime() == null ? new TimeStampToken(dVCSTime0.getTimeStampToken()).getTimeStampInfo().getGenTime() : dVCSTime0.getGenTime().getDate();
        }
        catch(Exception exception0) {
            throw new DVCSParsingException("unable to extract time: " + exception0.getMessage(), exception0);
        }
    }

    public GeneralNames getRequester() {
    }

    public int getServiceType() {
    }

    public int getVersion() {
        return this.data.getVersion();
    }

    public DVCSRequestInformation toASN1Structure() {
        return this.data;
    }

    public static boolean validate(DVCSRequestInfo dVCSRequestInfo0, DVCSRequestInfo dVCSRequestInfo1) {
    }
}

