package org.bouncycastle.cert.dane.fetcher;

import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import javax.naming.NamingException;
import javax.naming.directory.Attribute;
import org.bouncycastle.cert.dane.DANEEntryFetcher;
import org.bouncycastle.cert.dane.DANEEntryFetcherFactory;
import org.bouncycastle.cert.dane.DANEException;

public class JndiDANEFetcherFactory implements DANEEntryFetcherFactory {
    private static final String DANE_TYPE;
    private List dnsServerList;
    private boolean isAuthoritative;

    static void access$000(JndiDANEFetcherFactory jndiDANEFetcherFactory0, List list0, String s, Attribute attribute0) throws NamingException, DANEException {
    }

    private void addEntries(List list0, String s, Attribute attribute0) throws NamingException, DANEException {
    }

    @Override  // org.bouncycastle.cert.dane.DANEEntryFetcherFactory
    public DANEEntryFetcher build(String s) {
        Hashtable hashtable0 = new Hashtable();
        hashtable0.put("java.naming.factory.initial", "com.sun.jndi.dns.DnsContextFactory");
        hashtable0.put("java.naming.authoritative", (this.isAuthoritative ? "true" : "false"));
        if(this.dnsServerList.size() > 0) {
            StringBuffer stringBuffer0 = new StringBuffer();
            Iterator iterator0 = this.dnsServerList.iterator();
            while(iterator0.hasNext()) {
                if(stringBuffer0.length() > 0) {
                    stringBuffer0.append(" ");
                }
                Object object0 = iterator0.next();
                stringBuffer0.append("dns://" + object0);
            }
            hashtable0.put("java.naming.provider.url", stringBuffer0.toString());
        }
        return new DANEEntryFetcher(hashtable0, s) {
            final String val$domainName;
            final Hashtable val$env;

            @Override  // org.bouncycastle.cert.dane.DANEEntryFetcher
            public List getEntries() throws DANEException {
            }
        };
    }

    public JndiDANEFetcherFactory setAuthoritative(boolean z) {
    }

    public JndiDANEFetcherFactory usingDNSServer(String s) {
    }
}

