package dji.midware.transfer;

import android.util.SparseLongArray;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.transfer.base.FileTransferBase;
import dji.midware.transfer.base.FileTransferListener;
import dji.midware.transfer.base.FileTransferStrategies;
import dji.midware.transfer.base.FileTransferTask;
import dji.midware.transfer.base.ITransferFileObject.CommonTransferFileType;
import java.io.File;
import java.util.List;

public class FileTransferFirmware extends FileTransferBase {
    private int iXU;
    private int lke;
    private volatile int lkf;
    private long lkg;
    private long lkh;
    private long lki;
    private long lkj;
    private List lkk;
    private final SparseLongArray lkl;
    private FileTransferStrategies lkm;
    private FirmTransferListener lkn;
    private byte[] lko;
    private FileTransferListener lkp;
    private long startTime;
    private long totalLength;

    public FileTransferFirmware(DeviceType deviceType0, int v) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwww(FileTransferFirmware fileTransferFirmware0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwww(FileTransferFirmware fileTransferFirmware0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwww(FileTransferFirmware fileTransferFirmware0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwww(FileTransferFirmware fileTransferFirmware0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferFirmware fileTransferFirmware0) {
    }

    static FirmTransferListener Wwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferFirmware fileTransferFirmware0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferFirmware fileTransferFirmware0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferFirmware fileTransferFirmware0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferFirmware fileTransferFirmware0, long v) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferFirmware fileTransferFirmware0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferFirmware fileTransferFirmware0, long v) {
    }

    static SparseLongArray Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferFirmware fileTransferFirmware0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferFirmware fileTransferFirmware0, long v) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferFirmware fileTransferFirmware0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferFirmware fileTransferFirmware0, int v) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferFirmware fileTransferFirmware0, int v, int v1) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferFirmware fileTransferFirmware0, long v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, FileTransferListener fileTransferListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferStrategies fileTransferStrategies0) {
    }

    @Override  // dji.midware.transfer.base.FileTransferBase
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, CommonTransferFileType iTransferFileObject$CommonTransferFileType0, byte[] arr_b, FileTransferListener fileTransferListener0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, FirmTransferListener firmTransferListener0) {
    }

    public void bDa() {
    }

    @Override  // dji.midware.transfer.base.FileTransferBase
    public void dHh() {
    }

    public long dHi() {
    }

    public int dHj() {
        return this.iXU;
    }

    private boolean dHk() {
    }

    private int dd(int v, int v1) {
    }

    class dji.midware.transfer.FileTransferFirmware.1 implements FileTransferListener {
        final FileTransferFirmware lkq;

        dji.midware.transfer.FileTransferFirmware.1() {
            FileTransferFirmware.this = fileTransferFirmware0;
            super();
        }

        @Override  // dji.midware.transfer.base.FileTransferListener
        public void Uuuuuuuuu(int v, int v1) {
            if(FileTransferFirmware.this.lkf >= 0 && FileTransferFirmware.this.lkf < FileTransferFirmware.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferFirmware.this).size()) {
                int v2 = FileTransferFirmware.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferFirmware.this, v, v1);
                if(v2 > FileTransferFirmware.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferFirmware.this)) {
                    FileTransferFirmware.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferFirmware.this, v2);
                    if(FileTransferFirmware.this.dHk()) {
                        FileTransferFirmware.Wwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferFirmware.this).onUploadProgress(FileTransferFirmware.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferFirmware.this));
                    }
                }
                return;
            }
            new IndexOutOfBoundsException(FileTransferFirmware.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferFirmware.this) + " IndexOutOfBoundsException:firmwareIndex " + FileTransferFirmware.this.lkf + ",size " + FileTransferFirmware.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferFirmware.this));
        }

        @Override  // dji.midware.transfer.base.FileTransferListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferTask fileTransferTask0) {
        }

        @Override  // dji.midware.transfer.base.FileTransferListener
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferTask fileTransferTask0, String s, Ccode ccode0) {
        }

        @Override  // dji.midware.transfer.base.FileTransferListener
        public void do(float f) {
        }

        @Override  // dji.midware.transfer.base.FileTransferListener
        public void onStart() {
            FileTransferFirmware.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileTransferFirmware.this);
        }
    }

}

