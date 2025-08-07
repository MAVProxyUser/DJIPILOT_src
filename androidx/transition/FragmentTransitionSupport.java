package androidx.transition;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentTransitionImpl;
import java.util.ArrayList;
import java.util.List;

public class FragmentTransitionSupport extends FragmentTransitionImpl {
    @Override  // androidx.fragment.app.FragmentTransitionImpl
    public Object Kkkkkkkkkkkkkkkkkkkkkkk(Object object0) {
    }

    @Override  // androidx.fragment.app.FragmentTransitionImpl
    public Object Kkkkkkkkkkkkkkkkkkkkkkkk(Object object0) {
        return object0 != null ? ((Transition)object0).clone() : null;
    }

    @Override  // androidx.fragment.app.FragmentTransitionImpl
    public boolean Kkkkkkkkkkkkkkkkkkkkkkkkk(Object object0) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0) {
    }

    @Override  // androidx.fragment.app.FragmentTransitionImpl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, View view0) {
    }

    @Override  // androidx.fragment.app.FragmentTransitionImpl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, View view0) {
    }

    @Override  // androidx.fragment.app.FragmentTransitionImpl
    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Object object1, Object object2) {
    }

    @Override  // androidx.fragment.app.FragmentTransitionImpl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Rect rect0) {

        class androidx.transition.FragmentTransitionSupport.4 extends EpicenterCallback {
            final FragmentTransitionSupport aNw;
            final Rect apo;

            androidx.transition.FragmentTransitionSupport.4(Rect rect0) {
                FragmentTransitionSupport.this = fragmentTransitionSupport0;
                this.apo = rect0;
            }

            @Override  // androidx.transition.Transition$EpicenterCallback
            public Rect Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0) {
                return this.apo == null || (this.apo.isEmpty()) ? null : this.apo;
            }
        }

    }

    @Override  // androidx.fragment.app.FragmentTransitionImpl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, View view0) {

        class androidx.transition.FragmentTransitionSupport.1 extends EpicenterCallback {
            final FragmentTransitionSupport aNw;
            final Rect apo;

            androidx.transition.FragmentTransitionSupport.1(Rect rect0) {
                FragmentTransitionSupport.this = fragmentTransitionSupport0;
                this.apo = rect0;
            }

            @Override  // androidx.transition.Transition$EpicenterCallback
            public Rect Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0) {
            }
        }

    }

    @Override  // androidx.fragment.app.FragmentTransitionImpl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, View view0, ArrayList arrayList0) {

        class androidx.transition.FragmentTransitionSupport.2 implements TransitionListener {
            final FragmentTransitionSupport aNw;
            final View apC;
            final ArrayList apa;

            androidx.transition.FragmentTransitionSupport.2(FragmentTransitionSupport fragmentTransitionSupport0, View view0, ArrayList arrayList0) {
            }

            @Override  // androidx.transition.Transition$TransitionListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0) {
            }

            @Override  // androidx.transition.Transition$TransitionListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0) {
            }

            @Override  // androidx.transition.Transition$TransitionListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0) {
            }

            @Override  // androidx.transition.Transition$TransitionListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0) {
            }

            @Override  // androidx.transition.Transition$TransitionListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0) {
            }
        }

    }

    @Override  // androidx.fragment.app.FragmentTransitionImpl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, ArrayList arrayList0, ArrayList arrayList1) {
        int v = 0;
        if((((Transition)object0) instanceof TransitionSet)) {
            int v1 = ((TransitionSet)(((Transition)object0))).getTransitionCount();
            while(v < v1) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((TransitionSet)(((Transition)object0))).cn(v), arrayList0, arrayList1);
                ++v;
            }
        }
        else if(!FragmentTransitionSupport.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Transition)object0))) {
            List list0 = ((Transition)object0).getTargets();
            if(list0.size() == arrayList0.size() && (list0.containsAll(arrayList0))) {
                int v2 = arrayList1 == null ? 0 : arrayList1.size();
                while(v < v2) {
                    ((Transition)object0).addTarget(((View)arrayList1.get(v)));
                    ++v;
                }
                for(int v3 = arrayList0.size() - 1; v3 >= 0; --v3) {
                    ((Transition)object0).removeTarget(((View)arrayList0.get(v3)));
                }
            }
        }
    }

    @Override  // androidx.fragment.app.FragmentTransitionImpl
    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Object object1, Object object2) {
        Object object3 = new TransitionSet();
        if(object0 != null) {
            ((TransitionSet)object3).Wwwwwwwwwwwwwwwwwwwwwwwwwww(((Transition)object0));
        }
        if(object1 != null) {
            ((TransitionSet)object3).Wwwwwwwwwwwwwwwwwwwwwwwwwww(((Transition)object1));
        }
        if(object2 != null) {
            ((TransitionSet)object3).Wwwwwwwwwwwwwwwwwwwwwwwwwww(((Transition)object2));
        }
        return object3;
    }

    @Override  // androidx.fragment.app.FragmentTransitionImpl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, Object object0) {
    }

    @Override  // androidx.fragment.app.FragmentTransitionImpl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, View view0, ArrayList arrayList0) {
    }

    @Override  // androidx.fragment.app.FragmentTransitionImpl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Object object1, ArrayList arrayList0, Object object2, ArrayList arrayList1, Object object3, ArrayList arrayList2) {

        class androidx.transition.FragmentTransitionSupport.3 implements TransitionListener {
            final FragmentTransitionSupport aNw;
            final Object apD;
            final ArrayList apa;
            final Object apb;
            final ArrayList apf;
            final ArrayList apg;
            final Object aph;

            androidx.transition.FragmentTransitionSupport.3(Object object0, ArrayList arrayList0, Object object1, ArrayList arrayList1, Object object2, ArrayList arrayList2) {
                FragmentTransitionSupport.this = fragmentTransitionSupport0;
                this.apb = object0;
                this.apg = arrayList0;
                this.aph = object1;
                this.apa = arrayList1;
                this.apD = object2;
                this.apf = arrayList2;
                super();
            }

            @Override  // androidx.transition.Transition$TransitionListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0) {
            }

            @Override  // androidx.transition.Transition$TransitionListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0) {
            }

            @Override  // androidx.transition.Transition$TransitionListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0) {
            }

            @Override  // androidx.transition.Transition$TransitionListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0) {
            }

            @Override  // androidx.transition.Transition$TransitionListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0) {
            }
        }

    }

    @Override  // androidx.fragment.app.FragmentTransitionImpl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, ArrayList arrayList0) {
    }

    @Override  // androidx.fragment.app.FragmentTransitionImpl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, ArrayList arrayList0, ArrayList arrayList1) {
        if(((TransitionSet)object0) != null) {
            ((TransitionSet)object0).getTargets().clear();
            ((TransitionSet)object0).getTargets().addAll(arrayList1);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((TransitionSet)object0), arrayList0, arrayList1);
        }
    }
}

