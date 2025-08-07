package com.squareup.wire;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

final class RuntimeEnumAdapter extends ProtoAdapter {
    private Method iAP;
    private final Class type;

    RuntimeEnumAdapter(Class class0) {
    }

    public WireEnum Wwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        WireEnum wireEnum0;
        int v = protoReader0.readVarint32();
        try {
            wireEnum0 = (WireEnum)this.cFu().invoke(null, v);
        }
        catch(InvocationTargetException | IllegalAccessException illegalAccessException0) {
            throw new AssertionError(illegalAccessException0);
        }
        if(wireEnum0 != null) {
            return wireEnum0;
        }
        throw new EnumConstantNotFoundException(v, this.type);
    }

    @Override  // com.squareup.wire.ProtoAdapter
    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
        return this.Wwwwwwwwwwwwwww(protoReader0);
    }

    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WireEnum wireEnum0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, WireEnum wireEnum0) throws IOException {
    }

    @Override  // com.squareup.wire.ProtoAdapter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
    }

    private Method cFu() {
        Method method0 = this.iAP;
        if(method0 != null) {
            return method0;
        }
        try {
            Method method1 = this.type.getMethod("fromValue", Integer.TYPE);
            this.iAP = method1;
            return method1;
        }
        catch(NoSuchMethodException noSuchMethodException0) {
            throw new AssertionError(noSuchMethodException0);
        }
    }

    @Override  // com.squareup.wire.ProtoAdapter
    public int ed(Object object0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
    }
}

