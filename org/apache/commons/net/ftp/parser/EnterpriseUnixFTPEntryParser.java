package org.apache.commons.net.ftp.parser;

import java.util.Calendar;
import org.apache.commons.net.ftp.FTPFile;

public class EnterpriseUnixFTPEntryParser extends RegexFTPFileEntryParserImpl {
    private static final String MONTHS;
    private static final String REGEX;

    @Override  // org.apache.commons.net.ftp.FTPFileEntryParser
    public FTPFile parseFTPEntry(String s) {
        FTPFile fTPFile0 = new FTPFile();
        fTPFile0.setRawListing(s);
        if(this.matches(s)) {
            String s1 = this.group(14);
            String s2 = this.group(15);
            String s3 = this.group(16);
            String s4 = this.group(17);
            String s5 = this.group(18);
            String s6 = this.group(20);
            String s7 = this.group(21);
            String s8 = this.group(22);
            String s9 = this.group(23);
            fTPFile0.setType(0);
            fTPFile0.setUser(s1);
            fTPFile0.setGroup(s2);
            try {
                fTPFile0.setSize(Long.parseLong(s3));
            }
            catch(NumberFormatException unused_ex) {
            }
            Calendar calendar0 = Calendar.getInstance();
            calendar0.set(14, 0);
            int v = 13;
            calendar0.set(13, 0);
            calendar0.set(12, 0);
            calendar0.set(11, 0);
            int v1 = "(Jan|Feb|Mar|Apr|May|Jun|Jul|Aug|Sep|Oct|Nov|Dec)".indexOf(s4) / 4;
            if(s6 == null) {
                goto label_27;
            }
            else {
                try {
                    calendar0.set(1, Integer.parseInt(s6));
                    v = 11;
                    goto label_33;
                label_27:
                    int v2 = calendar0.get(1);
                    if(calendar0.get(2) < v1) {
                        --v2;
                    }
                    calendar0.set(1, v2);
                    calendar0.set(11, Integer.parseInt(s7));
                    calendar0.set(12, Integer.parseInt(s8));
                label_33:
                    calendar0.set(2, v1);
                    calendar0.set(5, Integer.parseInt(s5));
                    calendar0.clear(v);
                    fTPFile0.setTimestamp(calendar0);
                }
                catch(NumberFormatException unused_ex) {
                }
                fTPFile0.setName(s9);
                return fTPFile0;
            }
            goto label_33;
        }
        return null;
    }
}

