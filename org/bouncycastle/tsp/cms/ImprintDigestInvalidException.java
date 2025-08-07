package org.bouncycastle.tsp.cms;

import org.bouncycastle.tsp.TimeStampToken;

public class ImprintDigestInvalidException extends Exception {
    private TimeStampToken token;

    public ImprintDigestInvalidException(String s, TimeStampToken timeStampToken0) {
        super(s);
        this.token = timeStampToken0;
    }

    public TimeStampToken getTimeStampToken() {
    }
}

