package org.parboiled.transform;

import java.util.List;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.InsnNode;
import org.objectweb.asm.tree.IntInsnNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.TypeInsnNode;
import org.objectweb.asm.tree.VarInsnNode;

class CachingGenerator implements RuleMethodProcessor {
    public static class Arguments {
        private final Object[] params;

        public Arguments(Object[] arr_object) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override
        public int hashCode() {
        }

        private void unroll(Object[] arr_object, List list0) {
        }
    }

    private String cacheFieldName;
    private ParserClassNode classNode;
    private AbstractInsnNode current;
    private InsnList instructions;
    private RuleMethod method;

    @Override  // org.parboiled.transform.RuleMethodProcessor
    public boolean appliesTo(ParserClassNode parserClassNode0, RuleMethod ruleMethod0) {
    }

    private String findUnusedCacheFieldName() {
    }

    private void generateArmProxyMatcher() {
    }

    private void generateCacheHitReturn() {
        this.generateGetFromCache();
        this.insert(new InsnNode(89));
        LabelNode labelNode0 = new LabelNode();
        this.insert(new JumpInsnNode(0xC6, labelNode0));
        this.insert(new InsnNode(0xB0));
        this.insert(labelNode0);
        this.insert(new InsnNode(87));
    }

    private void generateGetFromCache() {
    }

    private void generatePushNewParameterObjectArray(Type[] arr_type) {
        this.insert(new IntInsnNode(16, arr_type.length));
        this.insert(new TypeInsnNode(0xBD, "java/lang/Object"));
        for(int v = 0; v < arr_type.length; ++v) {
            this.insert(new InsnNode(89));
            this.insert(new IntInsnNode(16, v));
            this.generatePushParameterAsObject(arr_type, v);
            this.insert(new InsnNode(83));
        }
    }

    private void generatePushParameterAsObject(Type[] arr_type, int v) {
        switch(arr_type[v].getSort()) {
            case 1: {
                this.insert(new VarInsnNode(21, v + 1));
                this.insert(new MethodInsnNode(0xB8, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;"));
                return;
            }
            case 2: {
                this.insert(new VarInsnNode(21, v + 1));
                this.insert(new MethodInsnNode(0xB8, "java/lang/Character", "valueOf", "(C)Ljava/lang/Character;"));
                return;
            }
            case 3: {
                this.insert(new VarInsnNode(21, v + 1));
                this.insert(new MethodInsnNode(0xB8, "java/lang/Byte", "valueOf", "(B)Ljava/lang/Byte;"));
                return;
            }
            case 4: {
                this.insert(new VarInsnNode(21, v + 1));
                this.insert(new MethodInsnNode(0xB8, "java/lang/Short", "valueOf", "(S)Ljava/lang/Short;"));
                return;
            }
            case 5: {
                this.insert(new VarInsnNode(21, v + 1));
                this.insert(new MethodInsnNode(0xB8, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;"));
                return;
            }
            case 6: {
                this.insert(new VarInsnNode(23, v + 1));
                this.insert(new MethodInsnNode(0xB8, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;"));
                return;
            }
            case 7: {
                this.insert(new VarInsnNode(22, v + 1));
                this.insert(new MethodInsnNode(0xB8, "java/lang/Long", "valueOf", "(J)Ljava/lang/Long;"));
                return;
            }
            case 8: {
                this.insert(new VarInsnNode(24, v + 1));
                this.insert(new MethodInsnNode(0xB8, "java/lang/Double", "valueOf", "(D)Ljava/lang/Double;"));
                return;
            }
            case 9: 
            case 10: {
                this.insert(new VarInsnNode(25, v + 1));
                return;
            }
            default: {
                throw new IllegalStateException();
            }
        }
    }

    private void generateStoreInCache() {
    }

    private void generateStoreNewProxyMatcher() {
    }

    public boolean hasField(String s) {
    }

    private void insert(AbstractInsnNode abstractInsnNode0) {
    }

    @Override  // org.parboiled.transform.RuleMethodProcessor
    public void process(ParserClassNode parserClassNode0, RuleMethod ruleMethod0) throws Exception {
    }

    private void seekToReturnInstruction() {
    }
}

