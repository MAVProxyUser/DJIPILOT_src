package org.objectweb.asm.tree;

import java.util.List;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.TypePath;

public class LocalVariableAnnotationNode extends TypeAnnotationNode {
    public List end;
    public List index;
    public List start;

    public LocalVariableAnnotationNode(int v, int v1, TypePath typePath0, LabelNode[] arr_labelNode, LabelNode[] arr_labelNode1, int[] arr_v, String s) {
    }

    public LocalVariableAnnotationNode(int v, TypePath typePath0, LabelNode[] arr_labelNode, LabelNode[] arr_labelNode1, int[] arr_v, String s) {
    }

    public void accept(MethodVisitor methodVisitor0, boolean z) {
    }
}

