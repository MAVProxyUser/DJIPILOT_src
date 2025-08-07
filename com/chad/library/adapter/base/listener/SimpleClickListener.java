package com.chad.library.adapter.base.listener;

import android.view.GestureDetector.OnGestureListener;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.GestureDetectorCompat;
import androidx.recyclerview.widget.RecyclerView.OnItemTouchListener;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import java.util.HashSet;
import java.util.Set;

public abstract class SimpleClickListener implements OnItemTouchListener {
    class ItemTouchHelperGestureListener implements GestureDetector.OnGestureListener {
        private RecyclerView recyclerView;

        ItemTouchHelperGestureListener(SimpleClickListener simpleClickListener0, RecyclerView recyclerView0) {
        }

        @Override  // android.view.GestureDetector$OnGestureListener
        public boolean onDown(MotionEvent motionEvent0) {
        }

        @Override  // android.view.GestureDetector$OnGestureListener
        public boolean onFling(MotionEvent motionEvent0, MotionEvent motionEvent1, float f, float f1) {
        }

        @Override  // android.view.GestureDetector$OnGestureListener
        public void onLongPress(MotionEvent motionEvent0) {
            int v2;
            if(this.recyclerView.getScrollState() != 0) {
                return;
            }
            if((SimpleClickListener.access$000(SimpleClickListener.this)) && SimpleClickListener.this.mPressedView != null) {
                SimpleClickListener.this.mPressedView.performHapticFeedback(0);
                BaseViewHolder baseViewHolder0 = (BaseViewHolder)this.recyclerView.getChildViewHolder(SimpleClickListener.this.mPressedView);
                int v = baseViewHolder0.getLayoutPosition();
                if(!SimpleClickListener.access$300(SimpleClickListener.this, v)) {
                    HashSet hashSet0 = baseViewHolder0.getItemChildLongClickViewIds();
                    Set set0 = baseViewHolder0.getNestViews();
                    if(hashSet0 != null && hashSet0.size() > 0) {
                        for(Object object0: hashSet0) {
                            Integer integer0 = (Integer)object0;
                            View view0 = SimpleClickListener.this.mPressedView.findViewById(integer0.intValue());
                            if(!SimpleClickListener.this.inRangeOfView(view0, motionEvent0) || !view0.isEnabled()) {
                                continue;
                            }
                            if(set0 == null || !set0.contains(integer0)) {
                                SimpleClickListener.access$400(SimpleClickListener.this, motionEvent0, view0);
                                BaseQuickAdapter baseQuickAdapter0 = SimpleClickListener.this.baseQuickAdapter;
                                int v1 = baseViewHolder0.getLayoutPosition() - SimpleClickListener.this.baseQuickAdapter.getHeaderLayoutCount();
                                SimpleClickListener.this.onItemChildLongClick(baseQuickAdapter0, view0, v1);
                                view0.setPressed(true);
                                SimpleClickListener.access$202(SimpleClickListener.this, true);
                            }
                            v2 = 1;
                            goto label_28;
                        }
                    }
                    v2 = 0;
                label_28:
                    if(v2 == 0) {
                        BaseQuickAdapter baseQuickAdapter1 = SimpleClickListener.this.baseQuickAdapter;
                        int v3 = baseViewHolder0.getLayoutPosition() - SimpleClickListener.this.baseQuickAdapter.getHeaderLayoutCount();
                        SimpleClickListener.this.onItemLongClick(baseQuickAdapter1, SimpleClickListener.this.mPressedView, v3);
                        SimpleClickListener.access$400(SimpleClickListener.this, motionEvent0, SimpleClickListener.this.mPressedView);
                        SimpleClickListener.this.mPressedView.setPressed(true);
                        if(hashSet0 != null) {
                            for(Object object1: hashSet0) {
                                View view1 = SimpleClickListener.this.mPressedView.findViewById(((Integer)object1).intValue());
                                if(view1 == null) {
                                    continue;
                                }
                                view1.setPressed(false);
                            }
                        }
                        SimpleClickListener.access$202(SimpleClickListener.this, true);
                    }
                }
            }
        }

        @Override  // android.view.GestureDetector$OnGestureListener
        public boolean onScroll(MotionEvent motionEvent0, MotionEvent motionEvent1, float f, float f1) {
        }

        @Override  // android.view.GestureDetector$OnGestureListener
        public void onShowPress(MotionEvent motionEvent0) {
        }

        @Override  // android.view.GestureDetector$OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent0) {
        }

        private void resetPressedView(View view0) {

            class com.chad.library.adapter.base.listener.SimpleClickListener.ItemTouchHelperGestureListener.1 implements Runnable {
                final View val$pressedView;

                com.chad.library.adapter.base.listener.SimpleClickListener.ItemTouchHelperGestureListener.1(ItemTouchHelperGestureListener simpleClickListener$ItemTouchHelperGestureListener0, View view0) {
                }

                @Override
                public void run() {
                }
            }

        }
    }

    public static String TAG;
    protected BaseQuickAdapter baseQuickAdapter;
    private GestureDetectorCompat mGestureDetector;
    private boolean mIsPrepressed;
    private boolean mIsShowPress;
    private View mPressedView;
    private RecyclerView recyclerView;

    static {
    }

    static boolean access$000(SimpleClickListener simpleClickListener0) {
    }

    static boolean access$002(SimpleClickListener simpleClickListener0, boolean z) {
    }

    static View access$102(SimpleClickListener simpleClickListener0, View view0) {
    }

    static boolean access$202(SimpleClickListener simpleClickListener0, boolean z) {
    }

    static boolean access$300(SimpleClickListener simpleClickListener0, int v) {
    }

    static void access$400(SimpleClickListener simpleClickListener0, MotionEvent motionEvent0, View view0) {
    }

    public boolean inRangeOfView(View view0, MotionEvent motionEvent0) {
        int[] arr_v = new int[2];
        if(view0 != null && (view0.isShown())) {
            view0.getLocationOnScreen(arr_v);
            int v = arr_v[0];
            int v1 = arr_v[1];
            return motionEvent0.getRawX() >= ((float)v) && motionEvent0.getRawX() <= ((float)(v + view0.getWidth())) && motionEvent0.getRawY() >= ((float)v1) && motionEvent0.getRawY() <= ((float)(v1 + view0.getHeight()));
        }
        return false;
    }

    private boolean isHeaderOrFooterPosition(int v) {
    }

    private boolean isHeaderOrFooterView(int v) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$OnItemTouchListener
    public boolean onInterceptTouchEvent(RecyclerView recyclerView0, MotionEvent motionEvent0) {
    }

    public abstract void onItemChildClick(BaseQuickAdapter arg1, View arg2, int arg3);

    public abstract void onItemChildLongClick(BaseQuickAdapter arg1, View arg2, int arg3);

    public abstract void onItemClick(BaseQuickAdapter arg1, View arg2, int arg3);

    public abstract void onItemLongClick(BaseQuickAdapter arg1, View arg2, int arg3);

    @Override  // androidx.recyclerview.widget.RecyclerView$OnItemTouchListener
    public void onRequestDisallowInterceptTouchEvent(boolean z) {
    }

    @Override  // androidx.recyclerview.widget.RecyclerView$OnItemTouchListener
    public void onTouchEvent(RecyclerView recyclerView0, MotionEvent motionEvent0) {
    }

    private void setPressViewHotSpot(MotionEvent motionEvent0, View view0) {
    }
}

