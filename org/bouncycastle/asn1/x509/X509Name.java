package org.bouncycastle.asn1.x509;

import java.util.Hashtable;
import java.util.Vector;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1EncodableVector;
import org.bouncycastle.asn1.ASN1Object;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.ASN1String;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.DERSet;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.util.Strings;

public class X509Name extends ASN1Object {
    public static final ASN1ObjectIdentifier BUSINESS_CATEGORY;
    public static final ASN1ObjectIdentifier C;
    public static final ASN1ObjectIdentifier CN;
    public static final ASN1ObjectIdentifier COUNTRY_OF_CITIZENSHIP;
    public static final ASN1ObjectIdentifier COUNTRY_OF_RESIDENCE;
    public static final ASN1ObjectIdentifier DATE_OF_BIRTH;
    public static final ASN1ObjectIdentifier DC;
    public static final ASN1ObjectIdentifier DMD_NAME;
    public static final ASN1ObjectIdentifier DN_QUALIFIER;
    public static final Hashtable DefaultLookUp;
    public static boolean DefaultReverse;
    public static final Hashtable DefaultSymbols;
    public static final ASN1ObjectIdentifier E;
    public static final ASN1ObjectIdentifier EmailAddress;
    private static final Boolean FALSE;
    public static final ASN1ObjectIdentifier GENDER;
    public static final ASN1ObjectIdentifier GENERATION;
    public static final ASN1ObjectIdentifier GIVENNAME;
    public static final ASN1ObjectIdentifier INITIALS;
    public static final ASN1ObjectIdentifier L;
    public static final ASN1ObjectIdentifier NAME;
    public static final ASN1ObjectIdentifier NAME_AT_BIRTH;
    public static final ASN1ObjectIdentifier O;
    public static final Hashtable OIDLookUp;
    public static final ASN1ObjectIdentifier OU;
    public static final ASN1ObjectIdentifier PLACE_OF_BIRTH;
    public static final ASN1ObjectIdentifier POSTAL_ADDRESS;
    public static final ASN1ObjectIdentifier POSTAL_CODE;
    public static final ASN1ObjectIdentifier PSEUDONYM;
    public static final Hashtable RFC1779Symbols;
    public static final Hashtable RFC2253Symbols;
    public static final ASN1ObjectIdentifier SERIALNUMBER;
    public static final ASN1ObjectIdentifier SN;
    public static final ASN1ObjectIdentifier ST;
    public static final ASN1ObjectIdentifier STREET;
    public static final ASN1ObjectIdentifier SURNAME;
    public static final Hashtable SymbolLookUp;
    public static final ASN1ObjectIdentifier T;
    public static final ASN1ObjectIdentifier TELEPHONE_NUMBER;
    private static final Boolean TRUE;
    public static final ASN1ObjectIdentifier UID;
    public static final ASN1ObjectIdentifier UNIQUE_IDENTIFIER;
    public static final ASN1ObjectIdentifier UnstructuredAddress;
    public static final ASN1ObjectIdentifier UnstructuredName;
    private Vector added;
    private X509NameEntryConverter converter;
    private int hashCodeValue;
    private boolean isHashCodeCalculated;
    private Vector ordering;
    private ASN1Sequence seq;
    private Vector values;

