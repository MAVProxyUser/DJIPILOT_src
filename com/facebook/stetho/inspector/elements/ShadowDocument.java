package com.facebook.stetho.inspector.elements;

import com.facebook.stetho.common.Accumulator;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class ShadowDocument implements DocumentView {
    public final class Update implements DocumentView {
        private final Map mElementToInfoChangesMap;
        private final Set mRootElementChangesSet;

        public Update(ShadowDocument shadowDocument0, Map map0, Set set0) {
        }

        public void abandon() {
        }

        public void commit() {
            if(ShadowDocument.access$200(ShadowDocument.this)) {
                ShadowDocument.access$000(ShadowDocument.this).putAll(this.mElementToInfoChangesMap);
                for(Object object0: this.mRootElementChangesSet) {
                    this.removeGarbageSubTree(ShadowDocument.access$000(ShadowDocument.this), object0);
                }
                ShadowDocument.access$202(ShadowDocument.this, false);
                return;
            }
            throw new IllegalStateException();
        }

        public void getChangedElements(Accumulator accumulator0) {
        }

        @Override  // com.facebook.stetho.inspector.elements.DocumentView
        public ElementInfo getElementInfo(Object object0) {
        }

        public void getGarbageElements(Accumulator accumulator0) {
        }

        @Override  // com.facebook.stetho.inspector.elements.DocumentView
        public Object getRootElement() {
            return ShadowDocument.this.getRootElement();
        }

        public boolean isElementChanged(Object object0) {
            return this.mElementToInfoChangesMap.containsKey(object0);
        }

        public boolean isEmpty() {
        }

        private void removeGarbageSubTree(Map map0, Object object0) {
        }

        private void validateTree(Map map0) {
        }
    }

    public final class UpdateBuilder {
        private HashSet mCachedNotNewChildrenSet;
        private final Map mElementToInfoChangesMap;
        private final HashSet mRootElementChanges;

        public UpdateBuilder(ShadowDocument shadowDocument0) {
        }

        private HashSet acquireNotNewChildrenHashSet() {
        }

        public Update build() {
        }

        private void releaseNotNewChildrenHashSet(HashSet hashSet0) {
        }

        public void setElementChildren(Object object0, List list0) {
        }

        private void setElementParent(Object object0, Object object1) {
        }
    }

    private final IdentityHashMap mElementToInfoMap;
    private boolean mIsUpdating;
    private final Object mRootElement;

    public ShadowDocument(Object object0) {
    }

    static IdentityHashMap access$000(ShadowDocument shadowDocument0) {
    }

    static Object access$100(ShadowDocument shadowDocument0) {
    }

    static boolean access$200(ShadowDocument shadowDocument0) {
    }

    static boolean access$202(ShadowDocument shadowDocument0, boolean z) {
    }

    public UpdateBuilder beginUpdate() {
    }

    @Override  // com.facebook.stetho.inspector.elements.DocumentView
    public ElementInfo getElementInfo(Object object0) {
    }

    @Override  // com.facebook.stetho.inspector.elements.DocumentView
    public Object getRootElement() {
    }
}

