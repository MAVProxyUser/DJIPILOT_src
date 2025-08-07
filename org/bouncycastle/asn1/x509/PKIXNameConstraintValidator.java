package org.bouncycastle.asn1.x509;

import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Set;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.DERIA5String;
import org.bouncycastle.asn1.x500.X500Name;
import org.bouncycastle.util.Integers;

public class PKIXNameConstraintValidator implements NameConstraintValidator {
    private Set excludedSubtreesDN;
    private Set excludedSubtreesDNS;
    private Set excludedSubtreesEmail;
    private Set excludedSubtreesIP;
    private Set excludedSubtreesURI;
    private Set permittedSubtreesDN;
    private Set permittedSubtreesDNS;
    private Set permittedSubtreesEmail;
    private Set permittedSubtreesIP;
    private Set permittedSubtreesURI;

    public PKIXNameConstraintValidator() {
        this.excludedSubtreesDN = new HashSet();
        this.excludedSubtreesDNS = new HashSet();
        this.excludedSubtreesEmail = new HashSet();
        this.excludedSubtreesURI = new HashSet();
        this.excludedSubtreesIP = new HashSet();
    }

    @Override  // org.bouncycastle.asn1.x509.NameConstraintValidator
    public void addExcludedSubtree(GeneralSubtree generalSubtree0) {
    }

    @Override  // org.bouncycastle.asn1.x509.NameConstraintValidator
    public void checkExcluded(GeneralName generalName0) throws NameConstraintValidatorException {
        switch(generalName0.getTagNo()) {
            case 1: {
                this.checkExcludedEmail(this.excludedSubtreesEmail, this.extractNameAsString(generalName0));
                return;
            }
            case 2: {
                this.checkExcludedDNS(this.excludedSubtreesDNS, DERIA5String.getInstance(generalName0.getName()).getString());
                return;
            }
            case 4: {
                this.checkExcludedDN(X500Name.getInstance(generalName0.getName()));
                return;
            }
            case 6: {
                this.checkExcludedURI(this.excludedSubtreesURI, DERIA5String.getInstance(generalName0.getName()).getString());
                return;
            }
            case 7: {
                this.checkExcludedIP(this.excludedSubtreesIP, ASN1OctetString.getInstance(generalName0.getName()).getOctets());
                return;
            }
            default: {
                return;
            }
        }
    }

    private void checkExcludedDN(Set set0, ASN1Sequence aSN1Sequence0) throws NameConstraintValidatorException {
    }

    private void checkExcludedDN(X500Name x500Name0) throws NameConstraintValidatorException {
        this.checkExcludedDN(this.excludedSubtreesDN, ASN1Sequence.getInstance(x500Name0));
    }

    private void checkExcludedDNS(Set set0, String s) throws NameConstraintValidatorException {
    }

    private void checkExcludedEmail(Set set0, String s) throws NameConstraintValidatorException {
        if(set0.isEmpty()) {
            return;
        }
        for(Object object0: set0) {
            if(!this.emailIsConstrained(s, ((String)object0))) {
                continue;
            }
            throw new NameConstraintValidatorException("Email address is from an excluded subtree.");
        }
    }

    private void checkExcludedIP(Set set0, byte[] arr_b) throws NameConstraintValidatorException {
    }

    private void checkExcludedURI(Set set0, String s) throws NameConstraintValidatorException {
    }

    @Override  // org.bouncycastle.asn1.x509.NameConstraintValidator
    public void checkPermitted(GeneralName generalName0) throws NameConstraintValidatorException {
    }

    private void checkPermittedDN(Set set0, ASN1Sequence aSN1Sequence0) throws NameConstraintValidatorException {
        if(set0 == null) {
            return;
        }
        if((set0.isEmpty()) && aSN1Sequence0.size() == 0) {
            return;
        }
        for(Object object0: set0) {
            if(!PKIXNameConstraintValidator.withinDNSubtree(aSN1Sequence0, ((ASN1Sequence)object0))) {
                continue;
            }
            return;
        }
        throw new NameConstraintValidatorException("Subject distinguished name is not from a permitted subtree");
    }

    private void checkPermittedDN(X500Name x500Name0) throws NameConstraintValidatorException {
    }

    private void checkPermittedDNS(Set set0, String s) throws NameConstraintValidatorException {
        if(set0 == null) {
            return;
        }
        for(Object object0: set0) {
            if(!this.withinDomain(s, ((String)object0)) && !s.equalsIgnoreCase(((String)object0))) {
                continue;
            }
            return;
        }
        if(s.length() == 0 && set0.size() == 0) {
            return;
        }
        throw new NameConstraintValidatorException("DNS is not from a permitted subtree.");
    }

