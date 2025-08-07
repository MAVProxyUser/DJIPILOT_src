package org.bouncycastle.cms.jcajce;

import java.security.Key;
import java.security.Provider;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.PasswordRecipient;

public abstract class JcePasswordRecipient implements PasswordRecipient {
    protected EnvelopedDataHelper helper;
    private char[] password;
    private int schemeID;

    JcePasswordRecipient(char[] arr_c) {
    }

    @Override  // org.bouncycastle.cms.PasswordRecipient
    public byte[] calculateDerivedKey(int v, AlgorithmIdentifier algorithmIdentifier0, int v1) throws CMSException {
    }

    protected Key extractSecretKey(AlgorithmIdentifier algorithmIdentifier0, AlgorithmIdentifier algorithmIdentifier1, byte[] arr_b, byte[] arr_b1) throws CMSException {
    }

    @Override  // org.bouncycastle.cms.PasswordRecipient
    public char[] getPassword() {
        return this.password;
    }

    @Override  // org.bouncycastle.cms.PasswordRecipient
    public int getPasswordConversionScheme() {
        return this.schemeID;
    }

    public JcePasswordRecipient setPasswordConversionScheme(int v) {
        this.schemeID = v;
        return this;
    }

    public JcePasswordRecipient setProvider(String s) {
    }

    public JcePasswordRecipient setProvider(Provider provider0) {
    }
}

