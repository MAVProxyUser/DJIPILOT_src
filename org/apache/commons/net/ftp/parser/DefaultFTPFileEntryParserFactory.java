package org.apache.commons.net.ftp.parser;

import java.util.Locale;
import java.util.regex.Pattern;
import org.apache.commons.net.ftp.Configurable;
import org.apache.commons.net.ftp.FTPClientConfig;
import org.apache.commons.net.ftp.FTPFileEntryParser;

public class DefaultFTPFileEntryParserFactory implements FTPFileEntryParserFactory {
    private static final String JAVA_IDENTIFIER;
    private static final String JAVA_QUALIFIED_NAME;
    private static final Pattern JAVA_QUALIFIED_NAME_PATTERN;

    static {
    }

    private FTPFileEntryParser createFileEntryParser(String s, FTPClientConfig fTPClientConfig0) {
        FTPFileEntryParser fTPFileEntryParser0;
        if(DefaultFTPFileEntryParserFactory.JAVA_QUALIFIED_NAME_PATTERN.matcher(s).matches()) {
            try {
                Class class0 = Class.forName(s);
                try {
                    fTPFileEntryParser0 = (FTPFileEntryParser)class0.newInstance();
                }
                catch(ClassCastException classCastException0) {
                    throw new ParserInitializationException(class0.getName() + " does not implement the interface " + "org.apache.commons.net.ftp.FTPFileEntryParser.", classCastException0);
                }
                catch(Exception exception0) {
                    throw new ParserInitializationException("Error initializing parser", exception0);
                }
                catch(ExceptionInInitializerError exceptionInInitializerError0) {
                    throw new ParserInitializationException("Error initializing parser", exceptionInInitializerError0);
                }
            }
            catch(ClassNotFoundException unused_ex) {
                fTPFileEntryParser0 = null;
            }
        }
        else {
            fTPFileEntryParser0 = null;
        }
        if(fTPFileEntryParser0 == null) {
            String s1 = s.toUpperCase(Locale.ENGLISH);
            if(s1.indexOf("UNIX_LTRIM") >= 0) {
                fTPFileEntryParser0 = new UnixFTPEntryParser(fTPClientConfig0, true);
            }
            else if(s1.indexOf("UNIX") >= 0) {
                fTPFileEntryParser0 = new UnixFTPEntryParser(fTPClientConfig0, false);
            }
            else if(s1.indexOf("VMS") >= 0) {
                fTPFileEntryParser0 = new VMSVersioningFTPEntryParser(fTPClientConfig0);
            }
            else if(s1.indexOf("WINDOWS") >= 0) {
                fTPFileEntryParser0 = this.createNTFTPEntryParser(fTPClientConfig0);
            }
            else if(s1.indexOf("OS/2") >= 0) {
                fTPFileEntryParser0 = new OS2FTPEntryParser(fTPClientConfig0);
            }
            else if(s1.indexOf("OS/400") >= 0 || s1.indexOf("AS/400") >= 0) {
                fTPFileEntryParser0 = this.createOS400FTPEntryParser(fTPClientConfig0);
            }
            else if(s1.indexOf("MVS") >= 0) {
                fTPFileEntryParser0 = new MVSFTPEntryParser();
            }
            else if(s1.indexOf("NETWARE") >= 0) {
                fTPFileEntryParser0 = new NetwareFTPEntryParser(fTPClientConfig0);
            }
            else if(s1.indexOf("MACOS PETER") >= 0) {
                fTPFileEntryParser0 = new MacOsPeterFTPEntryParser(fTPClientConfig0);
            }
            else {
                if(s1.indexOf("TYPE: L8") >= 0) {
                    fTPFileEntryParser0 = new UnixFTPEntryParser(fTPClientConfig0);
                    goto label_44;
                }
                throw new ParserInitializationException("Unknown parser type: " + s);
            }
        }
    label_44:
        if((fTPFileEntryParser0 instanceof Configurable)) {
            ((Configurable)fTPFileEntryParser0).configure(fTPClientConfig0);
        }
        return fTPFileEntryParser0;
    }

    @Override  // org.apache.commons.net.ftp.parser.FTPFileEntryParserFactory
    public FTPFileEntryParser createFileEntryParser(String s) {
    }

    @Override  // org.apache.commons.net.ftp.parser.FTPFileEntryParserFactory
    public FTPFileEntryParser createFileEntryParser(FTPClientConfig fTPClientConfig0) throws ParserInitializationException {
    }

    public FTPFileEntryParser createMVSEntryParser() {
    }

    private FTPFileEntryParser createNTFTPEntryParser(FTPClientConfig fTPClientConfig0) {
    }

    public FTPFileEntryParser createNTFTPEntryParser() {
    }

    public FTPFileEntryParser createNetwareFTPEntryParser() {
    }

    public FTPFileEntryParser createOS2FTPEntryParser() {
    }

    private FTPFileEntryParser createOS400FTPEntryParser(FTPClientConfig fTPClientConfig0) {
    }

    public FTPFileEntryParser createOS400FTPEntryParser() {
    }

    public FTPFileEntryParser createUnixFTPEntryParser() {
    }

    public FTPFileEntryParser createVMSVersioningFTPEntryParser() {
    }
}

