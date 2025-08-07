package dji.ui.collection.base;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout.LayoutParams;
import android.widget.RelativeLayout;
import dji.ui.R.styleable;
import dji.ui.base.DULWidget;
import java.util.LinkedHashSet;
import java.util.Set;

public abstract class DULCollection extends RelativeLayout {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Arrangement extends Enum {
        public static final enum Arrangement AUTO;
        public static final enum Arrangement CENTER;
        public static final enum Arrangement END;
        public static final enum Arrangement START;
        private static final Arrangement[] muo;
        private final int value;

        static {
        }

        private Arrangement(String s, int v, int v1) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Arrangement dULCollection$Arrangement0) {
        }

        public int getValue() {
        }

        public static Arrangement of(int v) {
        }

        public static Arrangement valueOf(String s) {
        }

        public static Arrangement[] values() {
        }
    }

    private static final int DEFAULT_ORIENTATION;
    private int borderColor;
    private int borderWidth;
    private static final int cnA;
    private static final int cnB;
    private int fillColor;
    private Set mtZ;
    private LinearLayout mua;
    protected RelativeLayout.LayoutParams mub;
    private boolean muc;
    protected static final String mud;
    private static final int mue;
    private static final int muf;
    private static final int mug;
    private static final int muh;
    private static final boolean mui;
    private static final boolean muj;
    protected boolean muk;
    protected boolean mul;
    private Arrangement mum;
    private int orientation;
    private int spacing;

    static {
    }

    public DULCollection(Context context0) {
        super(context0);
        this.spacing = 0;
        this.borderWidth = 0;
        this.borderColor = 0;
        this.fillColor = 0;
        this.muk = false;
        this.mul = false;
        this.mum = Arrangement.of(DULCollection.muh);
        this.orientation = 1;
        this.initView(context0, null, 0);
        this.dYp();
    }

    public DULCollection(Context context0, AttributeSet attributeSet0) {
    }

    public DULCollection(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Ue(int v) {
    }

    private int Uf(int v) {
    }

    public DULWidget Ug(int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULWidget dULWidget0) {
        if(this.mtZ != null && (this.mtZ.remove(dULWidget0))) {
            this.mua.removeView(((View)dULWidget0));
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DULWidget dULWidget0) {
    }

    protected abstract void dYo();

    protected void dYp() {
    }

    public void destroy() {
    }

    protected void initView(Context context0, AttributeSet attributeSet0, int v) {
        this.muc = false;
        this.mtZ = new LinkedHashSet();
        this.mua = new LinearLayout(context0, null, 0);
        this.mub = new RelativeLayout.LayoutParams(0, 0);
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, styleable.DULCollection, v, 0);
        if(this.borderColor == 0) {
            this.borderColor = typedArray0.getColor(styleable.DULCollection_borderColor, 0);
        }
        if(this.fillColor == 0) {
            this.fillColor = typedArray0.getColor(styleable.DULCollection_fillColor, 0);
        }
        if(this.spacing == 0) {
            this.spacing = typedArray0.getDimensionPixelSize(styleable.DULCollection_widgetSpacing, 0);
        }
        if(!this.muk) {
            this.muk = typedArray0.getBoolean(styleable.DULCollection_roundedCorner, false);
        }
        if(this.borderWidth == 0) {
            this.borderWidth = typedArray0.getDimensionPixelSize(styleable.DULCollection_borderWidth, 0);
        }
        if(this.mum == Arrangement.of(DULCollection.muh)) {
            this.mum = Arrangement.of(typedArray0.getInteger(styleable.DULCollection_widgetArrangement, DULCollection.muh));
        }
        if(!this.mul) {
            this.mul = typedArray0.getBoolean(styleable.DULCollection_autosize, false);
        }
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // android.widget.RelativeLayout
    protected void onLayout(boolean z, int v, int v1, int v2, int v3) {
    }

    public void setAutoSize(boolean z) {
    }

    public void setBorderColor(int v) {
    }

    public void setBorderWidth(int v) {
    }

    public void setFillColor(int v) {
    }

    protected void setOrientation(int v) {
    }

    public void setRoundedCorner(boolean z) {
    }

    public void setSpacing(int v) {
    }

    public void setWidgetArrangement(Arrangement dULCollection$Arrangement0) {
    }

    class dji.ui.collection.base.DULCollection.1 {
        static final int[] mun;

        static {
            dji.ui.collection.base.DULCollection.1.mun = new int[Arrangement.values().length];
            try {
                dji.ui.collection.base.DULCollection.1.mun[Arrangement.START.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.ui.collection.base.DULCollection.1.mun[Arrangement.END.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.ui.collection.base.DULCollection.1.mun[Arrangement.CENTER.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

