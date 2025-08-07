package org.apache.commons.net.nntp;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import org.apache.commons.net.MalformedServerReplyException;
import org.apache.commons.net.io.DotTerminatedMessageReader;
import org.apache.commons.net.io.Util;

public class NNTPClient extends NNTP {
    private void __ai2ap(ArticleInfo articleInfo0, ArticlePointer articlePointer0) {
    }

    private ArticleInfo __ap2ai(ArticlePointer articlePointer0) {
    }

    static Article __parseArticleEntry(String s) {
    }

    private void __parseArticlePointer(String s, ArticleInfo articleInfo0) throws MalformedServerReplyException {
    }

    private static void __parseGroupReply(String s, NewsgroupInfo newsgroupInfo0) throws MalformedServerReplyException {
    }

    static NewsgroupInfo __parseNewsgroupListEntry(String s) {
    }

    private NewsgroupInfo[] __readNewsgroupListing() throws IOException {
    }

    private BufferedReader __retrieve(int v, long v1, ArticleInfo articleInfo0) throws IOException {
    }

    private BufferedReader __retrieve(int v, String s, ArticleInfo articleInfo0) throws IOException {
        if(s != null) {
            if(!NNTPReply.isPositiveCompletion(this.sendCommand(v, s))) {
                return null;
            }
        }
        else if(!NNTPReply.isPositiveCompletion(this.sendCommand(v))) {
            return null;
        }
        if(articleInfo0 != null) {
            this.__parseArticlePointer(this.getReplyString(), articleInfo0);
        }
        return new DotTerminatedMessageReader(this._reader_);
    }

    private BufferedReader __retrieveArticleInfo(String s) throws IOException {
    }

    private BufferedReader __retrieveHeader(String s, String s1) throws IOException {
    }

    public boolean authenticate(String s, String s1) throws IOException {
    }

    public boolean completePendingCommand() throws IOException {
        return NNTPReply.isPositiveCompletion(this.getReply());
    }

    public Writer forwardArticle(String s) throws IOException {
    }

    public Iterable iterateArticleInfo(long v, long v1) throws IOException {
        BufferedReader bufferedReader0 = this.retrieveArticleInfo(v, v1);
        if(bufferedReader0 != null) {
            return new ArticleIterator(new ReplyIterator(bufferedReader0, false));
        }
        throw new IOException("XOVER command failed: " + this.getReplyString());
    }

    public Iterable iterateNewNews(NewGroupsOrNewsQuery newGroupsOrNewsQuery0) throws IOException {
    }

    public Iterable iterateNewNewsgroupListing(NewGroupsOrNewsQuery newGroupsOrNewsQuery0) throws IOException {
    }

    public Iterable iterateNewNewsgroups(NewGroupsOrNewsQuery newGroupsOrNewsQuery0) throws IOException {
    }

    public Iterable iterateNewsgroupListing() throws IOException {
        if(NNTPReply.isPositiveCompletion(this.list())) {
            return new ReplyIterator(this._reader_);
        }
        throw new IOException("LIST command failed: " + this.getReplyString());
    }

    public Iterable iterateNewsgroupListing(String s) throws IOException {
        if(NNTPReply.isPositiveCompletion(this.listActive(s))) {
            return new ReplyIterator(this._reader_);
        }
        throw new IOException("LIST ACTIVE " + s + " command failed: " + this.getReplyString());
    }

    public Iterable iterateNewsgroups() throws IOException {
        return new NewsgroupIterator(this.iterateNewsgroupListing());
    }

    public Iterable iterateNewsgroups(String s) throws IOException {
        return new NewsgroupIterator(this.iterateNewsgroupListing(s));
    }

    public String listHelp() throws IOException {
        if(!NNTPReply.isInformational(this.help())) {
            return null;
        }
        StringWriter stringWriter0 = new StringWriter();
        DotTerminatedMessageReader dotTerminatedMessageReader0 = new DotTerminatedMessageReader(this._reader_);
        Util.copyReader(dotTerminatedMessageReader0, stringWriter0);
        dotTerminatedMessageReader0.close();
        stringWriter0.close();
        return stringWriter0.toString();
    }

    public String[] listNewNews(NewGroupsOrNewsQuery newGroupsOrNewsQuery0) throws IOException {
    }

    public NewsgroupInfo[] listNewNewsgroups(NewGroupsOrNewsQuery newGroupsOrNewsQuery0) throws IOException {
    }

    public NewsgroupInfo[] listNewsgroups() throws IOException {
        return NNTPReply.isPositiveCompletion(this.list()) ? this.__readNewsgroupListing() : null;
    }

    public NewsgroupInfo[] listNewsgroups(String s) throws IOException {
    }

    public String[] listOverviewFmt() throws IOException {
    }

    public boolean logout() throws IOException {
    }

    public Writer postArticle() throws IOException {
    }

    public BufferedReader retrieveArticle(long v) throws IOException {
    }

    public BufferedReader retrieveArticle(long v, ArticleInfo articleInfo0) throws IOException {
    }

