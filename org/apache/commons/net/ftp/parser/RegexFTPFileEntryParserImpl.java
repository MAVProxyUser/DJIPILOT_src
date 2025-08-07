package org.apache.commons.net.ftp.parser;

import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.commons.net.ftp.FTPFileEntryParserImpl;

public abstract class RegexFTPFileEntryParserImpl extends FTPFileEntryParserImpl {
    protected Matcher _matcher_;
    private Pattern pattern;
    private MatchResult result;

    public RegexFTPFileEntryParserImpl(String s) {
    }

    public RegexFTPFileEntryParserImpl(String s, int v) {
    }

    private void compileRegex(String s, int v) {
    }

    public int getGroupCnt() {
    }

    public String getGroupsAsString() {
    }

    public String group(int v) {
    }

    public boolean matches(String s) {
        this.result = null;
        this._matcher_ = this.pattern.matcher(s);
        if(this._matcher_.matches()) {
            this.result = this._matcher_.toMatchResult();
        }
        return this.result != null;
    }

    public boolean setRegex(String s) {
    }

    public boolean setRegex(String s, int v) {
    }
}

