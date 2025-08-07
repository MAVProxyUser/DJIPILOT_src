package org.parboiled.transform;

import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.List;
import org.objectweb.asm.Label;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.tree.FieldNode;
import org.parboiled.common.Base64;
import org.parboiled.common.Preconditions;
import org.parboiled.common.StringUtils;

class InstructionGroupPreparer implements RuleMethodProcessor {
    static class MD5Digester extends MethodVisitor {
        private static ByteBuffer buffer;
        private static MessageDigest digest;
        private final List labels;
        private final String parserClassName;

        public MD5Digester(String s) {
        }

        private void digest() {
        }

        private void ensureRemaining(int v) {
        }

        public byte[] getMD5Hash() {
        }

        private void update(int v) {
        }

        private void update(String s) {
            if(StringUtils.isNotEmpty(s)) {
                int v = s.length();
                this.ensureRemaining(v * 2);
                for(int v1 = 0; v1 < v; ++v1) {
                    MD5Digester.buffer.putChar(s.charAt(v1));
                }
            }
        }

        private void update(Label label0) {
            int v = this.labels.indexOf(label0);
            if(v == -1) {
                v = this.labels.size();
                this.labels.add(label0);
            }
            this.update(v);
        }

        public void visitField(FieldNode fieldNode0) {
            this.update(fieldNode0.name);
            this.update(fieldNode0.desc);
            this.update(fieldNode0.signature);
        }

        @Override  // org.objectweb.asm.MethodVisitor
        public void visitFieldInsn(int v, String s, String s1, String s2) {
        }

        @Override  // org.objectweb.asm.MethodVisitor
        public void visitIincInsn(int v, int v1) {
        }

        @Override  // org.objectweb.asm.MethodVisitor
        public void visitInsn(int v) {
        }

        @Override  // org.objectweb.asm.MethodVisitor
        public void visitIntInsn(int v, int v1) {
        }

        @Override  // org.objectweb.asm.MethodVisitor
        public void visitJumpInsn(int v, Label label0) {
        }

        @Override  // org.objectweb.asm.MethodVisitor
        public void visitLabel(Label label0) {
        }

        @Override  // org.objectweb.asm.MethodVisitor
        public void visitLdcInsn(Object object0) {
        }

        @Override  // org.objectweb.asm.MethodVisitor
        public void visitLookupSwitchInsn(Label label0, int[] arr_v, Label[] arr_label) {
        }

        @Override  // org.objectweb.asm.MethodVisitor
        public void visitMethodInsn(int v, String s, String s1, String s2) {
        }

        @Override  // org.objectweb.asm.MethodVisitor
        public void visitMultiANewArrayInsn(String s, int v) {
        }

        @Override  // org.objectweb.asm.MethodVisitor
        public void visitTableSwitchInsn(int v, int v1, Label label0, Label[] arr_label) {
        }

        @Override  // org.objectweb.asm.MethodVisitor
        public void visitTryCatchBlock(Label label0, Label label1, Label label2, String s) {
        }

        @Override  // org.objectweb.asm.MethodVisitor
        public void visitTypeInsn(int v, String s) {
        }

        @Override  // org.objectweb.asm.MethodVisitor
        public void visitVarInsn(int v, int v1) {
        }
    }

    private static final Base64 CUSTOM_BASE64;
    private RuleMethod method;

    static {
    }

    @Override  // org.parboiled.transform.RuleMethodProcessor
    public boolean appliesTo(ParserClassNode parserClassNode0, RuleMethod ruleMethod0) {
    }

    private void extractFields(InstructionGroup instructionGroup0) {
    }

    private void extractInstructions(InstructionGroup instructionGroup0) {
    }

    private void name(InstructionGroup instructionGroup0, ParserClassNode parserClassNode0) {
        synchronized(this) {
            MD5Digester instructionGroupPreparer$MD5Digester0 = new MD5Digester(parserClassNode0.name);
            instructionGroup0.getInstructions().accept(instructionGroupPreparer$MD5Digester0);
            for(Object object0: instructionGroup0.getFields()) {
                instructionGroupPreparer$MD5Digester0.visitField(((FieldNode)object0));
            }
            byte[] arr_b = instructionGroupPreparer$MD5Digester0.getMD5Hash();
            byte[] arr_b1 = new byte[12];
            System.arraycopy(arr_b, 0, arr_b1, 0, 12);
            instructionGroup0.setName((instructionGroup0.getRoot().isActionRoot() ? "Action$" : "VarInit$") + InstructionGroupPreparer.CUSTOM_BASE64.encodeToString(arr_b1, false));
        }
    }

    @Override  // org.parboiled.transform.RuleMethodProcessor
    public void process(ParserClassNode parserClassNode0, RuleMethod ruleMethod0) {
        this.method = (RuleMethod)Preconditions.checkArgNotNull(ruleMethod0, "method");
        for(Object object0: ruleMethod0.getGroups()) {
            this.extractInstructions(((InstructionGroup)object0));
            this.extractFields(((InstructionGroup)object0));
            this.name(((InstructionGroup)object0), parserClassNode0);
        }
    }
}

