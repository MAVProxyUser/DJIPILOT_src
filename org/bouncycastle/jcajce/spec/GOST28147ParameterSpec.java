package org.bouncycastle.jcajce.spec;

import java.security.spec.AlgorithmParameterSpec;
import java.util.Map;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;

public class GOST28147ParameterSpec implements AlgorithmParameterSpec {
    private byte[] iv;
    private static Map oidMappings;
    private byte[] sBox;

    static {
    }

    public GOST28147ParameterSpec(String s) {
    }

    public GOST28147ParameterSpec(String s, byte[] arr_b) {
    }

    public GOST28147ParameterSpec(ASN1ObjectIdentifier aSN1ObjectIdentifier0, byte[] arr_b) {
    }

    public GOST28147ParameterSpec(byte[] arr_b) {
        this.iv = null;
        this.sBox = null;
        this.sBox = new byte[arr_b.length];
        System.arraycopy(arr_b, 0, this.sBox, 0, arr_b.length);
    }

    public GOST28147ParameterSpec(byte[] arr_b, byte[] arr_b1) {
    }

    public byte[] getIV() {
    }

    private static String getName(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public byte[] getSbox() {
    }
}

