package org.objectweb.asm.tree;

import org.objectweb.asm.TypePath;

public class TypeAnnotationNode extends AnnotationNode {
    static Class class$org$objectweb$asm$tree$TypeAnnotationNode;
    public TypePath typePath;
    public int typeRef;

    static {
    }

    public TypeAnnotationNode(int v, int v1, TypePath typePath0, String s) {
    }

    public TypeAnnotationNode(int v, TypePath typePath0, String s) {
    }

    @Override  // org.objectweb.asm.tree.AnnotationNode
    static Class class$(String s) {
        try {
            return Class.forName(s);
        }
        catch(ClassNotFoundException classNotFoundException0) {
            throw new NoClassDefFoundError(classNotFoundException0.getMessage());
        }
    }
}

