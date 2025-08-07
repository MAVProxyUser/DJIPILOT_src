package org.dom4j.io;

import java.util.ArrayList;
import java.util.HashMap;
import org.dom4j.Element;
import org.dom4j.ElementHandler;
import org.dom4j.ElementPath;

class DispatchHandler implements ElementHandler {
    private boolean atRoot;
    private ElementHandler defaultHandler;
    private ArrayList handlerStack;
    private HashMap handlers;
    private String path;
    private ArrayList pathStack;

    public DispatchHandler() {
        this.atRoot = true;
        this.path = "/";
        this.pathStack = new ArrayList();
        this.handlerStack = new ArrayList();
        this.handlers = new HashMap();
    }

    public void addHandler(String s, ElementHandler elementHandler0) {
        this.handlers.put(s, elementHandler0);
    }

    public boolean containsHandler(String s) {
    }

    public int getActiveHandlerCount() {
    }

    public ElementHandler getHandler(String s) {
    }

    public String getPath() {
    }

    @Override  // org.dom4j.ElementHandler
    public void onEnd(ElementPath elementPath0) {
    }

    @Override  // org.dom4j.ElementHandler
    public void onStart(ElementPath elementPath0) {
        Element element0 = elementPath0.getCurrent();
        this.pathStack.add(this.path);
        if(this.atRoot) {
            this.path = this.path + element0.getName();
            this.atRoot = false;
        }
        else {
            this.path = this.path + "/" + element0.getName();
        }
        if(this.handlers != null && (this.handlers.containsKey(this.path))) {
            ElementHandler elementHandler0 = (ElementHandler)this.handlers.get(this.path);
            this.handlerStack.add(elementHandler0);
            elementHandler0.onStart(elementPath0);
            return;
        }
        if(this.handlerStack.isEmpty()) {
            ElementHandler elementHandler1 = this.defaultHandler;
            if(elementHandler1 != null) {
                elementHandler1.onStart(elementPath0);
            }
        }
    }

    public ElementHandler removeHandler(String s) {
    }

    public void resetHandlers() {
    }

    public void setDefaultHandler(ElementHandler elementHandler0) {
    }
}

