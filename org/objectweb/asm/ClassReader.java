package org.objectweb.asm;

import java.io.IOException;
import java.io.InputStream;

public class ClassReader {
    public static final int EXPAND_FRAMES;
    public static final int SKIP_CODE;
    public static final int SKIP_DEBUG;
    public static final int SKIP_FRAMES;
    private final int[] a;
    public final byte[] b;
    private final String[] c;
    private final int d;
    public final int header;

    public ClassReader(InputStream inputStream0) throws IOException {
        this(ClassReader.a(inputStream0, false));
    }

    public ClassReader(String s) throws IOException {
    }

    public ClassReader(byte[] arr_b) {
    }

    public ClassReader(byte[] arr_b, int v, int v1) {
    }

    private int a() {
    }

    private int a(int v, boolean z, boolean z1, Context context0) {
    }

    private int a(int v, char[] arr_c, String s, AnnotationVisitor annotationVisitor0) {
        Object object0;
        Short short0;
        int v1 = 0;
        if(annotationVisitor0 == null) {
            switch(this.b[v] & 0xFF) {
                case 0x40: {
                    return this.a(v + 3, arr_c, true, null);
                }
                case 91: {
                    return this.a(v + 1, arr_c, false, null);
                }
                case 101: {
                    break;
                }
                default: {
                    return v + 3;
                }
            }
            return v + 5;
        }
        int v2 = v + 1;
        switch(this.b[v] & 0xFF) {
            case 0x40: {
                return this.a(v2 + 2, arr_c, true, annotationVisitor0.visitAnnotation(s, this.readUTF8(v2, arr_c)));
            }
            case 66: {
                short0 = new Byte(((byte)this.readInt(this.a[this.readUnsignedShort(v2)])));
                annotationVisitor0.visit(s, short0);
                return v2 + 2;
            }
            case 67: {
                short0 = new Character(((char)this.readInt(this.a[this.readUnsignedShort(v2)])));
                annotationVisitor0.visit(s, short0);
                return v2 + 2;
            }
            case 68: 
            case 70: 
            case 73: 
            case 74: {
                object0 = this.readConst(this.readUnsignedShort(v2), arr_c);
                annotationVisitor0.visit(s, object0);
                return v2 + 2;
            }
            case 83: {
                short0 = new Short(((short)this.readInt(this.a[this.readUnsignedShort(v2)])));
                annotationVisitor0.visit(s, short0);
                return v2 + 2;
            }
            case 90: {
                object0 = this.readInt(this.a[this.readUnsignedShort(v2)]) == 0 ? Boolean.FALSE : Boolean.TRUE;
                annotationVisitor0.visit(s, object0);
                return v2 + 2;
            }
            case 91: {
                int v3 = this.readUnsignedShort(v2);
                if(v3 == 0) {
                    return this.a(v2, arr_c, false, annotationVisitor0.visitArray(s));
                }
                int v4 = v2 + 3;
                switch(this.b[v2 + 2] & 0xFF) {
                    case 66: {
                        byte[] arr_b = new byte[v3];
                        while(v1 < v3) {
                            arr_b[v1] = (byte)this.readInt(this.a[this.readUnsignedShort(v4)]);
                            v4 += 3;
                            ++v1;
                        }
                        annotationVisitor0.visit(s, arr_b);
                        return v4 - 1;
                    }
                    case 67: {
                        char[] arr_c1 = new char[v3];
                        while(v1 < v3) {
                            arr_c1[v1] = (char)this.readInt(this.a[this.readUnsignedShort(v4)]);
                            v4 += 3;
                            ++v1;
                        }
                        annotationVisitor0.visit(s, arr_c1);
                        return v4 - 1;
                    }
                    case 68: {
                        double[] arr_f = new double[v3];
                        while(v1 < v3) {
                            arr_f[v1] = Double.longBitsToDouble(this.readLong(this.a[this.readUnsignedShort(v4)]));
                            v4 += 3;
                            ++v1;
                        }
                        annotationVisitor0.visit(s, arr_f);
                        return v4 - 1;
                    }
                    case 70: {
                        float[] arr_f1 = new float[v3];
                        while(v1 < v3) {
                            arr_f1[v1] = Float.intBitsToFloat(this.readInt(this.a[this.readUnsignedShort(v4)]));
                            v4 += 3;
                            ++v1;
                        }
                        annotationVisitor0.visit(s, arr_f1);
                        return v4 - 1;
                    }
                    case 73: {
                        int[] arr_v = new int[v3];
                        while(v1 < v3) {
                            arr_v[v1] = this.readInt(this.a[this.readUnsignedShort(v4)]);
                            v4 += 3;
                            ++v1;
                        }
                        annotationVisitor0.visit(s, arr_v);
                        return v4 - 1;
                    }
                    case 74: {
                        long[] arr_v1 = new long[v3];
                        while(v1 < v3) {
                            arr_v1[v1] = this.readLong(this.a[this.readUnsignedShort(v4)]);
                            v4 += 3;
                            ++v1;
                        }
                        annotationVisitor0.visit(s, arr_v1);
                        return v4 - 1;
                    }
                    case 83: {
                        short[] arr_v2 = new short[v3];
                        while(v1 < v3) {
                            arr_v2[v1] = (short)this.readInt(this.a[this.readUnsignedShort(v4)]);
                            v4 += 3;
                            ++v1;
                        }
                        annotationVisitor0.visit(s, arr_v2);
                        return v4 - 1;
                    }
                    case 90: {
                        break;
                    }
                    default: {
                        return this.a(v4 - 3, arr_c, false, annotationVisitor0.visitArray(s));
                    }
                }
                boolean[] arr_z = new boolean[v3];
                for(int v5 = 0; v5 < v3; ++v5) {
                    arr_z[v5] = this.readInt(this.a[this.readUnsignedShort(v4)]) != 0;
                    v4 += 3;
                }
                annotationVisitor0.visit(s, arr_z);
                return v4 - 1;
            }
            case 99: {
                object0 = Type.getType(this.readUTF8(v2, arr_c));
                annotationVisitor0.visit(s, object0);
                return v2 + 2;
            }
            case 101: {
                annotationVisitor0.visitEnum(s, this.readUTF8(v2, arr_c), this.readUTF8(v2 + 2, arr_c));
                return v2 + 4;
            }
            case 0x73: {
                object0 = this.readUTF8(v2, arr_c);
                annotationVisitor0.visit(s, object0);
                return v2 + 2;
            }
            default: {
                return v2;
            }
        }
    }

    private int a(int v, char[] arr_c, boolean z, AnnotationVisitor annotationVisitor0) {
    }

    private int a(ClassVisitor classVisitor0, Context context0, int v) {
    }