    static {
        X509Name.C = new ASN1ObjectIdentifier("2.5.4.6");
        X509Name.O = new ASN1ObjectIdentifier("2.5.4.10");
        X509Name.OU = new ASN1ObjectIdentifier("2.5.4.11");
        X509Name.T = new ASN1ObjectIdentifier("2.5.4.12");
        X509Name.CN = new ASN1ObjectIdentifier("2.5.4.3");
        X509Name.SN = new ASN1ObjectIdentifier("2.5.4.5");
        X509Name.STREET = new ASN1ObjectIdentifier("2.5.4.9");
        X509Name.SERIALNUMBER = X509Name.SN;
        X509Name.L = new ASN1ObjectIdentifier("2.5.4.7");
        X509Name.ST = new ASN1ObjectIdentifier("2.5.4.8");
        X509Name.SURNAME = new ASN1ObjectIdentifier("2.5.4.4");
        X509Name.GIVENNAME = new ASN1ObjectIdentifier("2.5.4.42");
        X509Name.INITIALS = new ASN1ObjectIdentifier("2.5.4.43");
        X509Name.GENERATION = new ASN1ObjectIdentifier("2.5.4.44");
        X509Name.UNIQUE_IDENTIFIER = new ASN1ObjectIdentifier("2.5.4.45");
        X509Name.BUSINESS_CATEGORY = new ASN1ObjectIdentifier("2.5.4.15");
        X509Name.POSTAL_CODE = new ASN1ObjectIdentifier("2.5.4.17");
        X509Name.DN_QUALIFIER = new ASN1ObjectIdentifier("2.5.4.46");
        X509Name.PSEUDONYM = new ASN1ObjectIdentifier("2.5.4.65");
        X509Name.DATE_OF_BIRTH = new ASN1ObjectIdentifier("1.3.6.1.5.5.7.9.1");
        X509Name.PLACE_OF_BIRTH = new ASN1ObjectIdentifier("1.3.6.1.5.5.7.9.2");
        X509Name.GENDER = new ASN1ObjectIdentifier("1.3.6.1.5.5.7.9.3");
        X509Name.COUNTRY_OF_CITIZENSHIP = new ASN1ObjectIdentifier("1.3.6.1.5.5.7.9.4");
        X509Name.COUNTRY_OF_RESIDENCE = new ASN1ObjectIdentifier("1.3.6.1.5.5.7.9.5");
        X509Name.NAME_AT_BIRTH = new ASN1ObjectIdentifier("1.3.36.8.3.14");
        X509Name.POSTAL_ADDRESS = new ASN1ObjectIdentifier("2.5.4.16");
        X509Name.DMD_NAME = new ASN1ObjectIdentifier("2.5.4.54");
        X509Name.TELEPHONE_NUMBER = X509ObjectIdentifiers.id_at_telephoneNumber;
        X509Name.NAME = X509ObjectIdentifiers.id_at_name;
        X509Name.EmailAddress = PKCSObjectIdentifiers.pkcs_9_at_emailAddress;
        X509Name.UnstructuredName = PKCSObjectIdentifiers.pkcs_9_at_unstructuredName;
        X509Name.UnstructuredAddress = PKCSObjectIdentifiers.pkcs_9_at_unstructuredAddress;
        X509Name.E = X509Name.EmailAddress;
        X509Name.DC = new ASN1ObjectIdentifier("0.9.2342.19200300.100.1.25");
        X509Name.UID = new ASN1ObjectIdentifier("0.9.2342.19200300.100.1.1");
        X509Name.DefaultReverse = false;
        X509Name.DefaultSymbols = new Hashtable();
        X509Name.RFC2253Symbols = new Hashtable();
        X509Name.RFC1779Symbols = new Hashtable();
        X509Name.DefaultLookUp = new Hashtable();
        X509Name.OIDLookUp = X509Name.DefaultSymbols;
        X509Name.SymbolLookUp = X509Name.DefaultLookUp;
        X509Name.TRUE = new Boolean(true);
        X509Name.FALSE = new Boolean(false);
        X509Name.DefaultSymbols.put(X509Name.C, "C");
        X509Name.DefaultSymbols.put(X509Name.O, "O");
        X509Name.DefaultSymbols.put(X509Name.T, "T");
        X509Name.DefaultSymbols.put(X509Name.OU, "OU");
        X509Name.DefaultSymbols.put(X509Name.CN, "CN");
        X509Name.DefaultSymbols.put(X509Name.L, "L");
        X509Name.DefaultSymbols.put(X509Name.ST, "ST");
        X509Name.DefaultSymbols.put(X509Name.SN, "SERIALNUMBER");
        X509Name.DefaultSymbols.put(X509Name.EmailAddress, "E");
        X509Name.DefaultSymbols.put(X509Name.DC, "DC");
        X509Name.DefaultSymbols.put(X509Name.UID, "UID");
        X509Name.DefaultSymbols.put(X509Name.STREET, "STREET");
        X509Name.DefaultSymbols.put(X509Name.SURNAME, "SURNAME");
        X509Name.DefaultSymbols.put(X509Name.GIVENNAME, "GIVENNAME");
        X509Name.DefaultSymbols.put(X509Name.INITIALS, "INITIALS");
        X509Name.DefaultSymbols.put(X509Name.GENERATION, "GENERATION");
        X509Name.DefaultSymbols.put(X509Name.UnstructuredAddress, "unstructuredAddress");
        X509Name.DefaultSymbols.put(X509Name.UnstructuredName, "unstructuredName");
        X509Name.DefaultSymbols.put(X509Name.UNIQUE_IDENTIFIER, "UniqueIdentifier");
        X509Name.DefaultSymbols.put(X509Name.DN_QUALIFIER, "DN");
        X509Name.DefaultSymbols.put(X509Name.PSEUDONYM, "Pseudonym");
        X509Name.DefaultSymbols.put(X509Name.POSTAL_ADDRESS, "PostalAddress");
        X509Name.DefaultSymbols.put(X509Name.NAME_AT_BIRTH, "NameAtBirth");
        X509Name.DefaultSymbols.put(X509Name.COUNTRY_OF_CITIZENSHIP, "CountryOfCitizenship");
        X509Name.DefaultSymbols.put(X509Name.COUNTRY_OF_RESIDENCE, "CountryOfResidence");
        X509Name.DefaultSymbols.put(X509Name.GENDER, "Gender");
        X509Name.DefaultSymbols.put(X509Name.PLACE_OF_BIRTH, "PlaceOfBirth");
        X509Name.DefaultSymbols.put(X509Name.DATE_OF_BIRTH, "DateOfBirth");
        X509Name.DefaultSymbols.put(X509Name.POSTAL_CODE, "PostalCode");
        X509Name.DefaultSymbols.put(X509Name.BUSINESS_CATEGORY, "BusinessCategory");
        X509Name.DefaultSymbols.put(X509Name.TELEPHONE_NUMBER, "TelephoneNumber");
        X509Name.DefaultSymbols.put(X509Name.NAME, "Name");
        X509Name.RFC2253Symbols.put(X509Name.C, "C");
        X509Name.RFC2253Symbols.put(X509Name.O, "O");
        X509Name.RFC2253Symbols.put(X509Name.OU, "OU");
        X509Name.RFC2253Symbols.put(X509Name.CN, "CN");
        X509Name.RFC2253Symbols.put(X509Name.L, "L");
        X509Name.RFC2253Symbols.put(X509Name.ST, "ST");
        X509Name.RFC2253Symbols.put(X509Name.STREET, "STREET");
        X509Name.RFC2253Symbols.put(X509Name.DC, "DC");
        X509Name.RFC2253Symbols.put(X509Name.UID, "UID");
        X509Name.RFC1779Symbols.put(X509Name.C, "C");
        X509Name.RFC1779Symbols.put(X509Name.O, "O");
        X509Name.RFC1779Symbols.put(X509Name.OU, "OU");
        X509Name.RFC1779Symbols.put(X509Name.CN, "CN");
        X509Name.RFC1779Symbols.put(X509Name.L, "L");
        X509Name.RFC1779Symbols.put(X509Name.ST, "ST");
        X509Name.RFC1779Symbols.put(X509Name.STREET, "STREET");
        X509Name.DefaultLookUp.put("c", X509Name.C);
        X509Name.DefaultLookUp.put("o", X509Name.O);
        X509Name.DefaultLookUp.put("t", X509Name.T);
        X509Name.DefaultLookUp.put("ou", X509Name.OU);
        X509Name.DefaultLookUp.put("cn", X509Name.CN);
        X509Name.DefaultLookUp.put("l", X509Name.L);
        X509Name.DefaultLookUp.put("st", X509Name.ST);
        X509Name.DefaultLookUp.put("sn", X509Name.SN);
        X509Name.DefaultLookUp.put("serialnumber", X509Name.SN);
        X509Name.DefaultLookUp.put("street", X509Name.STREET);
        X509Name.DefaultLookUp.put("emailaddress", X509Name.E);
        X509Name.DefaultLookUp.put("dc", X509Name.DC);
        X509Name.DefaultLookUp.put("e", X509Name.E);
        X509Name.DefaultLookUp.put("uid", X509Name.UID);
        X509Name.DefaultLookUp.put("surname", X509Name.SURNAME);
        X509Name.DefaultLookUp.put("givenname", X509Name.GIVENNAME);
        X509Name.DefaultLookUp.put("initials", X509Name.INITIALS);
        X509Name.DefaultLookUp.put("generation", X509Name.GENERATION);
        X509Name.DefaultLookUp.put("unstructuredaddress", X509Name.UnstructuredAddress);
        X509Name.DefaultLookUp.put("unstructuredname", X509Name.UnstructuredName);
        X509Name.DefaultLookUp.put("uniqueidentifier", X509Name.UNIQUE_IDENTIFIER);
        X509Name.DefaultLookUp.put("dn", X509Name.DN_QUALIFIER);
        X509Name.DefaultLookUp.put("pseudonym", X509Name.PSEUDONYM);
        X509Name.DefaultLookUp.put("postaladdress", X509Name.POSTAL_ADDRESS);
        X509Name.DefaultLookUp.put("nameofbirth", X509Name.NAME_AT_BIRTH);
        X509Name.DefaultLookUp.put("countryofcitizenship", X509Name.COUNTRY_OF_CITIZENSHIP);
        X509Name.DefaultLookUp.put("countryofresidence", X509Name.COUNTRY_OF_RESIDENCE);
        X509Name.DefaultLookUp.put("gender", X509Name.GENDER);
        X509Name.DefaultLookUp.put("placeofbirth", X509Name.PLACE_OF_BIRTH);
        X509Name.DefaultLookUp.put("dateofbirth", X509Name.DATE_OF_BIRTH);
        X509Name.DefaultLookUp.put("postalcode", X509Name.POSTAL_CODE);
        X509Name.DefaultLookUp.put("businesscategory", X509Name.BUSINESS_CATEGORY);
        X509Name.DefaultLookUp.put("telephonenumber", X509Name.TELEPHONE_NUMBER);
        X509Name.DefaultLookUp.put("name", X509Name.NAME);
    }

