package org.objectweb.asm.tree.analysis;

import java.util.List;
import org.objectweb.asm.Type;

public class SimpleVerifier extends BasicVerifier {
    static Class class$java$lang$Object;
    private final Type currentClass;
    private final List currentClassInterfaces;
    private final Type currentSuperClass;
    private final boolean isInterface;
    private ClassLoader loader;

    static {
    }

    public SimpleVerifier() {
    }

    protected SimpleVerifier(int v, Type type0, Type type1, List list0, boolean z) {
    }

    public SimpleVerifier(Type type0, Type type1, List list0, boolean z) {
    }

    public SimpleVerifier(Type type0, Type type1, boolean z) {
    }

    static Class class$(String s) {
    }

    protected Class getClass(Type type0) {
    }

    @Override  // org.objectweb.asm.tree.analysis.BasicVerifier
    protected BasicValue getElementValue(BasicValue basicValue0) throws AnalyzerException {
    }

    protected Type getSuperClass(Type type0) {
    }

    @Override  // org.objectweb.asm.tree.analysis.BasicVerifier
    protected boolean isArrayValue(BasicValue basicValue0) {
    }

    protected boolean isAssignableFrom(Type type0, Type type1) {
    }

    protected boolean isInterface(Type type0) {
        return this.currentClass == null || !type0.equals(this.currentClass) ? this.getClass(type0).isInterface() : this.isInterface;
    }

    @Override  // org.objectweb.asm.tree.analysis.BasicVerifier
    protected boolean isSubTypeOf(BasicValue basicValue0, BasicValue basicValue1) {
    }

    @Override  // org.objectweb.asm.tree.analysis.BasicInterpreter
    public BasicValue merge(BasicValue basicValue0, BasicValue basicValue1) {
    }

    @Override  // org.objectweb.asm.tree.analysis.BasicInterpreter
    public Value merge(Value value0, Value value1) {
    }

    @Override  // org.objectweb.asm.tree.analysis.BasicInterpreter
    public BasicValue newValue(Type type0) {
    }

    @Override  // org.objectweb.asm.tree.analysis.BasicInterpreter
    public Value newValue(Type type0) {
    }

    public void setClassLoader(ClassLoader classLoader0) {
        this.loader = classLoader0;
    }
}