    private int a(Context context0, int v) {
        int v4;
        int v3;
        int v1 = this.readInt(v);
        switch(v1 >>> 24) {
            case 0: 
            case 1: {
            label_35:
                v3 = v1 & 0xFFFF0000;
                v4 = v + 2;
            label_37:
                int v9 = this.readByte(v4);
                context0.i = v3;
                context0.j = v9 == 0 ? null : new TypePath(this.b, v4);
                return v4 + 1 + v9 * 2;
            }
            default: {
                int v2 = 0xFF000000;
                switch(v1 >>> 24) {
                    case 0x40: 
                    case 65: {
                        goto label_17;
                    }
                }
                switch(v1 >>> 24) {
                    case 19: 
                    case 20: 
                    case 21: {
                        v3 = v1 & 0xFF000000;
                        v4 = v + 1;
                        goto label_37;
                    }
                    case 22: {
                        goto label_35;
                    }
                }
                switch(v1 >>> 24) {
                    case 71: 
                    case 72: 
                    case 73: 
                    case 74: 
                    case 75: {
                        v3 = v1 & 0xFF0000FF;
                        v4 = v + 4;
                        goto label_37;
                    label_17:
                        v3 = v1 & 0xFF000000;
                        int v5 = this.readUnsignedShort(v + 1);
                        context0.l = new Label[v5];
                        context0.m = new Label[v5];
                        context0.n = new int[v5];
                        v4 = v + 3;
                        int v6 = 0;
                        while(true) {
                            if(v6 >= v5) {
                                goto label_37;
                            }
                            int v7 = this.readUnsignedShort(v4);
                            int v8 = this.readUnsignedShort(v4 + 2);
                            Label[] arr_label = context0.l;
                            arr_label[v6] = this.readLabel(v7, context0.h);
                            Label[] arr_label1 = context0.m;
                            arr_label1[v6] = this.readLabel(v7 + v8, context0.h);
                            context0.n[v6] = this.readUnsignedShort(v4 + 4);
                            v4 += 6;
                            ++v6;
                        }
                    }
                    default: {
                        if(v1 >>> 24 < 67) {
                            v2 = 0xFFFFFF00;
                        }
                        v3 = v1 & v2;
                        v4 = v + 3;
                        goto label_37;
                    }
                }
            }
        }
    }

    private int a(Object[] arr_object, int v, int v1, char[] arr_c, Label[] arr_label) {
    }

    private String a(int v, int v1, char[] arr_c) {
    }

    private Attribute a(Attribute[] arr_attribute, String s, int v, int v1, char[] arr_c, int v2, Label[] arr_label) {
    }

    private void a(ClassWriter classWriter0, Item[] arr_item, char[] arr_c) {
    }

    private void a(Context context0) {
    }