    public BufferedReader retrieveArticle(String s, ArticleInfo articleInfo0) throws IOException {
    }

    public Reader retrieveArticle() throws IOException {
        return this.retrieveArticle(((String)0));
    }

    public Reader retrieveArticle(int v) throws IOException {
    }

    public Reader retrieveArticle(int v, ArticlePointer articlePointer0) throws IOException {
    }

    public Reader retrieveArticle(String s) throws IOException {
    }

    public Reader retrieveArticle(String s, ArticlePointer articlePointer0) throws IOException {
    }

    public BufferedReader retrieveArticleBody(long v) throws IOException {
    }

    public BufferedReader retrieveArticleBody(long v, ArticleInfo articleInfo0) throws IOException {
    }

    public BufferedReader retrieveArticleBody(String s, ArticleInfo articleInfo0) throws IOException {
    }

    public Reader retrieveArticleBody() throws IOException {
        return this.retrieveArticleBody(null);
    }

    public Reader retrieveArticleBody(int v) throws IOException {
    }

    public Reader retrieveArticleBody(int v, ArticlePointer articlePointer0) throws IOException {
    }

    public Reader retrieveArticleBody(String s) throws IOException {
    }

    public Reader retrieveArticleBody(String s, ArticlePointer articlePointer0) throws IOException {
    }

    public BufferedReader retrieveArticleHeader(long v) throws IOException {
    }

    public BufferedReader retrieveArticleHeader(long v, ArticleInfo articleInfo0) throws IOException {
    }

    public BufferedReader retrieveArticleHeader(String s, ArticleInfo articleInfo0) throws IOException {
    }

    public Reader retrieveArticleHeader() throws IOException {
    }

    public Reader retrieveArticleHeader(int v) throws IOException {
    }

    public Reader retrieveArticleHeader(int v, ArticlePointer articlePointer0) throws IOException {
    }

    public Reader retrieveArticleHeader(String s) throws IOException {
    }

    @Deprecated
    public Reader retrieveArticleHeader(String s, ArticlePointer articlePointer0) throws IOException {
        ArticleInfo articleInfo0 = this.__ap2ai(articlePointer0);
        Reader reader0 = this.retrieveArticleHeader(s, articleInfo0);
        this.__ai2ap(articleInfo0, articlePointer0);
        return reader0;
    }

    public BufferedReader retrieveArticleInfo(long v) throws IOException {
        return this.__retrieveArticleInfo(Long.toString(v));
    }

    public BufferedReader retrieveArticleInfo(long v, long v1) throws IOException {
    }

    public Reader retrieveArticleInfo(int v) throws IOException {
    }

    public Reader retrieveArticleInfo(int v, int v1) throws IOException {
    }

    public BufferedReader retrieveHeader(String s, long v) throws IOException {
    }

    public BufferedReader retrieveHeader(String s, long v, long v1) throws IOException {
    }

    public Reader retrieveHeader(String s, int v) throws IOException {
    }

    public Reader retrieveHeader(String s, int v, int v1) throws IOException {
    }

    public boolean selectArticle(int v) throws IOException {
    }

    public boolean selectArticle(int v, ArticlePointer articlePointer0) throws IOException {
    }

    public boolean selectArticle(long v) throws IOException {
        return this.selectArticle(v, null);
    }

    public boolean selectArticle(long v, ArticleInfo articleInfo0) throws IOException {
    }

    public boolean selectArticle(String s) throws IOException {
    }

    public boolean selectArticle(String s, ArticleInfo articleInfo0) throws IOException {
    }

    public boolean selectArticle(String s, ArticlePointer articlePointer0) throws IOException {
    }

    public boolean selectArticle(ArticleInfo articleInfo0) throws IOException {
        return this.selectArticle(null, articleInfo0);
    }

    @Deprecated
    public boolean selectArticle(ArticlePointer articlePointer0) throws IOException {
        ArticleInfo articleInfo0 = this.__ap2ai(articlePointer0);
        boolean z = this.selectArticle(articleInfo0);
        this.__ai2ap(articleInfo0, articlePointer0);
        return z;
    }

    public boolean selectNewsgroup(String s) throws IOException {
    }

    public boolean selectNewsgroup(String s, NewsgroupInfo newsgroupInfo0) throws IOException {
        if(!NNTPReply.isPositiveCompletion(this.group(s))) {
            return false;
        }
        if(newsgroupInfo0 != null) {
            NNTPClient.__parseGroupReply(this.getReplyString(), newsgroupInfo0);
        }
        return true;
    }

    public boolean selectNextArticle() throws IOException {
    }

    public boolean selectNextArticle(ArticleInfo articleInfo0) throws IOException {
    }

    public boolean selectNextArticle(ArticlePointer articlePointer0) throws IOException {
    }

    public boolean selectPreviousArticle() throws IOException {
    }

    public boolean selectPreviousArticle(ArticleInfo articleInfo0) throws IOException {
    }

    public boolean selectPreviousArticle(ArticlePointer articlePointer0) throws IOException {
    }
}

