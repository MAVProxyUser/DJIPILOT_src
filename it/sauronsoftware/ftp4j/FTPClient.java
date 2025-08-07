package it.sauronsoftware.ftp4j;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.text.DateFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.regex.Pattern;
import java.util.zip.DeflaterOutputStream;
import javax.net.ssl.SSLSocketFactory;

public class FTPClient {
    class AutoNoopTimer extends Thread {
        final FTPClient nud;

        private AutoNoopTimer(FTPClient fTPClient0) {
        }

        AutoNoopTimer(it.sauronsoftware.ftp4j.FTPClient.1 fTPClient$10) {
        }

        @Override
        public void run() {
            Object object0 = FTPClient.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nud);
            __monitor_enter(object0);
            try {
                if(FTPClient.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nud) <= 0L && FTPClient.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nud) > 0L) {
                    FTPClient.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nud, System.currentTimeMillis() + FTPClient.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nud));
                }
                while(true) {
                label_4:
                    if(Thread.interrupted()) {
                        goto label_12;
                    }
                    if(FTPClient.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nud) <= 0L) {
                        goto label_12;
                    }
                    break;
                }
            }
            catch(Throwable throwable0) {
                goto label_15;
            }
            long v = FTPClient.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nud) - System.currentTimeMillis();
            if(v > 0L) {
                try {
                    FTPClient.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nud).wait(v);
                }
                catch(InterruptedException unused_ex) {
                    goto label_12;
                }
                catch(Throwable throwable0) {
                    goto label_15;
                }
            }
            if(System.currentTimeMillis() < FTPClient.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nud)) {
                goto label_4;
            }
            try {
                this.nud.enn();
            }
            catch(Throwable unused_ex) {
            }
            goto label_4;
            try {
            label_12:
                __monitor_exit(object0);
                return;
            label_15:
                __monitor_exit(object0);
            }
            catch(Throwable throwable0) {
                goto label_15;
            }
            throw throwable0;
        }
    }

    public static final int TYPE_BINARY;
    private String charset;
    private boolean connected;
    private String host;
    private Object lock;
    private static final Pattern ntA;
    private static final Pattern ntB;
    private FTPConnector ntC;
    private ArrayList ntD;
    private ArrayList ntE;
    private FTPTextualExtensionRecognizer ntF;
    private FTPListParser ntG;
    private int ntH;
    private boolean ntI;
    private boolean ntJ;
    private int ntK;
    private long ntL;
    private AutoNoopTimer ntM;
    private long ntN;
    private boolean ntO;
    private boolean ntP;
    private boolean ntQ;
    private boolean ntR;
    private boolean ntS;
    private boolean ntT;
    private boolean ntU;
    private boolean ntV;
    private InputStream ntW;
    private OutputStream ntX;
    private boolean ntY;
    private boolean ntZ;
    public static final int ntq;
    public static final int ntr;
    public static final int nts;
    public static final int ntt;
    public static final int ntu;
    public static final int ntv;
    public static final int ntw;
    public static final int ntx;
    private static final int nty;
    private static final DateFormat ntz;
    private Object nua;
    private FTPCommunicationChannel nub;
    private SocketProvider nuc;
    private String password;
    private int port;
    private SSLSocketFactory sslSocketFactory;
    private int type;
    private String username;

    static {
    }

    public void CM(String s) {
    }

    public String[] CN(String s) throws IllegalStateException, IOException, FTPIllegalReplyException, FTPException {
    }

    public FTPReply CO(String s) throws IllegalStateException, IOException, FTPIllegalReplyException {
    }

    public FTPReply CP(String s) throws IllegalStateException, IOException, FTPIllegalReplyException {
    }

    public void CQ(String s) throws IllegalStateException, IOException, FTPIllegalReplyException, FTPException {
        Object object0 = this.lock;
        __monitor_enter(object0);
        try {
            if(this.connected) {
                if(this.ntI) {
                    this.nub.CY("ACCT " + s);
                    FTPReply fTPReply0 = this.nub.enE();
                    this.enC();
                    if(fTPReply0.enI()) {
                        __monitor_exit(object0);
                        return;
                    }
                    throw new FTPException(fTPReply0);
                }
                throw new IllegalStateException("Client not authenticated");
            }
            throw new IllegalStateException("Client not connected");
        label_14:
            __monitor_exit(object0);
        }
        catch(Throwable throwable0) {
            goto label_14;
        }
        throw throwable0;
    }

    public void CR(String s) throws IllegalStateException, IOException, FTPIllegalReplyException, FTPException {
    }

    public Date CS(String s) throws IllegalStateException, IOException, FTPIllegalReplyException, FTPException {
        Date date0;
        Object object0 = this.lock;
        __monitor_enter(object0);
        try {
            if(this.connected) {
                if(this.ntI) {
                    this.nub.CY("MDTM " + s);
                    FTPReply fTPReply0 = this.nub.enE();
                    this.enC();
                    if(fTPReply0.enI()) {
                        String[] arr_s = fTPReply0.getMessages();
                        if(arr_s.length == 1) {
                            try {
                                date0 = FTPClient.ntz.parse(arr_s[0]);
                            }
                            catch(ParseException unused_ex) {
                                throw new FTPIllegalReplyException();
                            }
                            __monitor_exit(object0);
                            return date0;
                        }
                        throw new FTPIllegalReplyException();
                    }
                    throw new FTPException(fTPReply0);
                }
                throw new IllegalStateException("Client not authenticated");
            }
            throw new IllegalStateException("Client not connected");
        label_20:
            __monitor_exit(object0);
        }
        catch(Throwable throwable0) {
            goto label_20;
        }
        throw throwable0;
    }

    public long CT(String s) throws IllegalStateException, IOException, FTPIllegalReplyException, FTPException {
    }

    public void CU(String s) throws IllegalStateException, IOException, FTPIllegalReplyException, FTPException {
    }

    public void CV(String s) throws IllegalStateException, IOException, FTPIllegalReplyException, FTPException {
    }

    public FTPFile[] CW(String s) throws IllegalStateException, IOException, FTPIllegalReplyException, FTPException, FTPDataTransferException, FTPAbortedException, FTPListParseException {
    }

    private int CX(String s) throws IOException, FTPIllegalReplyException, FTPException {
    }

    public String[] Illlllllll(String s, int v) throws IllegalStateException, IOException, FTPIllegalReplyException, FTPException {
    }

    public void Illlllllllll(File file0) throws IllegalStateException, FileNotFoundException, IOException, FTPIllegalReplyException, FTPException, FTPDataTransferException, FTPAbortedException {
    }

    public void Illllllllllll(File file0) throws IllegalStateException, FileNotFoundException, IOException, FTPIllegalReplyException, FTPException, FTPDataTransferException, FTPAbortedException {
    }

    public void Illllllllllllllllllllllllllll(String s, String s1, String s2) throws IllegalStateException, IOException, FTPIllegalReplyException, FTPException {
    }

    public void WP(int v) throws IllegalStateException, IllegalArgumentException {
    }

    public void WQ(int v) throws IllegalArgumentException {
        switch(this.type) {
            case 0: 
            case 1: 
            case 2: {
                break;
            }
            default: {
                throw new IllegalArgumentException("Invalid MLSD policy");
            }
        }
        Object object0 = this.lock;
        synchronized(object0) {
            this.ntK = v;
            return;
        }
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwww(FTPClient fTPClient0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(FTPClient fTPClient0) {
    }

    static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FTPClient fTPClient0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FTPClient fTPClient0) {
    }

    static FTPConnector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FTPClient fTPClient0) {
        return fTPClient0.ntC;
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FTPClient fTPClient0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FTPCommunicationListener fTPCommunicationListener0) {
        Object object0 = this.lock;
        synchronized(object0) {
            this.ntD.remove(fTPCommunicationListener0);
            if(this.nub != null) {
                this.nub.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(fTPCommunicationListener0);
            }
            return;
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FTPListParser fTPListParser0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, FTPDataTransferListener fTPDataTransferListener0) throws IllegalStateException, FileNotFoundException, IOException, FTPIllegalReplyException, FTPException, FTPDataTransferException, FTPAbortedException {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, File file0) throws IllegalStateException, FileNotFoundException, IOException, FTPIllegalReplyException, FTPException, FTPDataTransferException, FTPAbortedException {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FTPClient fTPClient0, long v) {
    }

    static Socket Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FTPClient fTPClient0, Socket socket0, String s, int v) throws IOException {
    }

    private Socket Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Socket socket0, String s, int v) throws IOException {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FTPCommunicationListener fTPCommunicationListener0) {
        Object object0 = this.lock;
        synchronized(object0) {
            this.ntD.add(fTPCommunicationListener0);
            if(this.nub != null) {
                this.nub.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(fTPCommunicationListener0);
            }
            return;
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FTPConnector fTPConnector0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FTPListParser fTPListParser0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FTPTextualExtensionRecognizer fTPTextualExtensionRecognizer0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SocketProvider socketProvider0) {
        this.nuc = socketProvider0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, long v) throws IllegalStateException, FileNotFoundException, IOException, FTPIllegalReplyException, FTPException, FTPDataTransferException, FTPAbortedException {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, long v, FTPDataTransferListener fTPDataTransferListener0) throws IllegalStateException, FileNotFoundException, IOException, FTPIllegalReplyException, FTPException, FTPDataTransferException, FTPAbortedException {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, FTPDataTransferListener fTPDataTransferListener0) throws IllegalStateException, FileNotFoundException, IOException, FTPIllegalReplyException, FTPException, FTPDataTransferException, FTPAbortedException {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, File file0, long v) throws IllegalStateException, FileNotFoundException, IOException, FTPIllegalReplyException, FTPException, FTPDataTransferException, FTPAbortedException {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, File file0, long v, FTPDataTransferListener fTPDataTransferListener0) throws IllegalStateException, FileNotFoundException, IOException, FTPIllegalReplyException, FTPException, FTPDataTransferException, FTPAbortedException {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, File file0, FTPDataTransferListener fTPDataTransferListener0) throws IllegalStateException, FileNotFoundException, IOException, FTPIllegalReplyException, FTPException, FTPDataTransferException, FTPAbortedException {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, InputStream inputStream0, long v, long v1, FTPDataTransferListener fTPDataTransferListener0) throws IllegalStateException, IOException, FTPIllegalReplyException, FTPException, FTPDataTransferException, FTPAbortedException {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, InputStream inputStream0, long v, FTPDataTransferListener fTPDataTransferListener0) throws IllegalStateException, IOException, FTPIllegalReplyException, FTPException, FTPDataTransferException, FTPAbortedException {
        Object object4;
        boolean z;
        Object object3;
        Object object2;
        Object object1;
        Socket socket0;
        FTPDataTransferConnectionProvider fTPDataTransferConnectionProvider0;
        Object object0 = this.lock;
        __monitor_enter(object0);
        try {
            if(!this.connected) {
                throw new IllegalStateException("Client not connected");
            }
            if(!this.ntI) {
                throw new IllegalStateException("Client not authenticated");
            }
            int v1 = this.type == 0 ? this.CX(s) : this.type;
            switch(v1) {
                case 1: {
                    this.nub.CY("TYPE A");
                    break;
                }
                case 2: {
                    this.nub.CY("TYPE I");
                }
            }
            FTPReply fTPReply0 = this.nub.enE();
            this.enC();
            if(!fTPReply0.enI()) {
                throw new FTPException(fTPReply0);
            }
            fTPDataTransferConnectionProvider0 = this.ent();
            this.nub.CY("APPE " + s);
        }
        catch(Throwable throwable0) {
            goto label_140;
        }
        try {
            socket0 = fTPDataTransferConnectionProvider0.enD();
            goto label_20;
        }
        catch(Throwable throwable1) {
        }
        try {
            fTPDataTransferConnectionProvider0.dispose();
            throw throwable1;
        label_20:
            fTPDataTransferConnectionProvider0.dispose();
            object1 = this.nua;
            __monitor_enter(object1);
        }
        catch(Throwable throwable2) {
            z = false;
            goto label_111;
        }
        try {
            this.ntV = true;
            this.ntY = false;
            this.ntZ = false;
            __monitor_exit(object1);
            goto label_31;
        label_29:
            __monitor_exit(object1);
        }
        catch(Throwable throwable3) {
            goto label_29;
        }
        try {
            throw throwable3;
        }
        catch(Throwable throwable2) {
            z = false;
            goto label_111;
        }
        try {
        label_31:
            inputStream0.skip(v);
            this.ntX = socket0.getOutputStream();
            if(this.ntT) {
                this.ntX = new DeflaterOutputStream(this.ntX);
            }
            if(fTPDataTransferListener0 != null) {
                fTPDataTransferListener0.cOi();
            }
            switch(v1) {
                case 1: {
                    InputStreamReader inputStreamReader0 = new InputStreamReader(inputStream0);
                    OutputStreamWriter outputStreamWriter0 = new OutputStreamWriter(this.ntX, this.enw());
                    char[] arr_c = new char[0x10000];
                    while(true) {
                    label_42:
                        int v2 = inputStreamReader0.read(arr_c);
                        if(v2 == -1) {
                            goto label_90;
                        }
                        outputStreamWriter0.write(arr_c, 0, v2);
                        outputStreamWriter0.flush();
                        if(fTPDataTransferListener0 == null) {
                            goto label_42;
                        }
                        fTPDataTransferListener0.Ft(v2);
                    }
                }
                case 2: {
                    byte[] arr_b = new byte[0x10000];
                    while(true) {
                    label_50:
                        int v3 = inputStream0.read(arr_b);
                        if(v3 == -1) {
                            goto label_90;
                        }
                        this.ntX.write(arr_b, 0, v3);
                        this.ntX.flush();
                        if(fTPDataTransferListener0 == null) {
                            goto label_50;
                        }
                        fTPDataTransferListener0.Ft(v3);
                    }
                }
                default: {
                    goto label_90;
                }
            }
        }
        catch(IOException iOException0) {
        }
        catch(Throwable throwable4) {
            goto label_72;
        }
        try {
            object2 = this.nua;
            __monitor_enter(object2);
        }
        catch(Throwable throwable4) {
            goto label_72;
        }
        try {
            if(this.ntY) {
                if(fTPDataTransferListener0 != null) {
                    fTPDataTransferListener0.cOk();
                }
                throw new FTPAbortedException();
            }
            if(fTPDataTransferListener0 != null) {
                fTPDataTransferListener0.failed();
            }
            throw new FTPDataTransferException("I/O error in data transfer", iOException0);
        label_68:
            __monitor_exit(object2);
        }
        catch(Throwable throwable5) {
            goto label_68;
        }
        try {
            throw throwable5;
        }
        catch(Throwable throwable4) {
        }
    label_72:
        if(this.ntX != null) {
            try {
                this.ntX.close();
            }
            catch(Throwable unused_ex) {
            }
        }
        try {
            socket0.close();
        }
        catch(Throwable unused_ex) {
        }
        try {
            this.ntX = null;
            object3 = this.nua;
            __monitor_enter(object3);
        }
        catch(Throwable throwable2) {
            z = false;
            goto label_111;
        }
        z = this.ntY;
        try {
            this.ntV = false;
            this.ntY = false;
            __monitor_exit(object3);
            throw throwable4;
        label_84:
            __monitor_exit(object3);
        }
        catch(Throwable throwable6) {
            goto label_84;
        }
        try {
            throw throwable6;
        }
        catch(Throwable throwable2) {
        }
        goto label_111;
    label_90:
        if(this.ntX != null) {
            try {
                this.ntX.close();
            }
            catch(Throwable unused_ex) {
            }
        }
        try {
            socket0.close();
        }
        catch(Throwable unused_ex) {
        }
        try {
            this.ntX = null;
            object4 = this.nua;
            __monitor_enter(object4);
        }
        catch(Throwable throwable2) {
            z = false;
            goto label_111;
        }
        boolean z1 = this.ntY;
        try {
            this.ntV = false;
            this.ntY = false;
            __monitor_exit(object4);
            goto label_122;
        label_106:
            __monitor_exit(object4);
        }
        catch(Throwable throwable7) {
            goto label_106;
        }
        try {
            throw throwable7;
        }
        catch(Throwable throwable2) {
        }
        z = z1;
        try {
        label_111:
            FTPReply fTPReply1 = this.nub.enE();
            this.enC();
            switch(fTPReply1.getCode()) {
                case 0x7D: 
                case 150: {
                    break;
                }
                default: {
                    throw new FTPException(fTPReply1);
                }
            }
            FTPReply fTPReply2 = this.nub.enE();
            if(!z && fTPReply2.getCode() != 0xE2) {
                throw new FTPException(fTPReply2);
            }
            if(this.ntZ) {
                this.nub.enE();
                this.ntZ = false;
            }
            throw throwable2;
        label_122:
            FTPReply fTPReply3 = this.nub.enE();
            this.enC();
            switch(fTPReply3.getCode()) {
                case 0x7D: 
                case 150: {
                    break;
                }
                default: {
                    throw new FTPException(fTPReply3);
                }
            }
            FTPReply fTPReply4 = this.nub.enE();
            if(!z1 && fTPReply4.getCode() != 0xE2) {
                throw new FTPException(fTPReply4);
            }
            if(this.ntZ) {
                this.nub.enE();
                this.ntZ = false;
            }
            if(fTPDataTransferListener0 != null) {
                fTPDataTransferListener0.cOj();
            }
            __monitor_exit(object0);
            return;
        label_140:
            __monitor_exit(object0);
        }
        catch(Throwable throwable0) {
            goto label_140;
        }
        throw throwable0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, OutputStream outputStream0, long v, FTPDataTransferListener fTPDataTransferListener0) throws IllegalStateException, IOException, FTPIllegalReplyException, FTPException, FTPDataTransferException, FTPAbortedException {
    }

    public void aS(long v) {
    }

    public void ae(String s, String s1) throws IllegalStateException, IOException, FTPIllegalReplyException, FTPException {
    }

    public void deleteFile(String s) throws IllegalStateException, IOException, FTPIllegalReplyException, FTPException {
    }

    public FTPConnector emX() {
    }

    public int emY() {
    }

    public int emZ() {
    }

    private void enA() {
    }

    private void enB() {
    }

    private void enC() {
        if(this.ntM != null) {
            this.ntN = System.currentTimeMillis() + this.ntL;
        }
    }

    public String ena() {
        Object object0 = this.lock;
        synchronized(object0) {
            return this.charset;
        }
    }

    public boolean enb() {
    }

    public boolean enc() {
    }

    public boolean ene() {
    }

    public FTPTextualExtensionRecognizer enf() {
    }

    public boolean eng() {
    }

    public long enh() {
    }

    public FTPCommunicationListener[] eni() {
    }

    public FTPListParser[] enj() {
    }

    public void enk() {
    }

    public void enl() {
    }

    private void enm() throws IllegalStateException, IOException, FTPIllegalReplyException, FTPException {
    }

    public void enn() throws IllegalStateException, IOException, FTPIllegalReplyException, FTPException {
    }

    public String eno() throws IllegalStateException, IOException, FTPIllegalReplyException, FTPException {
    }

    public void enp() throws IllegalStateException, IOException, FTPIllegalReplyException, FTPException {
    }

    public String[] enq() throws IllegalStateException, IOException, FTPIllegalReplyException, FTPException {
    }

    public String[] enr() throws IllegalStateException, IOException, FTPIllegalReplyException, FTPException {
    }

    public FTPFile[] ens() throws IllegalStateException, IOException, FTPIllegalReplyException, FTPException, FTPDataTransferException, FTPAbortedException, FTPListParseException {
    }

    private FTPDataTransferConnectionProvider ent() throws IOException, FTPIllegalReplyException, FTPException, FTPDataTransferException {
    }

    private FTPDataTransferConnectionProvider enu() throws IOException, FTPIllegalReplyException, FTPException, FTPDataTransferException {

        class it.sauronsoftware.ftp4j.FTPClient.1 extends FTPDataTransferServer {
            final FTPClient nud;

            it.sauronsoftware.ftp4j.FTPClient.1(FTPClient fTPClient0) {
            }

            @Override  // it.sauronsoftware.ftp4j.FTPDataTransferServer
            public Socket enD() throws FTPDataTransferException {
            }
        }

    }

    private FTPDataTransferConnectionProvider env() throws IOException, FTPIllegalReplyException, FTPException, FTPDataTransferException {

        class it.sauronsoftware.ftp4j.FTPClient.2 implements FTPDataTransferConnectionProvider {
            final FTPClient nud;
            final String nue;
            final int nuf;

            it.sauronsoftware.ftp4j.FTPClient.2(FTPClient fTPClient0, String s, int v) {
            }

            @Override  // it.sauronsoftware.ftp4j.FTPDataTransferConnectionProvider
            public void dispose() {
            }

            @Override  // it.sauronsoftware.ftp4j.FTPDataTransferConnectionProvider
            public Socket enD() throws FTPDataTransferException {
                Socket socket0;
                try {
                    String s = FTPClient.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nud).enF() ? this.nue : FTPClient.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nud);
                    socket0 = FTPClient.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nud).Illlll(s, this.nuf);
                    if(FTPClient.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nud)) {
                        return FTPClient.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.nud, socket0, s, this.nuf);
                    }
                }
                catch(IOException iOException0) {
                    throw new FTPDataTransferException("Cannot connect to the remote server", iOException0);
                }
                return socket0;
            }
        }

    }

    private String enw() {
    }

    private int[] enx() throws IOException {
        int[] arr_v = this.eny();
        return arr_v == null ? this.enz() : arr_v;
    }

    private int[] eny() {
    }

    private int[] enz() throws IOException {
    }

    public String getHost() {
        Object object0 = this.lock;
        synchronized(object0) {
            return this.host;
        }
    }

    public String getPassword() {
    }

    public int getPort() {
    }

    public SSLSocketFactory getSSLSocketFactory() {
    }

    public int getType() {
        Object object0 = this.lock;
        synchronized(object0) {
            return this.type;
        }
    }

    public String getUsername() {
    }

    public boolean isAuthenticated() {
    }

    public boolean isConnected() {
    }

    public String[] listNames() throws IllegalStateException, IOException, FTPIllegalReplyException, FTPException, FTPDataTransferException, FTPAbortedException, FTPListParseException {
    }

    public void logout() throws IllegalStateException, IOException, FTPIllegalReplyException, FTPException {
    }

    public void rename(String s, String s1) throws IllegalStateException, IOException, FTPIllegalReplyException, FTPException {
    }

    public void setSSLSocketFactory(SSLSocketFactory sSLSocketFactory0) {
    }

    public void setType(int v) throws IllegalArgumentException {
    }

    @Override
    public String toString() {
    }

    public void xg(boolean z) {
    }

    public void xh(boolean z) {
    }

    public void xi(boolean z) throws IllegalStateException, IOException, FTPIllegalReplyException, FTPException {
    }

    public void xj(boolean z) throws IOException, FTPIllegalReplyException {
        Object object0 = this.nua;
        __monitor_enter(object0);
        try {
            if((this.ntV) && !this.ntY) {
                if(z) {
                    this.nub.CY("ABOR");
                    this.enC();
                    this.ntZ = true;
                }
                goto label_7;
            }
            goto label_13;
        }
        catch(Throwable throwable0) {
            goto label_16;
        }
    label_7:
        if(this.ntW != null) {
            try {
                this.ntW.close();
                try {
                }
                catch(Throwable throwable0) {
                    goto label_16;
                }
            }
            catch(Throwable unused_ex) {
            }
        }
        if(this.ntX != null) {
            try {
                this.ntX.close();
            }
            catch(Throwable unused_ex) {
            }
        }
        try {
            this.ntY = true;
        label_13:
            __monitor_exit(object0);
            return;
        label_16:
            __monitor_exit(object0);
        }
        catch(Throwable throwable0) {
            goto label_16;
        }
        throw throwable0;
    }
}

