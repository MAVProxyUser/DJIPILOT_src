package org.parboiled.transform;

import java.util.List;
import org.objectweb.asm.AnnotationVisitor;
import org.objectweb.asm.Label;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.analysis.BasicValue;

class RuleMethod extends MethodNode {
    private boolean bodyRewritten;
    private boolean containsExplicitActions;
    private boolean containsImplicitActions;
    private boolean containsPotentialSuperCalls;
    private boolean containsVars;
    private List graphNodes;
    private final List groups;
    private boolean hasCachedAnnotation;
    private boolean hasDontExtend;
    private boolean hasDontLabelAnnotation;
    private boolean hasExplicitActionOnlyAnnotation;
    private boolean hasMemoMismatchesAnnotation;
    private boolean hasSkipActionsInPredicatesAnnotation;
    private boolean hasSkipNodeAnnotation;
    private boolean hasSuppressNodeAnnotation;
    private boolean hasSuppressSubnodesAnnotation;
    private List localVarVariables;
    private int numberOfReturns;
    private final Class ownerClass;
    private int parameterCount;
    private InstructionGraphNode returnInstructionNode;
    private boolean skipGeneration;
    private final List usedLabels;

    public RuleMethod(Class class0, int v, String s, String s1, String s2, String[] arr_s, boolean z, boolean z1, boolean z2) {
    }

    public boolean containsExplicitActions() {
    }

    public boolean containsImplicitActions() {
    }

    public boolean containsPotentialSuperCalls() {
    }

    public boolean containsVars() {
    }

    public void dontSkipGeneration() {
    }

    public List getGraphNodes() {
        return this.graphNodes;
    }

    public List getGroups() {
    }

    public List getLocalVarVariables() {
    }

    public int getNumberOfReturns() {
    }

    public Class getOwnerClass() {
    }

    public int getParameterCount() {
        return this.parameterCount;
    }

    public InstructionGraphNode getReturnInstructionNode() {
    }

    public List getUsedLabels() {
    }

    public boolean hasCachedAnnotation() {
    }

    public boolean hasDontExtend() {
        return this.hasDontExtend;
    }

    public boolean hasDontLabelAnnotation() {
    }

    public boolean hasMemoMismatchesAnnotation() {
    }

    public boolean hasSkipActionsInPredicatesAnnotation() {
        return this.hasSkipActionsInPredicatesAnnotation;
    }

    public boolean hasSkipNodeAnnotation() {
    }

    public boolean hasSuppressNodeAnnotation() {
    }

    public boolean hasSuppressSubnodesAnnotation() {
    }

    public boolean isBodyRewritten() {
    }

    public boolean isGenerationSkipped() {
    }

    public boolean isSuperMethod() {
    }

    public void moveFlagsTo(RuleMethod ruleMethod0) {
    }

    public void setBodyRewritten() {
    }

    public void setContainsExplicitActions(boolean z) {
    }

    public void setContainsImplicitActions(boolean z) {
    }

    public InstructionGraphNode setGraphNode(AbstractInsnNode abstractInsnNode0, BasicValue basicValue0, List list0) {
    }

    public void setReturnInstructionNode(InstructionGraphNode instructionGraphNode0) {
    }

    public void suppressNode() {
    }

    @Override
    public String toString() {
    }

    @Override  // org.objectweb.asm.tree.MethodNode
    public AnnotationVisitor visitAnnotation(String s, boolean z) {
    }

    @Override  // org.objectweb.asm.tree.MethodNode
    public void visitInsn(int v) {
    }

    @Override  // org.objectweb.asm.tree.MethodNode
    public void visitJumpInsn(int v, Label label0) {
    }

    @Override  // org.objectweb.asm.tree.MethodNode
    public void visitLineNumber(int v, Label label0) {
    }

    @Override  // org.objectweb.asm.tree.MethodNode
    public void visitLocalVariable(String s, String s1, String s2, Label label0, Label label1, int v) {
    }

    @Override  // org.objectweb.asm.tree.MethodNode
    public void visitLookupSwitchInsn(Label label0, int[] arr_v, Label[] arr_label) {
    }

    @Override  // org.objectweb.asm.tree.MethodNode
    public void visitMethodInsn(int v, String s, String s1, String s2) {
    }

    @Override  // org.objectweb.asm.tree.MethodNode
    public void visitTableSwitchInsn(int v, int v1, Label label0, Label[] arr_label) {
    }
}

