package org.objectweb.asm;

public class TypeReference {
    public static final int CAST;
    public static final int CLASS_EXTENDS;
    public static final int CLASS_TYPE_PARAMETER;
    public static final int CLASS_TYPE_PARAMETER_BOUND;
    public static final int CONSTRUCTOR_INVOCATION_TYPE_ARGUMENT;
    public static final int CONSTRUCTOR_REFERENCE;
    public static final int CONSTRUCTOR_REFERENCE_TYPE_ARGUMENT;
    public static final int EXCEPTION_PARAMETER;
    public static final int FIELD;
    public static final int INSTANCEOF;
    public static final int LOCAL_VARIABLE;
    public static final int METHOD_FORMAL_PARAMETER;
    public static final int METHOD_INVOCATION_TYPE_ARGUMENT;
    public static final int METHOD_RECEIVER;
    public static final int METHOD_REFERENCE;
    public static final int METHOD_REFERENCE_TYPE_ARGUMENT;
    public static final int METHOD_RETURN;
    public static final int METHOD_TYPE_PARAMETER;
    public static final int METHOD_TYPE_PARAMETER_BOUND;
    public static final int NEW;
    public static final int RESOURCE_VARIABLE;
    public static final int THROWS;
    private int a;

    public TypeReference(int v) {
    }

    public int getExceptionIndex() {
    }

    public int getFormalParameterIndex() {
    }

    public int getSort() {
    }

    public int getSuperTypeIndex() {
    }

    public int getTryCatchBlockIndex() {
    }

    public int getTypeArgumentIndex() {
    }

    public int getTypeParameterBoundIndex() {
    }

    public int getTypeParameterIndex() {
    }

    public int getValue() {
    }

    public static TypeReference newExceptionReference(int v) {
    }

    public static TypeReference newFormalParameterReference(int v) {
    }

    public static TypeReference newSuperTypeReference(int v) {
    }

    public static TypeReference newTryCatchReference(int v) {
    }

    public static TypeReference newTypeArgumentReference(int v, int v1) {
    }

    public static TypeReference newTypeParameterBoundReference(int v, int v1, int v2) {
        return new TypeReference(v << 24 | v1 << 16 | v2 << 8);
    }

    public static TypeReference newTypeParameterReference(int v, int v1) {
    }

    public static TypeReference newTypeReference(int v) {
    }
}

