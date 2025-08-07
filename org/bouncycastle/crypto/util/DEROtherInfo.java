package org.bouncycastle.crypto.util;

import java.io.IOException;
import org.bouncycastle.asn1.ASN1OctetString;
import org.bouncycastle.asn1.ASN1TaggedObject;
import org.bouncycastle.asn1.DERSequence;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;

public class DEROtherInfo {
    public static final class Builder {
        private final AlgorithmIdentifier algorithmID;
        private final ASN1OctetString partyUVInfo;
        private final ASN1OctetString partyVInfo;
        private ASN1TaggedObject suppPrivInfo;
        private ASN1TaggedObject suppPubInfo;

        public Builder(AlgorithmIdentifier algorithmIdentifier0, byte[] arr_b, byte[] arr_b1) {
        }

        public DEROtherInfo build() {
        }

        public Builder withSuppPrivInfo(byte[] arr_b) {
        }

        public Builder withSuppPubInfo(byte[] arr_b) {
        }
    }

    private final DERSequence sequence;

    private DEROtherInfo(DERSequence dERSequence0) {
    }

    DEROtherInfo(DERSequence dERSequence0, org.bouncycastle.crypto.util.DEROtherInfo.1 dEROtherInfo$10) {
    }

    public byte[] getEncoded() throws IOException {
    }

    class org.bouncycastle.crypto.util.DEROtherInfo.1 {
    }

}

