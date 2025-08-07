package org.dom4j.tree;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.dom4j.DocumentFactory;
import org.dom4j.Namespace;
import org.dom4j.QName;

public class QNameCache {
    private DocumentFactory documentFactory;
    protected Map namespaceCache;
    protected Map noNamespaceCache;

    public QNameCache() {
    }

    public QNameCache(DocumentFactory documentFactory0) {
    }

    protected Map createMap() {
    }

    protected QName createQName(String s) {
    }

    protected QName createQName(String s, Namespace namespace0) {
    }

    protected QName createQName(String s, Namespace namespace0, String s1) {
    }

    public QName get(String s) {
    }

    public QName get(String s, String s1) {
    }

    public QName get(String s, Namespace namespace0) {
    }

    public QName get(String s, Namespace namespace0, String s1) {
    }

    protected Map getNamespaceCache(Namespace namespace0) {
    }

    public List getQNames() {
        List list0 = new ArrayList();
        Map map0 = this.noNamespaceCache;
        synchronized(map0) {
            list0.addAll(this.noNamespaceCache.values());
        }
        Map map1 = this.namespaceCache;
        synchronized(map1) {
            for(Object object0: this.namespaceCache.values()) {
                list0.addAll(((Map)object0).values());
            }
            return list0;
        }
    }

    public QName intern(QName qName0) {
    }
}

