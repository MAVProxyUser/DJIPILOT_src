package io.rx_cache2;

import io.reactivex.Observable;
import io.reactivex.functions.Function;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ActionsList {
    public interface Evict {
        Observable Wwwwwwwwwwwwwwwwww(Observable arg1);
    }

    public interface Func1Count {
        boolean WM(int arg1);
    }

    public interface Func1Element {
        boolean fY(Object arg1);
    }

    public interface Func2 {
        boolean dG(int arg1, int arg2);
    }

    public interface Func3 {
        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, int arg2, Object arg3);
    }

    public interface Replace {
        Object call(Object arg1);
    }

    protected Observable nqj;
    protected final Evict nqk;
    boolean nql;

    public ActionsList(Evict actionsList$Evict0, Observable observable0) {
    }

    public ActionsList WI(int v) {

        class io.rx_cache2.ActionsList.7 implements Func1Count {
            final ActionsList nqm;

            io.rx_cache2.ActionsList.7(ActionsList actionsList0) {
            }

            @Override  // io.rx_cache2.ActionsList$Func1Count
            public boolean WM(int v) {
            }
        }

    }

    public ActionsList WJ(int v) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Func1Count() {
            final ActionsList nqm;

            @Override  // io.rx_cache2.ActionsList$Func1Count
            public boolean WM(int v) {
            }
        }, v);
    }

    public ActionsList WK(int v) {

        class io.rx_cache2.ActionsList.17 implements Func3 {
            final ActionsList nqm;
            final int nqo;

            io.rx_cache2.ActionsList.17(ActionsList actionsList0, int v) {
            }

            @Override  // io.rx_cache2.ActionsList$Func3
            public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Object object0) {
            }
        }

    }

    public ActionsList WL(int v) {

        class io.rx_cache2.ActionsList.18 implements Func3 {
            final ActionsList nqm;
            final int nqo;

            io.rx_cache2.ActionsList.18(ActionsList actionsList0, int v) {
            }

            @Override  // io.rx_cache2.ActionsList$Func3
            public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Object object0) {
            }
        }

    }

    public ActionsList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Func1Count actionsList$Func1Count0) {

        class io.rx_cache2.ActionsList.12 implements Func3 {
            final ActionsList nqm;
            final Func1Count nqn;

            io.rx_cache2.ActionsList.12(ActionsList actionsList0, Func1Count actionsList$Func1Count0) {
            }

            @Override  // io.rx_cache2.ActionsList$Func3
            public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Object object0) {
            }
        }

    }

    public ActionsList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Func1Count actionsList$Func1Count0, int v) {

        class io.rx_cache2.ActionsList.13 implements Func3 {
            final ActionsList nqm;
            final Func1Count nqn;
            final int nqo;

            io.rx_cache2.ActionsList.13(int v, Func1Count actionsList$Func1Count0) {
                ActionsList.this = actionsList0;
                this.nqo = v;
                this.nqn = actionsList$Func1Count0;
                super();
            }

            @Override  // io.rx_cache2.ActionsList$Func3
            public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Object object0) {
            }
        }

    }

    public ActionsList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Func1Element actionsList$Func1Element0, Replace actionsList$Replace0) {

        class io.rx_cache2.ActionsList.22 implements Func3 {
            final ActionsList nqm;
            final Func1Element nqp;

            io.rx_cache2.ActionsList.22(ActionsList actionsList0, Func1Element actionsList$Func1Element0) {
            }

            @Override  // io.rx_cache2.ActionsList$Func3
            public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Object object0) {
            }
        }

    }

    public ActionsList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Func3 actionsList$Func30) {

        class io.rx_cache2.ActionsList.19 implements Function {
            final ActionsList nqm;
            final Func3 nqq;

            io.rx_cache2.ActionsList.19(ActionsList actionsList0, Func3 actionsList$Func30) {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }

            public List apply(List list0) throws Exception {
                int v = list0.size();
                for(int v1 = 0; v1 < v; ++v1) {
                    Object object0 = list0.get(v1);
                    if(this.nqq.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(v1, v, object0)) {
                        list0.set(v1, null);
                    }
                }
                list0.removeAll(Collections.singleton(null));
                return list0;
            }
        }

    }

    public ActionsList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Func3 actionsList$Func30, Replace actionsList$Replace0) {

        class io.rx_cache2.ActionsList.23 implements Function {
            final ActionsList nqm;
            final Func3 nqq;
            final Replace nqr;

            io.rx_cache2.ActionsList.23(ActionsList actionsList0, Func3 actionsList$Func30, Replace actionsList$Replace0) {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
                return this.apply(((List)object0));
            }

            public List apply(List list0) throws Exception {
                int v = list0.size();
                for(int v1 = 0; v1 < v; ++v1) {
                    Object object0 = list0.get(v1);
                    if(this.nqq.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(v1, v, object0)) {
                        Object object1 = list0.get(v1);
                        list0.set(v1, this.nqr.call(object1));
                    }
                }
                return list0;
            }
        }

    }

    public static ActionsList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Evict actionsList$Evict0, Observable observable0) {
    }

    public ActionsList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Func1Count actionsList$Func1Count0) {

        class io.rx_cache2.ActionsList.10 implements Func3 {
            final ActionsList nqm;
            final Func1Count nqn;

            io.rx_cache2.ActionsList.10(Func1Count actionsList$Func1Count0) {
                ActionsList.this = actionsList0;
                this.nqn = actionsList$Func1Count0;
                super();
            }

            @Override  // io.rx_cache2.ActionsList$Func3
            public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Object object0) {
            }
        }

    }

    public ActionsList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Func1Count actionsList$Func1Count0, int v) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Func3(v, actionsList$Func1Count0) {
            final ActionsList nqm;
            final Func1Count nqn;
            final int nqo;

            {
                ActionsList.this = actionsList0;
                this.nqo = v;
                this.nqn = actionsList$Func1Count0;
                super();
            }

            @Override  // io.rx_cache2.ActionsList$Func3
            public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Object object0) {
            }
        });
    }

    public ActionsList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Func1Element actionsList$Func1Element0) {

        class io.rx_cache2.ActionsList.14 implements Func3 {
            final ActionsList nqm;
            final Func1Element nqp;

            io.rx_cache2.ActionsList.14(Func1Element actionsList$Func1Element0) {
                ActionsList.this = actionsList0;
                this.nqp = actionsList$Func1Element0;
                super();
            }

            @Override  // io.rx_cache2.ActionsList$Func3
            public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Object object0) {
            }
        }

    }

    public ActionsList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Func1Element actionsList$Func1Element0, Replace actionsList$Replace0) {

        class io.rx_cache2.ActionsList.20 implements Func3 {
            final ActionsList nqm;
            final Func1Element nqp;

            io.rx_cache2.ActionsList.20(Func1Element actionsList$Func1Element0) {
                ActionsList.this = actionsList0;
                this.nqp = actionsList$Func1Element0;
                super();
            }

            @Override  // io.rx_cache2.ActionsList$Func3
            public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Object object0) {
            }
        }

    }

    public ActionsList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Func2 actionsList$Func20, Object object0) {
    }

    public ActionsList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Func2 actionsList$Func20, List list0) {

        class io.rx_cache2.ActionsList.5 implements Function {
            final ActionsList nqm;
            final Func2 nqs;
            final List nqt;

            io.rx_cache2.ActionsList.5(ActionsList actionsList0, Func2 actionsList$Func20, List list0) {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
                return this.apply(((List)object0));
            }

            public List apply(List list0) throws Exception {
            }
        }

    }

    public ActionsList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Func3 actionsList$Func30) {
        this.nqj = this.nqj.map(new Function(actionsList$Func30) {
            final ActionsList nqm;
            final Func3 nqq;

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }

            public List apply(List list0) throws Exception {
            }
        });
        return this;
    }

    public ActionsList Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Func3 actionsList$Func30, Replace actionsList$Replace0) {

        class io.rx_cache2.ActionsList.21 implements Function {
            final ActionsList nqm;
            final Func3 nqq;
            final Replace nqr;

            io.rx_cache2.ActionsList.21(ActionsList actionsList0, Func3 actionsList$Func30, Replace actionsList$Replace0) {
            }

            @Override  // io.reactivex.functions.Function
            public Object apply(Object object0) throws Exception {
            }

            public List apply(List list0) throws Exception {
            }
        }

    }

    public Observable ehB() {
    }

    public ActionsList elf() {

        class io.rx_cache2.ActionsList.6 implements Func3 {
            final ActionsList nqm;

            io.rx_cache2.ActionsList.6(ActionsList actionsList0) {
            }

            @Override  // io.rx_cache2.ActionsList$Func3
            public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Object object0) {
            }
        }

    }

    public ActionsList elg() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Func3() {
            final ActionsList nqm;

            @Override  // io.rx_cache2.ActionsList$Func3
            public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Object object0) {
            }
        });
    }

    public ActionsList elh() {

        class io.rx_cache2.ActionsList.16 implements Func3 {
            final ActionsList nqm;

            io.rx_cache2.ActionsList.16(ActionsList actionsList0) {
            }

            @Override  // io.rx_cache2.ActionsList$Func3
            public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, Object object0) {
            }
        }

    }

    public ActionsList fW(Object object0) {

        class io.rx_cache2.ActionsList.1 implements Func2 {
            final ActionsList nqm;

            io.rx_cache2.ActionsList.1() {
                ActionsList.this = actionsList0;
                super();
            }

            @Override  // io.rx_cache2.ActionsList$Func2
            public boolean dG(int v, int v1) {
                return v == 0;
            }
        }

    }

    public ActionsList fX(Object object0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Func2() {
            final ActionsList nqm;

            @Override  // io.rx_cache2.ActionsList$Func2
            public boolean dG(int v, int v1) {
            }
        }, Arrays.asList(new Object[]{object0}));
    }

    public ActionsList gA(List list0) {

        class io.rx_cache2.ActionsList.3 implements Func2 {
            final ActionsList nqm;

            io.rx_cache2.ActionsList.3(ActionsList actionsList0) {
            }

            @Override  // io.rx_cache2.ActionsList$Func2
            public boolean dG(int v, int v1) {
                return v == 0;
            }
        }

    }

    public ActionsList gB(List list0) {

        class io.rx_cache2.ActionsList.4 implements Func2 {
            final ActionsList nqm;

            io.rx_cache2.ActionsList.4(ActionsList actionsList0) {
            }

            @Override  // io.rx_cache2.ActionsList$Func2
            public boolean dG(int v, int v1) {
            }
        }

    }
}