    private void a(MethodVisitor methodVisitor0, Context context0, int v) {
        int[] arr_v18;
        Context context6;
        int[] arr_v16;
        char[] arr_c7;
        int v99;
        int[] arr_v15;
        int v98;
        String s5;
        int[] arr_v14;
        boolean z8;
        int v85;
        int v84;
        char[] arr_c4;
        Context context5;
        int v53;
        boolean z6;
        int v52;
        int v78;
        int v66;
        char[] arr_c5;
        int[] arr_v9;
        int v59;
        int v58;
        int v55;
        int v54;
        int v50;
        Context context4;
        int v49;
        int v48;
        boolean z5;
        int v47;
        int v46;
        int v45;
        int v43;
        MethodVisitor methodVisitor2;
        Context context2;
        Label[] arr_label5;
        Label[] arr_label4;
        boolean z4;
        int v34;
        char[] arr_c2;
        Label[] arr_label2;
        boolean z3;
        String s1;
        int[] arr_v6;
        int[] arr_v5;
        int v31;
        char[] arr_c1;
        int[] arr_v3;
        int[] arr_v2;
        boolean z2;
        Label[] arr_label1;
        int v26;
        MethodVisitor methodVisitor1 = methodVisitor0;
        Context context1 = context0;
        byte[] arr_b = this.b;
        char[] arr_c = context1.c;
        int v1 = this.readUnsignedShort(v);
        int v2 = this.readUnsignedShort(v + 2);
        int v3 = this.readInt(v + 4);
        int v4 = v + 8 + v3;
        Label[] arr_label = new Label[v3 + 2];
        context1.h = arr_label;
        this.readLabel(v3 + 1, arr_label);
        int v5 = v + 8;
        while(v5 < v4) {
            int v6 = v5 - (v + 8);
            switch(ClassWriter.a[arr_b[v5] & 0xFF]) {
                case 0: 
                case 4: {
                    ++v5;
                    continue;
                }
                case 7: 
                case 8: {
                    v5 += 5;
                    continue;
                }
                case 9: {
                    goto label_20;
                }
                case 10: {
                    this.readLabel(v6 + this.readInt(v5 + 1), arr_label);
                    v5 += 5;
                    continue;
                }
                case 1: 
                case 3: 
                case 11: {
                    v5 += 2;
                    continue;
                }
                case 2: 
                case 5: 
                case 6: 
                case 12: 
                case 13: {
                    goto label_55;
                }
                case 14: {
                    goto label_26;
                }
                case 15: {
                    goto label_36;
                }
                case 17: {
                    goto label_46;
                }
                case 18: {
                    goto label_51;
                }
            }
            v5 += 4;
            continue;
        label_20:
            int v7 = this.readShort(v5 + 1);
            goto label_53;
        label_26:
            int v8 = v5 + 4 - (v6 & 3);
            this.readLabel(this.readInt(v8) + v6, arr_label);
            for(int v9 = this.readInt(v8 + 8) - this.readInt(v8 + 4) + 1; v9 > 0; --v9) {
                this.readLabel(this.readInt(v8 + 12) + v6, arr_label);
                v8 += 4;
            }
            v5 = v8 + 12;
            continue;
        label_36:
            int v10 = v5 + 4 - (v6 & 3);
            this.readLabel(this.readInt(v10) + v6, arr_label);
            for(int v11 = this.readInt(v10 + 4); v11 > 0; --v11) {
                this.readLabel(this.readInt(v10 + 12) + v6, arr_label);
                v10 += 8;
            }
            v5 = v10 + 8;
            continue;
        label_46:
            if((arr_b[v5 + 1] & 0xFF) == 0x84) {
                v5 += 6;
                continue;
            }
            v5 += 4;
            continue;
        label_51:
            v7 = this.readUnsignedShort(v5 + 1);
        label_53:
            this.readLabel(v6 + v7, arr_label);
        label_55:
            v5 += 3;
        }
        for(int v12 = this.readUnsignedShort(v5); v12 > 0; --v12) {
            Label label0 = this.readLabel(this.readUnsignedShort(v5 + 2), arr_label);
            Label label1 = this.readLabel(this.readUnsignedShort(v5 + 4), arr_label);
            Label label2 = this.readLabel(this.readUnsignedShort(v5 + 6), arr_label);
            v5 += 8;
            methodVisitor1.visitTryCatchBlock(label0, label1, label2, this.readUTF8(this.a[this.readUnsignedShort(v5)], arr_c));
        }
        int v13 = v5 + 2;
        int v14 = this.readUnsignedShort(v5 + 2);
        boolean z = (context1.b & 8) != 0;
        int[] arr_v = null;
        int[] arr_v1 = null;
        int v15 = 0;
        int v16 = 0;
        Attribute attribute0 = null;
        int v17 = 0;
        int v18 = 0;
        boolean z1 = true;
        int v19 = 0;
        int v20 = -1;
        int v21 = -1;
        while(v14 > 0) {
            String s = this.readUTF8(v13 + 2, arr_c);
            if("LocalVariableTable".equals(s)) {
                if((context1.b & 2) == 0) {
                    int v22 = v13 + 8;
                    int v23 = this.readUnsignedShort(v22);
                    int v24 = v13;
                    while(v23 > 0) {
                        int v25 = this.readUnsignedShort(v24 + 10);
                        if(arr_label[v25] == null) {
                            Label label3 = this.readLabel(v25, arr_label);
                            v26 = v22;
                            label3.a |= 1;
                        }
                        else {
                            v26 = v22;
                        }
                        int v27 = v25 + this.readUnsignedShort(v24 + 12);
                        if(arr_label[v27] == null) {
                            Label label4 = this.readLabel(v27, arr_label);
                            label4.a |= 1;
                        }
                        --v23;
                        v24 += 10;
                        v22 = v26;
                        arr_v = arr_v;
                        arr_v1 = arr_v1;
                    }
                    v17 = v22;
                    arr_label1 = arr_label;
                    z2 = z;
                    arr_c1 = arr_c;
                    v31 = v4;
                    goto label_219;
                }
                arr_v2 = arr_v;
                arr_v3 = arr_v1;
                goto label_167;
            }
            else {
                arr_v2 = arr_v;
                arr_v3 = arr_v1;
                if("LocalVariableTypeTable".equals(s)) {
                    v18 = v13 + 8;
                }
                else {
                    if(!"LineNumberTable".equals(s)) {
                        goto label_136;
                    }
                    if((context1.b & 2) == 0) {
                        int v28 = this.readUnsignedShort(v13 + 8);
                        int v29 = v13;
                        while(v28 > 0) {
                            int v30 = this.readUnsignedShort(v29 + 10);
                            if(arr_label[v30] == null) {
                                Label label5 = this.readLabel(v30, arr_label);
                                label5.a |= 1;
                            }
                            Label label6;
                            for(label6 = arr_label[v30]; label6.b > 0; label6 = label6.k) {
                                if(label6.k == null) {
                                    label6.k = new Label();
                                }
                            }
                            label6.b = this.readUnsignedShort(v29 + 12);
                            v29 += 4;
                            --v28;
                            continue;
                        label_136:
                            if("RuntimeVisibleTypeAnnotations".equals(s)) {
                                int[] arr_v4 = this.a(methodVisitor1, context1, v13 + 8, true);
                                arr_v1 = arr_v4;
                                v20 = arr_v4.length == 0 || this.readByte(arr_v4[0]) < 67 ? -1 : this.readUnsignedShort(arr_v4[0] + 1);
                                arr_label1 = arr_label;
                                z2 = z;
                                arr_v = arr_v2;
                                arr_c1 = arr_c;
                                v31 = v4;
                                goto label_219;
                            }
                            if("RuntimeInvisibleTypeAnnotations".equals(s)) {
                                arr_v = this.a(methodVisitor1, context1, v13 + 8, false);
                                v21 = arr_v.length == 0 || this.readByte(arr_v[0]) < 67 ? -1 : this.readUnsignedShort(arr_v[0] + 1);
                                arr_label1 = arr_label;
                                z2 = z;
                                arr_v1 = arr_v3;
                                arr_c1 = arr_c;
                                v31 = v4;
                                goto label_219;
                            }
                            if("StackMapTable".equals(s)) {
                                if((context1.b & 4) != 0) {
                                    break;
                                }
                                v15 = v13 + 10;
                                v16 = this.readInt(v13 + 4);
                                v19 = this.readUnsignedShort(v13 + 8);
                                break;
                            }
                            if(!"StackMap".equals(s)) {
                                goto label_174;
                            }
                            if((context1.b & 4) != 0) {
                                break;
                            }
                            v15 = v13 + 10;
                            v16 = this.readInt(v13 + 4);
                            v19 = this.readUnsignedShort(v13 + 8);
                            arr_label1 = arr_label;
                            z2 = z;
                            arr_v = arr_v2;
                            arr_v1 = arr_v3;
                            z1 = false;
                            arr_c1 = arr_c;
                            v31 = v4;
                            goto label_219;
                        }
                    }
                }
            label_167:
                arr_label1 = arr_label;
                z2 = z;
                arr_v = arr_v2;
                arr_v1 = arr_v3;
                arr_c1 = arr_c;
                v31 = v4;
                goto label_219;
            label_174:
                Attribute attribute1 = attribute0;
                int v32 = 0;
                while(v32 < context1.a.length) {
                    if(context1.a[v32].type.equals(s)) {
                        arr_v5 = arr_v2;
                        arr_v6 = arr_v3;
                        s1 = s;
                        int v33 = this.readInt(v13 + 4);
                        z3 = z;
                        arr_label2 = arr_label;
                        arr_c2 = arr_c;
                        v34 = v4;
                        Attribute attribute2 = context1.a[v32].read(this, v13 + 8, v33, arr_c, v, arr_label2);
                        if(attribute2 == null) {
                            attribute1 = attribute1;
                        }
                        else {
                            attribute2.a = attribute1;
                            attribute1 = attribute2;
                        }
                    }
                    else {
                        s1 = s;
                        arr_label2 = arr_label;
                        z3 = z;
                        arr_v5 = arr_v2;
                        arr_v6 = arr_v3;
                        arr_c2 = arr_c;
                        v34 = v4;
                        attribute1 = attribute1;
                    }
                    ++v32;
                    arr_label = arr_label2;
                    v4 = v34;
                    arr_c = arr_c2;
                    s = s1;
                    arr_v3 = arr_v6;
                    arr_v2 = arr_v5;
                    z = z3;
                }
                arr_label1 = arr_label;
                z2 = z;
                arr_c1 = arr_c;
                v31 = v4;
                attribute0 = attribute1;
                arr_v1 = arr_v3;
                arr_v = arr_v2;
            }
        label_219:
            v13 += this.readInt(v13 + 4) + 6;
            --v14;
            methodVisitor1 = methodVisitor0;
            arr_label = arr_label1;
            v4 = v31;
            arr_c = arr_c1;
            z = z2;
        }
        int[] arr_v7 = arr_v;
        int[] arr_v8 = arr_v1;
        Label[] arr_label3 = arr_label;
        char[] arr_c3 = arr_c;
        int v35 = v4;
        if(v15 == 0) {
            arr_label5 = arr_label3;
            z4 = z;
            context2 = null;
        }
        else {
            context1.o = -1;
            context1.p = 0;
            context1.q = 0;
            context1.r = 0;
            context1.t = 0;
            context1.s = new Object[v2];
            context1.u = new Object[v1];
            z4 = z;
            if(z4) {
                this.a(context1);
            }
            int v36 = v15;
            while(v36 < v15 + v16 - 2) {
                if(arr_b[v36] == 8) {
                    int v37 = this.readUnsignedShort(v36 + 1);
                    if(v37 >= 0 && v37 < v3 && (arr_b[v + 8 + v37] & 0xFF) == 0xBB) {
                        arr_label4 = arr_label3;
                        this.readLabel(v37, arr_label4);
                    }
                    else {
                        arr_label4 = arr_label3;
                    }
                }
                else {
                    arr_label4 = arr_label3;
                }
                ++v36;
                arr_label3 = arr_label4;
            }
            arr_label5 = arr_label3;
            context2 = context1;
        }
        if((context1.b & 0x100) != 0) {
            methodVisitor0.visitFrame(-1, v2, null, 0, null);
        }
        int v38 = (context1.b & 0x100) == 0 ? -33 : 0;
        int v39 = v + 8;
        Context context3 = context2;
        int v40 = 0;
        int v41 = 0;
        while(v39 < v35) {
            int v42 = v39 - (v + 8);
            Label label7 = arr_label5[v42];
            if(label7 == null) {
                methodVisitor2 = methodVisitor0;
                v43 = v2;
            }
            else {
                Label label8 = label7.k;
                label7.k = null;
                methodVisitor2 = methodVisitor0;
                v43 = v2;
                methodVisitor2.visitLabel(label7);
                if((context1.b & 2) == 0 && label7.b > 0) {
                    methodVisitor2.visitLineNumber(label7.b, label7);
                    while(label8 != null) {
                        methodVisitor2.visitLineNumber(label8.b, label7);
                        label8 = label8.k;
                    }
                }
            }
            int v44 = v15;
            while(context3 != null && (context3.o == v42 || context3.o == -1)) {
                if(context3.o == -1) {
                    context4 = context3;
                    v50 = v42;
                    v48 = v3;
                    v46 = v1;
                    v47 = v35;
                    z5 = z1;
                    v49 = v44;
                    v45 = v39;
                }
                else if((z1) && !z4) {
                    v45 = v39;
                    v46 = v1;
                    v47 = v35;
                    z5 = z1;
                    v48 = v3;
                    v49 = v44;
                    context4 = context3;
                    v50 = v42;
                    methodVisitor0.visitFrame(context3.p, context3.r, context3.s, context3.t, context3.u);
                }
                else {
                    context4 = context3;
                    v50 = v42;
                    v45 = v39;
                    v48 = v3;
                    v46 = v1;
                    v47 = v35;
                    z5 = z1;
                    v49 = v44;
                    methodVisitor0.visitFrame(-1, context4.q, context4.s, context4.t, context4.u);
                }
                if(v19 > 0) {
                    v44 = this.a(v49, z5, z4, context4);
                    --v19;
                    context3 = context4;
                    v42 = v50;
                    v39 = v45;
                    v1 = v46;
                    v3 = v48;
                }
                else {
                    v44 = v49;
                    v42 = v50;
                    v39 = v45;
                    v1 = v46;
                    v3 = v48;
                    context3 = null;
                }
                z1 = z5;
                v35 = v47;
            }
            int v51 = arr_b[v39] & 0xFF;
            switch(ClassWriter.a[v51]) {
                case 0: {
                    v52 = v44;
                    z6 = z1;
                    v53 = v42;
                    context1 = context0;
                    context5 = context3;
                    arr_c4 = arr_c3;
                    methodVisitor2.visitInsn(v51);
                    ++v39;
                    v58 = v40;
                    v59 = v20;
                    arr_v9 = arr_v8;
                    break;
                }
                case 1: {
                    v52 = v44;
                    z6 = z1;
                    v53 = v42;
                    context1 = context0;
                    context5 = context3;
                    arr_c4 = arr_c3;
                    methodVisitor2.visitIntInsn(v51, ((int)arr_b[v39 + 1]));
                    v39 += 2;
                    v58 = v40;
                    v59 = v20;
                    arr_v9 = arr_v8;
                    break;
                }
                case 2: {
                    v52 = v44;
                    z6 = z1;
                    v53 = v42;
                    context1 = context0;
                    context5 = context3;
                    arr_c4 = arr_c3;
                    methodVisitor2.visitIntInsn(v51, this.readShort(v39 + 1));
                    v39 += 3;
                    v58 = v40;
                    v59 = v20;
                    arr_v9 = arr_v8;
                    break;
                }
                case 3: {
                    v52 = v44;
                    z6 = z1;
                    v53 = v42;
                    context1 = context0;
                    context5 = context3;
                    arr_c4 = arr_c3;
                    methodVisitor2.visitVarInsn(v51, arr_b[v39 + 1] & 0xFF);
                    v39 += 2;
                    v58 = v40;
                    v59 = v20;
                    arr_v9 = arr_v8;
                    break;
                }
                case 4: {
                    v52 = v44;
                    z6 = z1;
                    v53 = v42;
                    context1 = context0;
                    context5 = context3;
                    arr_c4 = arr_c3;
                    if(v51 > 54) {
                        v54 = v51 - 59;
                        v55 = (v54 >> 2) + 54;
                    }
                    else {
                        v54 = v51 - 26;
                        v55 = (v54 >> 2) + 21;
                    }
                    methodVisitor2.visitVarInsn(v55, v54 & 3);
                    ++v39;
                    v58 = v40;
                    v59 = v20;
                    arr_v9 = arr_v8;
                    break;
                }
                case 5: {
                    v52 = v44;
                    z6 = z1;
                    v53 = v42;
                    context1 = context0;
                    context5 = context3;
                    arr_c4 = arr_c3;
                    methodVisitor2.visitTypeInsn(v51, this.readClass(v39 + 1, arr_c4));
                    v39 += 3;
                    v58 = v40;
                    v59 = v20;
                    arr_v9 = arr_v8;
                    break;
                }
                case 6: 
                case 7: {
                    z6 = z1;
                    context1 = context0;
                    int v56 = this.a[this.readUnsignedShort(v39 + 1)];
                    boolean z7 = arr_b[v56 - 1] == 11;
                    String s2 = this.readClass(v56, arr_c3);
                    int v57 = this.a[this.readUnsignedShort(v56 + 2)];
                    String s3 = this.readUTF8(v57, arr_c3);
                    String s4 = this.readUTF8(v57 + 2, arr_c3);
                    if(v51 < 0xB6) {
                        methodVisitor2.visitFieldInsn(v51, s2, s3, s4);
                        v52 = v44;
                        context5 = context3;
                        v53 = v42;
                        arr_c4 = arr_c3;
                    }
                    else {
                        v52 = v44;
                        v53 = v42;
                        context5 = context3;
                        arr_c4 = arr_c3;
                        methodVisitor0.visitMethodInsn(v51, s2, s3, s4, z7);
                    }
                    v39 = v51 == 0xB9 ? v39 + 5 : v39 + 3;
                    v58 = v40;
                    v59 = v20;
                    arr_v9 = arr_v8;
                    break;
                }
                case 8: {
                    z6 = z1;
                    arr_c5 = arr_c3;
                    int v60 = this.a[this.readUnsignedShort(v39 + 1)];
                    context1 = context0;
                    int v61 = context1.d[this.readUnsignedShort(v60)];
                    Handle handle0 = (Handle)this.readConst(this.readUnsignedShort(v61), arr_c5);
                    int v62 = this.readUnsignedShort(v61 + 2);
                    Object[] arr_object = new Object[v62];
                    int v63 = v61 + 4;
                    int v64 = 0;
                    while(v64 < v62) {
                        arr_object[v64] = this.readConst(this.readUnsignedShort(v63), arr_c5);
                        v63 += 2;
                        ++v64;
                        v62 = v62;
                    }
                    int v65 = this.a[this.readUnsignedShort(v60 + 2)];
                    methodVisitor2.visitInvokeDynamicInsn(this.readUTF8(v65, arr_c5), this.readUTF8(v65 + 2, arr_c5), handle0, arr_object);
                    v66 = v39 + 5;
                    v52 = v44;
                    context5 = context3;
                    v59 = v20;
                    arr_v9 = arr_v8;
                    v53 = v42;
                    arr_c4 = arr_c5;
                    v39 = v66;
                    v58 = v40;
                    break;
                }
                case 9: {
                    z6 = z1;
                    arr_c5 = arr_c3;
                    methodVisitor2.visitJumpInsn(v51, arr_label5[v42 + this.readShort(v39 + 1)]);
                    goto label_482;
                }
                case 10: {
                    z6 = z1;
                    arr_c5 = arr_c3;
                    methodVisitor2.visitJumpInsn(v51 + v38, arr_label5[v42 + this.readInt(v39 + 1)]);
                    v66 = v39 + 5;
                    goto label_483;
                }
                case 11: {
                    z6 = z1;
                    arr_c5 = arr_c3;
                    methodVisitor2.visitLdcInsn(this.readConst(arr_b[v39 + 1] & 0xFF, arr_c5));
                    v66 = v39 + 2;
                    goto label_483;
                }
                case 12: {
                    z6 = z1;
                    arr_c5 = arr_c3;
                    methodVisitor2.visitLdcInsn(this.readConst(this.readUnsignedShort(v39 + 1), arr_c5));
                label_482:
                    v66 = v39 + 3;
                label_483:
                    v52 = v44;
                    context5 = context3;
                    v53 = v42;
                    v59 = v20;
                    arr_v9 = arr_v8;
                    context1 = context0;
                    arr_c4 = arr_c5;
                    v39 = v66;
                    v58 = v40;
                    break;
                }
                case 13: {
                    z6 = z1;
                    methodVisitor2.visitIincInsn(arr_b[v39 + 1] & 0xFF, ((int)arr_b[v39 + 2]));
                    v39 += 3;
                    v52 = v44;
                    goto label_532;
                }
                case 14: {
                    z6 = z1;
                    int v67 = v39 + 4 - (v42 & 3);
                    int v68 = v42 + this.readInt(v67);
                    int v69 = this.readInt(v67 + 4);
                    int v70 = this.readInt(v67 + 8);
                    Label[] arr_label6 = new Label[v70 - v69 + 1];
                    v39 = v67 + 12;
                    for(int v71 = 0; v71 < arr_label6.length; ++v71) {
                        arr_label6[v71] = arr_label5[this.readInt(v39) + v42];
                        v39 += 4;
                    }
                    methodVisitor2.visitTableSwitchInsn(v69, v70, arr_label5[v68], arr_label6);
                    v52 = v44;
                    goto label_532;
                }
                case 15: {
                    z6 = z1;
                    int v72 = v39 + 4 - (v42 & 3);
                    int v73 = v42 + this.readInt(v72);
                    int v74 = this.readInt(v72 + 4);
                    int[] arr_v10 = new int[v74];
                    Label[] arr_label7 = new Label[v74];
                    int v75 = v72 + 8;
                    for(int v76 = 0; v76 < v74; ++v76) {
                        arr_v10[v76] = this.readInt(v75);
                        arr_label7[v76] = arr_label5[this.readInt(v75 + 4) + v42];
                        v75 += 8;
                    }
                    methodVisitor2.visitLookupSwitchInsn(arr_label5[v73], arr_v10, arr_label7);
                    v52 = v44;
                    v39 = v75;
                label_532:
                    v53 = v42;
                    v58 = v40;
                    v59 = v20;
                    arr_v9 = arr_v8;
                    context1 = context0;
                    context5 = context3;
                    arr_c4 = arr_c3;
                    break;
                }
                case 17: {
                    z6 = z1;
                    int v77 = arr_b[v39 + 1] & 0xFF;
                    if(v77 == 0x84) {
                        methodVisitor2.visitIincInsn(this.readUnsignedShort(v39 + 2), this.readShort(v39 + 4));
                        v78 = v39 + 6;
                    }
                    else {
                        methodVisitor2.visitVarInsn(v77, this.readUnsignedShort(v39 + 2));
                        v78 = v39 + 4;
                    }
                    v39 = v78;
                    goto label_564;
                }
                case 18: {
                    int v79 = v51 >= 0xDA ? v51 - 20 : v51 - 49;
                    Label label9 = arr_label5[v42 + this.readUnsignedShort(v39 + 1)];
                    switch(v79) {
                        case 0xA7: 
                        case 0xA8: {
                            z6 = z1;
                            methodVisitor2.visitJumpInsn(v79 + 33, label9);
                            break;
                        }
                        default: {
                            Label label10 = new Label();
                            methodVisitor2.visitJumpInsn((v79 > 0xA6 ? v79 ^ 1 : (v79 + 1 ^ 1) - 1), label10);
                            methodVisitor2.visitJumpInsn(200, label9);
                            methodVisitor2.visitLabel(label10);
                            if(v44 != 0 && (context3 == null || context3.o != v42 + 3)) {
                                z6 = z1;
                                methodVisitor0.visitFrame(0x100, 0, null, 0, null);
                            }
                            else {
                                z6 = z1;
                            }
                        }
                    }
                    v39 += 3;
                label_564:
                    v52 = v44;
                    v53 = v42;
                    v58 = v40;
                    v59 = v20;
                    arr_v9 = arr_v8;
                    context1 = context0;
                    context5 = context3;
                    arr_c4 = arr_c3;
                    break;
                }
                default: {
                    v52 = v44;
                    z6 = z1;
                    v53 = v42;
                    context1 = context0;
                    context5 = context3;
                    arr_c4 = arr_c3;
                    methodVisitor2.visitMultiANewArrayInsn(this.readClass(v39 + 1, arr_c4), arr_b[v39 + 3] & 0xFF);
                    v39 += 4;
                    v58 = v40;
                    v59 = v20;
                    arr_v9 = arr_v8;
                    break;
                }
            }
            while(arr_v9 != null && v58 < arr_v9.length && v59 <= v53) {
                if(v59 == v53) {
                    int v80 = this.a(context1, arr_v9[v58]);
                    this.a(v80 + 2, arr_c4, true, methodVisitor2.visitInsnAnnotation(context1.i, context1.j, this.readUTF8(v80, arr_c4), true));
                }
                ++v58;
                if(v58 < arr_v9.length && this.readByte(arr_v9[v58]) >= 67) {
                    v59 = this.readUnsignedShort(arr_v9[v58] + 1);
                    continue;
                }
                v59 = -1;
            }
            int v81 = v41;
            int v82 = v21;
            while(arr_v7 != null && v81 < arr_v7.length && v82 <= v53) {
                if(v82 == v53) {
                    int v83 = this.a(context1, arr_v7[v81]);
                    v84 = v58;
                    v85 = v59;
                    z8 = z4;
                    this.a(v83 + 2, arr_c4, true, methodVisitor2.visitInsnAnnotation(context1.i, context1.j, this.readUTF8(v83, arr_c4), false));
                }
                else {
                    v84 = v58;
                    v85 = v59;
                    z8 = z4;
                }
                ++v81;
                v82 = v81 >= arr_v7.length || this.readByte(arr_v7[v81]) < 67 ? -1 : this.readUnsignedShort(arr_v7[v81] + 1);
                z4 = z8;
                v58 = v84;
                v59 = v85;
            }
            v40 = v58;
            z4 = z4;
            v21 = v82;
            arr_v7 = arr_v7;
            arr_v8 = arr_v9;
            v20 = v59;
            context3 = context5;
            v1 = v1;
            v3 = v3;
            v35 = v35;
            z1 = z6;
            v15 = v52;
            v41 = v81;
            arr_c3 = arr_c4;
            v2 = v43;
        }
        int v86 = v2;
        int v87 = v1;
        char[] arr_c6 = arr_c3;
        int[] arr_v11 = arr_v8;
        int[] arr_v12 = arr_v7;
        if(arr_label5[v3] != null) {
            methodVisitor0.visitLabel(arr_label5[v3]);
        }
        if((context1.b & 2) == 0 && v17 != 0) {
            if(v18 == 0) {
                arr_v14 = null;
            }
            else {
                int[] arr_v13 = new int[this.readUnsignedShort(v18) * 3];
                int v88 = arr_v13.length;
                for(int v89 = v18 + 2; v88 > 0; v89 += 10) {
                    arr_v13[v88 - 1] = v89 + 6;
                    arr_v13[v88 - 2] = this.readUnsignedShort(v89 + 8);
                    v88 += -3;
                    arr_v13[v88] = this.readUnsignedShort(v89);
                }
                arr_v14 = arr_v13;
            }
            int v90 = this.readUnsignedShort(v17);
            int v91 = v17 + 2;
            while(v90 > 0) {
                int v92 = this.readUnsignedShort(v91);
                int v93 = this.readUnsignedShort(v91 + 2);
                int v94 = this.readUnsignedShort(v91 + 8);
                if(arr_v14 != null) {
                    int v95 = 0;
                    while(v95 < arr_v14.length) {
                        if(arr_v14[v95] == v92 && arr_v14[v95 + 1] == v94) {
                            s5 = this.readUTF8(arr_v14[v95 + 2], arr_c6);
                            goto label_658;
                        }
                        v95 += 3;
                    }
                }
                s5 = null;
            label_658:
                methodVisitor0.visitLocalVariable(this.readUTF8(v91 + 4, arr_c6), this.readUTF8(v91 + 6, arr_c6), s5, arr_label5[v92], arr_label5[v92 + v93], v94);
                v91 += 10;
                --v90;
            }
        }
        if(arr_v11 != null) {
            int v96 = 0;
            while(v96 < arr_v11.length) {
                if(this.readByte(arr_v11[v96]) >> 1 == 0x20) {
                    int v97 = this.a(context1, arr_v11[v96]);
                    v98 = v86;
                    arr_v15 = arr_v12;
                    v99 = v87;
                    arr_c7 = arr_c6;
                    arr_v16 = arr_v11;
                    context6 = context1;
                    this.a(v97 + 2, arr_c7, true, methodVisitor0.visitLocalVariableAnnotation(context1.i, context1.j, context1.l, context1.m, context1.n, this.readUTF8(v97, arr_c6), true));
                }
                else {
                    arr_c7 = arr_c6;
                    arr_v15 = arr_v12;
                    arr_v16 = arr_v11;
                    context6 = context1;
                    v98 = v86;
                    v99 = v87;
                }
                ++v96;
                v86 = v98;
                v87 = v99;
                arr_c6 = arr_c7;
                context1 = context6;
                arr_v11 = arr_v16;
                arr_v12 = arr_v15;
            }
        }
        Context context7 = context1;
        int[] arr_v17 = arr_v12;
        if(arr_v17 != null) {
            int v100 = 0;
            while(v100 < arr_v17.length) {
                if(this.readByte(arr_v17[v100]) >> 1 == 0x20) {
                    int v101 = this.a(context7, arr_v17[v100]);
                    arr_v18 = arr_v17;
                    this.a(v101 + 2, arr_c6, true, methodVisitor0.visitLocalVariableAnnotation(context7.i, context7.j, context7.l, context7.m, context7.n, this.readUTF8(v101, arr_c6), false));
                }
                else {
                    arr_v18 = arr_v17;
                }
                ++v100;
                context7 = context0;
                arr_v17 = arr_v18;
            }
        }
        for(Attribute attribute3 = attribute0; attribute3 != null; attribute3 = attribute4) {
            Attribute attribute4 = attribute3.a;
            attribute3.a = null;
            methodVisitor0.visitAttribute(attribute3);
        }
        methodVisitor0.visitMaxs(v87, v86);
    }

