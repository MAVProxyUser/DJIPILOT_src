package org.dom4j;

public interface Visitor {
    void visit(Attribute arg1);

    void visit(CDATA arg1);

    void visit(Comment arg1);

    void visit(Document arg1);

    void visit(DocumentType arg1);

    void visit(Element arg1);

    void visit(Entity arg1);

    void visit(Namespace arg1);

    void visit(ProcessingInstruction arg1);

    void visit(Text arg1);
}

