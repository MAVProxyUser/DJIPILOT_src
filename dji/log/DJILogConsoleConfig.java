package dji.log;

import android.content.Context;
import dji.log.impl.SimpleConsoleFormat;

public class DJILogConsoleConfig {
    public static class Builder {
        DJILogConsoleConfig config;

        public Builder(Context context0) {
            this.config = new DJILogConsoleConfig();
            this.setOpen(true);
            this.setDebuggablePriority(2);
            this.setInnerPriority(3);
            this.setFactoryPriority(3);
            this.setReleasePriority(6);
            this.setConsoleFormat(new SimpleConsoleFormat());
        }

        public DJILogConsoleConfig build() {
        }

        public Builder setConsoleFormat(IConsoleFormat iConsoleFormat0) {
        }

        public Builder setDebuggablePriority(int v) {
            DJILogConsoleConfig.access$002(this.config, v);
            return this;
        }

        public Builder setFactoryPriority(int v) {
        }

        public Builder setInnerPriority(int v) {
            this.config.innerPriority = v;
            return this;
        }

        public Builder setOpen(boolean z) {
        }

        public Builder setReleasePriority(int v) {
        }
    }

    public IConsoleFormat consoleFormat;
    private int debuggablePriority;
    private int factoryPriority;
    private int innerPriority;
    public boolean open;
    private int releasePriority;

    static int access$002(DJILogConsoleConfig dJILogConsoleConfig0, int v) {
    }

    static int access$202(DJILogConsoleConfig dJILogConsoleConfig0, int v) {
    }

    static int access$302(DJILogConsoleConfig dJILogConsoleConfig0, int v) {
    }

    public boolean isAllow(int v) {
    }
}

