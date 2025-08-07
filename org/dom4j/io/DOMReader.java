package org.dom4j.io;

import org.dom4j.Branch;
import org.dom4j.Document;
import org.dom4j.DocumentFactory;
import org.dom4j.Element;
import org.dom4j.Namespace;
import org.dom4j.tree.NamespaceStack;
import org.w3c.dom.DocumentType;
import org.w3c.dom.Node;

public class DOMReader {
    private DocumentFactory factory;
    private NamespaceStack namespaceStack;

    public DOMReader() {
    }

    public DOMReader(DocumentFactory documentFactory0) {
        this.factory = documentFactory0;
        this.namespaceStack = new NamespaceStack(documentFactory0);
    }

    protected void clearNamespaceStack() {
    }

    protected Document createDocument() {
    }

    public DocumentFactory getDocumentFactory() {
    }

    protected Namespace getNamespace(String s, String s1) {
    }

    private String getPrefix(String s) {
    }

    public Document read(org.w3c.dom.Document document0) {
    }

    protected void readElement(Node node0, Branch branch0) {
    }

    protected void readTree(Node node0, Branch branch0) {
        Document document0;
        Element element0 = null;
        if((branch0 instanceof Element)) {
            document0 = null;
            element0 = (Element)branch0;
        }
        else {
            document0 = (Document)branch0;
        }
        switch(node0.getNodeType()) {
            case 1: {
                this.readElement(node0, branch0);
                return;
            }
            case 3: {
                element0.addText(node0.getNodeValue());
                return;
            }
            case 4: {
                element0.addCDATA(node0.getNodeValue());
                return;
            }
            case 5: {
                Node node1 = node0.getFirstChild();
                if(node1 != null) {
                    element0.addEntity(node0.getNodeName(), node1.getNodeValue());
                    return;
                }
                element0.addEntity(node0.getNodeName(), "");
                return;
            }
            case 6: {
                element0.addEntity(node0.getNodeName(), node0.getNodeValue());
                return;
            }
            case 7: {
                if((branch0 instanceof Element)) {
                    ((Element)branch0).addProcessingInstruction(node0.getNodeName(), node0.getNodeValue());
                    return;
                }
                ((Document)branch0).addProcessingInstruction(node0.getNodeName(), node0.getNodeValue());
                return;
            }
            case 8: {
                if((branch0 instanceof Element)) {
                    ((Element)branch0).addComment(node0.getNodeValue());
                    return;
                }
                ((Document)branch0).addComment(node0.getNodeValue());
                return;
            }
            case 10: {
                document0.addDocType(((DocumentType)node0).getName(), ((DocumentType)node0).getPublicId(), ((DocumentType)node0).getSystemId());
                return;
            }
            default: {
                System.out.println("WARNING: Unknown DOM node type: " + node0.getNodeType());
                return;
            }
        }
    }

    public void setDocumentFactory(DocumentFactory documentFactory0) {
    }
}

