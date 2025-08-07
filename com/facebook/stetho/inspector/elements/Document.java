package com.facebook.stetho.inspector.elements;

import com.facebook.stetho.common.Accumulator;
import com.facebook.stetho.common.ArrayListAccumulator;
import com.facebook.stetho.common.Util;
import com.facebook.stetho.inspector.helper.ObjectIdMapper;
import com.facebook.stetho.inspector.helper.ThreadBoundProxy;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.regex.Pattern;
import javax.annotation.Nullable;

public final class Document extends ThreadBoundProxy {
    public static final class AttributeListAccumulator extends ArrayList implements AttributeAccumulator {
        @Override  // com.facebook.stetho.inspector.elements.AttributeAccumulator
        public void store(String s, String s1) {
            this.add(s);
            this.add(s1);
        }
    }

    final class ChildEventingList extends ArrayList {
        private DocumentView mDocumentView;
        private Object mParentElement;
        private int mParentNodeId;

        private ChildEventingList(Document document0) {
        }

        ChildEventingList(Document document0, com.facebook.stetho.inspector.elements.Document.1 document$10) {
        }

        public void acquire(Object object0, DocumentView documentView0) {
        }

        public void addWithEvent(int v, Object object0, Accumulator accumulator0) {
            Object object1 = v == 0 ? null : this.get(v - 1);
            this.add(v, object0);
            Document.access$700(Document.this).onChildNodeInserted(this.mDocumentView, object0, this.mParentNodeId, (object1 == null ? -1 : ((int)Document.access$500(Document.this).getIdForObject(object1))), accumulator0);
        }

        public void release() {
        }

        public void removeWithEvent(int v) {
        }
    }

    final class DocumentObjectIdMapper extends ObjectIdMapper {
        private DocumentObjectIdMapper(Document document0) {
        }

        DocumentObjectIdMapper(Document document0, com.facebook.stetho.inspector.elements.Document.1 document$10) {
        }

        @Override  // com.facebook.stetho.inspector.helper.ObjectIdMapper
        public void onMapped(Object object0, int v) {
        }

        @Override  // com.facebook.stetho.inspector.helper.ObjectIdMapper
        public void onUnmapped(Object object0, int v) {
        }
    }

    final class ProviderListener implements DocumentProviderListener {
        private ProviderListener() {
        }

        ProviderListener(Document document0, com.facebook.stetho.inspector.elements.Document.1 document$10) {
        }

        @Override  // com.facebook.stetho.inspector.elements.DocumentProviderListener
        public void onAttributeModified(Object object0, String s, String s1) {
            Document.this.verifyThreadAccess();
            Document.access$700(Document.this).onAttributeModified(object0, s, s1);
        }

        @Override  // com.facebook.stetho.inspector.elements.DocumentProviderListener
        public void onAttributeRemoved(Object object0, String s) {
        }

        @Override  // com.facebook.stetho.inspector.elements.DocumentProviderListener
        public void onInspectRequested(Object object0) {
        }

        @Override  // com.facebook.stetho.inspector.elements.DocumentProviderListener
        public void onPossiblyChanged() {
        }
    }

    public interface UpdateListener {
        void onAttributeModified(Object arg1, String arg2, String arg3);

        void onAttributeRemoved(Object arg1, String arg2);

        void onChildNodeInserted(DocumentView arg1, Object arg2, int arg3, int arg4, Accumulator arg5);

        void onChildNodeRemoved(int arg1, int arg2);

        void onInspectRequested(Object arg1);
    }

    class UpdateListenerCollection implements UpdateListener {
        private final List mListeners;
        private volatile UpdateListener[] mListenersSnapshot;

        public UpdateListenerCollection(Document document0) {
        }

        public void add(UpdateListener document$UpdateListener0) {
        }

        public void clear() {
        }

        private UpdateListener[] getListenersSnapshot() {
        }

        @Override  // com.facebook.stetho.inspector.elements.Document$UpdateListener
        public void onAttributeModified(Object object0, String s, String s1) {
        }

        @Override  // com.facebook.stetho.inspector.elements.Document$UpdateListener
        public void onAttributeRemoved(Object object0, String s) {
        }

        @Override  // com.facebook.stetho.inspector.elements.Document$UpdateListener
        public void onChildNodeInserted(DocumentView documentView0, Object object0, int v, int v1, Accumulator accumulator0) {
            UpdateListener[] arr_document$UpdateListener = this.getListenersSnapshot();
            for(int v2 = 0; v2 < arr_document$UpdateListener.length; ++v2) {
                arr_document$UpdateListener[v2].onChildNodeInserted(documentView0, object0, v, v1, accumulator0);
            }
        }

