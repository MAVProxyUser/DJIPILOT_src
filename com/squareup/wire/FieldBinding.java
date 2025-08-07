package com.squareup.wire;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

final class FieldBinding {
    private ProtoAdapter izO;
    public final Label izP;
    private final String izQ;
    private final String izR;
    public final boolean izS;
    private final Field izT;
    private final Field izU;
    private final Method izV;
    private ProtoAdapter izW;
    private ProtoAdapter izX;
    public final String name;
    public final int tag;

    FieldBinding(WireField wireField0, Field field0, Class class0) {
    }

    private static Field Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Class class0, String s) {
    }

    Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Message message0) {
    }

    private static Method Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Class class0, String s, Class class1) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder message$Builder0, Object object0) {
    }

    Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder message$Builder0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder message$Builder0, Object object0) {
    }

    ProtoAdapter adapter() {
    }

    ProtoAdapter cFh() {
        ProtoAdapter protoAdapter0 = this.izW;
        if(protoAdapter0 != null) {
            return protoAdapter0;
        }
        ProtoAdapter protoAdapter1 = ProtoAdapter.sK(this.izR);
        this.izW = protoAdapter1;
        return protoAdapter1;
    }

    ProtoAdapter cFi() {
    }

    boolean isMap() {
        return this.izQ.isEmpty() ^ 1;
    }
}

