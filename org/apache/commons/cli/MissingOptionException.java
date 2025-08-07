package org.apache.commons.cli;

import java.util.Iterator;
import java.util.List;

public class MissingOptionException extends ParseException {
    private List missingOptions;

    public MissingOptionException(String s) {
    }

    public MissingOptionException(List list0) {
    }

    private static String createMessage(List list0) {
        StringBuffer stringBuffer0 = new StringBuffer("Missing required option");
        stringBuffer0.append((list0.size() == 1 ? "" : "s"));
        stringBuffer0.append(": ");
        Iterator iterator0 = list0.iterator();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            stringBuffer0.append(object0);
            if(!iterator0.hasNext()) {
                continue;
            }
            stringBuffer0.append(", ");
        }
        return stringBuffer0.toString();
    }

    public List getMissingOptions() {
    }
}

