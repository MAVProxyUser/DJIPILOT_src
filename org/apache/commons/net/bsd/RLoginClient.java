package org.apache.commons.net.bsd;

import java.io.IOException;

public class RLoginClient extends RCommandClient {
    public static final int DEFAULT_PORT;

    public void rlogin(String s, String s1, String s2) throws IOException {
        this.rexec(s, s1, s2, false);
    }

    public void rlogin(String s, String s1, String s2, int v) throws IOException {
    }
}

