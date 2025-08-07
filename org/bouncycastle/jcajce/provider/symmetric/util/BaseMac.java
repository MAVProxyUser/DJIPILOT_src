package org.bouncycastle.jcajce.provider.symmetric.util;

import java.lang.reflect.Method;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Hashtable;
import java.util.Map;
import javax.crypto.MacSpi;
import javax.crypto.SecretKey;
import javax.crypto.interfaces.PBEKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEParameterSpec;
import javax.crypto.spec.RC2ParameterSpec;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.Mac;
import org.bouncycastle.crypto.macs.HMac;
import org.bouncycastle.crypto.params.AEADParameters;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;
import org.bouncycastle.crypto.params.RC2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters.Builder;
import org.bouncycastle.jcajce.PKCS12Key;
import org.bouncycastle.jcajce.spec.AEADParameterSpec;
import org.bouncycastle.jcajce.spec.SkeinParameterSpec;

public class BaseMac extends MacSpi implements PBE {
    private static final Class gcmSpecClass;
    private int keySize;
    private Mac macEngine;
    private int pbeHash;
    private int scheme;

    static {
        BaseMac.gcmSpecClass = BaseMac.lookup("javax.crypto.spec.GCMParameterSpec");
    }

    protected BaseMac(Mac mac0) {
    }

    protected BaseMac(Mac mac0, int v, int v1, int v2) {
    }

    private static Hashtable copyMap(Map map0) {
    }

    @Override  // javax.crypto.MacSpi
    protected byte[] engineDoFinal() {
        byte[] arr_b = new byte[this.engineGetMacLength()];
        this.macEngine.doFinal(arr_b, 0);
        return arr_b;
    }

    @Override  // javax.crypto.MacSpi
    protected int engineGetMacLength() {
    }

