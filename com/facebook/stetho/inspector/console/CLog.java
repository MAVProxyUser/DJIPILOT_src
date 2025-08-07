package com.facebook.stetho.inspector.console;

import com.facebook.stetho.inspector.helper.ChromePeerManager;
import com.facebook.stetho.inspector.protocol.module.Console.MessageLevel;
import com.facebook.stetho.inspector.protocol.module.Console.MessageSource;

public class CLog {
    private static final String TAG;

    public static void writeToConsole(ChromePeerManager chromePeerManager0, MessageLevel console$MessageLevel0, MessageSource console$MessageSource0, String s) {
    }

    public static void writeToConsole(MessageLevel console$MessageLevel0, MessageSource console$MessageSource0, String s) {
        ConsolePeerManager consolePeerManager0 = ConsolePeerManager.getInstanceOrNull();
        if(consolePeerManager0 == null) {
            return;
        }
        CLog.writeToConsole(consolePeerManager0, console$MessageLevel0, console$MessageSource0, s);
    }
}

