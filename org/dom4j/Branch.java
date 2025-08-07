package org.dom4j;

import java.util.Iterator;
import java.util.List;

public interface Branch extends Node {
    void add(Comment arg1);

    void add(Element arg1);

    void add(Node arg1);

    void add(ProcessingInstruction arg1);

    Element addElement(String arg1);

    Element addElement(String arg1, String arg2);

    Element addElement(QName arg1);

    void appendContent(Branch arg1);

    void clearContent();

    List content();

    Element elementByID(String arg1);

    int indexOf(Node arg1);

    Node node(int arg1) throws IndexOutOfBoundsException;

    int nodeCount();

    Iterator nodeIterator();

    void normalize();

    ProcessingInstruction processingInstruction(String arg1);

    List processingInstructions();

    List processingInstructions(String arg1);

    boolean remove(Comment arg1);

    boolean remove(Element arg1);

    boolean remove(Node arg1);

    boolean remove(ProcessingInstruction arg1);

    boolean removeProcessingInstruction(String arg1);

    void setContent(List arg1);

    void setProcessingInstructions(List arg1);
}

