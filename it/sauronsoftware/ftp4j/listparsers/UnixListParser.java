package it.sauronsoftware.ftp4j.listparsers;

import it.sauronsoftware.ftp4j.FTPFile;
import it.sauronsoftware.ftp4j.FTPListParseException;
import it.sauronsoftware.ftp4j.FTPListParser;
import java.text.DateFormat;
import java.text.ParseException;
import java.util.Calendar;
import java.util.Date;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class UnixListParser implements FTPListParser {
    private static final Pattern nvi;
    private static final DateFormat nvj;

    static {
    }

    @Override  // it.sauronsoftware.ftp4j.FTPListParser
    public FTPFile[] Kkk(String[] arr_s) throws FTPListParseException {
        Date date0;
        DateFormat dateFormat0;
        int v5;
        long v4;
        String[] arr_s1 = arr_s;
        int v = arr_s1.length;
        if(v == 0) {
            return new FTPFile[0];
        }
        if(arr_s1[0].startsWith("total")) {
            --v;
            String[] arr_s2 = new String[v];
            for(int v1 = 0; v1 < v; ++v1) {
                arr_s2[v1] = arr_s1[v1 + 1];
            }
            arr_s1 = arr_s2;
        }
        Calendar calendar0 = Calendar.getInstance();
        int v2 = calendar0.get(1);
        FTPFile[] arr_fTPFile = new FTPFile[v];
        int v3 = 0;
        while(v3 < v) {
            Matcher matcher0 = UnixListParser.nvi.matcher(arr_s1[v3]);
            if(matcher0.matches()) {
                arr_fTPFile[v3] = new FTPFile();
                String s = matcher0.group(1);
                String s1 = matcher0.group(2);
                String s2 = matcher0.group(3);
                String s3 = matcher0.group(4);
                String s4 = matcher0.group(5);
                String s5 = matcher0.group(6);
                String s6 = matcher0.group(7);
                String s7 = matcher0.group(8);
                String s8 = matcher0.group(9);
                if(s.equals("-")) {
                    arr_fTPFile[v3].setType(0);
                }
                else if(s.equals("d")) {
                    arr_fTPFile[v3].setType(1);
                }
                else {
                    if(!s.equals("l")) {
                        throw new FTPListParseException();
                    }
                    arr_fTPFile[v3].setType(2);
                    arr_fTPFile[v3].setLink(s8);
                }
                try {
                    v4 = Long.parseLong(s1);
                }
                catch(Throwable unused_ex) {
                    throw new FTPListParseException();
                }
                arr_fTPFile[v3].setSize(v4);
                if(s3.length() == 1) {
                    s3 = "0" + s3;
                }
                StringBuffer stringBuffer0 = new StringBuffer();
                stringBuffer0.append(s2);
                stringBuffer0.append(' ');
                stringBuffer0.append(s3);
                stringBuffer0.append(' ');
                if(s4 == null) {
                    stringBuffer0.append(v2);
                    v5 = 1;
                }
                else {
                    stringBuffer0.append(s4);
                    v5 = 0;
                }
                stringBuffer0.append(' ');
                if(s5 != null && s6 != null) {
                    if(s5.length() == 1) {
                        s5 = "0" + s5;
                    }
                    if(s6.length() == 1) {
                        s6 = "0" + s6;
                    }
                    stringBuffer0.append(s5);
                    stringBuffer0.append(':');
                    stringBuffer0.append(s6);
                }
                else {
                    stringBuffer0.append("00:00");
                }
                try {
                    dateFormat0 = UnixListParser.nvj;
                    __monitor_enter(dateFormat0);
                }
                catch(ParseException unused_ex) {
                    throw new FTPListParseException();
                }
                try {
                    date0 = UnixListParser.nvj.parse(stringBuffer0.toString());
                    __monitor_exit(dateFormat0);
                    goto label_76;
                label_73:
                    __monitor_exit(dateFormat0);
                }
                catch(Throwable throwable0) {
                    goto label_73;
                }
                try {
                    throw throwable0;
                }
                catch(ParseException unused_ex) {
                }
                throw new FTPListParseException();
            label_76:
                if(v5 != 0) {
                    Calendar calendar1 = Calendar.getInstance();
                    calendar1.setTime(date0);
                    if((calendar1.after(calendar0)) && calendar1.getTimeInMillis() - calendar0.getTimeInMillis() > 86400000L) {
                        calendar1.set(1, v2 - 1);
                        date0 = calendar1.getTime();
                    }
                }
                arr_fTPFile[v3].Wwwwwwwwwwwwwwwwwwwww(date0);
                arr_fTPFile[v3].setName(s7);
                ++v3;
                continue;
            }
            throw new FTPListParseException();
        }
        return arr_fTPFile;
    }
}

