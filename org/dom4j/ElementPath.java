package org.dom4j;

public interface ElementPath {
    void addHandler(String arg1, ElementHandler arg2);

    Element getCurrent();

    Element getElement(int arg1);

    String getPath();

    void removeHandler(String arg1);

    int size();
}

