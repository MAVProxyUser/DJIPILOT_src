package org.objectweb.asm;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

public class Type {
    public static final int ARRAY;
    public static final int BOOLEAN;
    public static final Type BOOLEAN_TYPE;
    public static final int BYTE;
    public static final Type BYTE_TYPE;
    public static final int CHAR;
    public static final Type CHAR_TYPE;
    public static final int DOUBLE;
    public static final Type DOUBLE_TYPE;
    public static final int FLOAT;
    public static final Type FLOAT_TYPE;
    public static final int INT;
    public static final Type INT_TYPE;
    public static final int LONG;
    public static final Type LONG_TYPE;
    public static final int METHOD;
    public static final int OBJECT;
    public static final int SHORT;
    public static final Type SHORT_TYPE;
    public static final int VOID;
    public static final Type VOID_TYPE;
    private final int a;
    private final char[] b;
    private final int c;
    private final int d;

    static {
    }

    private Type(int v, char[] arr_c, int v1, int v2) {
    }

    static void _clinit_() {
    }

    private static Type a(char[] arr_c, int v) {
    }

    private void a(StringBuffer stringBuffer0) {
    }

    private static void a(StringBuffer stringBuffer0, Class class0) {
        int v;
        while(true) {
            if(class0.isPrimitive()) {
                if(class0 == Integer.TYPE) {
                    v = 73;
                }
                else if(class0 == Void.TYPE) {
                    v = 86;
                }
                else if(class0 == Boolean.TYPE) {
                    v = 90;
                }
                else if(class0 == Byte.TYPE) {
                    v = 66;
                }
                else if(class0 == Character.TYPE) {
                    v = 67;
                }
                else if(class0 == Short.TYPE) {
                    v = 83;
                }
                else if(class0 == Double.TYPE) {
                    v = 68;
                }
                else {
                    v = class0 == Float.TYPE ? 70 : 74;
                }
                stringBuffer0.append(((char)v));
                return;
            }
            if(!class0.isArray()) {
                break;
            }
            stringBuffer0.append('[');
            class0 = class0.getComponentType();
        }
        stringBuffer0.append('L');
        String s = class0.getName();
        int v1 = s.length();
        for(int v2 = 0; v2 < v1; ++v2) {
            stringBuffer0.append(((char)(s.charAt(v2) == 46 ? 0x2F : s.charAt(v2))));
        }
        stringBuffer0.append(';');
    }

    @Override
    public boolean equals(Object object0) {
    }

    public static Type[] getArgumentTypes(String s) {
        char[] arr_c = s.toCharArray();
        int v = 1;
        int v1 = 1;
        int v2 = 0;
        while(true) {
        label_4:
            int v3 = v1 + 1;
            int v4 = arr_c[v1];
            if(v4 == 41) {
                break;
            }
            switch(v4) {
                case 76: {
                    goto label_12;
                }
                case 91: {
                    goto label_18;
                }
            }
            ++v2;
            goto label_18;
            while(true) {
            label_12:
                v1 = v3 + 1;
                if(arr_c[v3] == 59) {
                    break;
                }
                v3 = v1;
            }
            ++v2;
            goto label_4;
        label_18:
            v1 = v3;
        }
        Type[] arr_type = new Type[v2];
        for(int v5 = 0; arr_c[v] != 41; ++v5) {
            arr_type[v5] = Type.a(arr_c, v);
            v += arr_type[v5].d + (arr_type[v5].a == 10 ? 2 : 0);
        }
        return arr_type;
    }

    public static Type[] getArgumentTypes(Method method0) {
        Class[] arr_class = method0.getParameterTypes();
        Type[] arr_type = new Type[arr_class.length];
        for(int v = arr_class.length - 1; v >= 0; --v) {
            arr_type[v] = Type.getType(arr_class[v]);
        }
        return arr_type;
    }

    public Type[] getArgumentTypes() {
    }

    public static int getArgumentsAndReturnSizes(String s) {
    }

    public int getArgumentsAndReturnSizes() {
        return Type.getArgumentsAndReturnSizes(this.getDescriptor());
    }

    public String getClassName() {
        switch(this.a) {
            case 0: {
                return "void";
            }
            case 1: {
                return "boolean";
            }
            case 2: {
                return "char";
            }
            case 3: {
                return "byte";
            }
            case 4: {
                return "short";
            }
            case 5: {
                return "int";
            }
            case 6: {
                return "float";
            }
            case 7: {
                return "long";
            }
            case 8: {
                return "double";
            }
            case 9: {
                StringBuffer stringBuffer0 = new StringBuffer(this.getElementType().getClassName());
                for(int v = this.getDimensions(); v > 0; --v) {
                    stringBuffer0.append("[]");
                }
                return stringBuffer0.toString();
            }
            case 10: {
                return new String(this.b, this.c, this.d).replace('/', '.');
            }
            default: {
                return null;
            }
        }
    }

    public static String getConstructorDescriptor(Constructor constructor0) {
    }

    public static String getDescriptor(Class class0) {
    }

    public String getDescriptor() {
    }

    public int getDimensions() {
    }

    public Type getElementType() {
    }

    public static String getInternalName(Class class0) {
    }

    public String getInternalName() {
    }

    public static String getMethodDescriptor(Method method0) {
    }

    public static String getMethodDescriptor(Type type0, Type[] arr_type) {
    }

    public static Type getMethodType(String s) {
    }

    public static Type getMethodType(Type type0, Type[] arr_type) {
    }

    public static Type getObjectType(String s) {
    }

    public int getOpcode(int v) {
        int v1 = 4;
        switch(v) {
            case 46: 
            case 0x4F: {
                break;
            }
            default: {
                if(this.b == null) {
                    v1 = (this.c & 0xFF0000) >> 16;
                }
                return v + v1;
            }
        }
        if(this.b == null) {
            v1 = (this.c & 0xFF00) >> 8;
        }
        return v + v1;
    }

    public static Type getReturnType(String s) {
    }

    public static Type getReturnType(Method method0) {
    }

    public Type getReturnType() {
    }

    public int getSize() {
    }

    public int getSort() {
    }

    public static Type getType(Class class0) {
    }

    public static Type getType(String s) {
    }

    public static Type getType(Constructor constructor0) {
    }

    public static Type getType(Method method0) {
    }

    @Override
    public int hashCode() {
    }

    @Override
    public String toString() {
    }
}

