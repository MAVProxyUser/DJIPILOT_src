package com.bumptech.glide;

import android.widget.AbsListView.OnScrollListener;
import android.widget.AbsListView;
import com.bumptech.glide.request.animation.GlideAnimation;
import com.bumptech.glide.request.target.BaseTarget;
import com.bumptech.glide.request.target.SizeReadyCallback;
import java.util.List;
import java.util.Queue;

public class ListPreloader implements AbsListView.OnScrollListener {
    public interface PreloadModelProvider {
        GenericRequestBuilder Illllllllllllllllllllll(Object arg1);

        List dK(int arg1);
    }

    public interface PreloadSizeProvider {
        int[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object arg1, int arg2, int arg3);
    }

    static class PreloadTarget extends BaseTarget {
        private int photoHeight;
        private int photoWidth;

        private PreloadTarget() {
        }

        PreloadTarget(com.bumptech.glide.ListPreloader.1 listPreloader$10) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PreloadTarget listPreloader$PreloadTarget0, int v) {
        }

        @Override  // com.bumptech.glide.request.target.Target
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SizeReadyCallback sizeReadyCallback0) {
            sizeReadyCallback0.Llll(this.photoWidth, this.photoHeight);
        }

        @Override  // com.bumptech.glide.request.target.Target
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, GlideAnimation glideAnimation0) {
        }
    }

    static final class PreloadTargetQueue {
        private final Queue queue;

        public PreloadTargetQueue(int v) {
        }

        public PreloadTarget Llllll(int v, int v1) {
            PreloadTarget listPreloader$PreloadTarget0 = (PreloadTarget)this.queue.poll();
            this.queue.offer(listPreloader$PreloadTarget0);
            PreloadTarget.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(listPreloader$PreloadTarget0, v);
            listPreloader$PreloadTarget0.photoHeight = v1;
            return listPreloader$PreloadTarget0;
        }
    }

    private int brA;
    private int brB;
    private int brC;
    private boolean brD;
    private final int brv;
    private final PreloadTargetQueue brw;
    private final PreloadModelProvider brx;
    private final PreloadSizeProvider bry;
    private int brz;

    public ListPreloader(int v) {

        class com.bumptech.glide.ListPreloader.1 implements PreloadModelProvider {
            final ListPreloader brE;

            com.bumptech.glide.ListPreloader.1(ListPreloader listPreloader0) {
            }

            @Override  // com.bumptech.glide.ListPreloader$PreloadModelProvider
            public GenericRequestBuilder Illllllllllllllllllllll(Object object0) {
                return this.brE.Illlllllllllllllllllllll(object0);
            }

            @Override  // com.bumptech.glide.ListPreloader$PreloadModelProvider
            public List dK(int v) {
            }
        }


        class com.bumptech.glide.ListPreloader.2 implements PreloadSizeProvider {
            final ListPreloader brE;

            com.bumptech.glide.ListPreloader.2(ListPreloader listPreloader0) {
            }

            @Override  // com.bumptech.glide.ListPreloader$PreloadSizeProvider
            public int[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, int v, int v1) {
            }
        }

    }

    public ListPreloader(PreloadModelProvider listPreloader$PreloadModelProvider0, PreloadSizeProvider listPreloader$PreloadSizeProvider0, int v) {
    }

    protected GenericRequestBuilder Illlllllllllllllllllllll(Object object0) {
    }

    protected int[] Illllllllllllllllllllllll(Object object0) {
    }

    private void Lllllll(int v, int v1) {
        int v3;
        int v2;
        if(v < v1) {
            v2 = Math.max(this.brz, v);
            v3 = v1;
        }
        else {
            v3 = Math.min(this.brA, v);
            v2 = v1;
        }
        int v4 = Math.min(this.brC, v3);
        int v5 = Math.min(this.brC, Math.max(0, v2));
        if(v < v1) {
            for(int v6 = v5; v6 < v4; ++v6) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.brx.dK(v6), v6, true);
            }
        }
        else {
            for(int v7 = v4 - 1; v7 >= v5; --v7) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.brx.dK(v7), v7, false);
            }
        }
        this.brA = v5;
        this.brz = v4;
    }

    protected List Llllllll(int v, int v1) {
    }

    private void Wwwwwwwwwwwwwwwww(int v, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, int v, boolean z) {
        int v1 = list0.size();
        if(z) {
            for(int v2 = 0; v2 < v1; ++v2) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0.get(v2), v, v2);
            }
        }
        else {
            for(int v3 = v1 - 1; v3 >= 0; --v3) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0.get(v3), v, v3);
            }
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, int v, int v1) {
    }

    private void cancelAll() {
        for(int v = 0; v < this.brv; ++v) {
            Glide.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.brw.Llllll(0, 0));
        }
    }

    @Override  // android.widget.AbsListView$OnScrollListener
    public void onScroll(AbsListView absListView0, int v, int v1, int v2) {
    }

    @Override  // android.widget.AbsListView$OnScrollListener
    public void onScrollStateChanged(AbsListView absListView0, int v) {
    }
}