    private static byte[] a(InputStream inputStream0, boolean z) throws IOException {
        byte[] arr_b2;
        int v2;
        byte[] arr_b1;
        int v1;
        int v;
        byte[] arr_b;
        if(inputStream0 != null) {
            try {
                arr_b = new byte[inputStream0.available()];
                v = 0;
                while(true) {
                label_3:
                    v1 = inputStream0.read(arr_b, v, arr_b.length - v);
                    if(v1 != -1) {
                        goto label_12;
                    }
                    if(v < arr_b.length) {
                        arr_b1 = new byte[v];
                        System.arraycopy(arr_b, 0, arr_b1, 0, v);
                        break;
                    }
                    goto label_9;
                }
            }
            catch(Throwable throwable0) {
                goto label_24;
            }
            arr_b = arr_b1;
        label_9:
            if(z) {
                inputStream0.close();
            }
            return arr_b;
        label_12:
            v += v1;
            try {
                if(v != arr_b.length) {
                    goto label_3;
                }
                v2 = inputStream0.read();
            }
            catch(Throwable throwable0) {
                goto label_24;
            }
            if(v2 < 0) {
                if(z) {
                    inputStream0.close();
                }
                return arr_b;
            }
            try {
                arr_b2 = new byte[arr_b.length + 1000];
                System.arraycopy(arr_b, 0, arr_b2, 0, v);
                arr_b2[v] = (byte)v2;
            }
            catch(Throwable throwable0) {
            label_24:
                if(z) {
                    inputStream0.close();
                }
                throw throwable0;
            }
            ++v;
            arr_b = arr_b2;
            goto label_3;
        }
        throw new IOException("Class not found");
    }

