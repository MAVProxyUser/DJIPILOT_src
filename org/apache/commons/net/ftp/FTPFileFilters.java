package org.apache.commons.net.ftp;

public class FTPFileFilters {
    public static final FTPFileFilter ALL;
    public static final FTPFileFilter DIRECTORIES;
    public static final FTPFileFilter NON_NULL;

    static {
    }

    final class org.apache.commons.net.ftp.FTPFileFilters.1 implements FTPFileFilter {
        @Override  // org.apache.commons.net.ftp.FTPFileFilter
        public boolean accept(FTPFile fTPFile0) {
        }
    }


    final class org.apache.commons.net.ftp.FTPFileFilters.2 implements FTPFileFilter {
        @Override  // org.apache.commons.net.ftp.FTPFileFilter
        public boolean accept(FTPFile fTPFile0) {
            return fTPFile0 != null;
        }
    }


    final class org.apache.commons.net.ftp.FTPFileFilters.3 implements FTPFileFilter {
        @Override  // org.apache.commons.net.ftp.FTPFileFilter
        public boolean accept(FTPFile fTPFile0) {
        }
    }

}

