package org.apache.commons.net.ftp;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.net.InetAddress;
import java.net.Socket;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Properties;
import java.util.Random;
import java.util.regex.Pattern;
import org.apache.commons.net.MalformedServerReplyException;
import org.apache.commons.net.ftp.parser.FTPFileEntryParserFactory;
import org.apache.commons.net.ftp.parser.MLSxEntryParser;
import org.apache.commons.net.io.CopyStreamEvent;
import org.apache.commons.net.io.CopyStreamListener;
import org.apache.commons.net.io.FromNetASCIIInputStream;
import org.apache.commons.net.io.Util;

public class FTPClient extends FTP implements Configurable {
    static class CSL implements CopyStreamListener {
        private final int currentSoTimeout;
        private final long idle;
        private int notAcked;
        private final FTPClient parent;
        private long time;

        CSL(FTPClient fTPClient0, long v, int v1) throws SocketException {
        }

        @Override  // org.apache.commons.net.io.CopyStreamListener
        public void bytesTransferred(long v, int v1, long v2) {
        }

        @Override  // org.apache.commons.net.io.CopyStreamListener
        public void bytesTransferred(CopyStreamEvent copyStreamEvent0) {
        }

        void cleanUp() throws IOException {
        }
    }

    public interface HostnameResolver {
        String resolve(String arg1) throws UnknownHostException;
    }

    public static class NatServerResolverImpl implements HostnameResolver {
        private FTPClient client;

        public NatServerResolverImpl(FTPClient fTPClient0) {
        }

        @Override  // org.apache.commons.net.ftp.FTPClient$HostnameResolver
        public String resolve(String s) throws UnknownHostException {
        }
    }

    static class PropertiesSingleton {
        static final Properties PROPERTIES;

        static {
        }
    }

    public static final int ACTIVE_LOCAL_DATA_CONNECTION_MODE;
    public static final int ACTIVE_REMOTE_DATA_CONNECTION_MODE;
    public static final String FTP_SYSTEM_TYPE;
    public static final String FTP_SYSTEM_TYPE_DEFAULT;
    public static final int PASSIVE_LOCAL_DATA_CONNECTION_MODE;
    public static final int PASSIVE_REMOTE_DATA_CONNECTION_MODE;
    public static final String SYSTEM_TYPE_PROPERTIES;
    private static final Pattern __PARMS_PAT;
    private InetAddress __activeExternalHost;
    private int __activeMaxPort;
    private int __activeMinPort;
    private boolean __autodetectEncoding;
    private int __bufferSize;
    private FTPClientConfig __configuration;
    private int __controlKeepAliveReplyTimeout;
    private long __controlKeepAliveTimeout;
    private CopyStreamListener __copyStreamListener;
    private int __dataConnectionMode;
    private int __dataTimeout;
    private FTPFileEntryParser __entryParser;
    private String __entryParserKey;
    private HashMap __featuresMap;
    private int __fileFormat;
    private int __fileStructure;
    private int __fileTransferMode;
    private int __fileType;
    private boolean __listHiddenFiles;
    private FTPFileEntryParserFactory __parserFactory;
    private String __passiveHost;
    private InetAddress __passiveLocalHost;
    private HostnameResolver __passiveNatWorkaroundStrategy;
    private int __passivePort;
    private final Random __random;
    private int __receiveDataSocketBufferSize;
    private boolean __remoteVerificationEnabled;
    private InetAddress __reportActiveExternalHost;
    private long __restartOffset;
    private int __sendDataSocketBufferSize;
    private String __systemName;
    private boolean __useEPSVwithIPv4;

    static {
    }

    void __createParser(String s) throws IOException {
    }

    private void __initDefaults() {
    }

    private CopyStreamListener __mergeListeners(CopyStreamListener copyStreamListener0) {
    }

    static String __parsePathname(String s) {
    }

    private boolean __storeFile(FTPCmd fTPCmd0, String s, InputStream inputStream0) throws IOException {
    }

    private OutputStream __storeFileStream(FTPCmd fTPCmd0, String s) throws IOException {
    }

    @Override  // org.apache.commons.net.ftp.FTP
    public void _connectAction_() throws IOException {
    }

