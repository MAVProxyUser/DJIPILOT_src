package org.bouncycastle.asn1.cmp;

import org.bouncycastle.asn1.DERBitString;

public class PKIFailureInfo extends DERBitString {
    public static final int ADD_INFO_NOT_AVAILABLE;
    public static final int BAD_ALG;
    public static final int BAD_CERT_ID;
    public static final int BAD_DATA_FORMAT;
    public static final int BAD_MESSAGE_CHECK;
    public static final int BAD_POP;
    public static final int BAD_REQUEST;
    public static final int BAD_TIME;
    public static final int INCORRECT_DATA;
    public static final int MISSING_TIME_STAMP;
    public static final int SYSTEM_FAILURE;
    public static final int TIME_NOT_AVAILABLE;
    public static final int UNACCEPTED_EXTENSION;
    public static final int UNACCEPTED_POLICY;
    public static final int WRONG_AUTHORITY;
    public static final int addInfoNotAvailable;
    public static final int badAlg;
    public static final int badCertId;
    public static final int badCertTemplate;
    public static final int badDataFormat;
    public static final int badMessageCheck;
    public static final int badPOP;
    public static final int badRecipientNonce;
    public static final int badRequest;
    public static final int badSenderNonce;
    public static final int badTime;
    public static final int certConfirmed;
    public static final int certRevoked;
    public static final int duplicateCertReq;
    public static final int incorrectData;
    public static final int missingTimeStamp;
    public static final int notAuthorized;
    public static final int signerNotTrusted;
    public static final int systemFailure;
    public static final int systemUnavail;
    public static final int timeNotAvailable;
    public static final int transactionIdInUse;
    public static final int unacceptedExtension;
    public static final int unacceptedPolicy;
    public static final int unsupportedVersion;
    public static final int wrongAuthority;
    public static final int wrongIntegrity;

    public PKIFailureInfo(int v) {
    }

    public PKIFailureInfo(DERBitString dERBitString0) {
    }

    @Override  // org.bouncycastle.asn1.ASN1BitString
    public String toString() {
    }
}

