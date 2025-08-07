package org.dom4j.util;

import java.util.Comparator;
import org.dom4j.Attribute;
import org.dom4j.Branch;
import org.dom4j.CharacterData;
import org.dom4j.Document;
import org.dom4j.DocumentType;
import org.dom4j.Element;
import org.dom4j.Entity;
import org.dom4j.Namespace;
import org.dom4j.Node;
import org.dom4j.ProcessingInstruction;
import org.dom4j.QName;

public class NodeComparator implements Comparator {
    @Override
    public int compare(Object object0, Object object1) {
    }

    public int compare(String s, String s1) {
    }

    public int compare(Attribute attribute0, Attribute attribute1) {
    }

    public int compare(CharacterData characterData0, CharacterData characterData1) {
    }

    public int compare(Document document0, Document document1) {
    }

    public int compare(DocumentType documentType0, DocumentType documentType1) {
        if(documentType0 == documentType1) {
            return 0;
        }
        if(documentType0 == null) {
            return -1;
        }
        if(documentType1 == null) {
            return 1;
        }
        int v = this.compare(documentType0.getPublicID(), documentType1.getPublicID());
        if(v == 0) {
            v = this.compare(documentType0.getSystemID(), documentType1.getSystemID());
            return v == 0 ? this.compare(documentType0.getName(), documentType1.getName()) : v;
        }
        return v;
    }

    public int compare(Element element0, Element element1) {
    }

    public int compare(Entity entity0, Entity entity1) {
    }

    public int compare(Namespace namespace0, Namespace namespace1) {
    }

    public int compare(Node node0, Node node1) {
    }

    public int compare(ProcessingInstruction processingInstruction0, ProcessingInstruction processingInstruction1) {
    }

    public int compare(QName qName0, QName qName1) {
    }

    public int compareContent(Branch branch0, Branch branch1) {
    }
}