    @Override  // org.apache.commons.net.ftp.FTP
    protected void _connectAction_(Reader reader0) throws IOException {
    }

    protected Socket _openDataConnection_(int v, String s) throws IOException {
    }

    protected Socket _openDataConnection_(String s, String s1) throws IOException {
    }

    protected Socket _openDataConnection_(FTPCmd fTPCmd0, String s) throws IOException {
    }

    protected void _parseExtendedPassiveModeReply(String s) throws MalformedServerReplyException {
    }

    protected void _parsePassiveModeReply(String s) throws MalformedServerReplyException {
    }

    protected boolean _retrieveFile(String s, String s1, OutputStream outputStream0) throws IOException {
        Socket socket0 = this._openDataConnection_(s, s1);
        if(socket0 == null) {
            return false;
        }
        InputStream inputStream0 = this.__fileType == 0 ? new FromNetASCIIInputStream(this.getBufferedInputStream(socket0.getInputStream())) : this.getBufferedInputStream(socket0.getInputStream());
        CSL fTPClient$CSL0 = null;
        long v = this.__controlKeepAliveTimeout;
        if(v > 0L) {
            fTPClient$CSL0 = new CSL(this, v, this.__controlKeepAliveReplyTimeout);
        }
        try {
            Util.copyStream(inputStream0, outputStream0, this.getBufferSize(), -1L, this.__mergeListeners(fTPClient$CSL0), false);
        }
        catch(Throwable throwable0) {
            Util.closeQuietly(inputStream0);
            Util.closeQuietly(socket0);
            if(fTPClient$CSL0 != null) {
                fTPClient$CSL0.cleanUp();
            }
            throw throwable0;
        }
        Util.closeQuietly(inputStream0);
        Util.closeQuietly(socket0);
        if(fTPClient$CSL0 != null) {
            fTPClient$CSL0.cleanUp();
        }
        return this.completePendingCommand();
    }

    protected InputStream _retrieveFileStream(String s, String s1) throws IOException {
    }

    protected boolean _storeFile(String s, String s1, InputStream inputStream0) throws IOException {
    }

    protected OutputStream _storeFileStream(String s, String s1) throws IOException {
    }

    public boolean abort() throws IOException {
    }

    public boolean allocate(int v) throws IOException {
        return FTPReply.isPositiveCompletion(this.allo(v));
    }

    public boolean allocate(int v, int v1) throws IOException {
    }

    public boolean appendFile(String s, InputStream inputStream0) throws IOException {
    }

    public OutputStream appendFileStream(String s) throws IOException {
    }

    public boolean changeToParentDirectory() throws IOException {
        return FTPReply.isPositiveCompletion(this.cdup());
    }

    public boolean changeWorkingDirectory(String s) throws IOException {
    }

    public boolean completePendingCommand() throws IOException {
    }

    @Override  // org.apache.commons.net.ftp.Configurable
    public void configure(FTPClientConfig fTPClientConfig0) {
    }

    public boolean deleteFile(String s) throws IOException {
    }

    @Override  // org.apache.commons.net.ftp.FTP
    public void disconnect() throws IOException {
        super.disconnect();
        this.__initDefaults();
    }

    public boolean doCommand(String s, String s1) throws IOException {
    }

    public String[] doCommandAsStrings(String s, String s1) throws IOException {
    }

    public void enterLocalActiveMode() {
    }

    public void enterLocalPassiveMode() {
    }

    public boolean enterRemoteActiveMode(InetAddress inetAddress0, int v) throws IOException {
    }

    public boolean enterRemotePassiveMode() throws IOException {
    }

    public String featureValue(String s) throws IOException {
    }

    public String[] featureValues(String s) throws IOException {
    }

    public boolean features() throws IOException {
    }

    private int getActivePort() {
        int v = this.__activeMinPort;
        if(v > 0) {
            int v1 = this.__activeMaxPort;
            if(v1 >= v) {
                return v1 == v ? v1 : this.__random.nextInt(v1 - v + 1) + this.__activeMinPort;
            }
        }
        return 0;
    }

    public boolean getAutodetectUTF8() {
    }

    public int getBufferSize() {
    }

    private InputStream getBufferedInputStream(InputStream inputStream0) {
    }

