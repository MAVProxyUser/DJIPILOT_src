package org.bouncycastle.crypto.paddings;

import java.security.SecureRandom;
import org.bouncycastle.crypto.InvalidCipherTextException;

public interface BlockCipherPadding {
    int addPadding(byte[] arg1, int arg2);

    String getPaddingName();

    void init(SecureRandom arg1) throws IllegalArgumentException;

    int padCount(byte[] arg1) throws InvalidCipherTextException;
}

