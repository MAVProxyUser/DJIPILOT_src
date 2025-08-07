package com.facebook.stetho.inspector.protocol.module;

import com.facebook.stetho.common.Accumulator;
import com.facebook.stetho.common.ArrayListAccumulator;
import com.facebook.stetho.common.UncheckedCallable;
import com.facebook.stetho.inspector.elements.Document.UpdateListener;
import com.facebook.stetho.inspector.elements.Document;
import com.facebook.stetho.inspector.elements.DocumentView;
import com.facebook.stetho.inspector.elements.NodeType;
import com.facebook.stetho.inspector.helper.ChromePeerManager;
import com.facebook.stetho.inspector.helper.PeersRegisteredListener;
import com.facebook.stetho.inspector.jsonrpc.JsonRpcException;
import com.facebook.stetho.inspector.jsonrpc.JsonRpcPeer;
import com.facebook.stetho.inspector.jsonrpc.JsonRpcResult;
import com.facebook.stetho.inspector.protocol.ChromeDevtoolsDomain;
import com.facebook.stetho.inspector.protocol.ChromeDevtoolsMethod;
import com.facebook.stetho.json.ObjectMapper;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

public class DOM implements ChromeDevtoolsDomain {
    static class AttributeModifiedEvent {
        public String name;
        public int nodeId;
        public String value;

        private AttributeModifiedEvent() {
        }

        AttributeModifiedEvent(com.facebook.stetho.inspector.protocol.module.DOM.1 dOM$10) {
        }
    }

    static class AttributeRemovedEvent {
        public String name;
        public int nodeId;

        private AttributeRemovedEvent() {
        }

        AttributeRemovedEvent(com.facebook.stetho.inspector.protocol.module.DOM.1 dOM$10) {
        }
    }

    static class ChildNodeInsertedEvent {
        public Node node;
        public int parentNodeId;
        public int previousNodeId;

        private ChildNodeInsertedEvent() {
        }

        ChildNodeInsertedEvent(com.facebook.stetho.inspector.protocol.module.DOM.1 dOM$10) {
        }
    }

    static class ChildNodeRemovedEvent {
        public int nodeId;
        public int parentNodeId;

        private ChildNodeRemovedEvent() {
        }

        ChildNodeRemovedEvent(com.facebook.stetho.inspector.protocol.module.DOM.1 dOM$10) {
        }
    }

    static class DiscardSearchResultsRequest {
        public String searchId;

    }

    final class DocumentUpdateListener implements UpdateListener {
        private DocumentUpdateListener(DOM dOM0) {
        }

        DocumentUpdateListener(DOM dOM0, com.facebook.stetho.inspector.protocol.module.DOM.1 dOM$10) {
        }

        @Override  // com.facebook.stetho.inspector.elements.Document$UpdateListener
        public void onAttributeModified(Object object0, String s, String s1) {
        }

        @Override  // com.facebook.stetho.inspector.elements.Document$UpdateListener
        public void onAttributeRemoved(Object object0, String s) {
        }

        @Override  // com.facebook.stetho.inspector.elements.Document$UpdateListener
        public void onChildNodeInserted(DocumentView documentView0, Object object0, int v, int v1, Accumulator accumulator0) {
        }

        @Override  // com.facebook.stetho.inspector.elements.Document$UpdateListener
        public void onChildNodeRemoved(int v, int v1) {
            ChildNodeRemovedEvent dOM$ChildNodeRemovedEvent0 = DOM.this.acquireChildNodeRemovedEvent();
            dOM$ChildNodeRemovedEvent0.parentNodeId = v;
            dOM$ChildNodeRemovedEvent0.nodeId = v1;
            DOM.this.mPeerManager.sendNotificationToPeers("DOM.childNodeRemoved", dOM$ChildNodeRemovedEvent0);
            DOM.this.releaseChildNodeRemovedEvent(dOM$ChildNodeRemovedEvent0);
        }

        @Override  // com.facebook.stetho.inspector.elements.Document$UpdateListener
        public void onInspectRequested(Object object0) {
        }
    }

    static class GetDocumentResponse implements JsonRpcResult {
        public Node root;

        private GetDocumentResponse() {
        }

        GetDocumentResponse(com.facebook.stetho.inspector.protocol.module.DOM.1 dOM$10) {
        }
    }

    static class GetSearchResultsRequest {
        public int fromIndex;
        public String searchId;
        public int toIndex;

    }

    static class GetSearchResultsResponse implements JsonRpcResult {
        public List nodeIds;

        private GetSearchResultsResponse() {
        }