        @Override  // com.facebook.stetho.inspector.elements.Document$UpdateListener
        public void onChildNodeRemoved(int v, int v1) {
            UpdateListener[] arr_document$UpdateListener = this.getListenersSnapshot();
            for(int v2 = 0; v2 < arr_document$UpdateListener.length; ++v2) {
                arr_document$UpdateListener[v2].onChildNodeRemoved(v, v1);
            }
        }

        @Override  // com.facebook.stetho.inspector.elements.Document$UpdateListener
        public void onInspectRequested(Object object0) {
        }

        public void remove(UpdateListener document$UpdateListener0) {
        }
    }

    private AttributeListAccumulator mCachedAttributeAccumulator;
    private ChildEventingList mCachedChildEventingList;
    private ArrayListAccumulator mCachedChildrenAccumulator;
    private final Queue mCachedUpdateQueue;
    private DocumentProvider mDocumentProvider;
    private final DocumentProviderFactory mFactory;
    private final ObjectIdMapper mObjectIdMapper;
    private int mReferenceCounter;
    private ShadowDocument mShadowDocument;
    private UpdateListenerCollection mUpdateListeners;

    public Document(DocumentProviderFactory documentProviderFactory0) {
        super(documentProviderFactory0);
        this.mFactory = documentProviderFactory0;
        this.mObjectIdMapper = new DocumentObjectIdMapper(this, null);
        this.mReferenceCounter = 0;
        this.mUpdateListeners = new UpdateListenerCollection(this);
        this.mCachedUpdateQueue = new ArrayDeque();
    }

    static ShadowDocument access$100(Document document0) {
    }

    static void access$1000(ChildEventingList document$ChildEventingList0, List list0, Accumulator accumulator0) {
    }

    static ShadowDocument access$102(Document document0, ShadowDocument shadowDocument0) {
    }

    static void access$1100(Document document0, ChildEventingList document$ChildEventingList0) {
    }

    static void access$1200(Document document0) {
    }

    static DocumentProvider access$200(Document document0) {
    }

    static DocumentProvider access$202(Document document0, DocumentProvider documentProvider0) {
    }

    static Update access$300(Document document0) {
    }

    static ObjectIdMapper access$500(Document document0) {
    }

    static UpdateListenerCollection access$700(Document document0) {
    }

    static ChildEventingList access$900(Document document0, Object object0, DocumentView documentView0) {
        return document0.acquireChildEventingList(object0, documentView0);
    }

    private AttributeListAccumulator acquireCachedAttributeAccumulator() {
    }

    private ChildEventingList acquireChildEventingList(Object object0, DocumentView documentView0) {
    }

    private ArrayListAccumulator acquireChildrenAccumulator() {
        ArrayListAccumulator arrayListAccumulator0 = this.mCachedChildrenAccumulator == null ? new ArrayListAccumulator() : this.mCachedChildrenAccumulator;
        this.mCachedChildrenAccumulator = null;
        return arrayListAccumulator0;
    }

    public void addRef() {
    }

    public void addUpdateListener(UpdateListener document$UpdateListener0) {
    }

    private void applyDocumentUpdate(Update shadowDocument$Update0) {

        class com.facebook.stetho.inspector.elements.Document.3 implements Accumulator {
            final Update val$docUpdate;
            final ArrayList val$garbageElementIds;

            com.facebook.stetho.inspector.elements.Document.3(Document document0, Update shadowDocument$Update0, ArrayList arrayList0) {
            }

            @Override  // com.facebook.stetho.common.Accumulator
            public void store(Object object0) {
            }
        }


        class com.facebook.stetho.inspector.elements.Document.4 implements Accumulator {
            final Update val$docUpdate;
            final ArrayList val$garbageElementIds;

            com.facebook.stetho.inspector.elements.Document.4(ArrayList arrayList0, Update shadowDocument$Update0) {
                Document.this = document0;
                this.val$garbageElementIds = arrayList0;
                this.val$docUpdate = shadowDocument$Update0;
                super();
            }

            @Override  // com.facebook.stetho.common.Accumulator
            public void store(Object object0) {
                Integer integer0 = (Integer)Util.throwIfNull(Document.access$500(Document.this).getIdForObject(object0));
                if(Collections.binarySearch(this.val$garbageElementIds, integer0) >= 0) {
                    return;
                }
                ElementInfo elementInfo0 = Document.access$100(Document.this).getElementInfo(object0);
                if(elementInfo0 == null) {
                    return;
                }
                if(this.val$docUpdate.getElementInfo(object0).parentElement != elementInfo0.parentElement) {
                    int v = (int)Document.access$500(Document.this).getIdForObject(elementInfo0.parentElement);
                    Document.access$700(Document.this).onChildNodeRemoved(v, integer0.intValue());
                }
            }
        }


        class com.facebook.stetho.inspector.elements.Document.5 implements Accumulator {
            private Accumulator insertedElements;
            private final HashSet listenerInsertedElements;
            final Update val$docUpdate;

            com.facebook.stetho.inspector.elements.Document.5(Document document0, Update shadowDocument$Update0) {
            }

            static HashSet access$800(com.facebook.stetho.inspector.elements.Document.5 document$50) {
                return document$50.listenerInsertedElements;
            }

            @Override  // com.facebook.stetho.common.Accumulator
            public void store(Object object0) {
            }

            class com.facebook.stetho.inspector.elements.Document.5.1 implements Accumulator {
                com.facebook.stetho.inspector.elements.Document.5.1() {
                    com.facebook.stetho.inspector.elements.Document.5.this = document$50;
                    super();
                }

                @Override  // com.facebook.stetho.common.Accumulator
                public void store(Object object0) {
                }
            }

        }

    }

