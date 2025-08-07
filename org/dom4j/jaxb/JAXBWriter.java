package org.dom4j.jaxb;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Writer;
import javax.xml.bind.Element;
import javax.xml.bind.JAXBException;
import org.dom4j.io.OutputFormat;
import org.dom4j.io.XMLWriter;
import org.xml.sax.SAXException;

public class JAXBWriter extends JAXBSupport {
    private OutputFormat outputFormat;
    private XMLWriter xmlWriter;

    public JAXBWriter(String s) {
    }

    public JAXBWriter(String s, ClassLoader classLoader0) {
    }

    public JAXBWriter(String s, ClassLoader classLoader0, OutputFormat outputFormat0) {
    }

    public JAXBWriter(String s, OutputFormat outputFormat0) {
        super(s);
        this.outputFormat = outputFormat0;
    }

    public void endDocument() throws IOException, SAXException {
    }

    public OutputFormat getOutputFormat() {
    }

    private XMLWriter getWriter() throws IOException {
    }

    public void setOutput(File file0) throws IOException {
        this.getWriter().setOutputStream(new FileOutputStream(file0));
    }

    public void setOutput(OutputStream outputStream0) throws IOException {
        this.getWriter().setOutputStream(outputStream0);
    }

    public void setOutput(Writer writer0) throws IOException {
    }

    public void startDocument() throws IOException, SAXException {
    }

    public void write(Element element0) throws IOException, JAXBException {
    }

    public void writeClose(Element element0) throws IOException, JAXBException {
    }

    public void writeCloseElement(org.dom4j.Element element0) throws IOException {
    }

    public void writeElement(org.dom4j.Element element0) throws IOException {
    }

    public void writeOpen(Element element0) throws IOException, JAXBException {
    }

    public void writeOpenElement(org.dom4j.Element element0) throws IOException {
    }
}

