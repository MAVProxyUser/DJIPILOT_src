package org.bouncycastle.pkcs.bc;

import java.io.OutputStream;
import java.util.Map;
import java.util.Set;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.pkcs.PKCS12PBEParams;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.ExtendedDigest;
import org.bouncycastle.crypto.generators.PKCS12ParametersGenerator;
import org.bouncycastle.crypto.macs.HMac;
import org.bouncycastle.crypto.paddings.PaddedBufferedBlockCipher;
import org.bouncycastle.operator.GenericKey;
import org.bouncycastle.operator.MacCalculator;

class PKCS12PBEUtils {
    private static Set desAlgs;
    private static Map keySizes;
    private static Set noIvAlgs;

    static {
    }

    static CipherParameters createCipherParameters(ASN1ObjectIdentifier aSN1ObjectIdentifier0, ExtendedDigest extendedDigest0, int v, PKCS12PBEParams pKCS12PBEParams0, char[] arr_c) {
    }

    static MacCalculator createMacCalculator(ASN1ObjectIdentifier aSN1ObjectIdentifier0, ExtendedDigest extendedDigest0, PKCS12PBEParams pKCS12PBEParams0, char[] arr_c) {

        final class org.bouncycastle.pkcs.bc.PKCS12PBEUtils.1 implements MacCalculator {
            final ASN1ObjectIdentifier val$digestAlgorithm;
            final HMac val$hMac;
            final char[] val$password;
            final PKCS12PBEParams val$pbeParams;

            org.bouncycastle.pkcs.bc.PKCS12PBEUtils.1(ASN1ObjectIdentifier aSN1ObjectIdentifier0, PKCS12PBEParams pKCS12PBEParams0, HMac hMac0, char[] arr_c) {
            }

            @Override  // org.bouncycastle.operator.MacCalculator
            public AlgorithmIdentifier getAlgorithmIdentifier() {
            }

            @Override  // org.bouncycastle.operator.MacCalculator
            public GenericKey getKey() {
                return new GenericKey(this.getAlgorithmIdentifier(), PKCS12ParametersGenerator.PKCS12PasswordToBytes(this.val$password));
            }

            @Override  // org.bouncycastle.operator.MacCalculator
            public byte[] getMac() {
                byte[] arr_b = new byte[this.val$hMac.getMacSize()];
                this.val$hMac.doFinal(arr_b, 0);
                return arr_b;
            }

            @Override  // org.bouncycastle.operator.MacCalculator
            public OutputStream getOutputStream() {
            }
        }

    }

    static PaddedBufferedBlockCipher getEngine(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    static int getKeySize(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    static boolean hasNoIv(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    static boolean isDesAlg(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }
}

