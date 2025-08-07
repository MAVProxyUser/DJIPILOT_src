package org.bouncycastle.crypto.prng;

public class ThreadedSeedGenerator {
    class SeedGenerator implements Runnable {
        private volatile int counter;
        private volatile boolean stop;

        private SeedGenerator(ThreadedSeedGenerator threadedSeedGenerator0) {
        }

        SeedGenerator(org.bouncycastle.crypto.prng.ThreadedSeedGenerator.1 threadedSeedGenerator$10) {
        }

        public byte[] generateSeed(int v, boolean z) {
            Thread thread0 = new Thread(this);
            byte[] arr_b = new byte[v];
            this.counter = 0;
            this.stop = false;
            thread0.start();
            if(!z) {
                v *= 8;
            }
            int v2 = 0;
            for(int v1 = 0; v1 < v; ++v1) {
                while(this.counter == v2) {
                    try {
                        Thread.sleep(1L);
                    }
                    catch(InterruptedException unused_ex) {
                    }
                }
                v2 = this.counter;
                if(z) {
                    arr_b[v1] = (byte)(v2 & 0xFF);
                }
                else {
                    arr_b[v1 / 8] = (byte)(arr_b[v1 / 8] << 1 | v2 & 1);
                }
            }
            this.stop = true;
            return arr_b;
        }

        @Override
        public void run() {
            while(!this.stop) {
                ++this.counter;
            }
        }
    }

    public byte[] generateSeed(int v, boolean z) {
    }

    class org.bouncycastle.crypto.prng.ThreadedSeedGenerator.1 {
    }

}

