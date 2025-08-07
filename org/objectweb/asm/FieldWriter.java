package org.objectweb.asm;

final class FieldWriter extends FieldVisitor {
    private final ClassWriter b;
    private final int c;
    private final int d;
    private final int e;
    private int f;
    private int g;
    private AnnotationWriter h;
    private AnnotationWriter i;
    private Attribute j;
    private AnnotationWriter k;
    private AnnotationWriter l;

    FieldWriter(ClassWriter classWriter0, int v, String s, String s1, String s2, Object object0) {
    }

    int a() {
    }

    void a(ByteVector byteVector0) {
    }

    @Override  // org.objectweb.asm.FieldVisitor
    public AnnotationVisitor visitAnnotation(String s, boolean z) {
    }

    @Override  // org.objectweb.asm.FieldVisitor
    public void visitAttribute(Attribute attribute0) {
    }

    @Override  // org.objectweb.asm.FieldVisitor
    public void visitEnd() {
    }

    @Override  // org.objectweb.asm.FieldVisitor
    public AnnotationVisitor visitTypeAnnotation(int v, TypePath typePath0, String s, boolean z) {
        ByteVector byteVector0 = new ByteVector();
        AnnotationWriter.a(v, typePath0, byteVector0);
        byteVector0.putShort(this.b.newUTF8(s)).putShort(0);
        AnnotationWriter annotationWriter0 = new AnnotationWriter(this.b, true, byteVector0, byteVector0, byteVector0.b - 2);
        if(z) {
            annotationWriter0.g = this.k;
            this.k = annotationWriter0;
            return annotationWriter0;
        }
        annotationWriter0.g = this.l;
        this.l = annotationWriter0;
        return annotationWriter0;
    }
}

