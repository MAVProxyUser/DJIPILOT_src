package org.parboiled.transform;

import java.io.IOException;
import org.objectweb.asm.AnnotationVisitor;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.MethodVisitor;

class ClassNodeInitializer extends ClassVisitor {
    private ParserClassNode classNode;
    private boolean hasBuildParseTree;
    private boolean hasDontLabelAnnotation;
    private boolean hasExplicitActionOnlyAnnotation;
    private boolean hasSkipActionsInPredicates;
    private Class ownerClass;

    public void process(ParserClassNode parserClassNode0) throws IOException {
    }

    @Override  // org.objectweb.asm.ClassVisitor
    public void visit(int v, int v1, String s, String s1, String s2, String[] arr_s) {
    }

    @Override  // org.objectweb.asm.ClassVisitor
    public AnnotationVisitor visitAnnotation(String s, boolean z) {
    }

    @Override  // org.objectweb.asm.ClassVisitor
    public void visitEnd() {
    }

    @Override  // org.objectweb.asm.ClassVisitor
    public MethodVisitor visitMethod(int v, String s, String s1, String s2, String[] arr_s) {
    }

    @Override  // org.objectweb.asm.ClassVisitor
    public void visitSource(String s, String s1) {
    }
}

