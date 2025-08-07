package org.objectweb.asm.tree;

import java.util.List;
import org.objectweb.asm.AnnotationVisitor;
import org.objectweb.asm.Attribute;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.FieldVisitor;
import org.objectweb.asm.TypePath;

public class FieldNode extends FieldVisitor {
    public int access;
    public List attrs;
    static Class class$org$objectweb$asm$tree$FieldNode;
    public String desc;
    public List invisibleAnnotations;
    public List invisibleTypeAnnotations;
    public String name;
    public String signature;
    public Object value;
    public List visibleAnnotations;
    public List visibleTypeAnnotations;

    static {
    }

    public FieldNode(int v, int v1, String s, String s1, String s2, Object object0) {
    }

    public FieldNode(int v, String s, String s1, String s2, Object object0) {
    }

    public void accept(ClassVisitor classVisitor0) {
        FieldVisitor fieldVisitor0 = classVisitor0.visitField(this.access, this.name, this.desc, this.signature, this.value);
        if(fieldVisitor0 == null) {
            return;
        }
        int v1 = this.visibleAnnotations == null ? 0 : this.visibleAnnotations.size();
        for(int v2 = 0; v2 < v1; ++v2) {
            AnnotationNode annotationNode0 = (AnnotationNode)this.visibleAnnotations.get(v2);
            annotationNode0.accept(fieldVisitor0.visitAnnotation(annotationNode0.desc, true));
        }
        int v3 = this.invisibleAnnotations == null ? 0 : this.invisibleAnnotations.size();
        for(int v4 = 0; v4 < v3; ++v4) {
            AnnotationNode annotationNode1 = (AnnotationNode)this.invisibleAnnotations.get(v4);
            annotationNode1.accept(fieldVisitor0.visitAnnotation(annotationNode1.desc, false));
        }
        int v5 = this.visibleTypeAnnotations == null ? 0 : this.visibleTypeAnnotations.size();
        for(int v6 = 0; v6 < v5; ++v6) {
            TypeAnnotationNode typeAnnotationNode0 = (TypeAnnotationNode)this.visibleTypeAnnotations.get(v6);
            typeAnnotationNode0.accept(fieldVisitor0.visitTypeAnnotation(typeAnnotationNode0.typeRef, typeAnnotationNode0.typePath, typeAnnotationNode0.desc, true));
        }
        int v7 = this.invisibleTypeAnnotations == null ? 0 : this.invisibleTypeAnnotations.size();
        for(int v8 = 0; v8 < v7; ++v8) {
            TypeAnnotationNode typeAnnotationNode1 = (TypeAnnotationNode)this.invisibleTypeAnnotations.get(v8);
            typeAnnotationNode1.accept(fieldVisitor0.visitTypeAnnotation(typeAnnotationNode1.typeRef, typeAnnotationNode1.typePath, typeAnnotationNode1.desc, false));
        }
        int v9 = this.attrs == null ? 0 : this.attrs.size();
        for(int v = 0; v < v9; ++v) {
            fieldVisitor0.visitAttribute(((Attribute)this.attrs.get(v)));
        }
        fieldVisitor0.visitEnd();
    }

    public void check(int v) {
    }

    static Class class$(String s) {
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

