package org.apache.commons.net.ftp;

public final class FTPCommand {
    public static final int ABOR;
    public static final int ABORT;
    public static final int ACCOUNT;
    public static final int ACCT;
    public static final int ALLO;
    public static final int ALLOCATE;
    public static final int APPE;
    public static final int APPEND;
    public static final int CDUP;
    public static final int CHANGE_TO_PARENT_DIRECTORY;
    public static final int CHANGE_WORKING_DIRECTORY;
    public static final int CWD;
    public static final int DATA_PORT;
    public static final int DELE;
    public static final int DELETE;
    public static final int EPRT;
    public static final int EPSV;
    public static final int FEAT;
    public static final int FEATURES;
    public static final int FILE_STRUCTURE;
    public static final int GET_MOD_TIME;
    public static final int HELP;
    private static final int LAST;
    public static final int LIST;
    public static final int LOGOUT;
    public static final int MAKE_DIRECTORY;
    public static final int MDTM;
    public static final int MFMT;
    public static final int MKD;
    public static final int MLSD;
    public static final int MLST;
    public static final int MODE;
    public static final int MOD_TIME;
    public static final int NAME_LIST;
    public static final int NLST;
    public static final int NOOP;
    public static final int PASS;
    public static final int PASSIVE;
    public static final int PASSWORD;
    public static final int PASV;
    public static final int PORT;
    public static final int PRINT_WORKING_DIRECTORY;
    public static final int PWD;
    public static final int QUIT;
    public static final int REIN;
    public static final int REINITIALIZE;
    public static final int REMOVE_DIRECTORY;
    public static final int RENAME_FROM;
    public static final int RENAME_TO;
    public static final int REPRESENTATION_TYPE;
    public static final int REST;
    public static final int RESTART;
    public static final int RETR;
    public static final int RETRIEVE;
    public static final int RMD;
    public static final int RNFR;
    public static final int RNTO;
    public static final int SET_MOD_TIME;
    public static final int SITE;
    public static final int SITE_PARAMETERS;
    public static final int SMNT;
    public static final int STAT;
    public static final int STATUS;
    public static final int STOR;
    public static final int STORE;
    public static final int STORE_UNIQUE;
    public static final int STOU;
    public static final int STRU;
    public static final int STRUCTURE_MOUNT;
    public static final int SYST;
    public static final int SYSTEM;
    public static final int TRANSFER_MODE;
    public static final int TYPE;
    public static final int USER;
    public static final int USERNAME;
    private static final String[] _commands;

    static {
        FTPCommand._commands = new String[]{"USER", "PASS", "ACCT", "CWD", "CDUP", "SMNT", "REIN", "QUIT", "PORT", "PASV", "TYPE", "STRU", "MODE", "RETR", "STOR", "STOU", "APPE", "ALLO", "REST", "RNFR", "RNTO", "ABOR", "DELE", "RMD", "MKD", "PWD", "LIST", "NLST", "SITE", "SYST", "STAT", "HELP", "NOOP", "MDTM", "FEAT", "MFMT", "EPSV", "EPRT", "MLSD", "MLST"};
    }

    static void checkArray() {
    }

    public static final String getCommand(int v) {
    }
}

