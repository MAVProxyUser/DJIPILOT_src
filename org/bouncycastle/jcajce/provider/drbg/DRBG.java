package org.bouncycastle.jcajce.provider.drbg;

import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.SecureRandom;
import java.security.SecureRandomSpi;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.bouncycastle.crypto.prng.EntropySource;
import org.bouncycastle.crypto.prng.EntropySourceProvider;
import org.bouncycastle.crypto.prng.SP800SecureRandom;
import org.bouncycastle.jcajce.provider.config.ConfigurableProvider;
import org.bouncycastle.jcajce.provider.util.AsymmetricAlgorithmProvider;

public class DRBG {
    static class CoreSecureRandom extends SecureRandom {
    }

    public static class Default extends SecureRandomSpi {
        private static final SecureRandom random;

        static {
            Default.random = DRBG.access$100(true);
        }

        @Override
        protected byte[] engineGenerateSeed(int v) {
            return Default.random.generateSeed(v);
        }

        @Override
        protected void engineNextBytes(byte[] arr_b) {
        }

        @Override
        protected void engineSetSeed(byte[] arr_b) {
        }
    }

    static class HybridSecureRandom extends SecureRandom {
        class SignallingEntropySource implements EntropySource {
            class EntropyGatherer implements Runnable {
                private final int numBytes;

                EntropyGatherer(SignallingEntropySource dRBG$HybridSecureRandom$SignallingEntropySource0, int v) {
                }

                @Override
                public void run() {
                }
            }

            private final int byteLength;
            private final AtomicReference entropy;
            private final AtomicBoolean scheduled;

            SignallingEntropySource(HybridSecureRandom dRBG$HybridSecureRandom0, int v) {
            }

            static AtomicReference access$500(SignallingEntropySource dRBG$HybridSecureRandom$SignallingEntropySource0) {
            }

            @Override  // org.bouncycastle.crypto.prng.EntropySource
            public int entropySize() {
            }

            @Override  // org.bouncycastle.crypto.prng.EntropySource
            public byte[] getEntropy() {
            }

            @Override  // org.bouncycastle.crypto.prng.EntropySource
            public boolean isPredictionResistant() {
            }
        }

        private final SecureRandom baseRandom;
        private final SP800SecureRandom drbg;
        private final AtomicInteger samples;
        private final AtomicBoolean seedAvailable;

        static SecureRandom access$400(HybridSecureRandom dRBG$HybridSecureRandom0) {
        }

        static AtomicBoolean access$600(HybridSecureRandom dRBG$HybridSecureRandom0) {
        }

        @Override
        public byte[] generateSeed(int v) {
        }
    }

    public static class Mappings extends AsymmetricAlgorithmProvider {
        @Override  // org.bouncycastle.jcajce.provider.util.AlgorithmProvider
        public void configure(ConfigurableProvider configurableProvider0) {
        }
    }

    public static class NonceAndIV extends SecureRandomSpi {
        private static final SecureRandom random;

        static {
        }

        @Override
        protected byte[] engineGenerateSeed(int v) {
        }

        @Override
        protected void engineNextBytes(byte[] arr_b) {
        }

        @Override
        protected void engineSetSeed(byte[] arr_b) {
            NonceAndIV.random.setSeed(arr_b);
        }
    }

    private static final String PREFIX;
    private static final Object[] initialEntropySourceAndSpi;
    private static final String[][] initialEntropySourceNames;

    static {
    }

    static Object[] access$000() {
    }

    static SecureRandom access$100(boolean z) {
    }

    static String access$200() {
    }

    static SecureRandom access$300() {
    }

    private static SecureRandom createBaseRandom(boolean z) {
    }

    private static EntropySourceProvider createEntropySource() {
        return (EntropySourceProvider)AccessController.doPrivileged(new PrivilegedAction(System.getProperty("org.bouncycastle.drbg.entropysource")) {
            final String val$sourceClass;

            {
                this.val$sourceClass = s;
                super();
            }

            @Override
            public Object run() {
                return this.run();
            }

            public EntropySourceProvider run() {
            }
        });
    }

    private static SecureRandom createInitialEntropySource() {
    }

    private static final Object[] findSource() {
    }

    private static byte[] generateDefaultPersonalizationString(byte[] arr_b) {
    }

    private static byte[] generateNonceIVPersonalizationString(byte[] arr_b) {
    }
}

