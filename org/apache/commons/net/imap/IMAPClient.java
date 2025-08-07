package org.apache.commons.net.imap;

import java.io.IOException;

public class IMAPClient extends IMAP {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FETCH_ITEM_NAMES extends Enum {
        private static final FETCH_ITEM_NAMES[] $VALUES;
        public static final enum FETCH_ITEM_NAMES ALL;
        public static final enum FETCH_ITEM_NAMES BODY;
        public static final enum FETCH_ITEM_NAMES BODYSTRUCTURE;
        public static final enum FETCH_ITEM_NAMES ENVELOPE;
        public static final enum FETCH_ITEM_NAMES FAST;
        public static final enum FETCH_ITEM_NAMES FLAGS;
        public static final enum FETCH_ITEM_NAMES FULL;
        public static final enum FETCH_ITEM_NAMES INTERNALDATE;
        public static final enum FETCH_ITEM_NAMES RFC822;
        public static final enum FETCH_ITEM_NAMES UID;

        static {
        }

        private FETCH_ITEM_NAMES(String s, int v) {
        }

        public static FETCH_ITEM_NAMES valueOf(String s) {
            return (FETCH_ITEM_NAMES)Enum.valueOf(FETCH_ITEM_NAMES.class, s);
        }

        public static FETCH_ITEM_NAMES[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SEARCH_CRITERIA extends Enum {
        private static final SEARCH_CRITERIA[] $VALUES;
        public static final enum SEARCH_CRITERIA ALL;
        public static final enum SEARCH_CRITERIA ANSWERED;
        public static final enum SEARCH_CRITERIA BCC;
        public static final enum SEARCH_CRITERIA BEFORE;
        public static final enum SEARCH_CRITERIA BODY;
        public static final enum SEARCH_CRITERIA CC;
        public static final enum SEARCH_CRITERIA DELETED;
        public static final enum SEARCH_CRITERIA DRAFT;
        public static final enum SEARCH_CRITERIA FLAGGED;
        public static final enum SEARCH_CRITERIA FROM;
        public static final enum SEARCH_CRITERIA HEADER;
        public static final enum SEARCH_CRITERIA KEYWORD;
        public static final enum SEARCH_CRITERIA LARGER;
        public static final enum SEARCH_CRITERIA NEW;
        public static final enum SEARCH_CRITERIA NOT;
        public static final enum SEARCH_CRITERIA OLD;
        public static final enum SEARCH_CRITERIA ON;
        public static final enum SEARCH_CRITERIA OR;
        public static final enum SEARCH_CRITERIA RECENT;
        public static final enum SEARCH_CRITERIA SEEN;
        public static final enum SEARCH_CRITERIA SENTBEFORE;
        public static final enum SEARCH_CRITERIA SENTON;
        public static final enum SEARCH_CRITERIA SENTSINCE;
        public static final enum SEARCH_CRITERIA SINCE;
        public static final enum SEARCH_CRITERIA SMALLER;
        public static final enum SEARCH_CRITERIA SUBJECT;
        public static final enum SEARCH_CRITERIA TEXT;
        public static final enum SEARCH_CRITERIA TO;
        public static final enum SEARCH_CRITERIA UID;
        public static final enum SEARCH_CRITERIA UNANSWERED;
        public static final enum SEARCH_CRITERIA UNDELETED;
        public static final enum SEARCH_CRITERIA UNDRAFT;
        public static final enum SEARCH_CRITERIA UNFLAGGED;
        public static final enum SEARCH_CRITERIA UNKEYWORD;
        public static final enum SEARCH_CRITERIA UNSEEN;

        static {
        }

        private SEARCH_CRITERIA(String s, int v) {
            super(s, v);
        }

        public static SEARCH_CRITERIA valueOf(String s) {
            return (SEARCH_CRITERIA)Enum.valueOf(SEARCH_CRITERIA.class, s);
        }

        public static SEARCH_CRITERIA[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class STATUS_DATA_ITEMS extends Enum {
        private static final STATUS_DATA_ITEMS[] $VALUES;
        public static final enum STATUS_DATA_ITEMS MESSAGES;
        public static final enum STATUS_DATA_ITEMS RECENT;
        public static final enum STATUS_DATA_ITEMS UIDNEXT;
        public static final enum STATUS_DATA_ITEMS UIDVALIDITY;
        public static final enum STATUS_DATA_ITEMS UNSEEN;

        static {
        }

        private STATUS_DATA_ITEMS(String s, int v) {
        }

        public static STATUS_DATA_ITEMS valueOf(String s) {
        }

        public static STATUS_DATA_ITEMS[] values() {
        }
    }

    private static final char DQUOTE;
    private static final String DQUOTE_S;

    public boolean append(String s) throws IOException {
    }

    public boolean append(String s, String s1, String s2) throws IOException {
    }

    public boolean append(String s, String s1, String s2, String s3) throws IOException {
    }

    public boolean capability() throws IOException {
    }

    public boolean check() throws IOException {
        return this.doCommand(IMAPCommand.CHECK);
    }

    public boolean close() throws IOException {
    }

    public boolean copy(String s, String s1) throws IOException {
    }

    public boolean create(String s) throws IOException {
        return this.doCommand(IMAPCommand.CREATE, s);
    }

    public boolean delete(String s) throws IOException {
    }

    public boolean examine(String s) throws IOException {
    }

    public boolean expunge() throws IOException {
        return this.doCommand(IMAPCommand.EXPUNGE);
    }

    public boolean fetch(String s, String s1) throws IOException {
    }

    public boolean list(String s, String s1) throws IOException {
        return this.doCommand(IMAPCommand.LIST, s + " " + s1);
    }

    public boolean login(String s, String s1) throws IOException {
    }

    public boolean logout() throws IOException {
    }

    public boolean lsub(String s, String s1) throws IOException {
    }

    public boolean noop() throws IOException {
    }

    public boolean rename(String s, String s1) throws IOException {
    }

    public boolean search(String s) throws IOException {
    }

    public boolean search(String s, String s1) throws IOException {
    }

    public boolean select(String s) throws IOException {
        return this.doCommand(IMAPCommand.SELECT, s);
    }

    public boolean status(String s, String[] arr_s) throws IOException {
    }

    public boolean store(String s, String s1, String s2) throws IOException {
    }

    public boolean subscribe(String s) throws IOException {
    }

    public boolean uid(String s, String s1) throws IOException {
        return this.doCommand(IMAPCommand.UID, s + " " + s1);
    }

    public boolean unsubscribe(String s) throws IOException {
    }
}

