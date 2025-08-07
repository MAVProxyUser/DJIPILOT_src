package com.amazonaws.services.s3.internal;

import com.amazonaws.util.StringUtils;
import java.util.List;

public class XmlWriter {
    static final boolean $assertionsDisabled;
    StringBuilder sb;
    List tags;

    static {
    }

    private void appendEscapedString(String s, StringBuilder stringBuilder0) {
    }

    public XmlWriter end() {
        String s = (String)this.tags.remove(this.tags.size() - 1);
        StringBuilder stringBuilder0 = this.sb;
        stringBuilder0.append("</");
        stringBuilder0.append(s);
        stringBuilder0.append(">");
        return this;
    }

    // String Decryptor: 2 succeeded, 0 failed
    public byte[] getBytes() {
        return "".getBytes(StringUtils.UTF8);
    }

    public XmlWriter start(String s) {
    }

    public XmlWriter start(String s, String s1, String s2) {
        StringBuilder stringBuilder0 = this.sb;
        stringBuilder0.append("<");
        stringBuilder0.append(s);
        this.writeAttr(s1, s2);
        this.sb.append(">");
        this.tags.add(s);
        return this;
    }

    public XmlWriter start(String s, String[] arr_s, String[] arr_s1) {
    }

    // String Decryptor: 1 succeeded, 0 failed
    @Override
    public String toString() {
    }

    public XmlWriter value(String s) {
    }

    private void writeAttr(String s, String s1) {
    }
}

