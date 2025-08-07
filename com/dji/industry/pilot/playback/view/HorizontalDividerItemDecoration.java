package com.dji.industry.pilot.playback.view;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView.LayoutParams;
import androidx.recyclerview.widget.RecyclerView;

public class HorizontalDividerItemDecoration extends FlexibleDividerDecoration {
    public static class Builder extends com.dji.industry.pilot.playback.view.FlexibleDividerDecoration.Builder {
        private MarginProvider gmB;

        public Builder(Context context0) {
        }

        static MarginProvider Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder horizontalDividerItemDecoration$Builder0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MarginProvider horizontalDividerItemDecoration$MarginProvider0) {
        }

        public Builder aj(int v, int v1) {

            class com.dji.industry.pilot.playback.view.HorizontalDividerItemDecoration.Builder.2 implements MarginProvider {
                final Builder gmC;
                final int gmD;
                final int gmE;

                com.dji.industry.pilot.playback.view.HorizontalDividerItemDecoration.Builder.2(Builder horizontalDividerItemDecoration$Builder0, int v, int v1) {
                }

                @Override  // com.dji.industry.pilot.playback.view.HorizontalDividerItemDecoration$MarginProvider
                public int Wwwwwwwwwwwwwwwwwwwwwwwww(int v, RecyclerView recyclerView0) {
                }

                @Override  // com.dji.industry.pilot.playback.view.HorizontalDividerItemDecoration$MarginProvider
                public int Wwwwwwwwwwwwwwwwwwwwwwwwww(int v, RecyclerView recyclerView0) {
                }
            }

        }

        public Builder ak(int v, int v1) {
        }

        public HorizontalDividerItemDecoration bCs() {
        }

        public Builder vN(int v) {
        }

        public Builder vO(int v) {
        }

        class com.dji.industry.pilot.playback.view.HorizontalDividerItemDecoration.Builder.1 implements MarginProvider {
            final Builder gmC;

            com.dji.industry.pilot.playback.view.HorizontalDividerItemDecoration.Builder.1(Builder horizontalDividerItemDecoration$Builder0) {
            }

            @Override  // com.dji.industry.pilot.playback.view.HorizontalDividerItemDecoration$MarginProvider
            public int Wwwwwwwwwwwwwwwwwwwwwwwww(int v, RecyclerView recyclerView0) {
            }

            @Override  // com.dji.industry.pilot.playback.view.HorizontalDividerItemDecoration$MarginProvider
            public int Wwwwwwwwwwwwwwwwwwwwwwwwww(int v, RecyclerView recyclerView0) {
                return 0;
            }
        }

    }

    public interface MarginProvider {
        int Wwwwwwwwwwwwwwwwwwwwwwwww(int arg1, RecyclerView arg2);

        int Wwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, RecyclerView arg2);
    }

    private MarginProvider gmB;

    protected HorizontalDividerItemDecoration(Builder horizontalDividerItemDecoration$Builder0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwww(int v, RecyclerView recyclerView0) {
    }

    @Override  // com.dji.industry.pilot.playback.view.FlexibleDividerDecoration
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rect rect0, int v, RecyclerView recyclerView0) {
    }

    @Override  // com.dji.industry.pilot.playback.view.FlexibleDividerDecoration
    protected Rect Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, RecyclerView recyclerView0, View view0) {
        Rect rect0 = new Rect(0, 0, 0, 0);
        int v1 = (int)ViewCompat.Kkkkkkkkk(view0);
        int v2 = (int)ViewCompat.Kkkkkkkk(view0);
        LayoutParams recyclerView$LayoutParams0 = (LayoutParams)view0.getLayoutParams();
        rect0.left = recyclerView0.getPaddingLeft() + this.gmB.Wwwwwwwwwwwwwwwwwwwwwwwwww(v, recyclerView0) + v1;
        rect0.right = recyclerView0.getWidth() - recyclerView0.getPaddingRight() - this.gmB.Wwwwwwwwwwwwwwwwwwwwwwwww(v, recyclerView0) + v1;
        int v3 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(v, recyclerView0);
        boolean z = this.Wwwwwwwwwwwwwwwwwwwwwwww(recyclerView0);
        if(this.gmj != DividerType.DRAWABLE) {
            rect0.top = z ? view0.getTop() - recyclerView$LayoutParams0.topMargin - v3 / 2 + v2 : view0.getBottom() + recyclerView$LayoutParams0.bottomMargin + v3 / 2 + v2;
            rect0.bottom = rect0.top;
        }
        else if(z) {
            rect0.bottom = view0.getTop() - recyclerView$LayoutParams0.topMargin + v2;
            rect0.top = rect0.bottom - v3;
        }
        else {
            rect0.top = view0.getBottom() + recyclerView$LayoutParams0.bottomMargin + v2;
            rect0.bottom = rect0.top + v3;
        }
        if(this.gmq) {
            if(z) {
                rect0.top += v3;
                rect0.bottom += v3;
                return rect0;
            }
            rect0.top -= v3;
            rect0.bottom -= v3;
        }
        return rect0;
    }
}

