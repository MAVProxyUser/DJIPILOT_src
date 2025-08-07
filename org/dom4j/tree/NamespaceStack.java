package org.dom4j.tree;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.dom4j.DocumentFactory;
import org.dom4j.Namespace;
import org.dom4j.QName;

public class NamespaceStack {
    private Map currentNamespaceCache;
    private Namespace defaultNamespace;
    private DocumentFactory documentFactory;
    private ArrayList namespaceCacheList;
    private ArrayList namespaceStack;
    private Map rootNamespaceCache;

    public NamespaceStack() {
    }

    public NamespaceStack(DocumentFactory documentFactory0) {
    }

    public Namespace addNamespace(String s, String s1) {
    }

    public void clear() {
    }

    public boolean contains(Namespace namespace0) {
    }

    protected Namespace createNamespace(String s, String s1) {
    }

    protected QName createQName(String s, String s1, Namespace namespace0) {
    }

    protected Namespace findDefaultNamespace() {
    }

    public QName getAttributeQName(String s, String s1, String s2) {
    }

    public Namespace getDefaultNamespace() {
    }

    public DocumentFactory getDocumentFactory() {
    }

    public Namespace getNamespace(int v) {
    }

    protected Map getNamespaceCache() {
        if(this.currentNamespaceCache == null) {
            int v = this.namespaceStack.size() - 1;
            if(v < 0) {
                this.currentNamespaceCache = this.rootNamespaceCache;
                return this.currentNamespaceCache;
            }
            this.currentNamespaceCache = (Map)this.namespaceCacheList.get(v);
            if(this.currentNamespaceCache == null) {
                this.currentNamespaceCache = new HashMap();
                this.namespaceCacheList.set(v, this.currentNamespaceCache);
            }
        }
        return this.currentNamespaceCache;
    }

    public Namespace getNamespaceForPrefix(String s) {
        if(s == null) {
            s = "";
        }
        for(int v = this.namespaceStack.size() - 1; v >= 0; --v) {
            Namespace namespace0 = (Namespace)this.namespaceStack.get(v);
            if(s.equals(namespace0.getPrefix())) {
                return namespace0;
            }
        }
        return null;
    }

    public QName getQName(String s, String s1, String s2) {
    }

    public String getURI(String s) {
    }

    public Namespace pop() {
    }

    public Namespace pop(String s) {
    }

    public void push(String s, String s1) {
    }

    public void push(Namespace namespace0) {
        this.namespaceStack.add(namespace0);
        this.namespaceCacheList.add(null);
        this.currentNamespaceCache = null;
        String s = namespace0.getPrefix();
        if(s == null || s.length() == 0) {
            this.defaultNamespace = namespace0;
        }
    }

    protected QName pushQName(String s, String s1, Namespace namespace0, String s2) {
        if(s2 == null || s2.length() == 0) {
            this.defaultNamespace = null;
        }
        return this.createQName(s, s1, namespace0);
    }

    protected Namespace remove(int v) {
    }

    public void setDocumentFactory(DocumentFactory documentFactory0) {
    }

    public int size() {
    }

    @Override
    public String toString() {
    }
}

