package org.bouncycastle.cms.bc;

import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.PasswordRecipient;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.Wrapper;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;

public abstract class BcPasswordRecipient implements PasswordRecipient {
    private final char[] password;
    private int schemeID;

    BcPasswordRecipient(char[] arr_c) {
    }

    @Override  // org.bouncycastle.cms.PasswordRecipient
    public byte[] calculateDerivedKey(int v, AlgorithmIdentifier algorithmIdentifier0, int v1) throws CMSException {
    }

    protected KeyParameter extractSecretKey(AlgorithmIdentifier algorithmIdentifier0, AlgorithmIdentifier algorithmIdentifier1, byte[] arr_b, byte[] arr_b1) throws CMSException {
        Wrapper wrapper0 = EnvelopedDataHelper.createRFC3211Wrapper(algorithmIdentifier0.getAlgorithm());
        wrapper0.init(false, new ParametersWithIV(new KeyParameter(arr_b), ASN1OctetString.getInstance(algorithmIdentifier0.getParameters()).getOctets()));
        try {
            return new KeyParameter(wrapper0.unwrap(arr_b1, 0, arr_b1.length));
        }
        catch(InvalidCipherTextException invalidCipherTextException0) {
            throw new CMSException("unable to unwrap key: " + invalidCipherTextException0.getMessage(), invalidCipherTextException0);
        }
    }

    @Override  // org.bouncycastle.cms.PasswordRecipient
    public char[] getPassword() {
    }

    @Override  // org.bouncycastle.cms.PasswordRecipient
    public int getPasswordConversionScheme() {
        return this.schemeID;
    }

    public BcPasswordRecipient setPasswordConversionScheme(int v) {
    }
}

