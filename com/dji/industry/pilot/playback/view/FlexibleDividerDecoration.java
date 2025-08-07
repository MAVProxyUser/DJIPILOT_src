package com.dji.industry.pilot.playback.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView.ItemDecoration;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import androidx.recyclerview.widget.RecyclerView.State;
import androidx.recyclerview.widget.RecyclerView;

public abstract class FlexibleDividerDecoration extends ItemDecoration {
    public static class Builder {
        private VisibilityProvider gmk;
        private PaintProvider gml;
        private ColorProvider gmm;
        private DrawableProvider gmn;
        private SizeProvider gmo;
        private boolean gmp;
        private boolean gmq;
        private Context mContext;
        protected Resources mResources;

        public Builder(Context context0) {
        }

        public Builder Kkkk(Drawable drawable0) {

            class com.dji.industry.pilot.playback.view.FlexibleDividerDecoration.Builder.4 implements DrawableProvider {
                final Builder gmu;
                final Drawable gmx;

                com.dji.industry.pilot.playback.view.FlexibleDividerDecoration.Builder.4(Builder flexibleDividerDecoration$Builder0, Drawable drawable0) {
                }

                @Override  // com.dji.industry.pilot.playback.view.FlexibleDividerDecoration$DrawableProvider
                public Drawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, RecyclerView recyclerView0) {
                }
            }

        }

        static boolean Wwwwwwwwwwwwwwwwwwwwwwwwww(Builder flexibleDividerDecoration$Builder0) {
        }

        static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww(Builder flexibleDividerDecoration$Builder0) {
            return flexibleDividerDecoration$Builder0.gmp;
        }

