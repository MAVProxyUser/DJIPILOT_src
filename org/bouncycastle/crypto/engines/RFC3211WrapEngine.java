package org.bouncycastle.crypto.engines;

import java.security.SecureRandom;
import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.Wrapper;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.crypto.params.ParametersWithIV;

public class RFC3211WrapEngine implements Wrapper {
    private CBCBlockCipher engine;
    private boolean forWrapping;
    private ParametersWithIV param;
    private SecureRandom rand;

    public RFC3211WrapEngine(BlockCipher blockCipher0) {
    }

    @Override  // org.bouncycastle.crypto.Wrapper
    public String getAlgorithmName() {
    }

    @Override  // org.bouncycastle.crypto.Wrapper
    public void init(boolean z, CipherParameters cipherParameters0) {
    }

    @Override  // org.bouncycastle.crypto.Wrapper
    public byte[] unwrap(byte[] arr_b, int v, int v1) throws InvalidCipherTextException {
        if(!this.forWrapping) {
            int v2 = this.engine.getBlockSize();
            if(v1 >= v2 * 2) {
                byte[] arr_b1 = new byte[v1];
                byte[] arr_b2 = new byte[v2];
                System.arraycopy(arr_b, v, arr_b1, 0, v1);
                System.arraycopy(arr_b, v, arr_b2, 0, arr_b2.length);
                this.engine.init(false, new ParametersWithIV(this.param.getParameters(), arr_b2));
                for(int v4 = v2; v4 < arr_b1.length; v4 += v2) {
                    this.engine.processBlock(arr_b1, v4, arr_b1, v4);
                }
                System.arraycopy(arr_b1, arr_b1.length - arr_b2.length, arr_b2, 0, arr_b2.length);
                this.engine.init(false, new ParametersWithIV(this.param.getParameters(), arr_b2));
                this.engine.processBlock(arr_b1, 0, arr_b1, 0);
                this.engine.init(false, this.param);
                for(int v5 = 0; v5 < arr_b1.length; v5 += v2) {
                    this.engine.processBlock(arr_b1, v5, arr_b1, v5);
                }
                if((arr_b1[0] & 0xFF) <= arr_b1.length - 4) {
                    byte[] arr_b3 = new byte[arr_b1[0] & 0xFF];
                    System.arraycopy(arr_b1, 4, arr_b3, 0, ((int)arr_b1[0]));
                    int v6 = 0;
                    for(int v3 = 0; v3 != 3; ++v3) {
                        v6 |= ((byte)(~arr_b1[v3 + 1])) ^ arr_b3[v3];
                    }
                    if(v6 == 0) {
                        return arr_b3;
                    }
                    throw new InvalidCipherTextException("wrapped key fails checksum");
                }
                throw new InvalidCipherTextException("wrapped key corrupted");
            }
            throw new InvalidCipherTextException("input too short");
        }
        throw new IllegalStateException("not set for unwrapping");
    }

    @Override  // org.bouncycastle.crypto.Wrapper
    public byte[] wrap(byte[] arr_b, int v, int v1) {
        if(this.forWrapping) {
            this.engine.init(true, this.param);
            int v2 = this.engine.getBlockSize();
            int v3 = v2 * 2;
            if(v1 + 4 >= v3) {
                v3 = (v1 + 4) % v2 == 0 ? v1 + 4 : ((v1 + 4) / v2 + 1) * v2;
            }
            byte[] arr_b1 = new byte[v3];
            arr_b1[0] = (byte)v1;
            arr_b1[1] = (byte)(~arr_b[v]);
            arr_b1[2] = (byte)(~arr_b[v + 1]);
            arr_b1[3] = (byte)(~arr_b[v + 2]);
            System.arraycopy(arr_b, v, arr_b1, 4, v1);
            byte[] arr_b2 = new byte[arr_b1.length - (v1 + 4)];
            this.rand.nextBytes(arr_b2);
            System.arraycopy(arr_b2, 0, arr_b1, v1 + 4, arr_b2.length);
            for(int v5 = 0; v5 < arr_b1.length; v5 += v2) {
                this.engine.processBlock(arr_b1, v5, arr_b1, v5);
            }
            for(int v4 = 0; v4 < arr_b1.length; v4 += v2) {
                this.engine.processBlock(arr_b1, v4, arr_b1, v4);
            }
            return arr_b1;
        }
        throw new IllegalStateException("not set for wrapping");
    }
}

