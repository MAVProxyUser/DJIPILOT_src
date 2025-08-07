package com.squareup.wire;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

final class RuntimeMessageAdapter extends ProtoAdapter {
    private static final String iAQ;
    private final Class iAR;
    private final Class iAS;
    private final Map iAT;

    RuntimeMessageAdapter(Class class0, Class class1, Map map0) {
    }

    private static Class Kkkkkkkk(Class class0) {
        try {
            return Class.forName((class0.getName() + "$Builder"));
        }
        catch(ClassNotFoundException unused_ex) {
            throw new IllegalArgumentException("No builder class found for message type " + class0.getName());
        }
    }

    static RuntimeMessageAdapter Kkkkkkkkk(Class class0) {
        Class class1 = RuntimeMessageAdapter.Kkkkkkkk(class0);
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        Field[] arr_field = class0.getDeclaredFields();
        for(int v = 0; v < arr_field.length; ++v) {
            Field field0 = arr_field[v];
            WireField wireField0 = (WireField)field0.getAnnotation(WireField.class);
            if(wireField0 != null) {
                linkedHashMap0.put(Integer.valueOf(wireField0.tag()), new FieldBinding(wireField0, field0, class1));
            }
        }
        return new RuntimeMessageAdapter(class0, class1, Collections.unmodifiableMap(linkedHashMap0));
    }

    public Message Wwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
    }

    public String Wwwwwwwwwwwwwwwwwwwwwwwwwww(Message message0) {
    }

    public Message Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Message message0) {
    }

    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Message message0) {
        int v = message0.cachedSerializedSize;
        if(v != 0) {
            return v;
        }
        int v1 = 0;
        for(Object object0: this.iAT.values()) {
            FieldBinding fieldBinding0 = (FieldBinding)object0;
            Object object1 = fieldBinding0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(message0);
            if(object1 == null) {
                continue;
            }
            v1 += fieldBinding0.adapter().Wwwwwwwwwwwwwwwwwwwwwwwww(fieldBinding0.tag, object1);
        }
        int v2 = v1 + message0.unknownFields().size();
        message0.cachedSerializedSize = v2;
        return v2;
    }

    @Override  // com.squareup.wire.ProtoAdapter
    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoReader protoReader0) throws IOException {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Message message0) throws IOException {
    }

    @Override  // com.squareup.wire.ProtoAdapter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ProtoWriter protoWriter0, Object object0) throws IOException {
    }

    Map cFv() {
    }

    @Override  // com.squareup.wire.ProtoAdapter
    public int ed(Object object0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Message)object0));
    }

    @Override  // com.squareup.wire.ProtoAdapter
    public Object ee(Object object0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
        return this.iAR.hashCode();
    }

    Builder newBuilder() {
    }

    @Override  // com.squareup.wire.ProtoAdapter
    public String toString(Object object0) {
    }
}

