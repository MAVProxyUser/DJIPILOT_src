package org.parboiled.transform;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.ClassNode;
import org.parboiled.common.Preconditions;

class ParserClassNode extends ClassNode {
    private byte[] classCode;
    private final List constructors;
    private Class extendedClass;
    private final Class parentClass;
    private final Type parentType;
    private final Map ruleMethods;

    public ParserClassNode(Class class0) {
        super(0x40000);
        this.constructors = new ArrayList();
        this.ruleMethods = new TreeMap();
        this.parentClass = (Class)Preconditions.checkArgNotNull(class0, "parentClass");
        this.parentType = Type.getType(class0);
    }

    public byte[] getClassCode() {
    }

    public List getConstructors() {
    }

    public Class getExtendedClass() {
    }

    public Class getParentClass() {
    }

    public Type getParentType() {
    }

    public Map getRuleMethods() {
    }

    public void setClassCode(byte[] arr_b) {
    }

    public void setExtendedClass(Class class0) {
    }
}