    private OutputStream getBufferedOutputStream(OutputStream outputStream0) {
    }

    public int getControlKeepAliveReplyTimeout() {
    }

    public long getControlKeepAliveTimeout() {
    }

    public CopyStreamListener getCopyStreamListener() {
        return this.__copyStreamListener;
    }

    public int getDataConnectionMode() {
    }

    FTPFileEntryParser getEntryParser() {
    }

    private InetAddress getHostAddress() {
    }

    protected String getListArguments(String s) {
    }

    public boolean getListHiddenFiles() {
    }

    public String getModificationTime(String s) throws IOException {
    }

    private static Properties getOverrideProperties() {
    }

    public String getPassiveHost() {
    }

    public InetAddress getPassiveLocalIPAddress() {
    }

    public int getPassivePort() {
    }

    public int getReceiveDataSocketBufferSize() {
        return this.__receiveDataSocketBufferSize;
    }

    private InetAddress getReportHostAddress() {
    }

    public long getRestartOffset() {
    }

    public int getSendDataSocketBufferSize() {
    }

    public String getStatus() throws IOException {
    }

    public String getStatus(String s) throws IOException {
    }

    public String getSystemName() throws IOException {
    }

    public String getSystemType() throws IOException {
    }

    public boolean hasFeature(String s) throws IOException {
    }

    public boolean hasFeature(String s, String s1) throws IOException {
    }

    private boolean initFeatureMap() throws IOException {
    }

    private FTPListParseEngine initiateListParsing(FTPFileEntryParser fTPFileEntryParser0, String s) throws IOException {
    }

    public FTPListParseEngine initiateListParsing() throws IOException {
    }

    public FTPListParseEngine initiateListParsing(String s) throws IOException {
    }

    public FTPListParseEngine initiateListParsing(String s, String s1) throws IOException {
    }

    private FTPListParseEngine initiateMListParsing(String s) throws IOException {
        Socket socket0 = this._openDataConnection_(FTPCmd.MLSD, s);
        FTPListParseEngine fTPListParseEngine0 = new FTPListParseEngine(MLSxEntryParser.getInstance(), this.__configuration);
        if(socket0 == null) {
            return fTPListParseEngine0;
        }
        try {
            fTPListParseEngine0.readServerList(socket0.getInputStream(), this.getControlEncoding());
        }
        catch(Throwable throwable0) {
            Util.closeQuietly(socket0);
            this.completePendingCommand();
            throw throwable0;
        }
        Util.closeQuietly(socket0);
        this.completePendingCommand();
        return fTPListParseEngine0;
    }

    public boolean isRemoteVerificationEnabled() {
    }

    public boolean isUseEPSVwithIPv4() {
    }

    public FTPFile[] listDirectories() throws IOException {
    }

    public FTPFile[] listDirectories(String s) throws IOException {
    }

    public FTPFile[] listFiles() throws IOException {
    }

    public FTPFile[] listFiles(String s) throws IOException {
    }

    public FTPFile[] listFiles(String s, FTPFileFilter fTPFileFilter0) throws IOException {
    }

    public String listHelp() throws IOException {
    }

    public String listHelp(String s) throws IOException {
    }

    public String[] listNames() throws IOException {
        return this.listNames(null);
    }

    public String[] listNames(String s) throws IOException {
    }

    public boolean login(String s, String s1) throws IOException {
    }

    public boolean login(String s, String s1, String s2) throws IOException {
    }

    public boolean logout() throws IOException {
    }

    public boolean makeDirectory(String s) throws IOException {
        return FTPReply.isPositiveCompletion(this.mkd(s));
    }

    public FTPFile mdtmFile(String s) throws IOException {
        if(FTPReply.isPositiveCompletion(this.mdtm(s))) {
            String s1 = this.getReplyStrings()[0].substring(4);
            FTPFile fTPFile0 = new FTPFile();
            fTPFile0.setName(s);
            fTPFile0.setRawListing(s1);
            fTPFile0.setTimestamp(MLSxEntryParser.parseGMTdateTime(s1));
            return fTPFile0;
        }
        return null;
    }

    public FTPFile[] mlistDir() throws IOException {
    }