        GetSearchResultsResponse(com.facebook.stetho.inspector.protocol.module.DOM.1 dOM$10) {
        }
    }

    static class HighlightConfig {
        public RGBAColor contentColor;

    }

    static class HighlightNodeRequest {
        public HighlightConfig highlightConfig;
        public Integer nodeId;
        public String objectId;

    }

    static class InspectNodeRequestedEvent {
        public int nodeId;

        private InspectNodeRequestedEvent() {
        }

        InspectNodeRequestedEvent(com.facebook.stetho.inspector.protocol.module.DOM.1 dOM$10) {
        }
    }

    static class Node implements JsonRpcResult {
        public List attributes;
        public Integer childNodeCount;
        public List children;
        public String localName;
        public int nodeId;
        public String nodeName;
        public NodeType nodeType;
        public String nodeValue;

        private Node() {
        }

        Node(com.facebook.stetho.inspector.protocol.module.DOM.1 dOM$10) {
        }
    }

    final class PeerManagerListener extends PeersRegisteredListener {
        private PeerManagerListener(DOM dOM0) {
        }

        PeerManagerListener(DOM dOM0, com.facebook.stetho.inspector.protocol.module.DOM.1 dOM$10) {
        }

        @Override  // com.facebook.stetho.inspector.helper.PeersRegisteredListener
        public void onFirstPeerRegistered() {
        }

        @Override  // com.facebook.stetho.inspector.helper.PeersRegisteredListener
        public void onLastPeerUnregistered() {
        }
    }

    static class PerformSearchRequest {
        public Boolean includeUserAgentShadowDOM;
        public String query;

    }

    static class PerformSearchResponse implements JsonRpcResult {
        public int resultCount;
        public String searchId;

        private PerformSearchResponse() {
        }

        PerformSearchResponse(com.facebook.stetho.inspector.protocol.module.DOM.1 dOM$10) {
        }
    }

    static class RGBAColor {
        public Double a;
        public int b;
        public int g;
        public int r;

        public int getColor() {
        }
    }

    static class ResolveNodeRequest {
        public int nodeId;
        public String objectGroup;

    }

    static class ResolveNodeResponse implements JsonRpcResult {
        public RemoteObject object;

        private ResolveNodeResponse() {
        }

        ResolveNodeResponse(com.facebook.stetho.inspector.protocol.module.DOM.1 dOM$10) {
        }
    }

    static class SetAttributesAsTextRequest {
        public int nodeId;
        public String text;

    }

    static class SetInspectModeEnabledRequest {
        public boolean enabled;
        public HighlightConfig highlightConfig;
        public Boolean inspectShadowDOM;

    }

    private ChildNodeInsertedEvent mCachedChildNodeInsertedEvent;
    private ChildNodeRemovedEvent mCachedChildNodeRemovedEvent;
    private final Document mDocument;
    private final DocumentUpdateListener mListener;
    private final ObjectMapper mObjectMapper;
    private final ChromePeerManager mPeerManager;
    private final AtomicInteger mResultCounter;
    private final Map mSearchResults;

    public DOM(Document document0) {
    }

    static ChildNodeInsertedEvent access$1700(DOM dOM0) {
    }

    static void access$1800(DOM dOM0, ChildNodeInsertedEvent dOM$ChildNodeInsertedEvent0) {
    }

    static DocumentUpdateListener access$1900(DOM dOM0) {
        return dOM0.mListener;
    }

    static Map access$2000(DOM dOM0) {
    }

    static Document access$300(DOM dOM0) {
        return dOM0.mDocument;
    }

    static Node access$400(DOM dOM0, Object object0, DocumentView documentView0, Accumulator accumulator0) {
    }

    private ChildNodeInsertedEvent acquireChildNodeInsertedEvent() {
        ChildNodeInsertedEvent dOM$ChildNodeInsertedEvent0 = this.mCachedChildNodeInsertedEvent == null ? new ChildNodeInsertedEvent(null) : this.mCachedChildNodeInsertedEvent;
        this.mCachedChildNodeInsertedEvent = null;
        return dOM$ChildNodeInsertedEvent0;
    }

    private ChildNodeRemovedEvent acquireChildNodeRemovedEvent() {
    }

    private Node createNodeForElement(Object object0, DocumentView documentView0, Accumulator accumulator0) {
    }

    public void disable(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) {
    }

    public void discardSearchResults(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) {
    }

    public void enable(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) {
    }

