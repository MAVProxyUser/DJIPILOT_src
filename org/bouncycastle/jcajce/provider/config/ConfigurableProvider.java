package org.bouncycastle.jcajce.provider.config;

import java.util.Map;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.jcajce.provider.util.AsymmetricKeyInfoConverter;

public interface ConfigurableProvider {
    public static final String ACCEPTABLE_EC_CURVES;
    public static final String ADDITIONAL_EC_PARAMETERS;
    public static final String DH_DEFAULT_PARAMS;
    public static final String EC_IMPLICITLY_CA;
    public static final String THREAD_LOCAL_DH_DEFAULT_PARAMS;
    public static final String THREAD_LOCAL_EC_IMPLICITLY_CA;

    void addAlgorithm(String arg1, String arg2);

    void addAlgorithm(String arg1, ASN1ObjectIdentifier arg2, String arg3);

    void addAttributes(String arg1, Map arg2);

    void addKeyInfoConverter(ASN1ObjectIdentifier arg1, AsymmetricKeyInfoConverter arg2);

    boolean hasAlgorithm(String arg1, String arg2);

    void setParameter(String arg1, Object arg2);
}

