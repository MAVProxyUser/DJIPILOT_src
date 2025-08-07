package org.objectweb.asm.tree.analysis;

import java.util.List;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;

class Subroutine {
    boolean[] access;
    List callers;
    LabelNode start;

    private Subroutine() {
    }

    Subroutine(LabelNode labelNode0, int v, JumpInsnNode jumpInsnNode0) {
    }

    public Subroutine copy() {
    }

    public boolean merge(Subroutine subroutine0) throws AnalyzerException {
        boolean z = false;
        for(int v1 = 0; true; ++v1) {
            boolean[] arr_z = this.access;
            if(v1 >= arr_z.length) {
                break;
            }
            if((subroutine0.access[v1]) && !arr_z[v1]) {
                arr_z[v1] = true;
                z = true;
            }
        }
        if(subroutine0.start == this.start) {
            for(int v = 0; v < subroutine0.callers.size(); ++v) {
                JumpInsnNode jumpInsnNode0 = (JumpInsnNode)subroutine0.callers.get(v);
                if(!this.callers.contains(jumpInsnNode0)) {
                    this.callers.add(jumpInsnNode0);
                    z = true;
                }
            }
        }
        return z;
    }
}

