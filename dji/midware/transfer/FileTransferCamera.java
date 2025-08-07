package dji.midware.transfer;

import dji.logic.album.model.DJIAlbumFileInfo;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.transfer.base.FileTransferBase;
import dji.midware.transfer.base.FileTransferListener;
import dji.midware.transfer.base.ITransferFileObject.CommonTransferFileType;
import java.io.File;

public class FileTransferCamera extends FileTransferBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class ParameterType extends Enum {
        public static final enum ParameterType lka;
        public static final enum ParameterType lkb;
        public static final enum ParameterType lkc;
        private static final ParameterType[] lkd;
        final int mValue;

        static {
        }

        private ParameterType(String s, int v, int v1) {
        }

        int value() {
        }

        public static ParameterType valueOf(String s) {
        }

        public static ParameterType[] values() {
        }
    }

    private static volatile FileTransferCamera ljZ;

    private FileTransferCamera() {
        super(DeviceType.CAMERA);
    }

    private byte[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumFileInfo dJIAlbumFileInfo0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, CommonTransferFileType iTransferFileObject$CommonTransferFileType0, DJIAlbumFileInfo dJIAlbumFileInfo0, FileTransferListener fileTransferListener0) {
    }

    @Override  // dji.midware.transfer.base.FileTransferBase
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(File file0, CommonTransferFileType iTransferFileObject$CommonTransferFileType0, byte[] arr_b, FileTransferListener fileTransferListener0) {
    }

    @Override  // dji.midware.transfer.base.FileTransferBase
    public void dHh() {
        this.dHm();
    }

    public static FileTransferCamera getInstance() {
    }
}