    protected X509Name() {
        this.converter = null;
        this.ordering = new Vector();
        this.values = new Vector();
        this.added = new Vector();
    }

    public X509Name(String s) {
    }

    public X509Name(String s, X509NameEntryConverter x509NameEntryConverter0) {
    }

    public X509Name(Hashtable hashtable0) {
    }

    public X509Name(Vector vector0, Hashtable hashtable0) {
    }

    public X509Name(Vector vector0, Hashtable hashtable0, X509NameEntryConverter x509NameEntryConverter0) {
    }

    public X509Name(Vector vector0, Vector vector1) {
    }

    public X509Name(Vector vector0, Vector vector1, X509NameEntryConverter x509NameEntryConverter0) {
        this.converter = null;
        this.ordering = new Vector();
        this.values = new Vector();
        this.added = new Vector();
        this.converter = x509NameEntryConverter0;
        if(vector0.size() == vector1.size()) {
            for(int v = 0; v < vector0.size(); ++v) {
                this.ordering.addElement(vector0.elementAt(v));
                this.values.addElement(vector1.elementAt(v));
                this.added.addElement(X509Name.FALSE);
            }
            return;
        }
        throw new IllegalArgumentException("oids vector must be same length as values.");
    }

    public X509Name(ASN1Sequence aSN1Sequence0) {
    }

