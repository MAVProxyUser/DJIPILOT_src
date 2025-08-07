package org.bouncycastle.asn1.x509;

import java.util.StringTokenizer;
import org.bouncycastle.asn1.ASN1Choice;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERIA5String;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.DERTaggedObject;
import org.bouncycastle.asn1.x500.X500Name;

public class GeneralName extends ASN1Object implements ASN1Choice {
    public static final int dNSName;
    public static final int directoryName;
    public static final int ediPartyName;
    public static final int iPAddress;
    private ASN1Encodable obj;
    public static final int otherName;
    public static final int registeredID;
    public static final int rfc822Name;
    private int tag;
    public static final int uniformResourceIdentifier;
    public static final int x400Address;

    public GeneralName(int v, String s) {
        DERIA5String dERIA5String0;
        this.tag = v;
        switch(v) {
            case 4: {
                dERIA5String0 = new X500Name(s);
                this.obj = dERIA5String0;
                return;
            }
            case 1: 
            case 2: 
            case 6: {
                dERIA5String0 = new DERIA5String(s);
                this.obj = dERIA5String0;
                return;
            }
            case 7: {
                byte[] arr_b = this.toGeneralNameEncoding(s);
                if(arr_b != null) {
                    this.obj = new DEROctetString(arr_b);
                    return;
                }
                throw new IllegalArgumentException("IP Address is invalid");
            }
            case 8: {
                dERIA5String0 = new ASN1ObjectIdentifier(s);
                this.obj = dERIA5String0;
                return;
            }
            default: {
                throw new IllegalArgumentException("can\'t process String for tag: " + v);
            }
        }
    }

    public GeneralName(int v, ASN1Encodable aSN1Encodable0) {
        this.obj = aSN1Encodable0;
        this.tag = v;
    }

    public GeneralName(X500Name x500Name0) {
    }

    public GeneralName(X509Name x509Name0) {
    }

    private void copyInts(int[] arr_v, byte[] arr_b, int v) {
    }

    public static GeneralName getInstance(Object object0) {
    }

    public static GeneralName getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public ASN1Encodable getName() {
    }

    public int getTagNo() {
        return this.tag;
    }

    private void parseIPv4(String s, byte[] arr_b, int v) {
    }

    private void parseIPv4Mask(String s, byte[] arr_b, int v) {
    }

    private int[] parseIPv6(String s) {
        StringTokenizer stringTokenizer0 = new StringTokenizer(s, ":", true);
        int[] arr_v = new int[8];
        if(s.charAt(0) == 58 && s.charAt(1) == 58) {
            stringTokenizer0.nextToken();
        }
        int v = 0;
        int v1 = -1;
        while(stringTokenizer0.hasMoreTokens()) {
            String s1 = stringTokenizer0.nextToken();
            if(s1.equals(":")) {
                arr_v[v] = 0;
                v1 = v;
                ++v;
                continue;
            }
            if(s1.indexOf(46) < 0) {
                arr_v[v] = Integer.parseInt(s1, 16);
                if(stringTokenizer0.hasMoreTokens()) {
                    stringTokenizer0.nextToken();
                }
                ++v;
                continue;
            }
            StringTokenizer stringTokenizer1 = new StringTokenizer(s1, ".");
            int v2 = v + 1;
            arr_v[v] = Integer.parseInt(stringTokenizer1.nextToken()) << 8 | Integer.parseInt(stringTokenizer1.nextToken());
            v = v2 + 1;
            int v3 = Integer.parseInt(stringTokenizer1.nextToken()) << 8;
            arr_v[v2] = Integer.parseInt(stringTokenizer1.nextToken()) | v3;
        }
        if(v != 8) {
            int v4 = v - v1;
            System.arraycopy(arr_v, v1, arr_v, 8 - v4, v4);
            while(v1 != 8 - v4) {
                arr_v[v1] = 0;
                ++v1;
            }
        }
        return arr_v;
    }

    private int[] parseMask(String s) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        return this.tag == 4 ? new DERTaggedObject(true, 4, this.obj) : new DERTaggedObject(false, this.tag, this.obj);
    }

    private byte[] toGeneralNameEncoding(String s) {
    }

    @Override
    public String toString() {
    }
}

