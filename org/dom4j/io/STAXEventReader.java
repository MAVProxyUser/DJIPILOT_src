package org.dom4j.io;

import java.io.InputStream;
import java.io.Reader;
import javax.xml.stream.XMLEventReader;
import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.events.Characters;
import javax.xml.stream.events.EntityReference;
import javax.xml.stream.events.StartElement;
import org.dom4j.Attribute;
import org.dom4j.CharacterData;
import org.dom4j.Comment;
import org.dom4j.Document;
import org.dom4j.DocumentFactory;
import org.dom4j.Element;
import org.dom4j.Entity;
import org.dom4j.Namespace;
import org.dom4j.Node;
import org.dom4j.ProcessingInstruction;
import org.dom4j.QName;

public class STAXEventReader {
    private DocumentFactory factory;
    private XMLInputFactory inputFactory;

    public STAXEventReader() {
    }

    public STAXEventReader(DocumentFactory documentFactory0) {
    }

    public Attribute createAttribute(Element element0, javax.xml.stream.events.Attribute attribute0) {
    }

    public CharacterData createCharacterData(Characters characters0) {
    }

    public Comment createComment(javax.xml.stream.events.Comment comment0) {
    }

    public Element createElement(StartElement startElement0) {
    }

    public Entity createEntity(EntityReference entityReference0) {
        return this.factory.createEntity(entityReference0.getName(), entityReference0.getDeclaration().getReplacementText());
    }

    public Namespace createNamespace(javax.xml.stream.events.Namespace namespace0) {
        return this.factory.createNamespace(namespace0.getPrefix(), namespace0.getNamespaceURI());
    }

    public ProcessingInstruction createProcessingInstruction(javax.xml.stream.events.ProcessingInstruction processingInstruction0) {
    }

    public QName createQName(javax.xml.namespace.QName qName0) {
    }

    public Attribute readAttribute(XMLEventReader xMLEventReader0) throws XMLStreamException {
    }

    public CharacterData readCharacters(XMLEventReader xMLEventReader0) throws XMLStreamException {
    }

    public Comment readComment(XMLEventReader xMLEventReader0) throws XMLStreamException {
    }

    public Document readDocument(InputStream inputStream0) throws XMLStreamException {
    }

    public Document readDocument(InputStream inputStream0, String s) throws XMLStreamException {
        Document document0;
        XMLEventReader xMLEventReader0 = this.inputFactory.createXMLEventReader(s, inputStream0);
        try {
            document0 = this.readDocument(xMLEventReader0);
        }
        catch(Throwable throwable0) {
            xMLEventReader0.close();
            throw throwable0;
        }
        xMLEventReader0.close();
        return document0;
    }

    public Document readDocument(Reader reader0) throws XMLStreamException {
    }

    public Document readDocument(Reader reader0, String s) throws XMLStreamException {
    }

    public Document readDocument(XMLEventReader xMLEventReader0) throws XMLStreamException {
    }

    public Element readElement(XMLEventReader xMLEventReader0) throws XMLStreamException {
    }

    public Entity readEntityReference(XMLEventReader xMLEventReader0) throws XMLStreamException {
    }

    public Namespace readNamespace(XMLEventReader xMLEventReader0) throws XMLStreamException {
    }

    public Node readNode(XMLEventReader xMLEventReader0) throws XMLStreamException {
    }

    public ProcessingInstruction readProcessingInstruction(XMLEventReader xMLEventReader0) throws XMLStreamException {
    }

    public void setDocumentFactory(DocumentFactory documentFactory0) {
        if(documentFactory0 != null) {
            this.factory = documentFactory0;
            return;
        }
        this.factory = DocumentFactory.getInstance();
    }
}

