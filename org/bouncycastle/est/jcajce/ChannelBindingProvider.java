package org.bouncycastle.est.jcajce;

import java.net.Socket;

public interface ChannelBindingProvider {
    boolean canAccessChannelBinding(Socket arg1);

    byte[] getChannelBinding(Socket arg1, String arg2);
}

