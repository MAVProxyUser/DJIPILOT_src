package com.amazonaws.internal.keyvaluestore;

import java.security.Key;

interface KeyProvider {
    void deleteKey(String arg1);

    Key generateKey(String arg1) throws KeyNotGeneratedException;

    Key retrieveKey(String arg1) throws KeyNotFoundException;
}

