package org.bouncycastle.asn1.x500.style;

import java.io.IOException;
import java.util.Hashtable;
import java.util.Vector;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.x500.AttributeTypeAndValue;
import org.bouncycastle.asn1.x500.RDN;
import org.bouncycastle.asn1.x500.X500NameStyle;

public class IETFUtils {
    public static void appendRDN(StringBuffer stringBuffer0, RDN rDN0, Hashtable hashtable0) {
    }

    public static void appendTypeAndValue(StringBuffer stringBuffer0, AttributeTypeAndValue attributeTypeAndValue0, Hashtable hashtable0) {
        String s = (String)hashtable0.get(attributeTypeAndValue0.getType());
        if(s == null) {
            s = attributeTypeAndValue0.getType().getId();
        }
        stringBuffer0.append(s);
        stringBuffer0.append('=');
        stringBuffer0.append(IETFUtils.valueToString(attributeTypeAndValue0.getValue()));
    }

    private static boolean atvAreEqual(AttributeTypeAndValue attributeTypeAndValue0, AttributeTypeAndValue attributeTypeAndValue1) {
        if(attributeTypeAndValue0 == attributeTypeAndValue1) {
            return true;
        }
        if(attributeTypeAndValue0 == null) {
            return false;
        }
        if(attributeTypeAndValue1 == null) {
            return false;
        }
        return !attributeTypeAndValue0.getType().equals(attributeTypeAndValue1.getType()) ? false : IETFUtils.canonicalize(IETFUtils.valueToString(attributeTypeAndValue0.getValue())).equals(IETFUtils.canonicalize(IETFUtils.valueToString(attributeTypeAndValue1.getValue())));
    }

    private static String bytesToString(byte[] arr_b) {
    }

    public static String canonicalize(String s) {
    }

    private static int convertHex(char c) {
    }

    public static ASN1ObjectIdentifier decodeAttrName(String s, Hashtable hashtable0) {
    }

    private static ASN1Primitive decodeObject(String s) {
    }

    public static String[] findAttrNamesForOID(ASN1ObjectIdentifier aSN1ObjectIdentifier0, Hashtable hashtable0) {
    }

    private static boolean isHexDigit(char c) {
    }

    public static boolean rDNAreEqual(RDN rDN0, RDN rDN1) {
    }

    public static RDN[] rDNsFromString(String s, X500NameStyle x500NameStyle0) {
    }

    public static String stripInternalSpaces(String s) {
    }

    private static ASN1ObjectIdentifier[] toOIDArray(Vector vector0) {
    }

    private static String[] toValueArray(Vector vector0) {
    }

    private static String unescape(String s) {
    }

    public static ASN1Encodable valueFromHexString(String s, int v) throws IOException {
    }

    public static String valueToString(ASN1Encodable aSN1Encodable0) {
    }
}

