package com.amap.api.services.a;

import android.content.Context;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

public class dq extends du {
    private Context a;
    private String b;
    private cs e;
    private Object[] f;

    public dq(Context context0, du du0, cs cs0, String s, Object[] arr_object) {
    }

    private String a(Context context0) {
    }

    @Override  // com.amap.api.services.a.du
    protected byte[] a(byte[] arr_b) throws CertificateException, NoSuchAlgorithmException, IOException, BadPaddingException, IllegalBlockSizeException, NoSuchPaddingException, InvalidKeyException, InvalidKeySpecException {
    }

    private String b(Context context0) throws CertificateException, NoSuchAlgorithmException, IOException, BadPaddingException, IllegalBlockSizeException, NoSuchPaddingException, InvalidKeyException, InvalidKeySpecException {
        String s = this.a(context0);
        return bq.a(this.e.b(bq.a(s)));
    }
}

