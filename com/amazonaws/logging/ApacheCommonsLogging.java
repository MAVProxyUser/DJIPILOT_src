package com.amazonaws.logging;

public class ApacheCommonsLogging implements Log {
    private Level level;
    private org.apache.commons.logging.Log log;
    private Class logClass;
    private String logString;

    public ApacheCommonsLogging(Class class0) {
    }

    public ApacheCommonsLogging(String s) {
    }

    @Override  // com.amazonaws.logging.Log
    public void debug(Object object0) {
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
    }

    @Override  // com.amazonaws.logging.Log
    public void info(Object object0) {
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
    }

    @Override  // com.amazonaws.logging.Log
    public boolean isTraceEnabled() {
    }

    @Override  // com.amazonaws.logging.Log
    public boolean isWarnEnabled() {
    }

    @Override  // com.amazonaws.logging.Log
    public void setLevel(Level logFactory$Level0) {
    }

    @Override  // com.amazonaws.logging.Log
    public void trace(Object object0) {
        if(this.getLevel() == null || this.getLevel().getValue() <= Level.TRACE.getValue()) {
            this.log.trace(object0);
        }
    }

    @Override  // com.amazonaws.logging.Log
    public void trace(Object object0, Throwable throwable0) {
    }

    @Override  // com.amazonaws.logging.Log
    public void warn(Object object0) {
    }

    @Override  // com.amazonaws.logging.Log
    public void warn(Object object0, Throwable throwable0) {
    }
}

