package org.dom4j.jaxb;

import java.io.StringReader;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;
import javax.xml.transform.stream.StreamSource;
import org.dom4j.Element;

abstract class JAXBSupport {
    private ClassLoader classloader;
    private String contextPath;
    private JAXBContext jaxbContext;
    private Marshaller marshaller;
    private Unmarshaller unmarshaller;

    public JAXBSupport(String s) {
    }

    public JAXBSupport(String s, ClassLoader classLoader0) {
    }

    private JAXBContext getContext() throws JAXBException {
        if(this.jaxbContext == null) {
            ClassLoader classLoader0 = this.classloader;
            if(classLoader0 == null) {
                this.jaxbContext = JAXBContext.newInstance(this.contextPath);
                return this.jaxbContext;
            }
            this.jaxbContext = JAXBContext.newInstance(this.contextPath, classLoader0);
        }
        return this.jaxbContext;
    }

    private Marshaller getMarshaller() throws JAXBException {
    }

    private Unmarshaller getUnmarshaller() throws JAXBException {
        if(this.unmarshaller == null) {
            this.unmarshaller = this.getContext().createUnmarshaller();
        }
        return this.unmarshaller;
    }

    protected Element marshal(javax.xml.bind.Element element0) throws JAXBException {
    }

    protected javax.xml.bind.Element unmarshal(Element element0) throws JAXBException {
        StreamSource streamSource0 = new StreamSource(new StringReader(element0.asXML()));
        return (javax.xml.bind.Element)this.getUnmarshaller().unmarshal(streamSource0);
    }
}

