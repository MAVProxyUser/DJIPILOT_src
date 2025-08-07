package kotlin.reflect;

import java.lang.reflect.Type;

interface TypeImpl extends Type {
    @Override
    String getTypeName();
}

