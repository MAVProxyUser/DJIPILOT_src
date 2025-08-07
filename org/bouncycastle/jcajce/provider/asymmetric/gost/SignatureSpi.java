package org.bouncycastle.jcajce.provider.asymmetric.gost;

import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.asn1.pkcs.PKCSObjectIdentifiers;
import org.bouncycastle.asn1.x509.SubjectPublicKeyInfo;
import org.bouncycastle.asn1.x509.X509ObjectIdentifiers;
import org.bouncycastle.crypto.DSA;
import org.bouncycastle.crypto.Digest;
import org.bouncycastle.crypto.params.AsymmetricKeyParameter;
import org.bouncycastle.crypto.params.ParametersWithRandom;
import org.bouncycastle.jcajce.provider.asymmetric.util.ECUtil;
import org.bouncycastle.jcajce.provider.asymmetric.util.GOST3410Util;
import org.bouncycastle.jce.interfaces.ECKey;
import org.bouncycastle.jce.interfaces.ECPublicKey;
import org.bouncycastle.jce.interfaces.GOST3410Key;
import org.bouncycastle.jce.provider.BouncyCastleProvider;

public class SignatureSpi extends java.security.SignatureSpi implements PKCSObjectIdentifiers, X509ObjectIdentifiers {
    private Digest digest;
    private SecureRandom random;
    private DSA signer;

    @Override
    protected Object engineGetParameter(String s) {
        throw new UnsupportedOperationException("engineSetParameter unsupported");
    }

    @Override
    protected void engineInitSign(PrivateKey privateKey0) throws InvalidKeyException {
        AsymmetricKeyParameter asymmetricKeyParameter0 = (privateKey0 instanceof ECKey) ? ECUtil.generatePrivateKeyParameter(privateKey0) : GOST3410Util.generatePrivateKeyParameter(privateKey0);
        this.digest.reset();
        SecureRandom secureRandom0 = this.random;
        if(secureRandom0 != null) {
            this.signer.init(true, new ParametersWithRandom(asymmetricKeyParameter0, secureRandom0));
            return;
        }
        this.signer.init(true, asymmetricKeyParameter0);
    }

    @Override
    protected void engineInitSign(PrivateKey privateKey0, SecureRandom secureRandom0) throws InvalidKeyException {
    }

    @Override
    protected void engineInitVerify(PublicKey publicKey0) throws InvalidKeyException {
        AsymmetricKeyParameter asymmetricKeyParameter0;
        if((publicKey0 instanceof ECPublicKey)) {
            asymmetricKeyParameter0 = ECUtil.generatePublicKeyParameter(publicKey0);
        }
        else {
            if((publicKey0 instanceof GOST3410Key)) {
                asymmetricKeyParameter0 = GOST3410Util.generatePublicKeyParameter(publicKey0);
                goto label_9;
            }
            try {
                PublicKey publicKey1 = BouncyCastleProvider.getPublicKey(SubjectPublicKeyInfo.getInstance(publicKey0.getEncoded()));
                if(!(publicKey1 instanceof ECPublicKey)) {
                    throw new InvalidKeyException("can\'t recognise key type in DSA based signer");
                }
                asymmetricKeyParameter0 = ECUtil.generatePublicKeyParameter(publicKey1);
            }
            catch(Exception unused_ex) {
                throw new InvalidKeyException("can\'t recognise key type in DSA based signer");
            }
        }
    label_9:
        this.digest.reset();
        this.signer.init(false, asymmetricKeyParameter0);
    }

    @Override
    protected void engineSetParameter(String s, Object object0) {
    }

    @Override
    protected void engineSetParameter(AlgorithmParameterSpec algorithmParameterSpec0) {
    }

    @Override
    protected byte[] engineSign() throws SignatureException {
    }

    @Override
    protected void engineUpdate(byte b) throws SignatureException {
    }

    @Override
    protected void engineUpdate(byte[] arr_b, int v, int v1) throws SignatureException {
    }

    @Override
    protected boolean engineVerify(byte[] arr_b) throws SignatureException {
    }
}

