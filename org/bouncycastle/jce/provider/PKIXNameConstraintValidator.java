package org.bouncycastle.jce.provider;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.bouncycastle.asn1.ASN1Sequence;
import org.bouncycastle.asn1.x509.GeneralName;
import org.bouncycastle.asn1.x509.GeneralSubtree;

public class PKIXNameConstraintValidator {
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

    public void addExcludedSubtree(GeneralSubtree generalSubtree0) {
    }

    public void checkExcluded(GeneralName generalName0) throws PKIXNameConstraintValidatorException {
    }

    private void checkExcludedDN(Set set0, ASN1Sequence aSN1Sequence0) throws PKIXNameConstraintValidatorException {
    }

    public void checkExcludedDN(ASN1Sequence aSN1Sequence0) throws PKIXNameConstraintValidatorException {
    }

    private void checkExcludedDNS(Set set0, String s) throws PKIXNameConstraintValidatorException {
    }

    private void checkExcludedEmail(Set set0, String s) throws PKIXNameConstraintValidatorException {
        if(set0.isEmpty()) {
            return;
        }
        for(Object object0: set0) {
            if(!this.emailIsConstrained(s, ((String)object0))) {
                continue;
            }
            throw new PKIXNameConstraintValidatorException("Email address is from an excluded subtree.");
        }
    }

    private void checkExcludedIP(Set set0, byte[] arr_b) throws PKIXNameConstraintValidatorException {
    }

    private void checkExcludedURI(Set set0, String s) throws PKIXNameConstraintValidatorException {
    }

    public void checkPermitted(GeneralName generalName0) throws PKIXNameConstraintValidatorException {
    }

    private void checkPermittedDN(Set set0, ASN1Sequence aSN1Sequence0) throws PKIXNameConstraintValidatorException {
    }

    public void checkPermittedDN(ASN1Sequence aSN1Sequence0) throws PKIXNameConstraintValidatorException {
    }

    private void checkPermittedDNS(Set set0, String s) throws PKIXNameConstraintValidatorException {
    }

    private void checkPermittedEmail(Set set0, String s) throws PKIXNameConstraintValidatorException {
    }

    private void checkPermittedIP(Set set0, byte[] arr_b) throws PKIXNameConstraintValidatorException {
    }

    private void checkPermittedURI(Set set0, String s) throws PKIXNameConstraintValidatorException {
    }

    private boolean collectionsAreEqual(Collection collection0, Collection collection1) {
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
    }

    private Set intersectEmail(Set set0, Set set1) {
    }