    @Override  // javax.crypto.MacSpi
    protected void engineInit(Key key0, AlgorithmParameterSpec algorithmParameterSpec0) throws InvalidKeyException, InvalidAlgorithmParameterException {
        AEADParameters aEADParameters0;
        CipherParameters cipherParameters0;
        PBEParameterSpec pBEParameterSpec0;
        SecretKey secretKey0;
        if(key0 != null) {
            if((key0 instanceof PKCS12Key)) {
                try {
                    secretKey0 = (SecretKey)key0;
                }
                catch(Exception unused_ex) {
                    throw new InvalidKeyException("PKCS12 requires a SecretKey/PBEKey");
                }
                try {
                    pBEParameterSpec0 = (PBEParameterSpec)algorithmParameterSpec0;
                }
                catch(Exception unused_ex) {
                    throw new InvalidAlgorithmParameterException("PKCS12 requires a PBEParameterSpec");
                }
                if(((secretKey0 instanceof PBEKey)) && pBEParameterSpec0 == null) {
                    pBEParameterSpec0 = new PBEParameterSpec(((PBEKey)secretKey0).getSalt(), ((PBEKey)secretKey0).getIterationCount());
                }
                int v = 1;
                int v1 = 0x100;
                if(this.macEngine.getAlgorithmName().startsWith("GOST")) {
                    v = 6;
                }
                else {
                    if(((this.macEngine instanceof HMac)) && !this.macEngine.getAlgorithmName().startsWith("SHA-1")) {
                        if(this.macEngine.getAlgorithmName().startsWith("SHA-224")) {
                            v = 7;
                            v1 = 0xE0;
                            cipherParameters0 = Util.makePBEMacParameters(secretKey0, 2, v, v1, pBEParameterSpec0);
                            goto label_48;
                        }
                        if(this.macEngine.getAlgorithmName().startsWith("SHA-256")) {
                            v = 4;
                            cipherParameters0 = Util.makePBEMacParameters(secretKey0, 2, v, v1, pBEParameterSpec0);
                            goto label_48;
                        }
                        if(this.macEngine.getAlgorithmName().startsWith("SHA-384")) {
                            v = 8;
                            v1 = 0x180;
                            cipherParameters0 = Util.makePBEMacParameters(secretKey0, 2, v, v1, pBEParameterSpec0);
                            goto label_48;
                        }
                        if(this.macEngine.getAlgorithmName().startsWith("SHA-512")) {
                            v = 9;
                            v1 = 0x200;
                            cipherParameters0 = Util.makePBEMacParameters(secretKey0, 2, v, v1, pBEParameterSpec0);
                            goto label_48;
                        }
                        if(this.macEngine.getAlgorithmName().startsWith("RIPEMD160")) {
                            v = 2;
                            v1 = 0xA0;
                            cipherParameters0 = Util.makePBEMacParameters(secretKey0, 2, v, v1, pBEParameterSpec0);
                            goto label_48;
                        }
                        throw new InvalidAlgorithmParameterException("no PKCS12 mapping for HMAC: " + this.macEngine.getAlgorithmName());
                    }
                    v1 = 0xA0;
                }
                cipherParameters0 = Util.makePBEMacParameters(secretKey0, 2, v, v1, pBEParameterSpec0);
                goto label_48;
            }
            if((key0 instanceof BCPBEKey)) {
                if(((BCPBEKey)key0).getParam() != null) {
                    cipherParameters0 = ((BCPBEKey)key0).getParam();
                    goto label_48;
                }
                if((algorithmParameterSpec0 instanceof PBEParameterSpec)) {
                    cipherParameters0 = Util.makePBEMacParameters(((BCPBEKey)key0), algorithmParameterSpec0);
                    goto label_48;
                }
                throw new InvalidAlgorithmParameterException("PBE requires PBE parameters to be set.");
            }
            if(!(algorithmParameterSpec0 instanceof PBEParameterSpec)) {
                cipherParameters0 = new KeyParameter(key0.getEncoded());
            label_48:
                KeyParameter keyParameter0 = (cipherParameters0 instanceof ParametersWithIV) ? ((KeyParameter)((ParametersWithIV)cipherParameters0).getParameters()) : ((KeyParameter)cipherParameters0);
                if((algorithmParameterSpec0 instanceof AEADParameterSpec)) {
                    cipherParameters0 = new AEADParameters(keyParameter0, ((AEADParameterSpec)algorithmParameterSpec0).getMacSizeInBits(), ((AEADParameterSpec)algorithmParameterSpec0).getNonce(), ((AEADParameterSpec)algorithmParameterSpec0).getAssociatedData());
                    goto label_74;
                }
                if((algorithmParameterSpec0 instanceof IvParameterSpec)) {
                    cipherParameters0 = new ParametersWithIV(keyParameter0, ((IvParameterSpec)algorithmParameterSpec0).getIV());
                    goto label_74;
                }
                if((algorithmParameterSpec0 instanceof RC2ParameterSpec)) {
                    byte[] arr_b = ((RC2ParameterSpec)algorithmParameterSpec0).getIV();
                    cipherParameters0 = new ParametersWithIV(new RC2Parameters(keyParameter0.getKey(), ((RC2ParameterSpec)algorithmParameterSpec0).getEffectiveKeyBits()), arr_b);
                    goto label_74;
                }
                if((algorithmParameterSpec0 instanceof SkeinParameterSpec)) {
                    cipherParameters0 = new Builder(BaseMac.copyMap(((SkeinParameterSpec)algorithmParameterSpec0).getParameters())).setKey(keyParameter0.getKey()).build();
                    goto label_74;
                }
                if(algorithmParameterSpec0 == null) {
                    cipherParameters0 = new KeyParameter(key0.getEncoded());
                    goto label_74;
                }
                if(BaseMac.gcmSpecClass != null && (BaseMac.gcmSpecClass.isAssignableFrom(algorithmParameterSpec0.getClass()))) {
                    try {
                        Method method0 = BaseMac.gcmSpecClass.getDeclaredMethod("getTLen");
                        Method method1 = BaseMac.gcmSpecClass.getDeclaredMethod("getIV");
                        aEADParameters0 = new AEADParameters(keyParameter0, ((int)(((Integer)method0.invoke(algorithmParameterSpec0)))), ((byte[])method1.invoke(algorithmParameterSpec0)));
                    }
                    catch(Exception unused_ex) {
                        throw new InvalidAlgorithmParameterException("Cannot process GCMParameterSpec.");
                    }
                    cipherParameters0 = aEADParameters0;
                    goto label_74;
                }
                if((algorithmParameterSpec0 instanceof PBEParameterSpec)) {
                    try {
                    label_74:
                        this.macEngine.init(cipherParameters0);
                        return;
                    }
                    catch(Exception exception0) {
                        throw new InvalidAlgorithmParameterException("cannot initialize MAC: " + exception0.getMessage());
                    }
                }
                throw new InvalidAlgorithmParameterException("unknown parameter type: " + algorithmParameterSpec0.getClass().getName());
            }
            throw new InvalidAlgorithmParameterException("inappropriate parameter type: " + algorithmParameterSpec0.getClass().getName());
        }
        throw new InvalidKeyException("key is null");
    }

    @Override  // javax.crypto.MacSpi
    protected void engineReset() {
    }

    @Override  // javax.crypto.MacSpi
    protected void engineUpdate(byte b) {
    }

    @Override  // javax.crypto.MacSpi
    protected void engineUpdate(byte[] arr_b, int v, int v1) {
    }

    private static Class lookup(String s) {
        try {
            return BaseBlockCipher.class.getClassLoader().loadClass(s);
        }
        catch(Exception unused_ex) {
            return null;
        }
    }
}