    private void cleanUp() {

        class com.facebook.stetho.inspector.elements.Document.2 implements Runnable {
            com.facebook.stetho.inspector.elements.Document.2(Document document0) {
            }

            @Override
            public void run() {
            }
        }

    }

    private Update createShadowDocumentUpdate() {
    }

    private boolean doesElementMatch(Object object0, Pattern pattern0) {
    }

    private void findMatches(Object object0, Pattern pattern0, Accumulator accumulator0) {
    }

    public void findMatchingElements(String s, Accumulator accumulator0) {
    }

    public DocumentView getDocumentView() {
    }

    public void getElementComputedStyles(Object object0, ComputedStyleAccumulator computedStyleAccumulator0) {
    }

    public Object getElementForNodeId(int v) {
    }

    public void getElementStyleRuleNames(Object object0, StyleRuleNameAccumulator styleRuleNameAccumulator0) {
    }

    public void getElementStyles(Object object0, String s, StyleAccumulator styleAccumulator0) {
    }

    @Nullable
    public NodeDescriptor getNodeDescriptor(Object object0) {
        this.verifyThreadAccess();
        return this.mDocumentProvider.getNodeDescriptor(object0);
    }

    public Integer getNodeIdForElement(Object object0) {
    }

    public Object getRootElement() {
    }

    public void hideHighlight() {
        this.verifyThreadAccess();
        this.mDocumentProvider.hideHighlight();
    }

    public void highlightElement(Object object0, int v) {
    }

    private void init() {
        this.mDocumentProvider = this.mFactory.create();
        this.mDocumentProvider.postAndWait(new Runnable() {
            @Override
            public void run() {
            }
        });
    }

    public void release() {
    }

    private void releaseCachedAttributeAccumulator(AttributeListAccumulator document$AttributeListAccumulator0) {
    }

    private void releaseChildEventingList(ChildEventingList document$ChildEventingList0) {
    }

    private void releaseChildrenAccumulator(ArrayListAccumulator arrayListAccumulator0) {
    }

    public void removeUpdateListener(UpdateListener document$UpdateListener0) {
    }

    public void setAttributesAsText(Object object0, String s) {
    }

    public void setElementStyle(Object object0, String s, String s1, String s2) {
    }

    public void setInspectModeEnabled(boolean z) {
    }

    private static void updateListenerChildren(ChildEventingList document$ChildEventingList0, List list0, Accumulator accumulator0) {
        int v = 0;
        while(v <= document$ChildEventingList0.size()) {
            if(v == document$ChildEventingList0.size()) {
                if(v == list0.size()) {
                    return;
                }
                document$ChildEventingList0.addWithEvent(v, list0.get(v), accumulator0);
            }
            else {
                if(v == list0.size()) {
                    document$ChildEventingList0.removeWithEvent(v);
                    continue;
                }
                Object object0 = document$ChildEventingList0.get(v);
                Object object1 = list0.get(v);
                if(object0 != object1) {
                    int v1 = document$ChildEventingList0.indexOf(object1);
                    if(v1 != -1) {
                        document$ChildEventingList0.removeWithEvent(v1);
                    }
                    document$ChildEventingList0.addWithEvent(v, object1, accumulator0);
                }
            }
            ++v;
        }
    }

    private void updateTree() {
    }
}

