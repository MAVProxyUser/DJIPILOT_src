package org.apache.commons.net.smtp;

import java.util.Enumeration;
import java.util.Vector;

public final class RelayPath {
    String _emailAddress;
    Vector _path;

    public RelayPath(String s) {
        this._path = new Vector();
        this._emailAddress = s;
    }

    public void addRelay(String s) {
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append('<');
        Enumeration enumeration0 = this._path.elements();
        if(enumeration0.hasMoreElements()) {
            stringBuilder0.append('@');
            stringBuilder0.append(((String)enumeration0.nextElement()));
            while(enumeration0.hasMoreElements()) {
                stringBuilder0.append(",@");
                stringBuilder0.append(((String)enumeration0.nextElement()));
            }
            stringBuilder0.append(':');
        }
        stringBuilder0.append(this._emailAddress);
        stringBuilder0.append('>');
        return stringBuilder0.toString();
    }
}

