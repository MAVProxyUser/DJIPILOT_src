package org.apache.commons.net.ftp.parser;

import java.text.ParseException;
import java.util.Calendar;
import org.apache.commons.net.ftp.Configurable;
import org.apache.commons.net.ftp.FTPClientConfig;

public abstract class ConfigurableFTPFileEntryParserImpl extends RegexFTPFileEntryParserImpl implements Configurable {
    private final FTPTimestampParser timestampParser;

    public ConfigurableFTPFileEntryParserImpl(String s) {
    }

    public ConfigurableFTPFileEntryParserImpl(String s, int v) {
        super(s, v);
        this.timestampParser = new FTPTimestampParserImpl();
    }

    @Override  // org.apache.commons.net.ftp.Configurable
    public void configure(FTPClientConfig fTPClientConfig0) {
        if((this.timestampParser instanceof Configurable)) {
            FTPClientConfig fTPClientConfig1 = this.getDefaultConfiguration();
            if(fTPClientConfig0 != null) {
                if(fTPClientConfig0.getDefaultDateFormatStr() == null) {
                    fTPClientConfig0.setDefaultDateFormatStr(fTPClientConfig1.getDefaultDateFormatStr());
                }
                if(fTPClientConfig0.getRecentDateFormatStr() == null) {
                    fTPClientConfig0.setRecentDateFormatStr(fTPClientConfig1.getRecentDateFormatStr());
                }
                ((Configurable)this.timestampParser).configure(fTPClientConfig0);
                return;
            }
            ((Configurable)this.timestampParser).configure(fTPClientConfig1);
        }
    }

    protected abstract FTPClientConfig getDefaultConfiguration();

    public Calendar parseTimestamp(String s) throws ParseException {
    }
}

