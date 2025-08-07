package org.objectweb.asm.util;

import java.io.FileInputStream;
import java.io.PrintWriter;
import java.util.Map;
import org.objectweb.asm.AnnotationVisitor;
import org.objectweb.asm.Attribute;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.FieldVisitor;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.TypePath;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.analysis.Analyzer;

public class CheckClassAdapter extends ClassVisitor {
    private boolean checkDataFlow;
    static Class class$org$objectweb$asm$util$CheckClassAdapter;
    private boolean end;
    private Map labels;
    private boolean outer;
    private boolean source;
    private boolean start;
    private int version;

    static {
    }

    protected CheckClassAdapter(int v, ClassVisitor classVisitor0, boolean z) {
    }

    public CheckClassAdapter(ClassVisitor classVisitor0) {
    }

    public CheckClassAdapter(ClassVisitor classVisitor0, boolean z) {
    }

    static void checkAccess(int v, int v1) {
    }

    private static int checkChar(char c, String s, int v) {
    }

    public static void checkClassSignature(String s) {
        int v = 0;
        if(CheckClassAdapter.getChar(s, 0) == 60) {
            v = CheckClassAdapter.checkFormalTypeParameters(s, 0);
        }
        do {
            v = CheckClassAdapter.checkClassTypeSignature(s, v);
        }
        while(CheckClassAdapter.getChar(s, v) == 76);
        if(v == s.length()) {
            return;
        }
        throw new IllegalArgumentException(s + ": error at index " + v);
    }

    private static int checkClassTypeSignature(String s, int v) {
        int v2;
        for(int v1 = CheckClassAdapter.checkChar('L', s, v); true; v1 = v2 + 1) {
            v2 = CheckClassAdapter.checkIdentifier(s, v1);
            if(CheckClassAdapter.getChar(s, v2) != 0x2F) {
                break;
            }
        }
        if(CheckClassAdapter.getChar(s, v2) == 60) {
            v2 = CheckClassAdapter.checkTypeArguments(s, v2);
        }
        while(CheckClassAdapter.getChar(s, v2) == 46) {
            v2 = CheckClassAdapter.checkIdentifier(s, v2 + 1);
            if(CheckClassAdapter.getChar(s, v2) != 60) {
                continue;
            }
            v2 = CheckClassAdapter.checkTypeArguments(s, v2);
        }
        return CheckClassAdapter.checkChar(';', s, v2);
    }

    public static void checkFieldSignature(String s) {
    }

    private static int checkFieldTypeSignature(String s, int v) {
    }

    private static int checkFormalTypeParameter(String s, int v) {
    }

    private static int checkFormalTypeParameters(String s, int v) {
    }

    private static int checkIdentifier(String s, int v) {
    }

    public static void checkMethodSignature(String s) {
        int v;
        for(v = CheckClassAdapter.checkChar('(', s, (CheckClassAdapter.getChar(s, 0) == 60 ? CheckClassAdapter.checkFormalTypeParameters(s, 0) : 0)); "ZCBSIFJDL[T".indexOf(CheckClassAdapter.getChar(s, v)) != -1; v = CheckClassAdapter.checkTypeSignature(s, v)) {
        }
        int v1 = CheckClassAdapter.checkChar(')', s, v);
        int v2 = CheckClassAdapter.getChar(s, v1) == 86 ? v1 + 1 : CheckClassAdapter.checkTypeSignature(s, v1);
        while(CheckClassAdapter.getChar(s, v2) == 94) {
            if(CheckClassAdapter.getChar(s, v2 + 1) == 76) {
                v2 = CheckClassAdapter.checkClassTypeSignature(s, v2 + 1);
                continue;
            }
            v2 = CheckClassAdapter.checkTypeVariableSignature(s, v2 + 1);
        }
        if(v2 == s.length()) {
            return;
        }
        throw new IllegalArgumentException(s + ": error at index " + v2);
    }

    private void checkState() {
        if(this.start) {
            if(!this.end) {
                return;
            }
            throw new IllegalStateException("Cannot visit member after visitEnd has been called.");
        }
        throw new IllegalStateException("Cannot visit member before visit has been called.");
    }

    private static int checkTypeArgument(String s, int v) {
    }

    private static int checkTypeArguments(String s, int v) {
    }

    static void checkTypeRefAndPath(int v, TypePath typePath0) {
    }

    private static int checkTypeSignature(String s, int v) {
    }

    private static int checkTypeVariableSignature(String s, int v) {
    }

    static Class class$(String s) {
        try {
            return Class.forName(s);
        }
        catch(ClassNotFoundException classNotFoundException0) {
            throw new NoClassDefFoundError(classNotFoundException0.getMessage());
        }
    }

    private static char getChar(String s, int v) {
    }

    private static String getShortName(String s) {
    }

    public static void main(String[] arr_s) throws Exception {
        if(arr_s.length != 1) {
            System.err.println("Verifies the given class.");
            System.err.println("Usage: CheckClassAdapter <fully qualified class name or class file name>");
            return;
        }
        CheckClassAdapter.verify((arr_s[0].endsWith(".class") ? new ClassReader(new FileInputStream(arr_s[0])) : new ClassReader(arr_s[0])), false, new PrintWriter(System.err));
    }

    static void printAnalyzerResult(MethodNode methodNode0, Analyzer analyzer0, PrintWriter printWriter0) {
    }

    public static void verify(ClassReader classReader0, ClassLoader classLoader0, boolean z, PrintWriter printWriter0) {
    }

    public static void verify(ClassReader classReader0, boolean z, PrintWriter printWriter0) {
    }

    @Override  // org.objectweb.asm.ClassVisitor
    public void visit(int v, int v1, String s, String s1, String s2, String[] arr_s) {
    }

    @Override  // org.objectweb.asm.ClassVisitor
    public AnnotationVisitor visitAnnotation(String s, boolean z) {
    }

    @Override  // org.objectweb.asm.ClassVisitor
    public void visitAttribute(Attribute attribute0) {
    }

    @Override  // org.objectweb.asm.ClassVisitor
    public void visitEnd() {
    }

    @Override  // org.objectweb.asm.ClassVisitor
    public FieldVisitor visitField(int v, String s, String s1, String s2, Object object0) {
    }

    @Override  // org.objectweb.asm.ClassVisitor
    public void visitInnerClass(String s, String s1, String s2, int v) {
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

