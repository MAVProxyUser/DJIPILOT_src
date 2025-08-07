package org.parboiled.transform;

import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.VarInsnNode;
import org.parboiled.common.Preconditions;

class AsmUtils {
    private static final Map classForDesc;

    static {
    }

    public static void clearClassCache() {
    }

    public static InsnList createArgumentLoaders(String s) {
        Preconditions.checkArgNotNull(s, "methodDescriptor");
        InsnList insnList0 = new InsnList();
        Type[] arr_type = Type.getArgumentTypes(s);
        int v = 0;
        while(v < arr_type.length) {
            int v1 = AsmUtils.getLoadingOpcode(arr_type[v]);
            ++v;
            insnList0.add(new VarInsnNode(v1, v));
        }
        return insnList0;
    }

    public static ClassReader createClassReader(Class class0) throws IOException {
    }

    public static Class findLoadedClass(String s, ClassLoader classLoader0) {
        Class class0;
        Method method0;
        Preconditions.checkArgNotNull(s, "className");
        Preconditions.checkArgNotNull(classLoader0, "classLoader");
        try {
            method0 = ClassLoader.class.getDeclaredMethod("findLoadedClass", String.class);
            method0.setAccessible(true);
        }
        catch(Exception exception0) {
            throw new RuntimeException("Could not determine whether class \'" + s + "\' has already been loaded", exception0);
        }
        try {
            class0 = (Class)method0.invoke(classLoader0, s);
            goto label_9;
        }
        catch(Throwable throwable0) {
        }
        try {
            method0.setAccessible(false);
            throw throwable0;
        label_9:
            method0.setAccessible(false);
            return class0;
        }
        catch(Exception exception0) {
        }
        throw new RuntimeException("Could not determine whether class \'" + s + "\' has already been loaded", exception0);
    }

    private static Method findMethod(Class class0, String s, Class[] arr_class) {
    }

    public static Constructor getClassConstructor(String s, String s1) {
    }

    public static Field getClassField(String s, String s1) {
        Preconditions.checkArgNotNull(s, "classInternalName");
        Preconditions.checkArgNotNull(s1, "fieldName");
        return AsmUtils.getClassForInternalName(s).getDeclaredField(s1);
    }

    public static Class getClassForInternalName(String s) {
    }

    public static Class getClassForType(Type type0) {
    }

    public static Method getClassMethod(String s, String s1, String s2) {
    }

    public static String getExtendedParserClassName(String s) {
    }

    public static int getLoadingOpcode(Type type0) {
    }

    public static boolean isActionRoot(String s, String s1) {
    }

    public static boolean isActionRoot(AbstractInsnNode abstractInsnNode0) {
    }

    public static boolean isAssignableTo(String s, Class class0) {
    }

    public static boolean isBooleanValueOfZ(String s, String s1, String s2) {
    }

    public static boolean isBooleanValueOfZ(AbstractInsnNode abstractInsnNode0) {
    }

    public static boolean isCallOnContextAware(AbstractInsnNode abstractInsnNode0) {
    }

    public static boolean isVarRoot(String s, String s1, String s2) {
    }

    public static boolean isVarRoot(AbstractInsnNode abstractInsnNode0) {
    }

    public static Class loadClass(String s, byte[] arr_b, ClassLoader classLoader0) {
    }
}

