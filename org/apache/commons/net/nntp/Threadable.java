package org.apache.commons.net.nntp;

public interface Threadable {
    boolean isDummy();

    Threadable makeDummy();

    String messageThreadId();

    String[] messageThreadReferences();

    void setChild(Threadable arg1);

    void setNext(Threadable arg1);

    String simplifiedSubject();

    boolean subjectIsReply();
}

