package org.bouncycastle.est;

import java.io.IOException;

public interface ESTHijacker {
    ESTResponse hijack(ESTRequest arg1, Source arg2) throws IOException;
}

