package org.bouncycastle.openssl.bc;

import java.util.Map;
import java.util.Set;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.crypto.BufferedBlockCipher;
import org.bouncycastle.crypto.engines.AESEngine;
import org.bouncycastle.crypto.engines.BlowfishEngine;
import org.bouncycastle.crypto.engines.DESEngine;
import org.bouncycastle.crypto.engines.DESedeEngine;
import org.bouncycastle.crypto.engines.RC2Engine;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.crypto.modes.CFBBlockCipher;
import org.bouncycastle.crypto.modes.OFBBlockCipher;
import org.bouncycastle.crypto.paddings.PKCS7Padding;
import org.bouncycastle.crypto.paddings.PaddedBufferedBlockCipher;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;
import org.bouncycastle.crypto.params.RC2Parameters;
import org.bouncycastle.openssl.EncryptionException;
import org.bouncycastle.openssl.PEMException;

class PEMUtilities {
    private static final Map KEYSIZES;
    private static final Set PKCS5_SCHEME_1;
    private static final Set PKCS5_SCHEME_2;

    static {
    }

    static byte[] crypt(boolean z, byte[] arr_b, char[] arr_c, String s, byte[] arr_b1) throws PEMException {
        CBCBlockCipher cBCBlockCipher0;
        DESEngine dESEngine0;
        KeyParameter keyParameter0;
        byte[] arr_b3;
        PKCS7Padding pKCS7Padding1;
        String s1;
        byte[] arr_b2 = arr_b1;
        PKCS7Padding pKCS7Padding0 = new PKCS7Padding();
        if(s.endsWith("-CFB")) {
            s1 = "CFB";
            pKCS7Padding1 = null;
        }
        else {
            pKCS7Padding1 = pKCS7Padding0;
            s1 = "CBC";
        }
        if(!s.endsWith("-ECB") && !"DES-EDE".equals(s) && !"DES-EDE3".equals(s)) {
            arr_b3 = arr_b2;
        }
        else {
            s1 = "ECB";
            arr_b3 = null;
        }
        if(s.endsWith("-OFB")) {
            pKCS7Padding1 = null;
            s1 = "OFB";
        }
        if(s.startsWith("DES-EDE")) {
            keyParameter0 = PEMUtilities.getKey(arr_c, 24, arr_b2, ((boolean)(s.startsWith("DES-EDE3") ^ 1)));
            dESEngine0 = new DESedeEngine();
            goto label_54;
        }
        if(s.startsWith("DES-")) {
            keyParameter0 = PEMUtilities.getKey(arr_c, 8, arr_b2);
            dESEngine0 = new DESEngine();
            goto label_54;
        }
        if(s.startsWith("BF-")) {
            keyParameter0 = PEMUtilities.getKey(arr_c, 16, arr_b2);
            dESEngine0 = new BlowfishEngine();
            goto label_54;
        }
        int v = 0x80;
        if(s.startsWith("RC2-")) {
            if(s.startsWith("RC2-40-")) {
                v = 40;
            }
            else if(s.startsWith("RC2-64-")) {
                v = 0x40;
            }
            RC2Parameters rC2Parameters0 = new RC2Parameters(PEMUtilities.getKey(arr_c, v / 8, arr_b2).getKey(), v);
            dESEngine0 = new RC2Engine();
            keyParameter0 = rC2Parameters0;
            goto label_54;
        }
        if(s.startsWith("AES-")) {
            if(arr_b2.length > 8) {
                byte[] arr_b4 = new byte[8];
                System.arraycopy(arr_b2, 0, arr_b4, 0, 8);
                arr_b2 = arr_b4;
            }
            if(!s.startsWith("AES-128-")) {
                if(s.startsWith("AES-192-")) {
                    v = 0xC0;
                    goto label_52;
                }
                if(s.startsWith("AES-256-")) {
                    v = 0x100;
                    goto label_52;
                }
                throw new EncryptionException("unknown AES encryption with private key: " + s);
            }
        label_52:
            keyParameter0 = PEMUtilities.getKey(arr_c, v / 8, arr_b2);
            dESEngine0 = new AESEngine();
        label_54:
            if(s1.equals("CBC")) {
                cBCBlockCipher0 = new CBCBlockCipher(dESEngine0);
            }
            else if(s1.equals("CFB")) {
                cBCBlockCipher0 = new CFBBlockCipher(dESEngine0, dESEngine0.getBlockSize() * 8);
            }
            else if(s1.equals("OFB")) {
                cBCBlockCipher0 = new OFBBlockCipher(dESEngine0, dESEngine0.getBlockSize() * 8);
            }
            else {
                cBCBlockCipher0 = dESEngine0;
            }
            if(pKCS7Padding1 == null) {
                try {
                    BufferedBlockCipher bufferedBlockCipher0 = new BufferedBlockCipher(cBCBlockCipher0);
                    goto label_68;
                label_67:
                    bufferedBlockCipher0 = new PaddedBufferedBlockCipher(cBCBlockCipher0, pKCS7Padding1);
                label_68:
                    if(arr_b3 == null) {
                        bufferedBlockCipher0.init(z, keyParameter0);
                    }
                    else {
                        bufferedBlockCipher0.init(z, new ParametersWithIV(keyParameter0, arr_b3));
                    }
                    byte[] arr_b5 = new byte[bufferedBlockCipher0.getOutputSize(arr_b.length)];
                    int v1 = bufferedBlockCipher0.processBytes(arr_b, 0, arr_b.length, arr_b5, 0);
                    int v2 = v1 + bufferedBlockCipher0.doFinal(arr_b5, v1);
                    if(v2 == arr_b5.length) {
                        return arr_b5;
                    }
                    byte[] arr_b6 = new byte[v2];
                    System.arraycopy(arr_b5, 0, arr_b6, 0, v2);
                    return arr_b6;
                }
                catch(Exception exception0) {
                    throw new EncryptionException("exception using cipher - please check password and data.", exception0);
                }
            }
            else {
                goto label_67;
            }
            goto label_68;
        }
        throw new EncryptionException("unknown encryption with private key: " + s);
    }

    public static KeyParameter generateSecretKeyForPKCS5Scheme2(String s, char[] arr_c, byte[] arr_b, int v) {
    }

    private static KeyParameter getKey(char[] arr_c, int v, byte[] arr_b) throws PEMException {
    }

    private static KeyParameter getKey(char[] arr_c, int v, byte[] arr_b, boolean z) throws PEMException {
    }

    static int getKeySize(String s) {
    }

    public static boolean isPKCS12(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    static boolean isPKCS5Scheme1(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    static boolean isPKCS5Scheme2(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }
}

