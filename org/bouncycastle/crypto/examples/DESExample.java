package org.bouncycastle.crypto.examples;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import org.bouncycastle.crypto.CryptoException;
import org.bouncycastle.crypto.paddings.PaddedBufferedBlockCipher;
import org.bouncycastle.crypto.params.KeyParameter;
import org.bouncycastle.util.encoders.Hex;

public class DESExample {
    private PaddedBufferedBlockCipher cipher;
    private boolean encrypt;
    private BufferedInputStream in;
    private byte[] key;
    private BufferedOutputStream out;

    public DESExample() {
        this.encrypt = true;
        this.cipher = null;
        this.in = null;
        this.out = null;
        this.key = null;
    }

    public DESExample(String s, String s1, String s2, boolean z) {
    }

    public static void main(String[] arr_s) {
    }

    private void performDecrypt(byte[] arr_b) {
        this.cipher.init(false, new KeyParameter(arr_b));
        BufferedReader bufferedReader0 = new BufferedReader(new InputStreamReader(this.in));
        byte[] arr_b1 = null;
        try {
            while(true) {
            label_3:
                String s = bufferedReader0.readLine();
                if(s == null) {
                    goto label_11;
                }
                byte[] arr_b2 = Hex.decode(s);
                arr_b1 = new byte[this.cipher.getOutputSize(arr_b2.length)];
                int v = this.cipher.processBytes(arr_b2, 0, arr_b2.length, arr_b1, 0);
                if(v <= 0) {
                    break;
                }
                this.out.write(arr_b1, 0, v);
            }
        }
        catch(IOException iOException0) {
            goto label_16;
        }
        goto label_3;
        try {
        label_11:
            int v1 = this.cipher.doFinal(arr_b1, 0);
            if(v1 > 0) {
                this.out.write(arr_b1, 0, v1);
                return;
            }
            return;
        }
        catch(CryptoException unused_ex) {
            return;
        }
        catch(IOException iOException0) {
        }
    label_16:
        iOException0.printStackTrace();
    }

    private void performEncrypt(byte[] arr_b) {
    }

    private void process() {
    }
}

