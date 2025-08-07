package org.objectweb.asm;

class MethodWriter extends MethodVisitor {
    private ByteVector $;
    private int A;
    private Handler B;
    private Handler C;
    private int D;
    private ByteVector E;
    private int F;
    private ByteVector G;
    private int H;
    private ByteVector I;
    private Attribute J;
    private int K;
    private final int L;
    private Label M;
    private Label N;
    private Label O;
    private int P;
    private int Q;
    private int R;
    private int T;
    private AnnotationWriter U;
    private AnnotationWriter V;
    private AnnotationWriter W;
    private AnnotationWriter X;
    private int Y;
    private int Z;
    final ClassWriter b;
    private int c;
    private final int d;
    private final int e;
    private final String f;
    String g;
    int h;
    int i;
    int j;
    int[] k;
    private ByteVector l;
    private AnnotationWriter m;
    private AnnotationWriter n;
    private AnnotationWriter[] o;
    private AnnotationWriter[] p;
    private Attribute q;
    private ByteVector r;
    private int s;
    private int t;
    private int u;
    private ByteVector v;
    private int w;
    private int[] x;
    private int[] z;

    MethodWriter(ClassWriter classWriter0, int v, String s, String s1, String s2, String[] arr_s, int v1) {
        super(0x50000);
        this.r = new ByteVector();
        if(classWriter0.D == null) {
            classWriter0.D = this;
        }
        else {
            classWriter0.E.mv = this;
        }
        classWriter0.E = this;
        this.b = classWriter0;
        this.c = v;
        if("<init>".equals(s)) {
            this.c |= 0x80000;
        }
        this.d = classWriter0.newUTF8(s);
        this.e = classWriter0.newUTF8(s1);
        this.f = s1;
        this.g = s2;
        if(arr_s != null && arr_s.length > 0) {
            this.j = arr_s.length;
            this.k = new int[this.j];
            for(int v2 = 0; v2 < this.j; ++v2) {
                int[] arr_v = this.k;
                arr_v[v2] = classWriter0.newClass(arr_s[v2]);
            }
        }
        this.L = v1;
        if(v1 != 3) {
            int v3 = (v & 8) == 0 ? Type.getArgumentsAndReturnSizes(this.f) >> 2 : (Type.getArgumentsAndReturnSizes(this.f) >> 2) - 1;
            this.t = v3;
            this.T = v3;
            this.M = new Label();
            this.M.a |= 8;
            this.visitLabel(this.M);
        }
    }

    private int a(int v, int v1, int v2) {
    }

    private void a(int v, int v1) {
    }

    private void a(int v, Label label0) {
    }

    private void a(Object object0) {
    }

    private void a(Label label0, Label[] arr_label) {
    }

    final int a() {
    }

    final void a(ByteVector byteVector0) {
    }

    private void b() {
        if(this.x != null) {
            if(this.v == null) {
                this.v = new ByteVector();
            }
            this.c();
            ++this.u;
        }
        this.x = this.z;
        this.z = null;
    }

    private void b(Frame frame0) {
    }

    private void c() {
    }

    private void e() {
    }

