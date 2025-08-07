package org.dom4j.io;

import org.dom4j.Element;
import org.dom4j.ElementHandler;
import org.dom4j.ElementPath;

class ElementStack implements ElementPath {
    private DispatchHandler handler;
    protected int lastElementIndex;
    protected Element[] stack;

    public ElementStack() {
    }

    public ElementStack(int v) {
    }

    @Override  // org.dom4j.ElementPath
    public void addHandler(String s, ElementHandler elementHandler0) {
    }

    public void clear() {
    }

    public boolean containsHandler(String s) {
    }

    @Override  // org.dom4j.ElementPath
    public Element getCurrent() {
    }

    public DispatchHandler getDispatchHandler() {
        return this.handler;
    }

    @Override  // org.dom4j.ElementPath
    public Element getElement(int v) {
    }

    private String getHandlerPath(String s) {
    }

    @Override  // org.dom4j.ElementPath
    public String getPath() {
    }

    public Element peekElement() {
        return this.lastElementIndex >= 0 ? this.stack[this.lastElementIndex] : null;
    }

    public Element popElement() {
    }

    public void pushElement(Element element0) {
    }

    protected void reallocate(int v) {
        Element[] arr_element = this.stack;
        this.stack = new Element[v];
        System.arraycopy(arr_element, 0, this.stack, 0, arr_element.length);
    }

    @Override  // org.dom4j.ElementPath
    public void removeHandler(String s) {
    }

    public void setDispatchHandler(DispatchHandler dispatchHandler0) {
    }

    @Override  // org.dom4j.ElementPath
    public int size() {
    }
}

