package org.dom4j.swing;

import javax.swing.tree.DefaultTreeModel;
import org.dom4j.Document;

public class DocumentTreeModel extends DefaultTreeModel {
    protected Document document;

    public DocumentTreeModel(Document document0) {
    }

    public Document getDocument() {
        return this.document;
    }

    public void setDocument(Document document0) {
    }
}

