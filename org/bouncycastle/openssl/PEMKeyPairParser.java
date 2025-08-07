package org.bouncycastle.openssl;

import java.io.IOException;

interface PEMKeyPairParser {
    PEMKeyPair parse(byte[] arg1) throws IOException;
}