    public X509Name(boolean z, String s) {
        this(z, X509Name.DefaultLookUp, s);
    }

    public X509Name(boolean z, String s, X509NameEntryConverter x509NameEntryConverter0) {
    }

    public X509Name(boolean z, Hashtable hashtable0, String s) {
    }

    public X509Name(boolean z, Hashtable hashtable0, String s, X509NameEntryConverter x509NameEntryConverter0) {
    }

    private void addEntry(Hashtable hashtable0, String s, Boolean boolean0) {
    }

    private void appendValue(StringBuffer stringBuffer0, Hashtable hashtable0, ASN1ObjectIdentifier aSN1ObjectIdentifier0, String s) {
    }

    private String bytesToString(byte[] arr_b) {
    }

    private String canonicalize(String s) {
        String s1 = Strings.toLowerCase(s.trim());
        if(s1.length() > 0 && s1.charAt(0) == 35) {
            ASN1Primitive aSN1Primitive0 = this.decodeObject(s1);
            return (aSN1Primitive0 instanceof ASN1String) ? Strings.toLowerCase(((ASN1String)aSN1Primitive0).getString().trim()) : s1;
        }
        return s1;
    }

    private ASN1ObjectIdentifier decodeOID(String s, Hashtable hashtable0) {
    }

    private ASN1Primitive decodeObject(String s) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public boolean equals(Object object0) {
        int v5;
        int v3;
        int v2;
        if(object0 == this) {
            return true;
        }
        if(!(object0 instanceof X509Name) && !(object0 instanceof ASN1Sequence)) {
            return false;
        }
        ASN1Primitive aSN1Primitive0 = ((ASN1Encodable)object0).toASN1Primitive();
        if(this.toASN1Primitive().equals(aSN1Primitive0)) {
            return true;
        }
        try {
            X509Name x509Name0 = X509Name.getInstance(object0);
        }
        catch(IllegalArgumentException unused_ex) {
            return false;
        }
        int v = this.ordering.size();
        if(v != x509Name0.ordering.size()) {
            return false;
        }
        boolean[] arr_z = new boolean[v];
        int v1 = -1;
        if(this.ordering.elementAt(0).equals(x509Name0.ordering.elementAt(0))) {
            v1 = v;
            v2 = 0;
            v3 = 1;
        }
        else {
            v2 = v - 1;
            v3 = -1;
        }
        while(v2 != v1) {
            ASN1ObjectIdentifier aSN1ObjectIdentifier0 = (ASN1ObjectIdentifier)this.ordering.elementAt(v2);
            String s = (String)this.values.elementAt(v2);
            int v4 = 0;
            while(v4 < v) {
                if(!arr_z[v4] && (aSN1ObjectIdentifier0.equals(((ASN1ObjectIdentifier)x509Name0.ordering.elementAt(v4)))) && (this.equivalentStrings(s, ((String)x509Name0.values.elementAt(v4))))) {
                    arr_z[v4] = true;
                    v5 = 1;
                    goto label_34;
                }
                ++v4;
            }
            v5 = 0;
        label_34:
            if(v5 == 0) {
                return false;
            }
            v2 += v3;
        }
        return true;
    }

