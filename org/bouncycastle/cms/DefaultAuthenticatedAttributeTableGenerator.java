package org.bouncycastle.cms;

import java.util.Hashtable;
import java.util.Map;
import org.bouncycastle.asn1.cms.AttributeTable;

public class DefaultAuthenticatedAttributeTableGenerator implements CMSAttributeTableGenerator {
    private final Hashtable table;

    public DefaultAuthenticatedAttributeTableGenerator() {
        this.table = new Hashtable();
    }

    public DefaultAuthenticatedAttributeTableGenerator(AttributeTable attributeTable0) {
    }

    protected Hashtable createStandardAttributeTable(Map map0) {
    }

    @Override  // org.bouncycastle.cms.CMSAttributeTableGenerator
    public AttributeTable getAttributes(Map map0) {
        return new AttributeTable(this.createStandardAttributeTable(map0));
    }
}

