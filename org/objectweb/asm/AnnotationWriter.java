package org.objectweb.asm;

final class AnnotationWriter extends AnnotationVisitor {
    private final ClassWriter a;
    private int b;
    private final boolean c;
    private final ByteVector d;
    private final ByteVector e;
    private final int f;
    AnnotationWriter g;
    AnnotationWriter h;

    AnnotationWriter(ClassWriter classWriter0, boolean z, ByteVector byteVector0, ByteVector byteVector1, int v) {
    }

    static void a(int v, TypePath typePath0, ByteVector byteVector0) {
    }

    static void a(AnnotationWriter[] arr_annotationWriter, int v, ByteVector byteVector0) {
    }

    int a() {
    }

    void a(ByteVector byteVector0) {
        int v = 2;
        int v1 = 0;
        AnnotationWriter annotationWriter0 = null;
        for(AnnotationWriter annotationWriter1 = this; annotationWriter1 != null; annotationWriter1 = annotationWriter1.g) {
            ++v1;
            v += annotationWriter1.d.b;
            annotationWriter1.visitEnd();
            annotationWriter1.h = annotationWriter0;
            annotationWriter0 = annotationWriter1;
        }
        byteVector0.putInt(v);
        byteVector0.putShort(v1);
        while(annotationWriter0 != null) {
            byteVector0.putByteArray(annotationWriter0.d.a, 0, annotationWriter0.d.b);
            annotationWriter0 = annotationWriter0.h;
        }
    }

    @Override  // org.objectweb.asm.AnnotationVisitor
    public void visit(String s, Object object0) {
    }

    @Override  // org.objectweb.asm.AnnotationVisitor
    public AnnotationVisitor visitAnnotation(String s, String s1) {
    }

    @Override  // org.objectweb.asm.AnnotationVisitor
    public AnnotationVisitor visitArray(String s) {
    }

    @Override  // org.objectweb.asm.AnnotationVisitor
    public void visitEnd() {
    }

    @Override  // org.objectweb.asm.AnnotationVisitor
    public void visitEnum(String s, String s1, String s2) {
    }
}

