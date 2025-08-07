package com.amazonaws.services.s3.internal;

import com.amazonaws.services.s3.internal.crypto.CipherFactory;
import java.io.FilterInputStream;
import java.io.InputStream;

public class RepeatableCipherInputStream extends AbstractRepeatableCipherInputStream {
    public RepeatableCipherInputStream(InputStream inputStream0, CipherFactory cipherFactory0) {
    }

    protected FilterInputStream createCipherInputStream(InputStream inputStream0, CipherFactory cipherFactory0) {
        return RepeatableCipherInputStream.newCipherInputStream(inputStream0, cipherFactory0);
    }

    @Override  // com.amazonaws.services.s3.internal.AbstractRepeatableCipherInputStream
    protected FilterInputStream createCipherInputStream(InputStream inputStream0, Object object0) {
    }

    private static FilterInputStream newCipherInputStream(InputStream inputStream0, CipherFactory cipherFactory0) {
    }
}

