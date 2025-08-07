package com.davemorrissey.labs.subscaleview.decoder;

import java.lang.reflect.InvocationTargetException;

public interface DecoderFactory {
    Object make() throws IllegalAccessException, InstantiationException, NoSuchMethodException, InvocationTargetException;
}