    private int[] a(MethodVisitor methodVisitor0, Context context0, int v, boolean z) {
    }

    void a(ClassWriter classWriter0) {
    }

    public void accept(ClassVisitor classVisitor0, int v) {
    }

    public void accept(ClassVisitor classVisitor0, Attribute[] arr_attribute, int v) {
    }

    private int b(ClassVisitor classVisitor0, Context context0, int v) {
        int v25;
        String[] arr_s2;
        int v23;
        int v22;
        int v21;
        int v18;
        String s2;
        int v17;
        int v16;
        int v15;
        int v14;
        int v13;
        char[] arr_c = context0.c;
        context0.e = this.readUnsignedShort(v);
        context0.f = this.readUTF8(v + 2, arr_c);
        context0.g = this.readUTF8(v + 4, arr_c);
        int v1 = this.readUnsignedShort(v + 6);
        int v2 = v + 6;
        int v3 = 0;
        int v4 = 0;
        int v5 = 0;
        int v6 = 0;
        int v7 = 0;
        int v8 = 0;
        String[] arr_s = null;
        String s = null;
        Attribute attribute0 = null;
        int v9 = 0;
        int v10 = 0;
        int v11 = 0;
        int v12 = 0;
        while(v1 > 0) {
            String s1 = this.readUTF8(v2 + 2, arr_c);
            if("Code".equals(s1)) {
                if((context0.b & 1) == 0) {
                    v12 = v2 + 8;
                    v3 = v3;
                    goto label_122;
                }
                v13 = v4;
                v14 = v5;
                v15 = v6;
                v16 = v7;
                v17 = v8;
                s2 = s;
                goto label_76;
            }
            else {
                if("Exceptions".equals(s1)) {
                    String[] arr_s1 = new String[this.readUnsignedShort(v2 + 8)];
                    v18 = v4;
                    int v19 = v2 + 10;
                    for(int v20 = 0; v20 < arr_s1.length; ++v20) {
                        arr_s1[v20] = this.readClass(v19, arr_c);
                        v19 += 2;
                    }
                    arr_s = arr_s1;
                    v10 = v19;
                    v4 = v18;
                    v3 = v3;
                    goto label_122;
                }
                v18 = v4;
                if("Signature".equals(s1)) {
                    s = this.readUTF8(v2 + 8, arr_c);
                    v4 = v18;
                    v3 = v3;
                    goto label_122;
                }
                if("Deprecated".equals(s1)) {
                    v21 = context0.e;
                    v22 = 0x20000;
                    goto label_68;
                }
                if("RuntimeVisibleAnnotations".equals(s1)) {
                    v8 = v2 + 8;
                    v4 = v18;
                    v3 = v3;
                    goto label_122;
                }
                if("RuntimeVisibleTypeAnnotations".equals(s1)) {
                    v5 = v2 + 8;
                    v4 = v18;
                    v3 = v3;
                    goto label_122;
                }
                if("AnnotationDefault".equals(s1)) {
                    v6 = v2 + 8;
                    v4 = v18;
                    v3 = v3;
                    goto label_122;
                }
                if("Synthetic".equals(s1)) {
                    v21 = context0.e;
                    v22 = 0x41000;
                label_68:
                    context0.e = v21 | v22;
                    v14 = v5;
                    v15 = v6;
                    v16 = v7;
                    v17 = v8;
                    s2 = s;
                    v13 = v18;
                label_76:
                    v23 = v3;
                    arr_s2 = arr_s;
                }
                else {
                    if("RuntimeInvisibleAnnotations".equals(s1)) {
                        v7 = v2 + 8;
                        v4 = v18;
                        v3 = v3;
                        goto label_122;
                    }
                    if("RuntimeInvisibleTypeAnnotations".equals(s1)) {
                        v4 = v2 + 8;
                        v3 = v3;
                        goto label_122;
                    }
                    if("RuntimeVisibleParameterAnnotations".equals(s1)) {
                        v3 = v2 + 8;
                        v4 = v18;
                        goto label_122;
                    }
                    if("RuntimeInvisibleParameterAnnotations".equals(s1)) {
                        v11 = v2 + 8;
                        v4 = v18;
                        v3 = v3;
                        goto label_122;
                    }
                    if("MethodParameters".equals(s1)) {
                        v9 = v2 + 8;
                        v4 = v18;
                        v3 = v3;
                        goto label_122;
                    }
                    v23 = v3;
                    v13 = v18;
                    v14 = v5;
                    v15 = v6;
                    v16 = v7;
                    int v24 = this.readInt(v2 + 4);
                    v17 = v8;
                    arr_s2 = arr_s;
                    s2 = s;
                    Attribute attribute1 = this.a(context0.a, s1, v2 + 8, v24, arr_c, -1, null);
                    if(attribute1 != null) {
                        attribute1.a = attribute0;
                        attribute0 = attribute1;
                    }
                }
                v6 = v15;
                arr_s = arr_s2;
                s = s2;
                v3 = v23;
                v4 = v13;
                v5 = v14;
                v7 = v16;
                v8 = v17;
            }
        label_122:
            v2 += this.readInt(v2 + 4) + 6;
            --v1;
        }
        MethodVisitor methodVisitor0 = classVisitor0.visitMethod(context0.e, context0.f, context0.g, s, arr_s);
        if(methodVisitor0 == null) {
            return v2 + 2;
        }
        if(((methodVisitor0 instanceof MethodWriter)) && ((MethodWriter)methodVisitor0).b.K == this && s == ((MethodWriter)methodVisitor0).g) {
            if(arr_s != null) {
                if(arr_s.length == ((MethodWriter)methodVisitor0).j) {
                    int v26 = arr_s.length - 1;
                    while(v26 >= 0) {
                        int v27 = this.readUnsignedShort(v10 - 2);
                        if(((MethodWriter)methodVisitor0).k[v26] == v27) {
                            --v26;
                            v10 += -2;
                            continue;
                        }
                        v25 = 0;
                        goto label_150;
                    }
                    v25 = 1;
                }
                else {
                    v25 = 0;
                }
            }
            else if(((MethodWriter)methodVisitor0).j == 0) {
                v25 = 1;
            }
            else {
                v25 = 0;
            }
        label_150:
            if(v25 != 0) {
                ((MethodWriter)methodVisitor0).h = v + 6;
                ((MethodWriter)methodVisitor0).i = v2 + 2 - (v + 6);
                return v2 + 2;
            }
        }
        if(v9 != 0) {
            int v28 = this.b[v9] & 0xFF;
            for(int v29 = v9 + 1; v28 > 0; v29 += 4) {
                methodVisitor0.visitParameter(this.readUTF8(v29, arr_c), this.readUnsignedShort(v29 + 2));
                --v28;
            }
        }
        if(v6 != 0) {
            AnnotationVisitor annotationVisitor0 = methodVisitor0.visitAnnotationDefault();
            this.a(v6, arr_c, null, annotationVisitor0);
            if(annotationVisitor0 != null) {
                annotationVisitor0.visitEnd();
            }
        }
        if(v8 != 0) {
            int v30 = this.readUnsignedShort(v8);
            int v31 = v8 + 2;
            while(v30 > 0) {
                v31 = this.a(v31 + 2, arr_c, true, methodVisitor0.visitAnnotation(this.readUTF8(v31, arr_c), true));
                --v30;
            }
        }
        if(v7 != 0) {
            int v32 = this.readUnsignedShort(v7);
            for(int v33 = v7 + 2; v32 > 0; v33 = this.a(v33 + 2, arr_c, true, methodVisitor0.visitAnnotation(this.readUTF8(v33, arr_c), false))) {
                --v32;
            }
        }
        if(v5 != 0) {
            int v34 = this.readUnsignedShort(v5);
            int v35 = v5 + 2;
            while(v34 > 0) {
                int v36 = this.a(context0, v35);
                v35 = this.a(v36 + 2, arr_c, true, methodVisitor0.visitTypeAnnotation(context0.i, context0.j, this.readUTF8(v36, arr_c), true));
                --v34;
            }
        }
        if(v4 != 0) {
            int v37 = this.readUnsignedShort(v4);
            int v38 = v4 + 2;
            while(v37 > 0) {
                int v39 = this.a(context0, v38);
                v38 = this.a(v39 + 2, arr_c, true, methodVisitor0.visitTypeAnnotation(context0.i, context0.j, this.readUTF8(v39, arr_c), false));
                --v37;
            }
        }
        if(v3 != 0) {
            this.b(methodVisitor0, context0, v3, true);
        }
        if(v11 != 0) {
            this.b(methodVisitor0, context0, v11, false);
        }
        while(attribute0 != null) {
            Attribute attribute2 = attribute0.a;
            attribute0.a = null;
            methodVisitor0.visitAttribute(attribute0);
            attribute0 = attribute2;
        }
        if(v12 != 0) {
            methodVisitor0.visitCode();
            this.a(methodVisitor0, context0, v12);
        }
        methodVisitor0.visitEnd();
        return v2 + 2;
    }

