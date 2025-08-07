package com.amazonaws.logging;

public class AndroidLog implements Log {
    private Level level;
    private final String tag;

    public AndroidLog(String s) {
    }

    @Override  // com.amazonaws.logging.Log
    public void debug(Object object0) {
        if(this.getLevel() == null || this.getLevel().getValue() <= Level.DEBUG.getValue()) {
            android.util.Log.d(this.tag, object0.toString());
        }
    }

    @Override  // com.amazonaws.logging.Log
    public void debug(Object object0, Throwable throwable0) {
    }

    @Override  // com.amazonaws.logging.Log
    public void error(Object object0) {
    }

    @Override  // com.amazonaws.logging.Log
    public void error(Object object0, Throwable throwable0) {
    }

    private Level getLevel() {
        return this.level == null ? LogFactory.getLevel() : this.level;
    }

    @Override  // com.amazonaws.logging.Log
    public void info(Object object0) {
        if(this.getLevel() == null || this.getLevel().getValue() <= Level.INFO.getValue()) {
            android.util.Log.i(this.tag, object0.toString());
        }
    }

    @Override  // com.amazonaws.logging.Log
    public void info(Object object0, Throwable throwable0) {
    }

    @Override  // com.amazonaws.logging.Log
    public boolean isDebugEnabled() {
    }

    @Override  // com.amazonaws.logging.Log
    public boolean isErrorEnabled() {
    }

    @Override  // com.amazonaws.logging.Log
    public boolean isInfoEnabled() {
        return (android.util.Log.isLoggable(this.tag, 4)) && (this.getLevel() == null || this.getLevel().getValue() <= Level.INFO.getValue());
    }

    @Override  // com.amazonaws.logging.Log
    public boolean isTraceEnabled() {
        return (android.util.Log.isLoggable(this.tag, 2)) && (this.getLevel() == null || this.getLevel().getValue() <= Level.TRACE.getValue());
    }

    @Override  // com.amazonaws.logging.Log
    public boolean isWarnEnabled() {
    }

    @Override  // com.amazonaws.logging.Log
    public void setLevel(Level logFactory$Level0) {
    }

    @Override  // com.amazonaws.logging.Log
    public void trace(Object object0) {
    }

    @Override  // com.amazonaws.logging.Log
    public void trace(Object object0, Throwable throwable0) {
        if(this.getLevel() == null || this.getLevel().getValue() <= Level.TRACE.getValue()) {
            android.util.Log.v(this.tag, object0.toString(), throwable0);
        }
    }

    @Override  // com.amazonaws.logging.Log
    public void warn(Object object0) {
    }

    @Override  // com.amazonaws.logging.Log
    public void warn(Object object0, Throwable throwable0) {
    }
}

