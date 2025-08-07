package org.bouncycastle.crypto.macs;

import org.bouncycastle.crypto.BlockCipher;
import org.bouncycastle.crypto.CipherParameters;
import org.bouncycastle.crypto.Mac;
import org.bouncycastle.crypto.engines.DESEngine;
import org.bouncycastle.crypto.modes.CBCBlockCipher;
import org.bouncycastle.crypto.paddings.BlockCipherPadding;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.crypto.params.ParametersWithIV;

public class ISO9797Alg3Mac implements Mac {
    private byte[] buf;
    private int bufOff;
    private BlockCipher cipher;
    private KeyParameter lastKey2;
    private KeyParameter lastKey3;
    private byte[] mac;
    private int macSize;
    private BlockCipherPadding padding;

    public ISO9797Alg3Mac(BlockCipher blockCipher0) {
    }

    public ISO9797Alg3Mac(BlockCipher blockCipher0, int v) {
    }

    public ISO9797Alg3Mac(BlockCipher blockCipher0, int v, BlockCipherPadding blockCipherPadding0) {
        if(v % 8 == 0) {
            if((blockCipher0 instanceof DESEngine)) {
                this.cipher = new CBCBlockCipher(blockCipher0);
                this.padding = blockCipherPadding0;
                this.macSize = v / 8;
                this.mac = new byte[blockCipher0.getBlockSize()];
                this.buf = new byte[blockCipher0.getBlockSize()];
                this.bufOff = 0;
                return;
            }
            throw new IllegalArgumentException("cipher must be instance of DESEngine");
        }
        throw new IllegalArgumentException("MAC size must be multiple of 8");
    }

    public ISO9797Alg3Mac(BlockCipher blockCipher0, BlockCipherPadding blockCipherPadding0) {
        this(blockCipher0, blockCipher0.getBlockSize() * 8, blockCipherPadding0);
    }

    @Override  // org.bouncycastle.crypto.Mac
    public int doFinal(byte[] arr_b, int v) {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public String getAlgorithmName() {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public int getMacSize() {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public void init(CipherParameters cipherParameters0) {
        KeyParameter keyParameter0;
        this.reset();
        if(!(cipherParameters0 instanceof KeyParameter) && !(cipherParameters0 instanceof ParametersWithIV)) {
            throw new IllegalArgumentException("params must be an instance of KeyParameter or ParametersWithIV");
        }
        byte[] arr_b = ((cipherParameters0 instanceof KeyParameter) ? ((KeyParameter)cipherParameters0) : ((KeyParameter)((ParametersWithIV)cipherParameters0).getParameters())).getKey();
        if(arr_b.length == 16) {
            keyParameter0 = new KeyParameter(arr_b, 0, 8);
            this.lastKey2 = new KeyParameter(arr_b, 8, 8);
            this.lastKey3 = keyParameter0;
            goto label_13;
        }
        if(arr_b.length == 24) {
            keyParameter0 = new KeyParameter(arr_b, 0, 8);
            this.lastKey2 = new KeyParameter(arr_b, 8, 8);
            this.lastKey3 = new KeyParameter(arr_b, 16, 8);
        label_13:
            if((cipherParameters0 instanceof ParametersWithIV)) {
                this.cipher.init(true, new ParametersWithIV(keyParameter0, ((ParametersWithIV)cipherParameters0).getIV()));
                return;
            }
            this.cipher.init(true, keyParameter0);
            return;
        }
        throw new IllegalArgumentException("Key must be either 112 or 168 bit long");
    }

    @Override  // org.bouncycastle.crypto.Mac
    public void reset() {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public void update(byte b) {
    }

    @Override  // org.bouncycastle.crypto.Mac
    public void update(byte[] arr_b, int v, int v1) {
    }
}

