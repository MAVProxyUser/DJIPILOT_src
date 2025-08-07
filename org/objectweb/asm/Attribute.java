package org.objectweb.asm;

public class Attribute {
    Attribute a;
    byte[] b;
    public final String type;

    protected Attribute(String s) {
    }

    final int a() {
    }

    final int a(ClassWriter classWriter0, byte[] arr_b, int v, int v1, int v2) {
    }

    final void a(ClassWriter classWriter0, byte[] arr_b, int v, int v1, int v2, ByteVector byteVector0) {
    }

    protected Label[] getLabels() {
        return null;
    }

    public boolean isCodeAttribute() {
    }

    public boolean isUnknown() {
    }

    protected Attribute read(ClassReader classReader0, int v, int v1, char[] arr_c, int v2, Label[] arr_label) {
    }

    protected ByteVector write(ClassWriter classWriter0, byte[] arr_b, int v, int v1, int v2) {
        ByteVector byteVector0 = new ByteVector();
        byteVector0.a = this.b;
        byteVector0.b = this.b.length;
        return byteVector0;
    }
}

