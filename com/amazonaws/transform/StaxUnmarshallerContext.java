package com.amazonaws.transform;

import java.io.IOException;
import java.util.Deque;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public class StaxUnmarshallerContext {
    static class MetadataExpression {
        public String expression;
        public String key;
        public int targetDepth;

        public MetadataExpression(String s, int v, String s1) {
        }
    }

    private int currentEventType;
    private final Map headers;
    private Map metadata;
    private List metadataExpressions;
    public final Deque stack;
    private String stackString;
    private final XmlPullParser xpp;

    public StaxUnmarshallerContext(XmlPullParser xmlPullParser0) {
    }

    public StaxUnmarshallerContext(XmlPullParser xmlPullParser0, Map map0) {
    }

    public int getCurrentDepth() {
    }

    public String getHeader(String s) {
    }

    public Map getMetadata() {
    }

    public boolean isStartOfDocument() {
    }

    public int nextEvent() throws XmlPullParserException, IOException {
    }

    public String readText() throws XmlPullParserException, IOException {
        String s = this.xpp.nextText();
        if(this.xpp.getEventType() != 3) {
            this.xpp.next();
        }
        this.currentEventType = this.xpp.getEventType();
        this.updateContext();
        return s;
    }

    public void registerMetadataExpression(String s, int v, String s1) {
    }

    public boolean testExpression(String s) {
    }

    public boolean testExpression(String s, int v) {
    }

    private void updateContext() {
    }
}

