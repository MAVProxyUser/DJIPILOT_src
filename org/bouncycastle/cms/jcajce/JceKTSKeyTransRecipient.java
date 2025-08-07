package org.bouncycastle.cms.jcajce;

import java.io.IOException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.Provider;
import java.util.HashMap;
import java.util.Map;
import org.bouncycastle.asn1.ASN1ObjectIdentifier;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.cms.CMSException;
import org.bouncycastle.cms.KeyTransRecipient;
import org.bouncycastle.cms.KeyTransRecipientId;
import org.bouncycastle.operator.OperatorException;
import org.bouncycastle.operator.jcajce.JceKTSKeyUnwrapper;

public abstract class JceKTSKeyTransRecipient implements KeyTransRecipient {
    private static final byte[] ANONYMOUS_SENDER;
    protected EnvelopedDataHelper contentHelper;
    protected Map extraMappings;
    protected EnvelopedDataHelper helper;
    private final byte[] partyVInfo;
    private PrivateKey recipientKey;
    protected boolean unwrappedKeyMustBeEncodable;
    protected boolean validateKeySize;

    static {
        JceKTSKeyTransRecipient.ANONYMOUS_SENDER = new byte[]{12, 20, 65, 110, 0x6F, 110, 0x79, 109, 0x6F, 0x75, 0x73, 0x20, 83, 101, 110, 100, 101, 0x72, 0x20, 0x20, 0x20, 0x20};
    }

    public JceKTSKeyTransRecipient(PrivateKey privateKey0, byte[] arr_b) {
        this.helper = new EnvelopedDataHelper(new DefaultJcaJceExtHelper());
        this.contentHelper = this.helper;
        this.extraMappings = new HashMap();
        this.validateKeySize = false;
        this.recipientKey = privateKey0;
        this.partyVInfo = arr_b;
    }

    protected Key extractSecretKey(AlgorithmIdentifier algorithmIdentifier0, AlgorithmIdentifier algorithmIdentifier1, byte[] arr_b) throws CMSException {
        Key key0;
        JceKTSKeyUnwrapper jceKTSKeyUnwrapper0 = this.helper.createAsymmetricUnwrapper(algorithmIdentifier0, this.recipientKey, JceKTSKeyTransRecipient.ANONYMOUS_SENDER, this.partyVInfo);
        try {
            key0 = this.helper.getJceKey(algorithmIdentifier1.getAlgorithm(), jceKTSKeyUnwrapper0.generateUnwrappedKey(algorithmIdentifier1, arr_b));
            if(this.validateKeySize) {
                this.helper.keySizeCheck(algorithmIdentifier1, key0);
                return key0;
            }
        }
        catch(OperatorException operatorException0) {
            throw new CMSException("exception unwrapping key: " + operatorException0.getMessage(), operatorException0);
        }
        return key0;
    }

    protected static byte[] getPartyVInfoFromRID(KeyTransRecipientId keyTransRecipientId0) throws IOException {
    }

    public JceKTSKeyTransRecipient setAlgorithmMapping(ASN1ObjectIdentifier aSN1ObjectIdentifier0, String s) {
    }

    public JceKTSKeyTransRecipient setContentProvider(String s) {
    }

    public JceKTSKeyTransRecipient setContentProvider(Provider provider0) {
        this.contentHelper = CMSUtils.createContentHelper(provider0);
        return this;
    }

    public JceKTSKeyTransRecipient setKeySizeValidation(boolean z) {
        this.validateKeySize = z;
        return this;
    }

    public JceKTSKeyTransRecipient setProvider(String s) {
    }

    public JceKTSKeyTransRecipient setProvider(Provider provider0) {
    }
}