        static VisibilityProvider Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder flexibleDividerDecoration$Builder0) {
        }

        static SizeProvider Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder flexibleDividerDecoration$Builder0) {
        }

        static Context Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder flexibleDividerDecoration$Builder0) {
        }

        static DrawableProvider Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder flexibleDividerDecoration$Builder0) {
            return flexibleDividerDecoration$Builder0.gmn;
        }

        static ColorProvider Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder flexibleDividerDecoration$Builder0) {
        }

        static PaintProvider Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder flexibleDividerDecoration$Builder0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Paint paint0) {

            class com.dji.industry.pilot.playback.view.FlexibleDividerDecoration.Builder.2 implements PaintProvider {
                final Builder gmu;
                final Paint gmv;

                com.dji.industry.pilot.playback.view.FlexibleDividerDecoration.Builder.2(Builder flexibleDividerDecoration$Builder0, Paint paint0) {
                }

                @Override  // com.dji.industry.pilot.playback.view.FlexibleDividerDecoration$PaintProvider
                public Paint Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, RecyclerView recyclerView0) {
                    return this.gmv;
                }
            }

        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ColorProvider flexibleDividerDecoration$ColorProvider0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DrawableProvider flexibleDividerDecoration$DrawableProvider0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PaintProvider flexibleDividerDecoration$PaintProvider0) {
            this.gml = flexibleDividerDecoration$PaintProvider0;
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SizeProvider flexibleDividerDecoration$SizeProvider0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VisibilityProvider flexibleDividerDecoration$VisibilityProvider0) {
        }

        public Builder bCp() {
            this.gmp = true;
            return this;
        }

        protected void bCq() {
        }

        public Builder ku(boolean z) {
        }

        public Builder vI(int v) {

            class com.dji.industry.pilot.playback.view.FlexibleDividerDecoration.Builder.3 implements ColorProvider {
                final Builder gmu;
                final int gmw;

                com.dji.industry.pilot.playback.view.FlexibleDividerDecoration.Builder.3(Builder flexibleDividerDecoration$Builder0, int v) {
                }

                @Override  // com.dji.industry.pilot.playback.view.FlexibleDividerDecoration$ColorProvider
                public int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, RecyclerView recyclerView0) {
                }
            }

        }

        public Builder vJ(int v) {
        }

        public Builder vK(int v) {
        }

        public Builder vL(int v) {

            class com.dji.industry.pilot.playback.view.FlexibleDividerDecoration.Builder.5 implements SizeProvider {
                final int cQu;
                final Builder gmu;

                com.dji.industry.pilot.playback.view.FlexibleDividerDecoration.Builder.5(int v) {
                    Builder.this = flexibleDividerDecoration$Builder0;
                    this.cQu = v;
                    super();
                }

                @Override  // com.dji.industry.pilot.playback.view.FlexibleDividerDecoration$SizeProvider
                public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, RecyclerView recyclerView0) {
                    return this.cQu;
                }
            }

        }

        public Builder vM(int v) {
        }

        class com.dji.industry.pilot.playback.view.FlexibleDividerDecoration.Builder.1 implements VisibilityProvider {
            final Builder gmu;

            com.dji.industry.pilot.playback.view.FlexibleDividerDecoration.Builder.1(Builder flexibleDividerDecoration$Builder0) {
            }

            @Override  // com.dji.industry.pilot.playback.view.FlexibleDividerDecoration$VisibilityProvider
            public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, RecyclerView recyclerView0) {
                return false;
            }
        }

    }

    public interface ColorProvider {
        int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, RecyclerView arg2);
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DividerType extends Enum {
        public static final enum DividerType COLOR;
        public static final enum DividerType DRAWABLE;
        public static final enum DividerType PAINT;
        private static final DividerType[] gmy;

        static {
        }

        private DividerType(String s, int v) {
            super(s, v);
        }

        public static DividerType valueOf(String s) {
        }

        public static DividerType[] values() {
        }
    }

    public interface DrawableProvider {
        Drawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, RecyclerView arg2);
    }

    public interface PaintProvider {
        Paint Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, RecyclerView arg2);
    }

    public interface SizeProvider {
        int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, RecyclerView arg2);
    }

    public interface VisibilityProvider {
        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, RecyclerView arg2);
    }

    private static final int DEFAULT_SIZE;
    private static final int[] Kkkkkkkk;
    protected DividerType gmj;
    protected VisibilityProvider gmk;
    protected PaintProvider gml;
    protected ColorProvider gmm;
    protected DrawableProvider gmn;
    protected SizeProvider gmo;
    protected boolean gmp;
    protected boolean gmq;
    private Paint mPaint;

    static {
    }

    protected FlexibleDividerDecoration(Builder flexibleDividerDecoration$Builder0) {

        class com.dji.industry.pilot.playback.view.FlexibleDividerDecoration.1 implements DrawableProvider {
            final Drawable gmr;
            final FlexibleDividerDecoration gms;

            com.dji.industry.pilot.playback.view.FlexibleDividerDecoration.1(FlexibleDividerDecoration flexibleDividerDecoration0, Drawable drawable0) {
            }

            @Override  // com.dji.industry.pilot.playback.view.FlexibleDividerDecoration$DrawableProvider
            public Drawable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, RecyclerView recyclerView0) {
                return this.gmr;
            }
        }

    }

    private int Wwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0) {
    }

    protected boolean Wwwwwwwwwwwwwwwwwwwwwwww(RecyclerView recyclerView0) {
        LayoutManager recyclerView$LayoutManager0 = recyclerView0.getLayoutManager();
        return (recyclerView$LayoutManager0 instanceof LinearLayoutManager) ? ((LinearLayoutManager)recyclerView$LayoutManager0).nG() : false;
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, RecyclerView recyclerView0) {
    }

    protected abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rect arg1, int arg2, RecyclerView arg3);

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder flexibleDividerDecoration$Builder0) {

        class com.dji.industry.pilot.playback.view.FlexibleDividerDecoration.2 implements SizeProvider {
            final FlexibleDividerDecoration gms;

            com.dji.industry.pilot.playback.view.FlexibleDividerDecoration.2(FlexibleDividerDecoration flexibleDividerDecoration0) {
            }

            @Override  // com.dji.industry.pilot.playback.view.FlexibleDividerDecoration$SizeProvider
            public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, RecyclerView recyclerView0) {
            }
        }

    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, RecyclerView recyclerView0) {
    }

    protected abstract Rect Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, RecyclerView arg2, View arg3);

    @Override  // androidx.recyclerview.widget.RecyclerView$ItemDecoration
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Canvas canvas0, RecyclerView recyclerView0, State recyclerView$State0) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$ItemDecoration
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rect rect0, View view0, RecyclerView recyclerView0, State recyclerView$State0) {
    }

    class com.dji.industry.pilot.playback.view.FlexibleDividerDecoration.3 {
        static final int[] gmt;

        static {
            com.dji.industry.pilot.playback.view.FlexibleDividerDecoration.3.gmt = new int[DividerType.values().length];
            try {
                com.dji.industry.pilot.playback.view.FlexibleDividerDecoration.3.gmt[DividerType.DRAWABLE.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.playback.view.FlexibleDividerDecoration.3.gmt[DividerType.PAINT.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.playback.view.FlexibleDividerDecoration.3.gmt[DividerType.COLOR.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

