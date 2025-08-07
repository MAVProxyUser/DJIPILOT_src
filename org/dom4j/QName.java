package org.dom4j;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.regex.Pattern;
import org.dom4j.tree.QNameCache;
import org.dom4j.util.SingletonStrategy;

public class QName implements Serializable {
    private static final String NAME_CHAR;
    private static final String NAME_START_CHAR;
    private static final String NCNAME;
    private static final Pattern RE_NAME;
    private static final Pattern RE_NCNAME;
    private static final Pattern RE_QNAME;
    private DocumentFactory documentFactory;
    private int hashCode;
    private String name;
    private transient Namespace namespace;
    private String qualifiedName;
    private static SingletonStrategy singleton;

    static {
    }

    public QName(String s) {
    }

    public QName(String s, Namespace namespace0) {
    }

    public QName(String s, Namespace namespace0, String s1) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public static QName get(String s) {
        return QName.getCache().get(s);
    }

    public static QName get(String s, String s1) {
        return s1 == null ? QName.getCache().get(s) : QName.getCache().get(s, s1);
    }

    public static QName get(String s, String s1, String s2) {
    }

    public static QName get(String s, Namespace namespace0) {
    }

    public static QName get(String s, Namespace namespace0, String s1) {
    }

    private static QNameCache getCache() {
    }

    public DocumentFactory getDocumentFactory() {
    }

    public String getName() {
    }

    public Namespace getNamespace() {
    }

    public String getNamespacePrefix() {
    }

    public String getNamespaceURI() {
    }

    public String getQualifiedName() {
    }

    @Override
    public int hashCode() {
    }

    private void readObject(ObjectInputStream objectInputStream0) throws IOException, ClassNotFoundException {
        objectInputStream0.defaultReadObject();
        this.namespace = Namespace.get(((String)objectInputStream0.readObject()), ((String)objectInputStream0.readObject()));
    }

    public void setDocumentFactory(DocumentFactory documentFactory0) {
    }

    @Override
    public String toString() {
    }

    protected static void validateNCName(String s) {
        if(QName.RE_NCNAME.matcher(s).matches()) {
            return;
        }
        throw new IllegalArgumentException(String.format("Illegal character in local name: \'%s\'.", s));
    }

    private static void validateName(String s) {
    }

    private static void validateQName(String s) {
    }

    private void writeObject(ObjectOutputStream objectOutputStream0) throws IOException {
        objectOutputStream0.defaultWriteObject();
        objectOutputStream0.writeObject(this.namespace.getPrefix());
        objectOutputStream0.writeObject(this.namespace.getURI());
    }
}

