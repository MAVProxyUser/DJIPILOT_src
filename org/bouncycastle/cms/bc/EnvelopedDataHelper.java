package org.bouncycastle.cms.bc;

import java.security.SecureRandom;
import java.util.Map;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.DERNull;
import org.bouncycastle.asn1.DEROctetString;
import org.bouncycastle.asn1.misc.CAST5CBCParameters;
import org.bouncycastle.asn1.oiw.OIWObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.pkcs.RC2CBCParameter;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.cms.CMSAlgorithm;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.crypto.BufferedBlockCipher;
import org.bouncycastle.crypto.CipherKeyGenerator;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.ExtendedDigest;
import org.bouncycastle.crypto.Wrapper;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.operator.OperatorCreationException;
import org.bouncycastle.operator.bc.BcDigestProvider;

class EnvelopedDataHelper {
    protected static final Map BASE_CIPHER_NAMES;
    protected static final Map MAC_ALG_NAMES;
    private static final Map prfs;
    private static final short[] rc2Ekb;
    private static final short[] rc2Table;

    static {
    }

    static BufferedBlockCipher createCipher(ASN1ObjectIdentifier aSN1ObjectIdentifier0) throws CMSException {
    }

    private CipherKeyGenerator createCipherKeyGenerator(SecureRandom secureRandom0, int v) {
    }

    static Object createContentCipher(boolean z, CipherParameters cipherParameters0, AlgorithmIdentifier algorithmIdentifier0) throws CMSException {
    }

    CipherKeyGenerator createKeyGenerator(ASN1ObjectIdentifier aSN1ObjectIdentifier0, SecureRandom secureRandom0) throws CMSException {
    }

    static Wrapper createRFC3211Wrapper(ASN1ObjectIdentifier aSN1ObjectIdentifier0) throws CMSException {
    }

    private static Map createTable() {

        final class org.bouncycastle.cms.bc.EnvelopedDataHelper.1 implements BcDigestProvider {
            @Override  // org.bouncycastle.operator.bc.BcDigestProvider
            public ExtendedDigest get(AlgorithmIdentifier algorithmIdentifier0) {
            }
        }


        final class org.bouncycastle.cms.bc.EnvelopedDataHelper.2 implements BcDigestProvider {
            @Override  // org.bouncycastle.operator.bc.BcDigestProvider
            public ExtendedDigest get(AlgorithmIdentifier algorithmIdentifier0) {
            }
        }


        final class org.bouncycastle.cms.bc.EnvelopedDataHelper.3 implements BcDigestProvider {
            @Override  // org.bouncycastle.operator.bc.BcDigestProvider
            public ExtendedDigest get(AlgorithmIdentifier algorithmIdentifier0) {
            }
        }


        final class org.bouncycastle.cms.bc.EnvelopedDataHelper.4 implements BcDigestProvider {
            @Override  // org.bouncycastle.operator.bc.BcDigestProvider
            public ExtendedDigest get(AlgorithmIdentifier algorithmIdentifier0) {
            }
        }


        final class org.bouncycastle.cms.bc.EnvelopedDataHelper.5 implements BcDigestProvider {
            @Override  // org.bouncycastle.operator.bc.BcDigestProvider
            public ExtendedDigest get(AlgorithmIdentifier algorithmIdentifier0) {
            }
        }

    }

    AlgorithmIdentifier generateAlgorithmIdentifier(ASN1ObjectIdentifier aSN1ObjectIdentifier0, CipherParameters cipherParameters0, SecureRandom secureRandom0) throws CMSException {
        if(!aSN1ObjectIdentifier0.equals(CMSAlgorithm.AES128_CBC) && !aSN1ObjectIdentifier0.equals(CMSAlgorithm.AES192_CBC) && !aSN1ObjectIdentifier0.equals(CMSAlgorithm.AES256_CBC) && !aSN1ObjectIdentifier0.equals(CMSAlgorithm.CAMELLIA128_CBC) && !aSN1ObjectIdentifier0.equals(CMSAlgorithm.CAMELLIA192_CBC) && !aSN1ObjectIdentifier0.equals(CMSAlgorithm.CAMELLIA256_CBC) && !aSN1ObjectIdentifier0.equals(CMSAlgorithm.SEED_CBC)) {
            if(!aSN1ObjectIdentifier0.equals(CMSAlgorithm.DES_EDE3_CBC) && !aSN1ObjectIdentifier0.equals(CMSAlgorithm.IDEA_CBC) && !aSN1ObjectIdentifier0.equals(OIWObjectIdentifiers.desCBC)) {
                if(aSN1ObjectIdentifier0.equals(CMSAlgorithm.CAST5_CBC)) {
                    byte[] arr_b = new byte[8];
                    secureRandom0.nextBytes(arr_b);
                    return new AlgorithmIdentifier(aSN1ObjectIdentifier0, new CAST5CBCParameters(arr_b, ((KeyParameter)cipherParameters0).getKey().length * 8));
                }
                if(aSN1ObjectIdentifier0.equals(PKCSObjectIdentifiers.rc4)) {
                    return new AlgorithmIdentifier(aSN1ObjectIdentifier0, DERNull.INSTANCE);
                }
                if(aSN1ObjectIdentifier0.equals(PKCSObjectIdentifiers.RC2_CBC)) {
                    byte[] arr_b1 = new byte[8];
                    secureRandom0.nextBytes(arr_b1);
                    return new AlgorithmIdentifier(aSN1ObjectIdentifier0, new RC2CBCParameter(((int)EnvelopedDataHelper.rc2Table[0x80]), arr_b1));
                }
                throw new CMSException("unable to match algorithm");
            }
            byte[] arr_b2 = new byte[8];
            secureRandom0.nextBytes(arr_b2);
            return new AlgorithmIdentifier(aSN1ObjectIdentifier0, new DEROctetString(arr_b2));
        }
        byte[] arr_b3 = new byte[16];
        secureRandom0.nextBytes(arr_b3);
        return new AlgorithmIdentifier(aSN1ObjectIdentifier0, new DEROctetString(arr_b3));
    }

    String getBaseCipherName(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    static ExtendedDigest getPRF(AlgorithmIdentifier algorithmIdentifier0) throws OperatorCreationException {
    }
}

