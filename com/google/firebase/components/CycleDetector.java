package com.google.firebase.components;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

class CycleDetector {
    static class ComponentNode {
        private final Component component;
        private final Set dependencies;
        private final Set dependents;

        ComponentNode(Component component0) {
        }

        void addDependency(ComponentNode cycleDetector$ComponentNode0) {
        }

        void addDependent(ComponentNode cycleDetector$ComponentNode0) {
        }

        Component getComponent() {
        }

        Set getDependencies() {
        }

        boolean isLeaf() {
        }

        boolean isRoot() {
        }

        void removeDependent(ComponentNode cycleDetector$ComponentNode0) {
            this.dependents.remove(cycleDetector$ComponentNode0);
        }
    }

    static class Dep {
        private final Class anInterface;
        private final boolean set;

        private Dep(Class class0, boolean z) {
        }

        Dep(Class class0, boolean z, com.google.firebase.components.CycleDetector.1 cycleDetector$10) {
            this(class0, z);
        }

        static boolean access$100(Dep cycleDetector$Dep0) {
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override
        public int hashCode() {
        }
    }

    static void detect(List list0) {
        Set set0 = CycleDetector.toGraph(list0);
        Set set1 = CycleDetector.getRoots(set0);
        int v = 0;
    label_3:
        while(!set1.isEmpty()) {
            Object object0 = set1.iterator().next();
            ComponentNode cycleDetector$ComponentNode0 = (ComponentNode)object0;
            set1.remove(cycleDetector$ComponentNode0);
            ++v;
            Iterator iterator0 = cycleDetector$ComponentNode0.getDependencies().iterator();
            while(true) {
            label_9:
                if(!iterator0.hasNext()) {
                    continue label_3;
                }
                Object object1 = iterator0.next();
                ComponentNode cycleDetector$ComponentNode1 = (ComponentNode)object1;
                cycleDetector$ComponentNode1.removeDependent(cycleDetector$ComponentNode0);
                if(!cycleDetector$ComponentNode1.isRoot()) {
                    goto label_9;
                }
                set1.add(cycleDetector$ComponentNode1);
            }
        }
        if(v == list0.size()) {
            return;
        }
        ArrayList arrayList0 = new ArrayList();
        for(Object object2: set0) {
            ComponentNode cycleDetector$ComponentNode2 = (ComponentNode)object2;
            if((cycleDetector$ComponentNode2.isRoot()) || (cycleDetector$ComponentNode2.isLeaf())) {
                continue;
            }
            arrayList0.add(cycleDetector$ComponentNode2.getComponent());
        }
        throw new DependencyCycleException(arrayList0);
    }

    private static Set getRoots(Set set0) {
        Set set1 = new HashSet();
        for(Object object0: set0) {
            ComponentNode cycleDetector$ComponentNode0 = (ComponentNode)object0;
            if(!cycleDetector$ComponentNode0.isRoot()) {
                continue;
            }
            set1.add(cycleDetector$ComponentNode0);
        }
        return set1;
    }

    private static Set toGraph(List list0) {
    }

    class com.google.firebase.components.CycleDetector.1 {
    }

}

