package org.bouncycastle.cms;

import java.security.SecureRandom;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.cms.RecipientInfo;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.operator.GenericKey;
import org.bouncycastle.util.Arrays;

public abstract class PasswordRecipientInfoGenerator implements RecipientInfoGenerator {
    private int blockSize;
    private int iterationCount;
    private ASN1ObjectIdentifier kekAlgorithm;
    private AlgorithmIdentifier keyDerivationAlgorithm;
    private int keySize;
    protected char[] password;
    private PRF prf;
    private SecureRandom random;
    private byte[] salt;
    private int schemeID;

    protected PasswordRecipientInfoGenerator(ASN1ObjectIdentifier aSN1ObjectIdentifier0, char[] arr_c) {
    }

    protected PasswordRecipientInfoGenerator(ASN1ObjectIdentifier aSN1ObjectIdentifier0, char[] arr_c, int v, int v1) {
    }

    protected abstract byte[] calculateDerivedKey(int arg1, AlgorithmIdentifier arg2, int arg3) throws CMSException;

    @Override  // org.bouncycastle.cms.RecipientInfoGenerator
    public RecipientInfo generate(GenericKey genericKey0) throws CMSException {
    }

    protected abstract byte[] generateEncryptedBytes(AlgorithmIdentifier arg1, byte[] arg2, GenericKey arg3) throws CMSException;

    private static int getKeySize(ASN1ObjectIdentifier aSN1ObjectIdentifier0) {
    }

    public PasswordRecipientInfoGenerator setPRF(PRF passwordRecipient$PRF0) {
    }

    public PasswordRecipientInfoGenerator setPasswordConversionScheme(int v) {
        this.schemeID = v;
        return this;
    }

    public PasswordRecipientInfoGenerator setSaltAndIterationCount(byte[] arr_b, int v) {
        this.salt = Arrays.clone(arr_b);
        this.iterationCount = v;
        return this;
    }

    public PasswordRecipientInfoGenerator setSecureRandom(SecureRandom secureRandom0) {
    }
}