    public boolean equals(Object object0, boolean z) {
        if(!z) {
            return this.equals(object0);
        }
        if(object0 == this) {
            return true;
        }
        if(!(object0 instanceof X509Name) && !(object0 instanceof ASN1Sequence)) {
            return false;
        }
        ASN1Primitive aSN1Primitive0 = ((ASN1Encodable)object0).toASN1Primitive();
        if(this.toASN1Primitive().equals(aSN1Primitive0)) {
            return true;
        }
        try {
            X509Name x509Name0 = X509Name.getInstance(object0);
        }
        catch(IllegalArgumentException unused_ex) {
            return false;
        }
        int v = this.ordering.size();
        if(v != x509Name0.ordering.size()) {
            return false;
        }
        int v1 = 0;
        while(v1 < v) {
            if(((ASN1ObjectIdentifier)this.ordering.elementAt(v1)).equals(((ASN1ObjectIdentifier)x509Name0.ordering.elementAt(v1)))) {
                if(!this.equivalentStrings(((String)this.values.elementAt(v1)), ((String)x509Name0.values.elementAt(v1)))) {
                    return false;
                }
                ++v1;
                continue;
            }
            return false;
        }
        return true;
    }

    private boolean equivalentStrings(String s, String s1) {
    }

    public static X509Name getInstance(Object object0) {
    }

    public static X509Name getInstance(ASN1TaggedObject aSN1TaggedObject0, boolean z) {
    }

    public Vector getOIDs() {
    }

    public Vector getValues() {
    }

    public Vector getValues(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
        Vector vector0 = new Vector();
        for(int v = 0; v != this.values.size(); ++v) {
            if(this.ordering.elementAt(v).equals(aSN1ObjectIdentifier0)) {
                String s = (String)this.values.elementAt(v);
                if(s.length() > 2 && s.charAt(0) == 92 && s.charAt(1) == 35) {
                    s = s.substring(1);
                }
                vector0.addElement(s);
            }
        }
        return vector0;
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public int hashCode() {
    }

    private String stripInternalSpaces(String s) {
    }

    @Override  // org.bouncycastle.asn1.ASN1Object
    public ASN1Primitive toASN1Primitive() {
        DERSequence dERSequence0;
        if(this.seq == null) {
            ASN1EncodableVector aSN1EncodableVector0 = new ASN1EncodableVector();
            ASN1EncodableVector aSN1EncodableVector1 = new ASN1EncodableVector();
            int v = 0;
            for(ASN1ObjectIdentifier aSN1ObjectIdentifier0 = null; v != this.ordering.size(); aSN1ObjectIdentifier0 = aSN1ObjectIdentifier1) {
                ASN1EncodableVector aSN1EncodableVector2 = new ASN1EncodableVector();
                ASN1ObjectIdentifier aSN1ObjectIdentifier1 = (ASN1ObjectIdentifier)this.ordering.elementAt(v);
                aSN1EncodableVector2.add(aSN1ObjectIdentifier1);
                String s = (String)this.values.elementAt(v);
                aSN1EncodableVector2.add(this.converter.getConvertedValue(aSN1ObjectIdentifier1, s));
                if(aSN1ObjectIdentifier0 != null && !((Boolean)this.added.elementAt(v)).booleanValue()) {
                    aSN1EncodableVector0.add(new DERSet(aSN1EncodableVector1));
                    aSN1EncodableVector1 = new ASN1EncodableVector();
                }
                dERSequence0 = new DERSequence(aSN1EncodableVector2);
                aSN1EncodableVector1.add(dERSequence0);
                ++v;
            }
            aSN1EncodableVector0.add(new DERSet(aSN1EncodableVector1));
            this.seq = new DERSequence(aSN1EncodableVector0);
        }
        return this.seq;
    }

    @Override
    public String toString() {
    }

    public String toString(boolean z, Hashtable hashtable0) {
    }

    private String unescape(String s) {
    }
}

