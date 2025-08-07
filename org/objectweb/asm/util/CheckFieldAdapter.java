package org.objectweb.asm.util;

import org.objectweb.asm.AnnotationVisitor;
import org.objectweb.asm.Attribute;
import org.objectweb.asm.FieldVisitor;
import org.objectweb.asm.TypePath;

public class CheckFieldAdapter extends FieldVisitor {
    static Class class$org$objectweb$asm$util$CheckFieldAdapter;
    private boolean end;

    static {
    }

    protected CheckFieldAdapter(int v, FieldVisitor fieldVisitor0) {
    }

    public CheckFieldAdapter(FieldVisitor fieldVisitor0) {
    }

    private void checkEnd() {
    }

    static Class class$(String s) {
        try {
            return Class.forName(s);
        }
        catch(ClassNotFoundException classNotFoundException0) {
            throw new NoClassDefFoundError(classNotFoundException0.getMessage());
        }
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
    }
}

