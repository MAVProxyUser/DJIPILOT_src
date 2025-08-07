package org.bouncycastle.est;

import java.io.IOException;

public interface ESTSourceConnectionListener {
    ESTRequest onConnection(Source arg1, ESTRequest arg2) throws IOException;
}

