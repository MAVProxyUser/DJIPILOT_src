package dji.midware.ar.min3d.core;

import dji.midware.ar.min3d.interfaces.IObject3dContainer;
import dji.midware.ar.min3d.vos.Color4;
import dji.midware.ar.min3d.vos.Number3d;
import dji.midware.ar.min3d.vos.RenderType;
import dji.midware.ar.min3d.vos.ShadeModel;
import java.util.ArrayList;
import javax.microedition.khronos.opengles.GL10;

public class Object3d {
    private String _name;
    private RenderType jWX;
    private volatile boolean jWY;
    private boolean jWZ;
    private boolean jXa;
    private boolean jXb;
    private boolean jXc;
    private boolean jXd;
    private boolean jXe;
    private boolean jXf;
    private Number3d jXg;
    private Number3d jXh;
    private Number3d jXi;
    private Color4 jXj;
    private ShadeModel jXk;
    private float jXl;
    private boolean jXm;
    private float jXn;
    private boolean jXo;
    protected ArrayList jXp;
    protected Vertices jXq;
    protected TextureList jXr;
    protected FacesBufferedList jXs;
    protected boolean jXt;
    private Scene jXu;
    private IObject3dContainer jXv;

    public Object3d(int v, int v1) {
    }

    public Object3d(int v, int v1, Boolean boolean0, Boolean boolean1, Boolean boolean2) {
    }

    public Object3d(Vertices vertices0, FacesBufferedList facesBufferedList0, TextureList textureList0) {
        this.jWX = RenderType.TRIANGLES;
        this.jWY = true;
        this.jWZ = true;
        this.jXa = false;
        this.jXb = true;
        this.jXc = true;
        this.jXd = false;
        this.jXe = false;
        this.jXf = true;
        this.jXg = new Number3d(0.0f, 0.0f, 0.0f);
        this.jXh = new Number3d(0.0f, 0.0f, 0.0f);
        this.jXi = new Number3d(1.0f, 1.0f, 1.0f);
        this.jXj = new Color4();
        this.jXk = ShadeModel.SMOOTH;
        this.jXl = 3.0f;
        this.jXm = true;
        this.jXn = 1.0f;
        this.jXo = false;
        this.jXt = false;
        this.jXq = vertices0;
        this.jXs = facesBufferedList0;
        this.jXr = textureList0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Color4 color40) {
    }

    public Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GL10 gL100) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Scene scene0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IObject3dContainer iObject3dContainer0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RenderType renderType0) {
        this.jWX = renderType0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShadeModel shadeModel0) {
    }

    public void cC(float f) {
    }

    public void cD(float f) {
    }

    public void clear() {
        if(this.dkq().dkD() != null) {
            this.dkq().dkD().clear();
        }
        if(this.dkq().dkE() != null) {
            this.dkq().dkE().clear();
        }
        if(this.dkq().dkF() != null) {
            this.dkq().dkF().clear();
        }
        if(this.dkq().dkG() != null) {
            this.dkq().dkG().clear();
        }
        TextureList textureList0 = this.jXr;
        if(textureList0 != null) {
            textureList0.clear();
        }
        if(this.dkS() != null) {
            this.dkS().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        }
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
    }

    public boolean dkA() {
    }

    public RenderType dkB() {
    }

    public ShadeModel dkC() {
        return this.jXk;
    }

    public Number3dBufferList dkD() {
    }

    public UvBufferList dkE() {
    }

    public Number3dBufferList dkF() {
        return this.jXq.dkF();
    }

    public Color4BufferList dkG() {
    }

    public boolean dkH() {
    }

    public boolean dkI() {
    }

    public boolean dkJ() {
    }

    public Color4 dkK() {
    }

    public Number3d dkL() {
    }

    public Number3d dkM() {
        return this.jXh;
    }

    public Number3d dkN() {
    }

    public float dkO() {
    }

    public boolean dkP() {
    }

    public float dkQ() {
    }

    public boolean dkR() {
        return this.jXo;
    }

    public IObject3dContainer dkS() {
    }

    Scene dkT() {
    }

    public Object3d dkU() {
    }

    public Vertices dkq() {
    }

    public FacesBufferedList dkr() {
    }

    public TextureList dks() {
    }

    public boolean dkt() {
    }

    public boolean dku() {
        return this.jXe;
    }

    public boolean dkv() {
        return this.jXf;
    }

    public boolean dkw() {
    }

    public boolean dkx() {
    }

    public boolean dky() {
    }

    public boolean dkz() {
        return this.jXc;
    }

    public void eg(Boolean boolean0) {
        this.jWY = boolean0.booleanValue();
    }

    public void eh(Boolean boolean0) {
    }

    public void ei(Boolean boolean0) {
    }

    public boolean isVisible() {
    }

    public String name() {
    }

    public void qA(boolean z) {
    }

    public void qB(boolean z) {
    }

    public void qC(boolean z) {
        this.jXm = z;
    }

    public void qD(boolean z) {
    }

    public void qw(boolean z) {
    }

    public void qx(boolean z) {
    }

    public void qy(boolean z) {
    }

    public void qz(boolean z) {
        this.jXt = z;
    }

    public void xu(String s) {
    }
}

