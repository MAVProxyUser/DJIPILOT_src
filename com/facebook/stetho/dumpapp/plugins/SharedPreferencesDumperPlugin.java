package com.facebook.stetho.dumpapp.plugins;

import android.content.Context;
import android.content.SharedPreferences.Editor;
import android.content.SharedPreferences;
import com.facebook.stetho.dumpapp.DumpUsageException;
import com.facebook.stetho.dumpapp.DumperContext;
import com.facebook.stetho.dumpapp.DumperPlugin;
import java.io.PrintStream;
import java.util.Iterator;
import java.util.List;
import javax.annotation.Nonnull;

public class SharedPreferencesDumperPlugin implements DumperPlugin {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class Type extends Enum {
        private static final Type[] $VALUES;
        public static final enum Type BOOLEAN;
        public static final enum Type FLOAT;
        public static final enum Type INT;
        public static final enum Type LONG;
        public static final enum Type SET;
        public static final enum Type STRING;
        private final String name;

        static {
        }

        private Type(String s, int v, String s1) {
            super(s, v);
            this.name = s1;
        }

        public static StringBuilder appendNamesList(StringBuilder stringBuilder0, String s) {
        }

        public static Type of(String s) {
        }

        public static Type valueOf(String s) {
        }

        public static Type[] values() {
        }
    }

    private static final String NAME;
    private static final String XML_SUFFIX;
    private final Context mAppContext;

    public SharedPreferencesDumperPlugin(Context context0) {
    }

    private void doPrint(PrintStream printStream0, List list0) {
        this.printRecursive(printStream0, this.mAppContext.getApplicationInfo().dataDir + "/shared_prefs", "", (list0.isEmpty() ? "" : ((String)list0.get(0))), (list0.size() <= 1 ? "" : ((String)list0.get(1))));
    }

    private void doUsage(PrintStream printStream0) {
    }

    private void doWrite(List list0) throws DumpUsageException {
    }

    @Override  // com.facebook.stetho.dumpapp.DumperPlugin
    public void dump(DumperContext dumperContext0) throws DumpUsageException {
        PrintStream printStream0 = dumperContext0.getStdout();
        List list0 = dumperContext0.getArgsAsList();
        String s = list0.isEmpty() ? "" : ((String)list0.remove(0));
        if(s.equals("print")) {
            this.doPrint(printStream0, list0);
            return;
        }
        if(s.equals("write")) {
            this.doWrite(list0);
            return;
        }
        this.doUsage(printStream0);
    }

    @Override  // com.facebook.stetho.dumpapp.DumperPlugin
    public String getName() {
    }

    private SharedPreferences getSharedPreferences(String s) {
    }

    private static String nextArg(Iterator iterator0, String s) throws DumpUsageException {
    }

    @Nonnull
    private static String nextArgValue(Iterator iterator0) throws DumpUsageException {
        return SharedPreferencesDumperPlugin.nextArg(iterator0, "Expected <value>");
    }

    private void printFile(PrintStream printStream0, String s, String s1) {
    }

    private void printRecursive(PrintStream printStream0, String s, String s1, String s2, String s3) {
    }

    private static void putStringSet(SharedPreferences.Editor sharedPreferences$Editor0, String s, Iterator iterator0) {
    }

    class com.facebook.stetho.dumpapp.plugins.SharedPreferencesDumperPlugin.1 {
        static final int[] $SwitchMap$com$facebook$stetho$dumpapp$plugins$SharedPreferencesDumperPlugin$Type;

        static {
        }
    }

}

