package androidx.fragment.app;

import android.graphics.Rect;
import android.transition.Transition.EpicenterCallback;
import android.transition.Transition.TransitionListener;
import android.transition.Transition;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

class FragmentTransitionCompat21 extends FragmentTransitionImpl {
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

    @Override  // androidx.fragment.app.FragmentTransitionImpl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, View view0) {
    }

    @Override  // androidx.fragment.app.FragmentTransitionImpl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, View view0) {
        if(object0 != null) {
            ((Transition)object0).addTarget(view0);
        }
    }

    @Override  // androidx.fragment.app.FragmentTransitionImpl
    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Object object1, Object object2) {
        Object object3 = (Transition)object0;
        if(object3 != null && ((Transition)object1) != null) {
            object3 = new TransitionSet().addTransition(((Transition)object3)).addTransition(((Transition)object1)).setOrdering(1);
        }
        else if(object3 == null) {
            object3 = ((Transition)object1) == null ? null : ((Transition)object1);
        }
        if(((Transition)object2) != null) {
            Object object4 = new TransitionSet();
            if(object3 != null) {
                ((TransitionSet)object4).addTransition(((Transition)object3));
            }
            ((TransitionSet)object4).addTransition(((Transition)object2));
            return object4;
        }
        return object3;
    }

    @Override  // androidx.fragment.app.FragmentTransitionImpl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Rect rect0) {

        class androidx.fragment.app.FragmentTransitionCompat21.4 extends Transition.EpicenterCallback {
            final FragmentTransitionCompat21 apB;
            final Rect apo;

            androidx.fragment.app.FragmentTransitionCompat21.4(Rect rect0) {
                FragmentTransitionCompat21.this = fragmentTransitionCompat210;
                this.apo = rect0;
                super();
            }

            @Override  // android.transition.Transition$EpicenterCallback
            public Rect onGetEpicenter(Transition transition0) {
                return this.apo == null || (this.apo.isEmpty()) ? null : this.apo;
            }
        }

    }

    @Override  // androidx.fragment.app.FragmentTransitionImpl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, View view0) {

        class androidx.fragment.app.FragmentTransitionCompat21.1 extends Transition.EpicenterCallback {
            final FragmentTransitionCompat21 apB;
            final Rect apo;

            androidx.fragment.app.FragmentTransitionCompat21.1(Rect rect0) {
                FragmentTransitionCompat21.this = fragmentTransitionCompat210;
                this.apo = rect0;
                super();
            }

            @Override  // android.transition.Transition$EpicenterCallback
            public Rect onGetEpicenter(Transition transition0) {
                return this.apo;
            }
        }

    }

    @Override  // androidx.fragment.app.FragmentTransitionImpl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, View view0, ArrayList arrayList0) {

        class androidx.fragment.app.FragmentTransitionCompat21.2 implements Transition.TransitionListener {
            final FragmentTransitionCompat21 apB;
            final View apC;
            final ArrayList apa;

            androidx.fragment.app.FragmentTransitionCompat21.2(FragmentTransitionCompat21 fragmentTransitionCompat210, View view0, ArrayList arrayList0) {
            }

            @Override  // android.transition.Transition$TransitionListener
            public void onTransitionCancel(Transition transition0) {
            }

            @Override  // android.transition.Transition$TransitionListener
            public void onTransitionEnd(Transition transition0) {
            }

            @Override  // android.transition.Transition$TransitionListener
            public void onTransitionPause(Transition transition0) {
            }

            @Override  // android.transition.Transition$TransitionListener
            public void onTransitionResume(Transition transition0) {
            }

            @Override  // android.transition.Transition$TransitionListener
            public void onTransitionStart(Transition transition0) {
            }
        }

    }

    @Override  // androidx.fragment.app.FragmentTransitionImpl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, ArrayList arrayList0, ArrayList arrayList1) {
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Transition transition0) {
    }

    @Override  // androidx.fragment.app.FragmentTransitionImpl
    public Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Object object1, Object object2) {
    }

    @Override  // androidx.fragment.app.FragmentTransitionImpl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewGroup viewGroup0, Object object0) {
    }

    @Override  // androidx.fragment.app.FragmentTransitionImpl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, View view0, ArrayList arrayList0) {
    }

    @Override  // androidx.fragment.app.FragmentTransitionImpl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, Object object1, ArrayList arrayList0, Object object2, ArrayList arrayList1, Object object3, ArrayList arrayList2) {
        ((Transition)object0).addListener(new Transition.TransitionListener(object1, arrayList0, object2, arrayList1, object3, arrayList2) {
            final FragmentTransitionCompat21 apB;
            final Object apD;
            final ArrayList apa;
            final Object apb;
            final ArrayList apf;
            final ArrayList apg;
            final Object aph;

            @Override  // android.transition.Transition$TransitionListener
            public void onTransitionCancel(Transition transition0) {
            }

            @Override  // android.transition.Transition$TransitionListener
            public void onTransitionEnd(Transition transition0) {
            }

            @Override  // android.transition.Transition$TransitionListener
            public void onTransitionPause(Transition transition0) {
            }

            @Override  // android.transition.Transition$TransitionListener
            public void onTransitionResume(Transition transition0) {
            }

            @Override  // android.transition.Transition$TransitionListener
            public void onTransitionStart(Transition transition0) {
                Object object0 = this.apb;
                if(object0 != null) {
                    this.apB.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(object0, this.apg, null);
                }
                Object object1 = this.aph;
                if(object1 != null) {
                    this.apB.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(object1, this.apa, null);
                }
                Object object2 = this.apD;
                if(object2 != null) {
                    this.apB.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(object2, this.apf, null);
                }
            }
        });
    }

    @Override  // androidx.fragment.app.FragmentTransitionImpl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, ArrayList arrayList0) {
    }

    @Override  // androidx.fragment.app.FragmentTransitionImpl
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, ArrayList arrayList0, ArrayList arrayList1) {
    }
}

