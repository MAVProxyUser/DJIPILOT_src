package com.google.firebase.crashlytics.internal.log;

interface FileLogStore {
    void closeLogFile();

    void deleteLogFile();

    byte[] getLogAsBytes();

    String getLogAsString();

    void writeToLog(long arg1, String arg2);
}

