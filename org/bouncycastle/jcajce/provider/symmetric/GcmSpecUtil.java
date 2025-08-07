package org.bouncycastle.jcajce.provider.symmetric;

import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.cms.GCMParameters;

class GcmSpecUtil {
    static final Class gcmSpecClass;

    static {
        GcmSpecUtil.gcmSpecClass = GcmSpecUtil.lookup("javax.crypto.spec.GCMParameterSpec");
    }

    static GCMParameters extractGcmParameters(AlgorithmParameterSpec algorithmParameterSpec0) throws InvalidParameterSpecException {
    }

    static AlgorithmParameterSpec extractGcmSpec(ASN1Primitive aSN1Primitive0) throws InvalidParameterSpecException {
    }

    static boolean gcmSpecExists() {
        return GcmSpecUtil.gcmSpecClass != null;
    }

    static boolean isGcmSpec(Class class0) {
    }

    static boolean isGcmSpec(AlgorithmParameterSpec algorithmParameterSpec0) {
    }

    private static Class lookup(String s) {
        try {
            return GcmSpecUtil.class.getClassLoader().loadClass(s);
        }
        catch(Exception unused_ex) {
            return null;
        }
    }
}

