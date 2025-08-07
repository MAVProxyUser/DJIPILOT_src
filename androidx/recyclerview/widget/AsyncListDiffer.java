package androidx.recyclerview.widget;

import android.os.Handler;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

public class AsyncListDiffer {
    static class MainThreadExecutor implements Executor {
        final Handler mHandler;

        @Override
        public void execute(Runnable runnable0) {
        }
    }

    private List aAi;
    private final ListUpdateCallback awm;
    final AsyncDifferConfig awn;
    final Executor awo;
    int aws;
    private List axe;
    private static final Executor uB;

    static {
    }

    public AsyncListDiffer(ListUpdateCallback listUpdateCallback0, AsyncDifferConfig asyncDifferConfig0) {
    }

    public AsyncListDiffer(Adapter recyclerView$Adapter0, ItemCallback diffUtil$ItemCallback0) {
    }

    public void Wwwwwwwwwwwwwwwww(List list0) {
        int v = this.aws + 1;
        this.aws = v;
        List list1 = this.axe;
        if(list0 == list1) {
            return;
        }
        if(list0 == null) {
            this.axe = null;
            this.aAi = Collections.emptyList();
            this.awm.Illlllllllllllll(0, list1.size());
            return;
        }
        if(list1 == null) {
            this.axe = list0;
            this.aAi = Collections.unmodifiableList(list0);
            this.awm.Illllllllllllllll(0, list0.size());
            return;
        }
        this.awn.mA().execute(new Runnable(list1, list0, v) {
            final List aAj;
            final List aAk;
            final AsyncListDiffer aAl;
            final int awA;

            {
                AsyncListDiffer.this = asyncListDiffer0;
                this.aAj = list0;
                this.aAk = list1;
                this.awA = v;
                super();
            }

            @Override
            public void run() {

                class androidx.recyclerview.widget.AsyncListDiffer.1.2 implements Runnable {
                    final androidx.recyclerview.widget.AsyncListDiffer.1 aAm;
                    final DiffResult awD;

                    androidx.recyclerview.widget.AsyncListDiffer.1.2(androidx.recyclerview.widget.AsyncListDiffer.1 asyncListDiffer$10, DiffResult diffUtil$DiffResult0) {
                    }

                    @Override
                    public void run() {
                    }
                }


                class androidx.recyclerview.widget.AsyncListDiffer.1.1 extends Callback {
                    final androidx.recyclerview.widget.AsyncListDiffer.1 aAm;

                    androidx.recyclerview.widget.AsyncListDiffer.1.1(androidx.recyclerview.widget.AsyncListDiffer.1 asyncListDiffer$10) {
                    }

                    @Override  // androidx.recyclerview.widget.DiffUtil$Callback
                    public boolean Il(int v, int v1) {
                        Object object0 = this.aAm.aAj.get(v);
                        Object object1 = this.aAm.aAk.get(v1);
                        if(object0 != null && object1 != null) {
                            return AsyncListDiffer.this.awn.mB().Wwwwwwwwwwwwwwwwwwwwwwwww(object0, object1);
                        }
                        if(object0 == null && object1 == null) {
                            return true;
                        }
                        throw new AssertionError();
                    }

                    @Override  // androidx.recyclerview.widget.DiffUtil$Callback
                    public boolean Ill(int v, int v1) {
                    }

                    @Override  // androidx.recyclerview.widget.DiffUtil$Callback
                    public Object Illl(int v, int v1) {
                    }

                    @Override  // androidx.recyclerview.widget.DiffUtil$Callback
                    public int mm() {
                    }

                    @Override  // androidx.recyclerview.widget.DiffUtil$Callback
                    public int mn() {
                    }
                }

            }
        });
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, DiffResult diffUtil$DiffResult0) {
        this.axe = list0;
        this.aAi = Collections.unmodifiableList(list0);
        diffUtil$DiffResult0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.awm);
    }

    public List mD() {
    }
}