    private void checkPermittedEmail(Set set0, String s) throws NameConstraintValidatorException {
    }

    private void checkPermittedIP(Set set0, byte[] arr_b) throws NameConstraintValidatorException {
    }

    private void checkPermittedURI(Set set0, String s) throws NameConstraintValidatorException {
    }

    private boolean collectionsAreEqual(Collection collection0, Collection collection1) {
        int v;
        if(collection0 == collection1) {
            return true;
        }
        if(collection0 != null && collection1 != null) {
            if(collection0.size() != collection1.size()) {
                return false;
            }
            for(Object object0: collection0) {
                for(Object object1: collection1) {
                    if(!this.equals(object0, object1)) {
                        continue;
                    }
                    v = 1;
                    goto label_15;
                }
                v = 0;
            label_15:
                if(v != 0) {
                    continue;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    private static int compareTo(byte[] arr_b, byte[] arr_b1) {
    }

    private boolean emailIsConstrained(String s, String s1) {
    }

    private boolean equals(Object object0, Object object1) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    private static String extractHostFromURL(String s) {
    }

    private byte[][] extractIPsAndSubnetMasks(byte[] arr_b, byte[] arr_b1) {
    }

    private String extractNameAsString(GeneralName generalName0) {
    }

    @Override
    public int hashCode() {
    }

    private int hashCollection(Collection collection0) {
    }

    private Set intersectDN(Set set0, Set set1) {
    }

    private Set intersectDNS(Set set0, Set set1) {
        Set set2 = new HashSet();
        Iterator iterator0 = set1.iterator();
    label_2:
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            String s = this.extractNameAsString(((GeneralSubtree)object0).getBase());
            if(set0 == null) {
                if(s == null) {
                    continue;
                }
                set2.add(s);
                continue;
            }
            Iterator iterator1 = set0.iterator();
            while(true) {
            label_10:
                if(!iterator1.hasNext()) {
                    continue label_2;
                }
                Object object1 = iterator1.next();
                String s1 = (String)object1;
                if(this.withinDomain(s1, s)) {
                    set2.add(s1);
                    goto label_10;
                }
                if(!this.withinDomain(s, s1)) {
                    goto label_10;
                }
                set2.add(s);
            }
        }
        return set2;
    }

    private Set intersectEmail(Set set0, Set set1) {
    }

    private void intersectEmail(String s, String s1, Set set0) {
    }

    @Override  // org.bouncycastle.asn1.x509.NameConstraintValidator
    public void intersectEmptyPermittedSubtree(int v) {
        switch(v) {
            case 1: {
                this.permittedSubtreesEmail = new HashSet();
                return;
            }
            case 2: {
                this.permittedSubtreesDNS = new HashSet();
                return;
            }
            case 4: {
                this.permittedSubtreesDN = new HashSet();
                return;
            }
            case 6: {
                this.permittedSubtreesURI = new HashSet();
                return;
            }
            case 7: {
                this.permittedSubtreesIP = new HashSet();
                return;
            }
            default: {
                return;
            }
        }
    }

    private Set intersectIP(Set set0, Set set1) {
    }

    private Set intersectIPRange(byte[] arr_b, byte[] arr_b1) {
    }

    @Override  // org.bouncycastle.asn1.x509.NameConstraintValidator
    public void intersectPermittedSubtree(GeneralSubtree generalSubtree0) {
    }

    @Override  // org.bouncycastle.asn1.x509.NameConstraintValidator
    public void intersectPermittedSubtree(GeneralSubtree[] arr_generalSubtree) {
        HashMap hashMap0 = new HashMap();
        for(int v = 0; v != arr_generalSubtree.length; ++v) {
            GeneralSubtree generalSubtree0 = arr_generalSubtree[v];
            Integer integer0 = Integers.valueOf(generalSubtree0.getBase().getTagNo());
            if(hashMap0.get(integer0) == null) {
                hashMap0.put(integer0, new HashSet());
            }
            ((Set)hashMap0.get(integer0)).add(generalSubtree0);
        }
        for(Object object0: hashMap0.entrySet()) {
            Map.Entry map$Entry0 = (Map.Entry)object0;
            switch(((int)(((Integer)map$Entry0.getKey())))) {
                case 1: {
                    this.permittedSubtreesEmail = this.intersectEmail(this.permittedSubtreesEmail, ((Set)map$Entry0.getValue()));
                    continue;
                }
                case 2: {
                    this.permittedSubtreesDNS = this.intersectDNS(this.permittedSubtreesDNS, ((Set)map$Entry0.getValue()));
                    continue;
                }
                case 4: {
                    this.permittedSubtreesDN = this.intersectDN(this.permittedSubtreesDN, ((Set)map$Entry0.getValue()));
                    continue;
                }
                case 6: {
                    this.permittedSubtreesURI = this.intersectURI(this.permittedSubtreesURI, ((Set)map$Entry0.getValue()));
                    continue;
                }
                case 7: {
                    goto label_24;
                }
            }
            continue;
        label_24:
            this.permittedSubtreesIP = this.intersectIP(this.permittedSubtreesIP, ((Set)map$Entry0.getValue()));
        }
    }

    private Set intersectURI(Set set0, Set set1) {
    }

    private void intersectURI(String s, String s1, Set set0) {
        if(s.indexOf(0x40) != -1) {
            String s2 = s.substring(s.indexOf(0x40) + 1);
            if(s1.indexOf(0x40) != -1) {
                if(s.equalsIgnoreCase(s1)) {
                    set0.add(s);
                    return;
                }
            }
            else if(s1.startsWith(".")) {
                if(this.withinDomain(s2, s1)) {
                    set0.add(s);
                    return;
                }
            }
            else if(s2.equalsIgnoreCase(s1)) {
                set0.add(s);
                return;
            }
        }
        else if(s.startsWith(".")) {
            if(s1.indexOf(0x40) != -1) {
                if(!this.withinDomain(s1.substring(s.indexOf(0x40) + 1), s)) {
                    return;
                }
                set0.add(s1);
                return;
            }
            if(s1.startsWith(".")) {
                if(!this.withinDomain(s, s1) && !s.equalsIgnoreCase(s1)) {
                    if(!this.withinDomain(s1, s)) {
                        return;
                    }
                    set0.add(s1);
                    return;
                }
                set0.add(s);
                return;
            }
            if(!this.withinDomain(s1, s)) {
                return;
            }
            set0.add(s1);
            return;
        }
        else {
            if(s1.indexOf(0x40) != -1) {
                if(!s1.substring(s1.indexOf(0x40) + 1).equalsIgnoreCase(s)) {
                    return;
                }
                set0.add(s1);
                return;
            }
            if(s1.startsWith(".")) {
                if(this.withinDomain(s, s1)) {
                    set0.add(s);
                    return;
                }
            }
            else if(s.equalsIgnoreCase(s1)) {
                set0.add(s);
            }
        }
    }

    private byte[] ipWithSubnetMask(byte[] arr_b, byte[] arr_b1) {
    }

    private boolean isIPConstrained(byte[] arr_b, byte[] arr_b1) {
    }

    private boolean isUriConstrained(String s, String s1) {
    }

    private static byte[] max(byte[] arr_b, byte[] arr_b1) {
    }

    private static byte[] min(byte[] arr_b, byte[] arr_b1) {
    }

    private byte[][] minMaxIPs(byte[] arr_b, byte[] arr_b1, byte[] arr_b2, byte[] arr_b3) {
    }

    private static byte[] or(byte[] arr_b, byte[] arr_b1) {
    }

    private String stringifyIP(byte[] arr_b) {
    }

    private String stringifyIPCollection(Set set0) {
    }

    @Override
    public String toString() {
    }

    private Set unionDN(Set set0, ASN1Sequence aSN1Sequence0) {
    }

    private Set unionDNS(Set set0, String s) {
    }

    private Set unionEmail(Set set0, String s) {
    }

    private void unionEmail(String s, String s1, Set set0) {
    }

    private Set unionIP(Set set0, byte[] arr_b) {
        if(set0.isEmpty()) {
            if(arr_b == null) {
                return set0;
            }
            set0.add(arr_b);
            return set0;
        }
        Set set1 = new HashSet();
        for(Object object0: set0) {
            set1.addAll(this.unionIPRange(((byte[])object0), arr_b));
        }
        return set1;
    }

    private Set unionIPRange(byte[] arr_b, byte[] arr_b1) {
    }

    private Set unionURI(Set set0, String s) {
    }

    private void unionURI(String s, String s1, Set set0) {
    }

    private static boolean withinDNSubtree(ASN1Sequence aSN1Sequence0, ASN1Sequence aSN1Sequence1) {
    }

    private boolean withinDomain(String s, String s1) {
    }
}

