package org.bouncycastle.operator.bc;

import java.util.Map;
import org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import org.bouncycastle.crypto.ExtendedDigest;
import org.bouncycastle.crypto.digests.SHA1Digest;
import org.bouncycastle.crypto.digests.SHA3Digest;
import org.bouncycastle.crypto.digests.SHA512Digest;
import org.bouncycastle.operator.OperatorCreationException;

public class BcDefaultDigestProvider implements BcDigestProvider {
    public static final BcDigestProvider INSTANCE;
    private static final Map lookup;

    static {
    }

    private static Map createTable() {

        final class org.bouncycastle.operator.bc.BcDefaultDigestProvider.10 implements BcDigestProvider {
            @Override  // org.bouncycastle.operator.bc.BcDigestProvider
            public ExtendedDigest get(AlgorithmIdentifier algorithmIdentifier0) {
            }
        }


        final class org.bouncycastle.operator.bc.BcDefaultDigestProvider.11 implements BcDigestProvider {
            @Override  // org.bouncycastle.operator.bc.BcDigestProvider
            public ExtendedDigest get(AlgorithmIdentifier algorithmIdentifier0) {
            }
        }


        final class org.bouncycastle.operator.bc.BcDefaultDigestProvider.12 implements BcDigestProvider {
            @Override  // org.bouncycastle.operator.bc.BcDigestProvider
            public ExtendedDigest get(AlgorithmIdentifier algorithmIdentifier0) {
            }
        }


        final class org.bouncycastle.operator.bc.BcDefaultDigestProvider.13 implements BcDigestProvider {
            @Override  // org.bouncycastle.operator.bc.BcDigestProvider
            public ExtendedDigest get(AlgorithmIdentifier algorithmIdentifier0) {
            }
        }


        final class org.bouncycastle.operator.bc.BcDefaultDigestProvider.14 implements BcDigestProvider {
            @Override  // org.bouncycastle.operator.bc.BcDigestProvider
            public ExtendedDigest get(AlgorithmIdentifier algorithmIdentifier0) {
            }
        }


        final class org.bouncycastle.operator.bc.BcDefaultDigestProvider.15 implements BcDigestProvider {
            org.bouncycastle.operator.bc.BcDefaultDigestProvider.15() {
                super();
            }

            @Override  // org.bouncycastle.operator.bc.BcDigestProvider
            public ExtendedDigest get(AlgorithmIdentifier algorithmIdentifier0) {
            }
        }


        final class org.bouncycastle.operator.bc.BcDefaultDigestProvider.16 implements BcDigestProvider {
            org.bouncycastle.operator.bc.BcDefaultDigestProvider.16() {
                super();
            }

            @Override  // org.bouncycastle.operator.bc.BcDigestProvider
            public ExtendedDigest get(AlgorithmIdentifier algorithmIdentifier0) {
            }
        }


        final class org.bouncycastle.operator.bc.BcDefaultDigestProvider.1 implements BcDigestProvider {
            @Override  // org.bouncycastle.operator.bc.BcDigestProvider
            public ExtendedDigest get(AlgorithmIdentifier algorithmIdentifier0) {
                return new SHA1Digest();
            }
        }


        final class org.bouncycastle.operator.bc.BcDefaultDigestProvider.2 implements BcDigestProvider {
            @Override  // org.bouncycastle.operator.bc.BcDigestProvider
            public ExtendedDigest get(AlgorithmIdentifier algorithmIdentifier0) {
            }
        }


        final class org.bouncycastle.operator.bc.BcDefaultDigestProvider.3 implements BcDigestProvider {
            @Override  // org.bouncycastle.operator.bc.BcDigestProvider
            public ExtendedDigest get(AlgorithmIdentifier algorithmIdentifier0) {
            }
        }


        final class org.bouncycastle.operator.bc.BcDefaultDigestProvider.4 implements BcDigestProvider {
            @Override  // org.bouncycastle.operator.bc.BcDigestProvider
            public ExtendedDigest get(AlgorithmIdentifier algorithmIdentifier0) {
            }
        }


        final class org.bouncycastle.operator.bc.BcDefaultDigestProvider.5 implements BcDigestProvider {
            @Override  // org.bouncycastle.operator.bc.BcDigestProvider
            public ExtendedDigest get(AlgorithmIdentifier algorithmIdentifier0) {
                return new SHA512Digest();
            }
        }


        final class org.bouncycastle.operator.bc.BcDefaultDigestProvider.6 implements BcDigestProvider {
            org.bouncycastle.operator.bc.BcDefaultDigestProvider.6() {
                super();
            }

            @Override  // org.bouncycastle.operator.bc.BcDigestProvider
            public ExtendedDigest get(AlgorithmIdentifier algorithmIdentifier0) {
            }
        }


        final class org.bouncycastle.operator.bc.BcDefaultDigestProvider.7 implements BcDigestProvider {
            @Override  // org.bouncycastle.operator.bc.BcDigestProvider
            public ExtendedDigest get(AlgorithmIdentifier algorithmIdentifier0) {
                return new SHA3Digest(0x100);
            }
        }


        final class org.bouncycastle.operator.bc.BcDefaultDigestProvider.8 implements BcDigestProvider {
            @Override  // org.bouncycastle.operator.bc.BcDigestProvider
            public ExtendedDigest get(AlgorithmIdentifier algorithmIdentifier0) {
            }
        }


        final class org.bouncycastle.operator.bc.BcDefaultDigestProvider.9 implements BcDigestProvider {
            org.bouncycastle.operator.bc.BcDefaultDigestProvider.9() {
                super();
            }

            @Override  // org.bouncycastle.operator.bc.BcDigestProvider
            public ExtendedDigest get(AlgorithmIdentifier algorithmIdentifier0) {
            }
        }

    }

    @Override  // org.bouncycastle.operator.bc.BcDigestProvider
    public ExtendedDigest get(AlgorithmIdentifier algorithmIdentifier0) throws OperatorCreationException {
    }
}

