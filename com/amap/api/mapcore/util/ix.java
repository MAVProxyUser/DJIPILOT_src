package com.amap.api.mapcore.util;

import android.content.Context;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

public class ix extends jb {
    private Context a;
    private String b;
    private hv e;
    private Object[] f;

    public ix(Context context0, jb jb0, hv hv0, String s, Object[] arr_object) {
        super(jb0);
        this.a = context0;
        this.b = s;
        this.e = hv0;
        this.f = arr_object;
    }

    private String a(Context context0) {
    }

    @Override  // com.amap.api.mapcore.util.jb
    protected byte[] a(byte[] arr_b) throws CertificateException, NoSuchAlgorithmException, IOException, BadPaddingException, IllegalBlockSizeException, NoSuchPaddingException, InvalidKeyException, InvalidKeySpecException {
    }

    private String b(Context context0) throws CertificateException, NoSuchAlgorithmException, IOException, BadPaddingException, IllegalBlockSizeException, NoSuchPaddingException, InvalidKeyException, InvalidKeySpecException {
    }
}

