package org.apache.commons.net.ftp;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class FTPCmd extends Enum {
    private static final FTPCmd[] $VALUES;
    public static final enum FTPCmd ABOR;
    public static final FTPCmd ABORT;
    public static final FTPCmd ACCOUNT;
    public static final enum FTPCmd ACCT;
    public static final enum FTPCmd ALLO;
    public static final FTPCmd ALLOCATE;
    public static final enum FTPCmd APPE;
    public static final FTPCmd APPEND;
    public static final enum FTPCmd CDUP;
    public static final FTPCmd CHANGE_TO_PARENT_DIRECTORY;
    public static final FTPCmd CHANGE_WORKING_DIRECTORY;
    public static final enum FTPCmd CWD;
    public static final FTPCmd DATA_PORT;
    public static final enum FTPCmd DELE;
    public static final FTPCmd DELETE;
    public static final enum FTPCmd EPRT;
    public static final enum FTPCmd EPSV;
    public static final enum FTPCmd FEAT;
    public static final FTPCmd FEATURES;
    public static final FTPCmd FILE_STRUCTURE;
    public static final FTPCmd GET_MOD_TIME;
    public static final enum FTPCmd HELP;
    public static final enum FTPCmd LIST;
    public static final FTPCmd LOGOUT;
    public static final FTPCmd MAKE_DIRECTORY;
    public static final enum FTPCmd MDTM;
    public static final enum FTPCmd MFMT;
    public static final enum FTPCmd MKD;
    public static final enum FTPCmd MLSD;
    public static final enum FTPCmd MLST;
    public static final enum FTPCmd MODE;
    public static final FTPCmd MOD_TIME;
    public static final FTPCmd NAME_LIST;
    public static final enum FTPCmd NLST;
    public static final enum FTPCmd NOOP;
    public static final enum FTPCmd PASS;
    public static final FTPCmd PASSIVE;
    public static final FTPCmd PASSWORD;
    public static final enum FTPCmd PASV;
    public static final enum FTPCmd PORT;
    public static final FTPCmd PRINT_WORKING_DIRECTORY;
    public static final enum FTPCmd PWD;
    public static final enum FTPCmd QUIT;
    public static final enum FTPCmd REIN;
    public static final FTPCmd REINITIALIZE;
    public static final FTPCmd REMOVE_DIRECTORY;
    public static final FTPCmd RENAME_FROM;
    public static final FTPCmd RENAME_TO;
    public static final FTPCmd REPRESENTATION_TYPE;
    public static final enum FTPCmd REST;
    public static final FTPCmd RESTART;
    public static final enum FTPCmd RETR;
    public static final FTPCmd RETRIEVE;
    public static final enum FTPCmd RMD;
    public static final enum FTPCmd RNFR;
    public static final enum FTPCmd RNTO;
    public static final FTPCmd SET_MOD_TIME;
    public static final enum FTPCmd SITE;
    public static final FTPCmd SITE_PARAMETERS;
    public static final enum FTPCmd SMNT;
    public static final enum FTPCmd STAT;
    public static final FTPCmd STATUS;
    public static final enum FTPCmd STOR;
    public static final FTPCmd STORE;
    public static final FTPCmd STORE_UNIQUE;
    public static final enum FTPCmd STOU;
    public static final enum FTPCmd STRU;
    public static final FTPCmd STRUCTURE_MOUNT;
    public static final enum FTPCmd SYST;
    public static final FTPCmd SYSTEM;
    public static final FTPCmd TRANSFER_MODE;
    public static final enum FTPCmd TYPE;
    public static final enum FTPCmd USER;
    public static final FTPCmd USERNAME;

    static {
    }

    private FTPCmd(String s, int v) {
    }

    public final String getCommand() {
    }

    public static FTPCmd valueOf(String s) {
    }

    public static FTPCmd[] values() {
    }
}

