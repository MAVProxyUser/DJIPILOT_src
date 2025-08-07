package org.apache.commons.net.nntp;

import java.io.PrintStream;
import java.util.ArrayList;

public class Article implements Threadable {
    private String articleId;
    private long articleNumber;
    private String date;
    private String from;
    private boolean isReply;
    public Article kid;
    public Article next;
    private ArrayList references;
    private String simplifiedSubject;
    private String subject;

    @Deprecated
    public void addHeaderField(String s, String s1) {
    }

    public void addReference(String s) {
    }

    private void flushSubjectCache() {
        this.simplifiedSubject = null;
    }

    public String getArticleId() {
    }

    public int getArticleNumber() {
    }

    public long getArticleNumberLong() {
    }

    public String getDate() {
    }

    public String getFrom() {
        return this.from;
    }

    public String[] getReferences() {
    }

    public String getSubject() {
    }

    @Override  // org.apache.commons.net.nntp.Threadable
    public boolean isDummy() {
    }

    @Override  // org.apache.commons.net.nntp.Threadable
    public Threadable makeDummy() {
    }

    @Override  // org.apache.commons.net.nntp.Threadable
    public String messageThreadId() {
    }

    @Override  // org.apache.commons.net.nntp.Threadable
    public String[] messageThreadReferences() {
    }

    public static void printThread(Article article0) {
        Article.printThread(article0, 0, System.out);
    }

    public static void printThread(Article article0, int v) {
    }

    public static void printThread(Article article0, int v, PrintStream printStream0) {
    }

    public static void printThread(Article article0, PrintStream printStream0) {
    }

    public void setArticleId(String s) {
    }

    public void setArticleNumber(int v) {
    }

    public void setArticleNumber(long v) {
        this.articleNumber = v;
    }

    @Override  // org.apache.commons.net.nntp.Threadable
    public void setChild(Threadable threadable0) {
    }

    public void setDate(String s) {
        this.date = s;
    }

    public void setFrom(String s) {
    }

    @Override  // org.apache.commons.net.nntp.Threadable
    public void setNext(Threadable threadable0) {
    }

    public void setSubject(String s) {
    }

    @Override  // org.apache.commons.net.nntp.Threadable
    public String simplifiedSubject() {
        if(this.simplifiedSubject == null) {
            this.simplifySubject();
        }
        return this.simplifiedSubject;
    }

    private void simplifySubject() {
    }

    @Override  // org.apache.commons.net.nntp.Threadable
    public boolean subjectIsReply() {
    }

    @Override
    public String toString() {
    }
}