    private void f() {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public AnnotationVisitor visitAnnotation(String s, boolean z) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public AnnotationVisitor visitAnnotationDefault() {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitAttribute(Attribute attribute0) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitCode() {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitEnd() {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitFieldInsn(int v, String s, String s1, String s2) {
        int v6;
        int v8;
        this.Y = this.r.b;
        Item item0 = this.b.a(s, s1, s2);
        if(this.O != null) {
            int v1 = this.L;
            int v2 = 0;
            if(v1 == 0) {
                this.O.h.a(v, 0, this.b, item0);
            }
            else {
                int v3 = 1;
                if(v1 == 1) {
                    this.O.h.a(v, 0, this.b, item0);
                }
                else {
                    int v4 = s2.charAt(0);
                    int v5 = -2;
                    switch(v) {
                        case 0xB2: {
                            int v7 = this.P;
                            switch(v4) {
                                case 68: 
                                case 74: {
                                    v3 = 2;
                                }
                            }
                            v8 = v7 + v3;
                            break;
                        }
                        case 0xB3: {
                            v6 = this.P;
                            switch(v4) {
                                case 68: 
                                case 74: {
                                    break;
                                }
                                default: {
                                    v5 = -1;
                                }
                            }
                            v8 = v5 + v6;
                            break;
                        }
                        case 180: {
                            int v9 = this.P;
                            switch(v4) {
                                case 68: 
                                case 74: {
                                    v2 = 1;
                                }
                            }
                            v8 = v9 + v2;
                            break;
                        }
                        default: {
                            v6 = this.P;
                            switch(v4) {
                                case 68: 
                                case 74: {
                                    v5 = -3;
                                    v8 = v5 + v6;
                                    break;
                                }
                                default: {
                                    v8 = v5 + v6;
                                    break;
                                }
                            }
                        }
                    }
                    if(v8 > this.Q) {
                        this.Q = v8;
                    }
                    this.P = v8;
                }
            }
        }
        this.r.b(v, item0.a);
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitFrame(int v, int v1, Object[] arr_object, int v2, Object[] arr_object1) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitIincInsn(int v, int v1) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitInsn(int v) {
        this.Y = this.r.b;
        this.r.putByte(v);
        if(this.O != null) {
            switch(this.L) {
                case 0: 
                case 1: {
                    this.O.h.a(v, 0, null, null);
                    break;
                }
                default: {
                    int v1 = this.P + Frame.a[v];
                    if(v1 > this.Q) {
                        this.Q = v1;
                    }
                    this.P = v1;
                }
            }
            if(v >= 0xAC && v <= 0xB1 || v == 0xBF) {
                this.e();
            }
        }
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public AnnotationVisitor visitInsnAnnotation(int v, TypePath typePath0, String s, boolean z) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitIntInsn(int v, int v1) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitInvokeDynamicInsn(String s, String s1, Handle handle0, Object[] arr_object) {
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
    public void visitLineNumber(int v, Label label0) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitLocalVariable(String s, String s1, String s2, Label label0, Label label1, int v) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public AnnotationVisitor visitLocalVariableAnnotation(int v, TypePath typePath0, Label[] arr_label, Label[] arr_label1, int[] arr_v, String s, boolean z) {
        ByteVector byteVector0 = new ByteVector();
        byteVector0.putByte(v >>> 24).putShort(arr_label.length);
        for(int v1 = 0; v1 < arr_label.length; ++v1) {
            byteVector0.putShort(arr_label[v1].c).putShort(arr_label1[v1].c - arr_label[v1].c).putShort(arr_v[v1]);
        }
        if(typePath0 == null) {
            byteVector0.putByte(0);
        }
        else {
            byteVector0.putByteArray(typePath0.a, typePath0.b, typePath0.a[typePath0.b] * 2 + 1);
        }
        byteVector0.putShort(this.b.newUTF8(s)).putShort(0);
        AnnotationWriter annotationWriter0 = new AnnotationWriter(this.b, true, byteVector0, byteVector0, byteVector0.b - 2);
        if(z) {
            annotationWriter0.g = this.W;
            this.W = annotationWriter0;
            return annotationWriter0;
        }
        annotationWriter0.g = this.X;
        this.X = annotationWriter0;
        return annotationWriter0;
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitLookupSwitchInsn(Label label0, int[] arr_v, Label[] arr_label) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitMaxs(int v, int v1) {
        int v2 = this.L;
        int v3 = 0;
        if(v2 == 0) {
            for(Handler handler0 = this.B; true; handler0 = handler0.f) {
                String s = "java/lang/Throwable";
                if(handler0 == null) {
                    break;
                }
                Label label0 = handler0.a.a();
                Label label1 = handler0.c.a();
                Label label2 = handler0.b.a();
                if(handler0.d != null) {
                    s = handler0.d;
                }
                int v4 = 0x1700000 | this.b.c(s);
                label1.a |= 16;
                while(label0 != label2) {
                    Edge edge0 = new Edge();
                    edge0.a = v4;
                    edge0.b = label1;
                    edge0.c = label0.j;
                    label0.j = edge0;
                    label0 = label0.i;
                }
            }
            Frame frame0 = this.M.h;
            int v5 = this.c;
            Type[] arr_type = Type.getArgumentTypes(this.f);
            frame0.a(this.b, v5, arr_type, this.t);
            this.b(frame0);
            Label label3 = this.M;
            int v6 = 0;
            while(label3 != null) {
                Label label4 = label3.k;
                label3.k = null;
                Frame frame1 = label3.h;
                if((label3.a & 16) != 0) {
                    label3.a |= 0x20;
                }
                label3.a |= 0x40;
                int v7 = frame1.d.length + label3.g;
                if(v7 > v6) {
                    v6 = v7;
                }
                for(Edge edge1 = label3.j; edge1 != null; edge1 = edge1.c) {
                    Label label5 = edge1.b.a();
                    if((frame1.a(this.b, label5.h, edge1.a)) && label5.k == null) {
                        label5.k = label4;
                        label4 = label5;
                    }
                }
                label3 = label4;
            }
            for(Label label6 = this.M; label6 != null; label6 = label6.i) {
                Frame frame2 = label6.h;
                if((label6.a & 0x20) != 0) {
                    this.b(frame2);
                }
                if((label6.a & 0x40) == 0) {
                    Label label7 = label6.i;
                    int v8 = label6.c;
                    int v9 = label7 == null ? this.r.b : label7.c;
                    if(v9 - 1 >= v8) {
                        v6 = Math.max(v6, 1);
                        for(int v10 = v8; v10 < v9 - 1; ++v10) {
                            this.r.a[v10] = 0;
                        }
                        this.r.a[v9 - 1] = -65;
                        int v11 = this.a(v8, 0, 1);
                        int[] arr_v = this.z;
                        arr_v[v11] = this.b.c("java/lang/Throwable") | 0x1700000;
                        this.b();
                        this.B = Handler.a(this.B, label6, label7);
                    }
                }
            }
            Handler handler1 = this.B;
            this.A = 0;
            while(handler1 != null) {
                ++this.A;
                handler1 = handler1.f;
            }
            this.s = v6;
            return;
        }
        if(v2 == 2) {
            for(Handler handler2 = this.B; handler2 != null; handler2 = handler2.f) {
                Label label8 = handler2.a;
                Label label9 = handler2.c;
                Label label10 = handler2.b;
                while(label8 != label10) {
                    Edge edge2 = new Edge();
                    edge2.a = 0x7FFFFFFF;
                    edge2.b = label9;
                    if((label8.a & 0x80) == 0) {
                        edge2.c = label8.j;
                        label8.j = edge2;
                    }
                    else {
                        edge2.c = label8.j.c.c;
                        label8.j.c.c = edge2;
                    }
                    label8 = label8.i;
                }
            }
            int v12 = this.K;
            if(v12 > 0) {
                this.M.b(null, 1L, v12);
                Label label11 = this.M;
                int v13 = 0;
                while(label11 != null) {
                    if((label11.a & 0x80) != 0) {
                        Label label12 = label11.j.c.b;
                        if((label12.a & 0x400) == 0) {
                            ++v13;
                            label12.b(null, ((long)v13) / 0x20L << 0x20 | 1L << v13 % 0x20, this.K);
                        }
                    }
                    label11 = label11.i;
                }
                for(Label label13 = this.M; label13 != null; label13 = label13.i) {
                    if((label13.a & 0x80) != 0) {
                        for(Label label14 = this.M; label14 != null; label14 = label14.i) {
                            label14.a &= 0xFFFFF7FF;
                        }
                        label13.j.c.b.b(label13, 0L, this.K);
                    }
                }
            }
            Label label15 = this.M;
        label_127:
            while(label15 != null) {
                Label label16 = label15.k;
                int v14 = label15.f;
                int v15 = label15.g + v14;
                if(v15 > v3) {
                    v3 = v15;
                }
                Edge edge3 = (label15.a & 0x80) == 0 ? label15.j : label15.j.c;
                label15 = label16;
                while(true) {
                    if(edge3 == null) {
                        continue label_127;
                    }
                    Label label17 = edge3.b;
                    if((label17.a & 8) == 0) {
                        label17.f = edge3.a == 0x7FFFFFFF ? 1 : edge3.a + v14;
                        label17.a |= 8;
                        label17.k = label15;
                        label15 = label17;
                    }
                    edge3 = edge3.c;
                }
            }
            this.s = Math.max(v, v3);
            return;
        }
        this.s = v;
        this.t = v1;
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitMethodInsn(int v, String s, String s1, String s2, boolean z) {
        this.Y = this.r.b;
        Item item0 = this.b.a(s, s1, s2, z);
        int v1 = item0.c;
        if(this.O != null) {
            switch(this.L) {
                case 0: 
                case 1: {
                    this.O.h.a(v, 0, this.b, item0);
                    break;
                }
                default: {
                    if(v1 == 0) {
                        v1 = Type.getArgumentsAndReturnSizes(s2);
                        item0.c = v1;
                    }
                    int v2 = v == 0xB8 ? this.P - (v1 >> 2) + (v1 & 3) + 1 : this.P - (v1 >> 2) + (v1 & 3);
                    if(v2 > this.Q) {
                        this.Q = v2;
                    }
                    this.P = v2;
                }
            }
        }
        if(v == 0xB9) {
            if(v1 == 0) {
                v1 = Type.getArgumentsAndReturnSizes(s2);
                item0.c = v1;
            }
            this.r.b(0xB9, item0.a).a(v1 >> 2, 0);
            return;
        }
        this.r.b(v, item0.a);
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitMultiANewArrayInsn(String s, int v) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitParameter(String s, int v) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public AnnotationVisitor visitParameterAnnotation(int v, String s, boolean z) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitTableSwitchInsn(int v, int v1, Label label0, Label[] arr_label) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public AnnotationVisitor visitTryCatchAnnotation(int v, TypePath typePath0, String s, boolean z) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitTryCatchBlock(Label label0, Label label1, Label label2, String s) {
        ++this.A;
        Handler handler0 = new Handler();
        handler0.a = label0;
        handler0.b = label1;
        handler0.c = label2;
        handler0.d = s;
        handler0.e = s == null ? 0 : this.b.newClass(s);
        Handler handler1 = this.C;
        if(handler1 == null) {
            this.B = handler0;
        }
        else {
            handler1.f = handler0;
        }
        this.C = handler0;
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public AnnotationVisitor visitTypeAnnotation(int v, TypePath typePath0, String s, boolean z) {
        ByteVector byteVector0 = new ByteVector();
        AnnotationWriter.a(v, typePath0, byteVector0);
        byteVector0.putShort(this.b.newUTF8(s)).putShort(0);
        AnnotationWriter annotationWriter0 = new AnnotationWriter(this.b, true, byteVector0, byteVector0, byteVector0.b - 2);
        if(z) {
            annotationWriter0.g = this.U;
            this.U = annotationWriter0;
            return annotationWriter0;
        }
        annotationWriter0.g = this.V;
        this.V = annotationWriter0;
        return annotationWriter0;
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitTypeInsn(int v, String s) {
    }

    @Override  // org.objectweb.asm.MethodVisitor
    public void visitVarInsn(int v, int v1) {
    }
}

