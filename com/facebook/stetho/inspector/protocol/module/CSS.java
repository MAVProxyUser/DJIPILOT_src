package com.facebook.stetho.inspector.protocol.module;

import com.facebook.stetho.inspector.elements.ComputedStyleAccumulator;
import com.facebook.stetho.inspector.elements.Document;
import com.facebook.stetho.inspector.elements.Origin;
import com.facebook.stetho.inspector.elements.StyleAccumulator;
import com.facebook.stetho.inspector.elements.StyleRuleNameAccumulator;
import com.facebook.stetho.inspector.helper.ChromePeerManager;
import com.facebook.stetho.inspector.helper.PeersRegisteredListener;
import com.facebook.stetho.inspector.jsonrpc.JsonRpcPeer;
import com.facebook.stetho.inspector.jsonrpc.JsonRpcResult;
import com.facebook.stetho.inspector.protocol.ChromeDevtoolsDomain;
import com.facebook.stetho.inspector.protocol.ChromeDevtoolsMethod;
import com.facebook.stetho.json.ObjectMapper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONObject;

public class CSS implements ChromeDevtoolsDomain {
    static class CSSComputedStyleProperty {
        public String name;
        public String value;

        private CSSComputedStyleProperty() {
        }

        CSSComputedStyleProperty(com.facebook.stetho.inspector.protocol.module.CSS.1 cSS$10) {
        }
    }

    static class CSSProperty {
        public Boolean disabled;
        public Boolean implicit;
        public Boolean important;
        public String name;
        public Boolean parsedOk;
        public SourceRange range;
        public String text;
        public String value;

        private CSSProperty() {
        }

        CSSProperty(com.facebook.stetho.inspector.protocol.module.CSS.1 cSS$10) {
        }
    }

    static class CSSRule {
        public Origin origin;
        public SelectorList selectorList;
        public CSSStyle style;
        public String styleSheetId;

        private CSSRule() {
        }

        CSSRule(com.facebook.stetho.inspector.protocol.module.CSS.1 cSS$10) {
        }
    }

    static class CSSStyle {
        public List cssProperties;
        public String cssText;
        public SourceRange range;
        public List shorthandEntries;
        public String styleSheetId;

        private CSSStyle() {
        }

        CSSStyle(com.facebook.stetho.inspector.protocol.module.CSS.1 cSS$10) {
        }
    }

    static class GetComputedStyleForNodeRequest {
        public int nodeId;

    }

    static class GetComputedStyleForNodeResult implements JsonRpcResult {
        public List computedStyle;

        private GetComputedStyleForNodeResult() {
        }

        GetComputedStyleForNodeResult(com.facebook.stetho.inspector.protocol.module.CSS.1 cSS$10) {
        }
    }

    static class GetMatchedStylesForNodeRequest implements JsonRpcResult {
        public Boolean excludeInherited;
        public Boolean excludePseudo;
        public int nodeId;

    }

    static class GetMatchedStylesForNodeResult implements JsonRpcResult {
        public List inherited;
        public List matchedCSSRules;
        public List pseudoElements;

        private GetMatchedStylesForNodeResult() {
        }

        GetMatchedStylesForNodeResult(com.facebook.stetho.inspector.protocol.module.CSS.1 cSS$10) {
        }
    }

    static class InheritedStyleEntry {
        public CSSStyle inlineStyle;
        public List matchedCSSRules;

    }

    final class PeerManagerListener extends PeersRegisteredListener {
        private PeerManagerListener(CSS cSS0) {
        }

        PeerManagerListener(CSS cSS0, com.facebook.stetho.inspector.protocol.module.CSS.1 cSS$10) {
        }

        @Override  // com.facebook.stetho.inspector.helper.PeersRegisteredListener
        public void onFirstPeerRegistered() {
            synchronized(this) {
                CSS.access$200(CSS.this).addRef();
            }
        }

        @Override  // com.facebook.stetho.inspector.helper.PeersRegisteredListener
        public void onLastPeerUnregistered() {
        }
    }

    static class PseudoIdMatches {
        public List matches;
        public int pseudoId;

    }

    static class RuleMatch {
        public List matchingSelectors;
        public CSSRule rule;

        private RuleMatch() {
        }

        RuleMatch(com.facebook.stetho.inspector.protocol.module.CSS.1 cSS$10) {
        }
    }

    static class Selector {
        public SourceRange range;
        public String value;

        private Selector() {
        }

        Selector(com.facebook.stetho.inspector.protocol.module.CSS.1 cSS$10) {
        }
    }

    static class SelectorList {
        public List selectors;
        public String text;

        private SelectorList() {
        }

        SelectorList(com.facebook.stetho.inspector.protocol.module.CSS.1 cSS$10) {
        }
    }

    static class SetPropertyTextRequest implements JsonRpcResult {
        public String styleSheetId;
        public String text;

    }

    static class SetPropertyTextResult implements JsonRpcResult {
        public CSSStyle style;

