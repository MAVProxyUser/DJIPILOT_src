package com.adobe.xmp.impl;

import com.adobe.xmp.XMPConst;
import com.adobe.xmp.XMPException;
import com.adobe.xmp.XMPSchemaRegistry;
import com.adobe.xmp.options.AliasOptions;
import com.adobe.xmp.properties.XMPAliasInfo;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

public final class XMPSchemaRegistryImpl implements XMPConst, XMPSchemaRegistry {
    private Map bah;
    private Map bai;
    private Map baj;
    private Pattern bak;

    public XMPSchemaRegistryImpl() {
        this.bah = new HashMap();
        this.bai = new HashMap();
        this.baj = new HashMap();
        this.bak = Pattern.compile("[/*?\\[\\]]");
        try {
            this.sE();
            this.sF();
            return;
        }
        catch(XMPException unused_ex) {
            throw new RuntimeException("The XMPSchemaRegistry cannot be initialized!");
        }
    }

    @Override  // com.adobe.xmp.XMPSchemaRegistry
    public XMPAliasInfo Illllllll(String s) {
    }

    @Override  // com.adobe.xmp.XMPSchemaRegistry
    public XMPAliasInfo[] Illlllllll(String s) {
    }

    @Override  // com.adobe.xmp.XMPSchemaRegistry
    public void Illllllllll(String s) {
    }

    @Override  // com.adobe.xmp.XMPSchemaRegistry
    public XMPAliasInfo Wwwwwwwwwwwwww(String s, String s1) {
    }

    @Override  // com.adobe.xmp.XMPSchemaRegistry
    public String Wwwwwwwwwwwwwww(String s, String s1) throws XMPException {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, String s3, AliasOptions aliasOptions0) throws XMPException {
        synchronized(this) {
            ParameterAsserts.IIllllllll(s);
            ParameterAsserts.IIlllllllll(s1);
            ParameterAsserts.IIllllllll(s2);
            ParameterAsserts.IIlllllllll(s3);
            AliasOptions aliasOptions1 = aliasOptions0 == null ? new AliasOptions() : new AliasOptions(XMPNodeUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(aliasOptions0.sR(), null).sX());
            if((this.bak.matcher(s1).find()) || (this.bak.matcher(s3).find())) {
                throw new XMPException("Alias and actual property names must be simple", 102);
            }
            String s4 = this.getNamespacePrefix(s);
            String s5 = this.getNamespacePrefix(s2);
            if(s4 == null) {
                throw new XMPException("Alias namespace is not registered", 101);
            }
            if(s5 == null) {
                throw new XMPException("Actual namespace is not registered", 101);
            }
            String s6 = s4 + s1;
            if(this.baj.containsKey(s6)) {
                throw new XMPException("Alias is already existing", 4);
            }
            if(this.baj.containsKey(s5 + s3)) {
                throw new XMPException("Actual property is already an alias, use the base property", 4);
            }
            com.adobe.xmp.impl.XMPSchemaRegistryImpl.1 xMPSchemaRegistryImpl$10 = new XMPAliasInfo(s2, s5, s3, aliasOptions1) {
                final String bal;
                final String bam;
                final String ban;
                final AliasOptions bao;
                final XMPSchemaRegistryImpl bap;

                {
                    XMPSchemaRegistryImpl.this = xMPSchemaRegistryImpl0;
                    this.bal = s;
                    this.bam = s1;
                    this.ban = s2;
                    this.bao = aliasOptions0;
                    super();
                }

                @Override  // com.adobe.xmp.properties.XMPAliasInfo
                public String getNamespace() {
                }

                @Override  // com.adobe.xmp.properties.XMPAliasInfo
                public String getPrefix() {
                    return this.bam;
                }

                @Override  // com.adobe.xmp.properties.XMPAliasInfo
                public String sG() {
                    return this.ban;
                }

                @Override  // com.adobe.xmp.properties.XMPAliasInfo
                public AliasOptions sH() {
                    return this.bao;
                }

                @Override
                public String toString() {
                }
            };
            this.baj.put(s6, xMPSchemaRegistryImpl$10);
        }
    }

    @Override  // com.adobe.xmp.XMPSchemaRegistry
    public String getNamespacePrefix(String s) {
        String s1;
        synchronized(this) {
            s1 = (String)this.bah.get(s);
        }
        return s1;
    }

    @Override  // com.adobe.xmp.XMPSchemaRegistry
    public String getNamespaceURI(String s) {
    }

    @Override  // com.adobe.xmp.XMPSchemaRegistry
    public Map rV() {
    }

    @Override  // com.adobe.xmp.XMPSchemaRegistry
    public Map rW() {
    }

    @Override  // com.adobe.xmp.XMPSchemaRegistry
    public Map rX() {
    }

    private void sE() throws XMPException {
    }

    private void sF() throws XMPException {
    }
}

