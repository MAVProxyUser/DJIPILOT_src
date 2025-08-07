package org.dom4j.io;

import org.dom4j.Element;
import org.dom4j.ElementHandler;
import org.dom4j.ElementPath;

class SAXModifyElementHandler implements ElementHandler {
    private ElementModifier elemModifier;
    private Element modifiedElement;

    public SAXModifyElementHandler(ElementModifier elementModifier0) {
    }

    protected Element getModifiedElement() {
    }

    @Override  // org.dom4j.ElementHandler
    public void onEnd(ElementPath elementPath0) {
    }

    @Override  // org.dom4j.ElementHandler
    public void onStart(ElementPath elementPath0) {
    }
}