    public FTPFile[] mlistDir(String s) throws IOException {
        return this.initiateMListParsing(s).getFiles();
    }

    public FTPFile[] mlistDir(String s, FTPFileFilter fTPFileFilter0) throws IOException {
    }

    public FTPFile mlistFile(String s) throws IOException {
    }

    public String printWorkingDirectory() throws IOException {
    }

    public boolean reinitialize() throws IOException {
    }

    public boolean remoteAppend(String s) throws IOException {
    }

    public boolean remoteRetrieve(String s) throws IOException {
        switch(this.__dataConnectionMode) {
            case 1: 
            case 3: {
                return FTPReply.isPositivePreliminary(this.retr(s));
            }
            default: {
                return false;
            }
        }
    }

    public boolean remoteStore(String s) throws IOException {
    }

    public boolean remoteStoreUnique() throws IOException {
    }

    public boolean remoteStoreUnique(String s) throws IOException {
    }

    public boolean removeDirectory(String s) throws IOException {
    }

    public boolean rename(String s, String s1) throws IOException {
    }

    protected boolean restart(long v) throws IOException {
    }

    public boolean retrieveFile(String s, OutputStream outputStream0) throws IOException {
    }

    public InputStream retrieveFileStream(String s) throws IOException {
    }

    public boolean sendNoOp() throws IOException {
    }

    public boolean sendSiteCommand(String s) throws IOException {
    }

    public void setActiveExternalIPAddress(String s) throws UnknownHostException {
    }

    public void setActivePortRange(int v, int v1) {
        this.__activeMinPort = v;
        this.__activeMaxPort = v1;
    }

    public void setAutodetectUTF8(boolean z) {
        this.__autodetectEncoding = z;
    }

    public void setBufferSize(int v) {
    }

    public void setControlKeepAliveReplyTimeout(int v) {
    }

    public void setControlKeepAliveTimeout(long v) {
        this.__controlKeepAliveTimeout = v * 1000L;
    }

    public void setCopyStreamListener(CopyStreamListener copyStreamListener0) {
    }

    public void setDataTimeout(int v) {
    }

    public boolean setFileStructure(int v) throws IOException {
    }

    public boolean setFileTransferMode(int v) throws IOException {
    }

    public boolean setFileType(int v) throws IOException {
    }

    public boolean setFileType(int v, int v1) throws IOException {
        if(FTPReply.isPositiveCompletion(this.type(v, v1))) {
            this.__fileType = v;
            this.__fileFormat = v1;
            return true;
        }
        return false;
    }

    public void setListHiddenFiles(boolean z) {
    }

    public boolean setModificationTime(String s, String s1) throws IOException {
    }

    public void setParserFactory(FTPFileEntryParserFactory fTPFileEntryParserFactory0) {
    }

    public void setPassiveLocalIPAddress(String s) throws UnknownHostException {
    }

    public void setPassiveLocalIPAddress(InetAddress inetAddress0) {
    }

    public void setPassiveNatWorkaround(boolean z) {
    }

    public void setPassiveNatWorkaroundStrategy(HostnameResolver fTPClient$HostnameResolver0) {
    }

    public void setReceieveDataSocketBufferSize(int v) {
        this.__receiveDataSocketBufferSize = v;
    }

    public void setRemoteVerificationEnabled(boolean z) {
    }

    public void setReportActiveExternalIPAddress(String s) throws UnknownHostException {
    }

    public void setRestartOffset(long v) {
    }

    public void setSendDataSocketBufferSize(int v) {
        this.__sendDataSocketBufferSize = v;
    }

    public void setUseEPSVwithIPv4(boolean z) {
    }

    public boolean storeFile(String s, InputStream inputStream0) throws IOException {
    }

    public OutputStream storeFileStream(String s) throws IOException {
    }

    public boolean storeUniqueFile(InputStream inputStream0) throws IOException {
    }

    public boolean storeUniqueFile(String s, InputStream inputStream0) throws IOException {
        return this.__storeFile(FTPCmd.STOU, s, inputStream0);
    }

    public OutputStream storeUniqueFileStream() throws IOException {
    }

    public OutputStream storeUniqueFileStream(String s) throws IOException {
    }

    public boolean structureMount(String s) throws IOException {
    }
}

