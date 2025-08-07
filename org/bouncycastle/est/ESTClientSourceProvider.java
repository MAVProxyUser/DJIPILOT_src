package org.bouncycastle.est;

import java.io.IOException;

public interface ESTClientSourceProvider {
    Source makeSource(String arg1, int arg2) throws IOException;
}

