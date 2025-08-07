package org.bouncycastle.cms;

import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public interface PasswordRecipient extends Recipient {
    public static final class PRF {
        public static final PRF HMacSHA1;
        public static final PRF HMacSHA224;
        public static final PRF HMacSHA256;
        public static final PRF HMacSHA384;
        public static final PRF HMacSHA512;
        private final String hmac;
        final AlgorithmIdentifier prfAlgID;

        static {
        }

        private PRF(String s, AlgorithmIdentifier algorithmIdentifier0) {
        }

        public AlgorithmIdentifier getAlgorithmID() {
        }

        public String getName() {
        }
    }

    public static final int PKCS5_SCHEME2;
    public static final int PKCS5_SCHEME2_UTF8;

    byte[] calculateDerivedKey(int arg1, AlgorithmIdentifier arg2, int arg3) throws CMSException;

    char[] getPassword();

    int getPasswordConversionScheme();

    RecipientOperator getRecipientOperator(AlgorithmIdentifier arg1, AlgorithmIdentifier arg2, byte[] arg3, byte[] arg4) throws CMSException;
}