    @ChromeDevtoolsMethod
    public JsonRpcResult getDocument(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) {
        JsonRpcResult jsonRpcResult0 = new GetDocumentResponse(null);
        com.facebook.stetho.inspector.protocol.module.DOM.1 dOM$10 = new UncheckedCallable() {
            public Node call() {
            }

            @Override  // com.facebook.stetho.common.UncheckedCallable
            public Object call() {
            }
        };
        jsonRpcResult0.root = (Node)this.mDocument.postAndWait(dOM$10);
        return jsonRpcResult0;
    }

    public GetSearchResultsResponse getSearchResults(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) {
    }

    public void hideHighlight(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) {

        class com.facebook.stetho.inspector.protocol.module.DOM.3 implements Runnable {
            com.facebook.stetho.inspector.protocol.module.DOM.3() {
                DOM.this = dOM0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    public void highlightNode(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) {

        class com.facebook.stetho.inspector.protocol.module.DOM.2 implements Runnable {
            final RGBAColor val$contentColor;
            final HighlightNodeRequest val$request;

            com.facebook.stetho.inspector.protocol.module.DOM.2(DOM dOM0, HighlightNodeRequest dOM$HighlightNodeRequest0, RGBAColor dOM$RGBAColor0) {
            }

            @Override
            public void run() {
            }
        }

    }

    @ChromeDevtoolsMethod
    public PerformSearchResponse performSearch(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) {
        PerformSearchRequest dOM$PerformSearchRequest0 = (PerformSearchRequest)this.mObjectMapper.convertValue(jSONObject0, PerformSearchRequest.class);
        ArrayListAccumulator arrayListAccumulator0 = new ArrayListAccumulator();
        com.facebook.stetho.inspector.protocol.module.DOM.7 dOM$70 = new Runnable(dOM$PerformSearchRequest0, arrayListAccumulator0) {
            final PerformSearchRequest val$request;
            final ArrayListAccumulator val$resultNodeIds;

            @Override
            public void run() {
                DOM.access$300(DOM.this).findMatchingElements(this.val$request.query, this.val$resultNodeIds);
            }
        };
        this.mDocument.postAndWait(dOM$70);
        String s = String.valueOf(this.mResultCounter.getAndIncrement());
        this.mSearchResults.put(s, arrayListAccumulator0);
        PerformSearchResponse dOM$PerformSearchResponse0 = new PerformSearchResponse(null);
        dOM$PerformSearchResponse0.searchId = s;
        dOM$PerformSearchResponse0.resultCount = arrayListAccumulator0.size();
        return dOM$PerformSearchResponse0;
    }

    private void releaseChildNodeInsertedEvent(ChildNodeInsertedEvent dOM$ChildNodeInsertedEvent0) {
    }

    private void releaseChildNodeRemovedEvent(ChildNodeRemovedEvent dOM$ChildNodeRemovedEvent0) {
        dOM$ChildNodeRemovedEvent0.parentNodeId = -1;
        dOM$ChildNodeRemovedEvent0.nodeId = -1;
        if(this.mCachedChildNodeRemovedEvent == null) {
            this.mCachedChildNodeRemovedEvent = dOM$ChildNodeRemovedEvent0;
        }
    }

    public ResolveNodeResponse resolveNode(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) throws JsonRpcException {

        class com.facebook.stetho.inspector.protocol.module.DOM.4 implements UncheckedCallable {
            final ResolveNodeRequest val$request;

            com.facebook.stetho.inspector.protocol.module.DOM.4(DOM dOM0, ResolveNodeRequest dOM$ResolveNodeRequest0) {
            }

            @Override  // com.facebook.stetho.common.UncheckedCallable
            public Object call() {
            }
        }

    }

    public void setAttributesAsText(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) {

        class com.facebook.stetho.inspector.protocol.module.DOM.5 implements Runnable {
            final SetAttributesAsTextRequest val$request;

            com.facebook.stetho.inspector.protocol.module.DOM.5(DOM dOM0, SetAttributesAsTextRequest dOM$SetAttributesAsTextRequest0) {
            }

            @Override
            public void run() {
            }
        }

    }

    public void setInspectModeEnabled(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) {

        class com.facebook.stetho.inspector.protocol.module.DOM.6 implements Runnable {
            final SetInspectModeEnabledRequest val$request;

            com.facebook.stetho.inspector.protocol.module.DOM.6(DOM dOM0, SetInspectModeEnabledRequest dOM$SetInspectModeEnabledRequest0) {
            }

            @Override
            public void run() {
                DOM.access$300(DOM.this).setInspectModeEnabled(this.val$request.enabled);
            }
        }

    }
}

