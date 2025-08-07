package com.davemorrissey.labs.subscaleview.decoder;

import android.graphics.Bitmap.Config;
import java.lang.reflect.InvocationTargetException;

public class CompatDecoderFactory implements DecoderFactory {
    private final Bitmap.Config bitmapConfig;
    private final Class clazz;

    public CompatDecoderFactory(Class class0) {
    }

    public CompatDecoderFactory(Class class0, Bitmap.Config bitmap$Config0) {
    }

    @Override  // com.davemorrissey.labs.subscaleview.decoder.DecoderFactory
    public Object make() throws IllegalAccessException, InstantiationException, NoSuchMethodException, InvocationTargetException {
    }
}

