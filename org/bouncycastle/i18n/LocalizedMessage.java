package org.bouncycastle.i18n;

import java.io.UnsupportedEncodingException;
import java.util.Locale;
import java.util.TimeZone;
import org.bouncycastle.i18n.filter.Filter;

public class LocalizedMessage {
    public class FilteredArguments {
        protected static final int FILTER;
        protected static final int FILTER_URL;
        protected static final int NO_FILTER;
        protected int[] argFilterType;
        protected Object[] arguments;
        protected Filter filter;
        protected Object[] filteredArgs;
        protected boolean[] isLocaleSpecific;
        protected Object[] unpackedArgs;

        FilteredArguments(LocalizedMessage localizedMessage0) {
        }

        FilteredArguments(LocalizedMessage localizedMessage0, Object[] arr_object) {
        }

        private Object filter(int v, Object object0) {
        }

        public Object[] getArguments() {
            return this.arguments;
        }

        public Filter getFilter() {
        }

        public Object[] getFilteredArgs(Locale locale0) {
        }

        public boolean isEmpty() {
        }

        public void setFilter(Filter filter0) {
            if(filter0 != this.filter) {
                for(int v = 0; v < this.unpackedArgs.length; ++v) {
                    this.filteredArgs[v] = null;
                }
            }
            this.filter = filter0;
        }
    }

    public static final String DEFAULT_ENCODING;
    protected FilteredArguments arguments;
    protected String encoding;
    protected FilteredArguments extraArgs;
    protected Filter filter;
    protected final String id;
    protected ClassLoader loader;
    protected final String resource;

    public LocalizedMessage(String s, String s1) throws NullPointerException {
    }

    public LocalizedMessage(String s, String s1, String s2) throws NullPointerException, UnsupportedEncodingException {
    }

    public LocalizedMessage(String s, String s1, String s2, Object[] arr_object) throws NullPointerException, UnsupportedEncodingException {
    }

    public LocalizedMessage(String s, String s1, Object[] arr_object) throws NullPointerException {
    }

    protected String addExtraArgs(String s, Locale locale0) {
    }

    protected String formatWithTimeZone(String s, Object[] arr_object, Locale locale0, TimeZone timeZone0) {
    }

    public Object[] getArguments() {
    }

    public ClassLoader getClassLoader() {
    }

    public String getEntry(String s, Locale locale0, TimeZone timeZone0) throws MissingEntryException {
    }

    public Object[] getExtraArgs() {
    }

    public Filter getFilter() {
    }

    public String getId() {
    }

    public String getResource() {
    }

    public void setClassLoader(ClassLoader classLoader0) {
    }

    public void setExtraArgument(Object object0) {
    }

    public void setExtraArguments(Object[] arr_object) {
    }

    public void setFilter(Filter filter0) {
    }

    @Override
    public String toString() {
    }
}