        private SetPropertyTextResult() {
        }

        SetPropertyTextResult(com.facebook.stetho.inspector.protocol.module.CSS.1 cSS$10) {
        }
    }

    static class ShorthandEntry {
        public Boolean imporant;
        public String name;
        public String value;

    }

    static class SourceRange {
        public int endColumn;
        public int endLine;
        public int startColumn;
        public int startLine;

    }

    private final Document mDocument;
    private final ObjectMapper mObjectMapper;
    private final ChromePeerManager mPeerManager;

    public CSS(Document document0) {
    }

    static Document access$200(CSS cSS0) {
    }

    public void disable(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) {
    }

    public void enable(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) {
    }

    public JsonRpcResult getComputedStyleForNode(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) {

        class com.facebook.stetho.inspector.protocol.module.CSS.1 implements Runnable {
            final GetComputedStyleForNodeRequest val$request;
            final GetComputedStyleForNodeResult val$result;

            com.facebook.stetho.inspector.protocol.module.CSS.1(CSS cSS0, GetComputedStyleForNodeRequest cSS$GetComputedStyleForNodeRequest0, GetComputedStyleForNodeResult cSS$GetComputedStyleForNodeResult0) {
            }

            @Override
            public void run() {

                class com.facebook.stetho.inspector.protocol.module.CSS.1.1 implements ComputedStyleAccumulator {
                    com.facebook.stetho.inspector.protocol.module.CSS.1.1(com.facebook.stetho.inspector.protocol.module.CSS.1 cSS$10) {
                    }

                    @Override  // com.facebook.stetho.inspector.elements.ComputedStyleAccumulator
                    public void store(String s, String s1) {
                    }
                }

            }
        }

    }

    @ChromeDevtoolsMethod
    public JsonRpcResult getMatchedStylesForNode(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) {
        GetMatchedStylesForNodeRequest cSS$GetMatchedStylesForNodeRequest0 = (GetMatchedStylesForNodeRequest)this.mObjectMapper.convertValue(jSONObject0, GetMatchedStylesForNodeRequest.class);
        JsonRpcResult jsonRpcResult0 = new GetMatchedStylesForNodeResult(null);
        jsonRpcResult0.matchedCSSRules = new ArrayList();
        jsonRpcResult0.inherited = Collections.emptyList();
        jsonRpcResult0.pseudoElements = Collections.emptyList();
        com.facebook.stetho.inspector.protocol.module.CSS.2 cSS$20 = new Runnable(cSS$GetMatchedStylesForNodeRequest0, ((GetMatchedStylesForNodeResult)jsonRpcResult0)) {
            final GetMatchedStylesForNodeRequest val$request;
            final GetMatchedStylesForNodeResult val$result;

            @Override
            public void run() {

                class com.facebook.stetho.inspector.protocol.module.CSS.2.1 implements StyleRuleNameAccumulator {
                    final Object val$elementForNodeId;

                    com.facebook.stetho.inspector.protocol.module.CSS.2.1(com.facebook.stetho.inspector.protocol.module.CSS.2 cSS$20, Object object0) {
                    }

                    @Override  // com.facebook.stetho.inspector.elements.StyleRuleNameAccumulator
                    public void store(String s, boolean z) {

                        class com.facebook.stetho.inspector.protocol.module.CSS.2.1.1 implements StyleAccumulator {
                            final ArrayList val$properties;

                            com.facebook.stetho.inspector.protocol.module.CSS.2.1.1(ArrayList arrayList0) {
                                com.facebook.stetho.inspector.protocol.module.CSS.2.1.this = cSS$2$10;
                                this.val$properties = arrayList0;
                                super();
                            }

                            @Override  // com.facebook.stetho.inspector.elements.StyleAccumulator
                            public void store(String s, String s1, boolean z) {
                            }
                        }

                    }
                }

            }
        };
        this.mDocument.postAndWait(cSS$20);
        return jsonRpcResult0;
    }

    public SetPropertyTextResult setPropertyText(JsonRpcPeer jsonRpcPeer0, JSONObject jSONObject0) {

        class com.facebook.stetho.inspector.protocol.module.CSS.3 implements Runnable {
            final String val$key;
            final int val$nodeId;
            final SetPropertyTextResult val$result;
            final String val$ruleName;
            final String val$value;

            com.facebook.stetho.inspector.protocol.module.CSS.3(CSS cSS0, int v, String s, String s1, String s2, SetPropertyTextResult cSS$SetPropertyTextResult0) {
            }

            @Override
            public void run() {

                class com.facebook.stetho.inspector.protocol.module.CSS.3.1 implements StyleAccumulator {
                    com.facebook.stetho.inspector.protocol.module.CSS.3.1(com.facebook.stetho.inspector.protocol.module.CSS.3 cSS$30) {
                    }

                    @Override  // com.facebook.stetho.inspector.elements.StyleAccumulator
                    public void store(String s, String s1, boolean z) {
                    }
                }

            }
        }

    }
}

