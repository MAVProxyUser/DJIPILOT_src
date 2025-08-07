package org.objectweb.asm.tree;

import java.util.ArrayList;
import java.util.List;
import org.objectweb.asm.AnnotationVisitor;
import org.objectweb.asm.Attribute;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.FieldVisitor;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.TypePath;

public class ClassNode extends ClassVisitor {
    public int access;
    public List attrs;
    static Class class$org$objectweb$asm$tree$ClassNode;
    public List fields;
    public List innerClasses;
    public List interfaces;
    public List invisibleAnnotations;
    public List invisibleTypeAnnotations;
    public List methods;
    public String name;
    public String outerClass;
    public String outerMethod;
    public String outerMethodDesc;
    public String signature;
    public String sourceDebug;
    public String sourceFile;
    public String superName;
    public int version;
    public List visibleAnnotations;
    public List visibleTypeAnnotations;

    static {
    }

    public ClassNode() {
    }

    public ClassNode(int v) {
    }

    public void accept(ClassVisitor classVisitor0) {
    }

    public void check(int v) {
    }

    static Class class$(String s) {
    }

    @Override  // org.objectweb.asm.ClassVisitor
    public void visit(int v, int v1, String s, String s1, String s2, String[] arr_s) {
    }

    @Override  // org.objectweb.asm.ClassVisitor
    public AnnotationVisitor visitAnnotation(String s, boolean z) {
    }

    @Override  // org.objectweb.asm.ClassVisitor
    public void visitAttribute(Attribute attribute0) {
        if(this.attrs == null) {
            this.attrs = new ArrayList(1);
        }
        this.attrs.add(attribute0);
    }

    @Override  // org.objectweb.asm.ClassVisitor
    public void visitEnd() {
    }

    @Override  // org.objectweb.asm.ClassVisitor
    public FieldVisitor visitField(int v, String s, String s1, String s2, Object object0) {
    }

    @Override  // org.objectweb.asm.ClassVisitor
    public void visitInnerClass(String s, String s1, String s2, int v) {
        InnerClassNode innerClassNode0 = new InnerClassNode(s, s1, s2, v);
        this.innerClasses.add(innerClassNode0);
    }

    @Override  // org.objectweb.asm.ClassVisitor
    public MethodVisitor visitMethod(int v, String s, String s1, String s2, String[] arr_s) {
    }

    @Override  // org.objectweb.asm.ClassVisitor
    public void visitOuterClass(String s, String s1, String s2) {
    }

    @Override  // org.objectweb.asm.ClassVisitor
    public void visitSource(String s, String s1) {
    }

    @Override  // org.objectweb.asm.ClassVisitor
    public AnnotationVisitor visitTypeAnnotation(int v, TypePath typePath0, String s, boolean z) {
    }
}