    private void b(MethodVisitor methodVisitor0, Context context0, int v, boolean z) {
    }

    public int getAccess() {
    }

    public String getClassName() {
    }

    public String[] getInterfaces() {
    }

    public int getItem(int v) {
    }

    public int getItemCount() {
    }

    public int getMaxStringLength() {
    }

    public String getSuperName() {
    }

    public int readByte(int v) {
    }

    public String readClass(int v, char[] arr_c) {
    }

    public Object readConst(int v, char[] arr_c) {
        int v1 = this.a[v];
        int v2 = this.b[v1 - 1];
        if(v2 != 16) {
            switch(v2) {
                case 3: {
                    return new Integer(this.readInt(v1));
                }
                case 4: {
                    return new Float(Float.intBitsToFloat(this.readInt(v1)));
                }
                case 5: {
                    return new Long(this.readLong(v1));
                }
                case 6: {
                    return new Double(Double.longBitsToDouble(this.readLong(v1)));
                }
                case 7: {
                    return Type.getObjectType(this.readUTF8(v1, arr_c));
                }
                case 8: {
                    break;
                }
                default: {
                    int v3 = this.readByte(v1);
                    int v4 = this.a[this.readUnsignedShort(v1 + 1)];
                    boolean z = this.b[v4 - 1] == 11;
                    String s = this.readClass(v4, arr_c);
                    int v5 = this.a[this.readUnsignedShort(v4 + 2)];
                    return new Handle(v3, s, this.readUTF8(v5, arr_c), this.readUTF8(v5 + 2, arr_c), z);
                }
            }
            return this.readUTF8(v1, arr_c);
        }
        return Type.getMethodType(this.readUTF8(v1, arr_c));
    }

    public int readInt(int v) {
    }

    protected Label readLabel(int v, Label[] arr_label) {
    }

    public long readLong(int v) {
    }

    public short readShort(int v) {
    }

    public String readUTF8(int v, char[] arr_c) {
    }

    public int readUnsignedShort(int v) {
        return this.b[v + 1] & 0xFF | (this.b[v] & 0xFF) << 8;
    }
}