    private void intersectEmail(String s, String s1, Set set0) {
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

    public void intersectEmptyPermittedSubtree(int v) {
    }

    private Set intersectIP(Set set0, Set set1) {
    }

    private Set intersectIPRange(byte[] arr_b, byte[] arr_b1) {
        if(arr_b.length != arr_b1.length) {
            return Collections.EMPTY_SET;
        }
        byte[][] arr2_b = this.extractIPsAndSubnetMasks(arr_b, arr_b1);
        byte[] arr_b2 = arr2_b[0];
        byte[] arr_b3 = arr2_b[1];
        byte[] arr_b4 = arr2_b[2];
        byte[] arr_b5 = arr2_b[3];
        byte[][] arr2_b1 = this.minMaxIPs(arr_b2, arr_b3, arr_b4, arr_b5);
        byte[] arr_b6 = PKIXNameConstraintValidator.min(arr2_b1[1], arr2_b1[3]);
        return PKIXNameConstraintValidator.compareTo(PKIXNameConstraintValidator.max(arr2_b1[0], arr2_b1[2]), arr_b6) == 1 ? Collections.EMPTY_SET : Collections.singleton(this.ipWithSubnetMask(PKIXNameConstraintValidator.or(arr2_b1[0], arr2_b1[2]), PKIXNameConstraintValidator.or(arr_b3, arr_b5)));
    }

    public void intersectPermittedSubtree(GeneralSubtree generalSubtree0) {
    }

    public void intersectPermittedSubtree(GeneralSubtree[] arr_generalSubtree) {
    }

    private Set intersectURI(Set set0, Set set1) {
    }

    private void intersectURI(String s, String s1, Set set0) {
    }

    private byte[] ipWithSubnetMask(byte[] arr_b, byte[] arr_b1) {
    }

    private boolean isIPConstrained(byte[] arr_b, byte[] arr_b1) {
    }

    private boolean isUriConstrained(String s, String s1) {
    }

    private static byte[] max(byte[] arr_b, byte[] arr_b1) {
        for(int v = 0; v < arr_b.length; ++v) {
            if((arr_b[v] & 0xFFFF) > (0xFFFF & arr_b1[v])) {
                return arr_b;
            }
        }
        return arr_b1;
    }

    private static byte[] min(byte[] arr_b, byte[] arr_b1) {
    }

    private byte[][] minMaxIPs(byte[] arr_b, byte[] arr_b1, byte[] arr_b2, byte[] arr_b3) {
        byte[] arr_b4 = new byte[arr_b.length];
        byte[] arr_b5 = new byte[arr_b.length];
        byte[] arr_b6 = new byte[arr_b.length];
        byte[] arr_b7 = new byte[arr_b.length];
        for(int v = 0; v < arr_b.length; ++v) {
            arr_b4[v] = (byte)(arr_b[v] & arr_b1[v]);
            arr_b5[v] = (byte)(arr_b[v] & arr_b1[v] | ~arr_b1[v]);
            arr_b6[v] = (byte)(arr_b2[v] & arr_b3[v]);
            arr_b7[v] = (byte)(arr_b2[v] & arr_b3[v] | ~arr_b3[v]);
        }
        return new byte[][]{arr_b4, arr_b5, arr_b6, arr_b7};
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
        if(set0.isEmpty()) {
            if(aSN1Sequence0 == null) {
                return set0;
            }
            set0.add(aSN1Sequence0);
            return set0;
        }
        Set set1 = new HashSet();
        for(Object object0: set0) {
            ASN1Sequence aSN1Sequence1 = (ASN1Sequence)object0;
            if(PKIXNameConstraintValidator.withinDNSubtree(aSN1Sequence0, aSN1Sequence1)) {
                set1.add(aSN1Sequence1);
                continue;
            }
            if(!PKIXNameConstraintValidator.withinDNSubtree(aSN1Sequence1, aSN1Sequence0)) {
                set1.add(aSN1Sequence1);
            }
            set1.add(aSN1Sequence0);
        }
        return set1;
    }

    protected Set unionDNS(Set set0, String s) {
    }

    private Set unionEmail(Set set0, String s) {
    }

    private void unionEmail(String s, String s1, Set set0) {
        if(s.indexOf(0x40) == -1) {
            if(s.startsWith(".")) {
                if(s1.indexOf(0x40) != -1) {
                    if(this.withinDomain(s1.substring(s.indexOf(0x40) + 1), s)) {
                        set0.add(s);
                        return;
                    }
                    set0.add(s);
                    goto label_46;
                }
                if(s1.startsWith(".")) {
                    if((this.withinDomain(s, s1)) || (s.equalsIgnoreCase(s1))) {
                        goto label_46;
                    }
                    if(this.withinDomain(s1, s)) {
                        set0.add(s);
                        return;
                    }
                    set0.add(s);
                    goto label_46;
                }
                if(this.withinDomain(s1, s)) {
                    set0.add(s);
                    return;
                }
                set0.add(s);
                goto label_46;
            }
            if(s1.indexOf(0x40) != -1) {
                if(s1.substring(s.indexOf(0x40) + 1).equalsIgnoreCase(s)) {
                    set0.add(s);
                    return;
                }
                set0.add(s);
                goto label_46;
            }
            if(!s1.startsWith(".")) {
                goto label_42;
            }
            if(!this.withinDomain(s, s1)) {
                set0.add(s);
                goto label_46;
            label_42:
                if(s.equalsIgnoreCase(s1)) {
                    set0.add(s);
                    return;
                }
                set0.add(s);
            }
        }
        else {
            String s2 = s.substring(s.indexOf(0x40) + 1);
            if(s1.indexOf(0x40) != -1) {
                if(s.equalsIgnoreCase(s1)) {
                    set0.add(s);
                    return;
                }
                set0.add(s);
                goto label_46;
            }
            if(!s1.startsWith(".")) {
                if(!s2.equalsIgnoreCase(s1)) {
                    set0.add(s);
                }
            }
            else if(!this.withinDomain(s2, s1)) {
                set0.add(s);
            }
        }
    label_46:
        set0.add(s1);
    }

    private Set unionIP(Set set0, byte[] arr_b) {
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

