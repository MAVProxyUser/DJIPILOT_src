package org.objectweb.asm;

public class ClassWriter extends ClassVisitor {
    ByteVector A;
    FieldWriter B;
    FieldWriter C;
    public static final int COMPUTE_FRAMES;
    public static final int COMPUTE_MAXS;
    MethodWriter D;
    MethodWriter E;
    private int F;
    private short G;
    Item[] H;
    String I;
    boolean J;
    ClassReader K;
    private AnnotationWriter N;
    private AnnotationWriter O;
    static final byte[] a;
    int b;
    int c;
    final ByteVector d;
    Item[] e;
    int f;
    final Item g;
    final Item h;
    final Item i;
    final Item j;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private int[] p;
    private int q;
    private ByteVector r;
    private int s;
    private int t;
    private AnnotationWriter u;
    private AnnotationWriter v;
    private Attribute w;
    private int x;
    private ByteVector y;
    int z;

    static {
    }

    public ClassWriter(int v) {
    }

    public ClassWriter(ClassReader classReader0, int v) {
    }

    static void _clinit_() {
    }

    private Item a(Item item0) {
        Item item1;
        for(item1 = this.e[item0.j % this.e.length]; item1 != null && (item1.b != item0.b || !item0.a(item1)); item1 = item1.k) {
        }
        return item1;
    }

    private void a(int v, int v1, int v2) {
        this.d.b(v, v1).putShort(v2);
    }

    int a(int v, int v1) {
        this.h.b = 0x20;
        this.h.d = ((long)v) | ((long)v1) << 0x20;
        this.h.j = v + 0x20 + v1 & 0x7FFFFFFF;
        Item item0 = this.a(this.h);
        if(item0 == null) {
            this.h.c = this.c(this.getCommonSuperClass(this.H[v].g, this.H[v1].g));
            item0 = new Item(0, this.h);
            this.b(item0);
        }
        return item0.c;
    }

    int a(String s, int v) {
    }

    Item a(double f) {
        this.g.a(f);
        Item item0 = this.a(this.g);
        if(item0 == null) {
            this.d.putByte(6).putLong(this.g.d);
            item0 = new Item(this.c, this.g);
            this.c += 2;
            this.b(item0);
        }
        return item0;
    }

    Item a(float f) {
    }

    Item a(int v) {
        this.g.a(v);
        Item item0 = this.a(this.g);
        if(item0 == null) {
            this.d.putByte(3).putInt(v);
            int v1 = this.c;
            this.c = v1 + 1;
            item0 = new Item(v1, this.g);
            this.b(item0);
        }
        return item0;
    }

    Item a(int v, String s, String s1, String s2, boolean z) {
    }

    Item a(long v) {
        this.g.a(v);
        Item item0 = this.a(this.g);
        if(item0 == null) {
            this.d.putByte(5).putLong(v);
            item0 = new Item(this.c, this.g);
            this.c += 2;
            this.b(item0);
        }
        return item0;
    }

    Item a(Object object0) {
    }

    Item a(String s) {
        this.h.a(7, s, null, null);
        Item item0 = this.a(this.h);
        if(item0 == null) {
            int v = this.newUTF8(s);
            this.d.b(7, v);
            int v1 = this.c;
            this.c = v1 + 1;
            item0 = new Item(v1, this.h);
            this.b(item0);
        }
        return item0;
    }

    Item a(String s, String s1) {
    }

    Item a(String s, String s1, String s2) {
    }

    Item a(String s, String s1, String s2, boolean z) {
    }

    Item a(String s, String s1, Handle handle0, Object[] arr_object) {
    }

    private Item b(String s) {
    }

    private void b(int v, int v1, int v2) {
    }

    private void b(Item item0) {
    }

    private Item c(Item item0) {
    }

    int c(String s) {
    }

    Item c(String s) {
        this.h.a(16, s, null, null);
        Item item0 = this.a(this.h);
        if(item0 == null) {
            int v = this.newUTF8(s);
            this.d.b(16, v);
            int v1 = this.c;
            this.c = v1 + 1;
            item0 = new Item(v1, this.h);
            this.b(item0);
        }
        return item0;
    }

    protected String getCommonSuperClass(String s, String s1) {
    }

    public int newClass(String s) {
    }

    public int newConst(Object object0) {
    }

    public int newField(String s, String s1, String s2) {
    }

    public int newHandle(int v, String s, String s1, String s2) {
        return v == 9 ? this.newHandle(9, s, s1, s2, true) : this.newHandle(v, s, s1, s2, false);
    }

    public int newHandle(int v, String s, String s1, String s2, boolean z) {
    }

    public int newInvokeDynamic(String s, String s1, Handle handle0, Object[] arr_object) {
    }

    public int newMethod(String s, String s1, String s2, boolean z) {
    }

    public int newMethodType(String s) {
    }

    public int newNameType(String s, String s1) {
    }

    public int newUTF8(String s) {
        this.g.a(1, s, null, null);
        Item item0 = this.a(this.g);
        if(item0 == null) {
            this.d.putByte(1).putUTF8(s);
            int v = this.c;
            this.c = v + 1;
            item0 = new Item(v, this.g);
            this.b(item0);
        }
        return item0.a;
    }

    public byte[] toByteArray() {
    }

    @Override  // org.objectweb.asm.ClassVisitor
    public final void visit(int v, int v1, String s, String s1, String s2, String[] arr_s) {
    }

    @Override  // org.objectweb.asm.ClassVisitor
    public final AnnotationVisitor visitAnnotation(String s, boolean z) {
    }

    @Override  // org.objectweb.asm.ClassVisitor
    public final void visitAttribute(Attribute attribute0) {
    }

    @Override  // org.objectweb.asm.ClassVisitor
    public final void visitEnd() {
    }

    @Override  // org.objectweb.asm.ClassVisitor
    public final FieldVisitor visitField(int v, String s, String s1, String s2, Object object0) {
        return new FieldWriter(this, v, s, s1, s2, object0);
    }

    @Override  // org.objectweb.asm.ClassVisitor
    public final void visitInnerClass(String s, String s1, String s2, int v) {
    }

    @Override  // org.objectweb.asm.ClassVisitor
    public final MethodVisitor visitMethod(int v, String s, String s1, String s2, String[] arr_s) {
    }

    @Override  // org.objectweb.asm.ClassVisitor
    public final void visitOuterClass(String s, String s1, String s2) {
    }

    @Override  // org.objectweb.asm.ClassVisitor
    public final void visitSource(String s, String s1) {
    }

    @Override  // org.objectweb.asm.ClassVisitor
    public final AnnotationVisitor visitTypeAnnotation(int v, TypePath typePath0, String s, boolean z) {
    }
}

