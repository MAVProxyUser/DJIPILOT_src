package org.bouncycastle.asn1.cmc;

import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.ASN1Integer;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1Primitive;

public class CMCFailInfo extends ASN1Object {
    public static final CMCFailInfo authDataFail;
    public static final CMCFailInfo badAlg;
    public static final CMCFailInfo badCertId;
    public static final CMCFailInfo badIdentity;
    public static final CMCFailInfo badMessageCheck;
    public static final CMCFailInfo badRequest;
    public static final CMCFailInfo badTime;
    public static final CMCFailInfo internalCAError;
    public static final CMCFailInfo mustArchiveKeys;
    public static final CMCFailInfo noKeyReuse;
    public static final CMCFailInfo popFailed;
    public static final CMCFailInfo popRequired;
    private static Map range;
    public static final CMCFailInfo tryLater;
    public static final CMCFailInfo unsupportedExt;
    private final ASN1Integer value;

    static {
        CMCFailInfo.badAlg = new CMCFailInfo(new ASN1Integer(0L));
        CMCFailInfo.badMessageCheck = new CMCFailInfo(new ASN1Integer(1L));
        CMCFailInfo.badRequest = new CMCFailInfo(new ASN1Integer(2L));
        CMCFailInfo.badTime = new CMCFailInfo(new ASN1Integer(3L));
        CMCFailInfo.badCertId = new CMCFailInfo(new ASN1Integer(4L));
        CMCFailInfo.unsupportedExt = new CMCFailInfo(new ASN1Integer(5L));
        CMCFailInfo.mustArchiveKeys = new CMCFailInfo(new ASN1Integer(6L));
        CMCFailInfo.badIdentity = new CMCFailInfo(new ASN1Integer(7L));
        CMCFailInfo.popRequired = new CMCFailInfo(new ASN1Integer(8L));
        CMCFailInfo.popFailed = new CMCFailInfo(new ASN1Integer(9L));
        CMCFailInfo.noKeyReuse = new CMCFailInfo(new ASN1Integer(10L));
        CMCFailInfo.internalCAError = new CMCFailInfo(new ASN1Integer(11L));
        CMCFailInfo.tryLater = new CMCFailInfo(new ASN1Integer(12L));
        CMCFailInfo.authDataFail = new CMCFailInfo(new ASN1Integer(13L));
        CMCFailInfo.range = new HashMap();
        CMCFailInfo.range.put(CMCFailInfo.badAlg.value, CMCFailInfo.badAlg);
        CMCFailInfo.range.put(CMCFailInfo.badMessageCheck.value, CMCFailInfo.badMessageCheck);
        CMCFailInfo.range.put(CMCFailInfo.badRequest.value, CMCFailInfo.badRequest);
        CMCFailInfo.range.put(CMCFailInfo.badTime.value, CMCFailInfo.badTime);
        CMCFailInfo.range.put(CMCFailInfo.badCertId.value, CMCFailInfo.badCertId);
        CMCFailInfo.range.put(CMCFailInfo.popRequired.value, CMCFailInfo.popRequired);
        CMCFailInfo.range.put(CMCFailInfo.unsupportedExt.value, CMCFailInfo.unsupportedExt);
        CMCFailInfo.range.put(CMCFailInfo.mustArchiveKeys.value, CMCFailInfo.mustArchiveKeys);
        CMCFailInfo.range.put(CMCFailInfo.badIdentity.value, CMCFailInfo.badIdentity);
        CMCFailInfo.range.put(CMCFailInfo.popRequired.value, CMCFailInfo.popRequired);
        CMCFailInfo.range.put(CMCFailInfo.popFailed.value, CMCFailInfo.popFailed);
        CMCFailInfo.range.put(CMCFailInfo.badCertId.value, CMCFailInfo.badCertId);
        CMCFailInfo.range.put(CMCFailInfo.popRequired.value, CMCFailInfo.popRequired);
        CMCFailInfo.range.put(CMCFailInfo.noKeyReuse.value, CMCFailInfo.noKeyReuse);
        CMCFailInfo.range.put(CMCFailInfo.internalCAError.value, CMCFailInfo.internalCAError);
        CMCFailInfo.range.put(CMCFailInfo.tryLater.value, CMCFailInfo.tryLater);
        CMCFailInfo.range.put(CMCFailInfo.authDataFail.value, CMCFailInfo.authDataFail);
    }

    private CMCFailInfo(ASN1Integer aSN1Integer0) {
    }

    public static CMCFailInfo getInstance(Object object0) {
        if((object0 instanceof CMCFailInfo)) {
            return (CMCFailInfo)object0;
        }
        if(object0 != null) {
            CMCFailInfo cMCFailInfo0 = (CMCFailInfo)CMCFailInfo.range.get(ASN1Integer.getInstance(object0));
            if(cMCFailInfo0 != null) {
                return cMCFailInfo0;
            }
            throw new IllegalArgumentException("unknown object in getInstance(): " + object0.getClass().getName());
        }
        return null;
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
    }
}

