package org.dom4j.tree;

import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.dom4j.Namespace;

public class NamespaceCache {
    protected static Map cache;
    protected static Map noPrefixCache;

    static {
        NamespaceCache.cache = new ConcurrentHashMap();
        NamespaceCache.noPrefixCache = new ConcurrentHashMap();
    }

    protected Namespace createNamespace(String s, String s1) {
        return new Namespace(s, s1);
    }

    public Namespace get(String s) {
        WeakReference weakReference0 = (WeakReference)NamespaceCache.noPrefixCache.get(s);
        Namespace namespace0 = weakReference0 == null ? null : ((Namespace)weakReference0.get());
        if(namespace0 == null) {
            Map map0 = NamespaceCache.noPrefixCache;
            synchronized(map0) {
                WeakReference weakReference1 = (WeakReference)NamespaceCache.noPrefixCache.get(s);
                if(weakReference1 != null) {
                    namespace0 = (Namespace)weakReference1.get();
                }
                if(namespace0 == null) {
                    namespace0 = this.createNamespace("", s);
                    NamespaceCache.noPrefixCache.put(s, new WeakReference(namespace0));
                }
                return namespace0;
            }
        }
        return namespace0;
    }

    public Namespace get(String s, String s1) {
    }

    protected Map getURICache(String s) {
    }
}

