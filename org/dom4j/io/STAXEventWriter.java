package org.dom4j.io;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Writer;
import java.util.Iterator;
import javax.xml.stream.XMLEventFactory;
import javax.xml.stream.XMLOutputFactory;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.events.Attribute;
import javax.xml.stream.events.Characters;
import javax.xml.stream.events.Comment;
import javax.xml.stream.events.DTD;
import javax.xml.stream.events.EndDocument;
import javax.xml.stream.events.EndElement;
import javax.xml.stream.events.EntityReference;
import javax.xml.stream.events.Namespace;
import javax.xml.stream.events.ProcessingInstruction;
import javax.xml.stream.events.StartDocument;
import javax.xml.stream.events.StartElement;
import javax.xml.stream.events.XMLEvent;
import javax.xml.stream.util.XMLEventConsumer;
import org.dom4j.Branch;
import org.dom4j.CDATA;
import org.dom4j.Document;
import org.dom4j.DocumentType;
import org.dom4j.Element;
import org.dom4j.Entity;
import org.dom4j.Node;
import org.dom4j.QName;
import org.dom4j.Text;

public class STAXEventWriter {
    class AttributeIterator implements Iterator {
        private Iterator iter;

        public AttributeIterator(STAXEventWriter sTAXEventWriter0, Iterator iterator0) {
        }

        @Override
        public boolean hasNext() {
        }

        @Override
        public Object next() {
        }

        public Attribute next() {
            Object object0 = this.iter.next();
            org.dom4j.Attribute attribute0 = (org.dom4j.Attribute)object0;
            QName qName0 = attribute0.getQName();
            javax.xml.namespace.QName qName1 = STAXEventWriter.this.createQName(qName0);
            String s = attribute0.getValue();
            return STAXEventWriter.access$000(STAXEventWriter.this).createAttribute(qName1, s);
        }

        @Override
        public void remove() {
        }
    }

    class NamespaceIterator implements Iterator {
        private Iterator iter;

        public NamespaceIterator(STAXEventWriter sTAXEventWriter0, Iterator iterator0) {
        }

        @Override
        public boolean hasNext() {
        }

        @Override
        public Object next() {
        }

        public Namespace next() {
        }

        @Override
        public void remove() {
        }
    }

    private XMLEventConsumer consumer;
    private XMLEventFactory factory;
    private XMLOutputFactory outputFactory;

    public STAXEventWriter() {
    }

    public STAXEventWriter(File file0) throws XMLStreamException, IOException {
    }

    public STAXEventWriter(OutputStream outputStream0) throws XMLStreamException {
    }

    public STAXEventWriter(Writer writer0) throws XMLStreamException {
    }

    public STAXEventWriter(XMLEventConsumer xMLEventConsumer0) {
    }

    static XMLEventFactory access$000(STAXEventWriter sTAXEventWriter0) {
    }

    public Attribute createAttribute(org.dom4j.Attribute attribute0) {
    }

    public Characters createCharacters(CDATA cDATA0) {
    }

    public Characters createCharacters(Text text0) {
    }

    public Comment createComment(org.dom4j.Comment comment0) {
        return this.factory.createComment(comment0.getText());
    }

    public DTD createDTD(DocumentType documentType0) {
    }

    public EndDocument createEndDocument(Document document0) {
    }

    public EndElement createEndElement(Element element0) {
    }

    private EntityReference createEntityReference(Entity entity0) {
    }

    public Namespace createNamespace(org.dom4j.Namespace namespace0) {
        return this.factory.createNamespace(namespace0.getPrefix(), namespace0.getURI());
    }

    public ProcessingInstruction createProcessingInstruction(org.dom4j.ProcessingInstruction processingInstruction0) {
    }

    public javax.xml.namespace.QName createQName(QName qName0) {
    }

    public StartDocument createStartDocument(Document document0) {
    }

    public StartElement createStartElement(Element element0) {
    }

    public XMLEventConsumer getConsumer() {
    }

    public XMLEventFactory getEventFactory() {
        return this.factory;
    }

    public void setConsumer(XMLEventConsumer xMLEventConsumer0) {
    }

    public void setEventFactory(XMLEventFactory xMLEventFactory0) {
    }

    public void writeAttribute(org.dom4j.Attribute attribute0) throws XMLStreamException {
    }

    public void writeCDATA(CDATA cDATA0) throws XMLStreamException {
    }

    public void writeChildNodes(Branch branch0) throws XMLStreamException {
    }

    public void writeComment(org.dom4j.Comment comment0) throws XMLStreamException {
    }

    public void writeDocument(Document document0) throws XMLStreamException {
    }

    public void writeDocumentType(DocumentType documentType0) throws XMLStreamException {
    }

    public void writeElement(Element element0) throws XMLStreamException {
    }

    public void writeEntity(Entity entity0) throws XMLStreamException {
        this.consumer.add(((XMLEvent)this.createEntityReference(entity0)));
    }

    public void writeNamespace(org.dom4j.Namespace namespace0) throws XMLStreamException {
    }

    public void writeNode(Node node0) throws XMLStreamException {
    }

    public void writeProcessingInstruction(org.dom4j.ProcessingInstruction processingInstruction0) throws XMLStreamException {
    }

    public void writeText(Text text0) throws XMLStreamException {
        this.consumer.add(((XMLEvent)this.createCharacters(text0)));
    }
}

