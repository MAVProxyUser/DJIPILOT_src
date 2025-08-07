package org.bouncycastle.dvcs;

import org.bouncycastle.asn1.x509.DigestInfo;

public class MessageImprint {
    private final DigestInfo messageImprint;

    public MessageImprint(DigestInfo digestInfo0) {
    }

    @Override
    public boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        return (object0 instanceof MessageImprint) ? this.messageImprint.equals(((MessageImprint)object0).messageImprint) : false;
    }

    @Override
    public int hashCode() {
    }

    public DigestInfo toASN1Structure() {
    }
}

