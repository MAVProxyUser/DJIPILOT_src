package org.objectweb.asm.tree;

import java.util.List;
import java.util.Map;
import org.objectweb.asm.MethodVisitor;

public class FrameNode extends AbstractInsnNode {
    public List local;
    public List stack;
    public int type;

    private FrameNode() {
    }

    public FrameNode(int v, int v1, Object[] arr_object, int v2, Object[] arr_object1) {
    }

    @Override  // org.objectweb.asm.tree.AbstractInsnNode
    public void accept(MethodVisitor methodVisitor0) {
        switch(this.type) {
            case -1: 
            case 0: {
                methodVisitor0.visitFrame(this.type, this.local.size(), FrameNode.asArray(this.local), this.stack.size(), FrameNode.asArray(this.stack));
                return;
            }
            case 1: {
                methodVisitor0.visitFrame(1, this.local.size(), FrameNode.asArray(this.local), 0, null);
                return;
            }
            case 2: {
                methodVisitor0.visitFrame(2, this.local.size(), null, 0, null);
                return;
            }
            case 3: {
                methodVisitor0.visitFrame(3, 0, null, 0, null);
                return;
            }
            case 4: {
                methodVisitor0.visitFrame(4, 0, null, 1, FrameNode.asArray(this.stack));
                return;
            }
            default: {
                return;
            }
        }
    }

    private static Object[] asArray(List list0) {
    }

    private static List asList(int v, Object[] arr_object) {
    }

    @Override  // org.objectweb.asm.tree.AbstractInsnNode
    public AbstractInsnNode clone(Map map0) {
    }

    @Override  // org.objectweb.asm.tree.AbstractInsnNode
    public int getType() {
    }
}

