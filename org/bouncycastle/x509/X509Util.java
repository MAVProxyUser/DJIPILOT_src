package org.bouncycastle.x509;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.Signature;
import java.security.SignatureException;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import org.bouncycastle.asn1.ASN1Encodable;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.pkcs.RSASSAPSSparams;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.jce.X509Principal;
import org.bouncycastle.util.Strings;

class X509Util {
    static class Implementation {
        Object engine;
        Provider provider;

        Implementation(Object object0, Provider provider0) {
        }

        Object getEngine() {
        }

        Provider getProvider() {
        }
    }

    private static Hashtable algorithms;
    private static Set noParams;
    private static Hashtable params;

    static {
    }

    static byte[] calculateSignature(ASN1ObjectIdentifier aSN1ObjectIdentifier0, String s, String s1, PrivateKey privateKey0, SecureRandom secureRandom0, ASN1Encodable aSN1Encodable0) throws IOException, NoSuchProviderException, NoSuchAlgorithmException, InvalidKeyException, SignatureException {
    }

    static byte[] calculateSignature(ASN1ObjectIdentifier aSN1ObjectIdentifier0, String s, PrivateKey privateKey0, SecureRandom secureRandom0, ASN1Encodable aSN1Encodable0) throws IOException, NoSuchAlgorithmException, InvalidKeyException, SignatureException {
    }

    static X509Principal convertPrincipal(X500Principal x500Principal0) {
    }

    private static RSASSAPSSparams creatPSSParams(AlgorithmIdentifier algorithmIdentifier0, int v) {
    }

    static Iterator getAlgNames() {
    }

    static ASN1ObjectIdentifier getAlgorithmOID(String s) {
    }

    static Implementation getImplementation(String s, String s1) throws NoSuchAlgorithmException {
    }

    static Implementation getImplementation(String s, String s1, Provider provider0) throws NoSuchAlgorithmException {
        String s2;
        for(s2 = Strings.toUpperCase(s1); true; s2 = s3) {
            String s3 = provider0.getProperty("Alg.Alias." + s + "." + s2);
            if(s3 == null) {
                break;
            }
        }
        String s4 = provider0.getProperty(s + "." + s2);
        if(s4 != null) {
            try {
                ClassLoader classLoader0 = provider0.getClass().getClassLoader();
                return new Implementation((classLoader0 == null ? Class.forName(s4) : classLoader0.loadClass(s4)).newInstance(), provider0);
            }
            catch(ClassNotFoundException unused_ex) {
                throw new IllegalStateException("algorithm " + s2 + " in provider " + provider0.getName() + " but no class \"" + s4 + "\" found!");
            }
            catch(Exception unused_ex) {
                throw new IllegalStateException("algorithm " + s2 + " in provider " + provider0.getName() + " but class \"" + s4 + "\" inaccessible!");
            }
        }
        throw new NoSuchAlgorithmException("cannot find implementation " + s2 + " for provider " + provider0.getName());
    }

    static Provider getProvider(String s) throws NoSuchProviderException {
    }

    static AlgorithmIdentifier getSigAlgID(ASN1ObjectIdentifier aSN1ObjectIdentifier0, String s) {
    }

    static Signature getSignatureInstance(String s) throws NoSuchAlgorithmException {
    }

    static Signature getSignatureInstance(String s, String s1) throws NoSuchProviderException, NoSuchAlgorithmException {
    }
}

