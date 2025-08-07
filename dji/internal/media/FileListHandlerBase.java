package dji.internal.media;

import android.text.TextUtils;
import dji.common.camera.SettingsDefinitions.StorageLocation;
import dji.common.error.DJIAccessoryAggregationError;
import dji.common.error.DJICameraError;
import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.common.util.CommonCallbacks.CompletionCallbackWithTwoParam;
import dji.internal.callback.CallbackThreadMgr;
import dji.internal.fsm.MediaManagerBaseState;
import dji.internal.fsm.MediaManagerStateMachine.Callback;
import dji.internal.fsm.MediaManagerStateMachine;
import dji.logic.album.manager.DJIAlbumInterface.DJIAlbumPullListener;
import dji.logic.album.manager.DJIAlbumManager;
import dji.logic.album.model.DJIAlbumDirInfo;
import dji.logic.album.model.DJIAlbumPullErrorType;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCameraDeleteFile;
import dji.midware.data.model.P3.DataCameraSetStorageInfo.Storage;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdk.media.MediaFile;
import dji.sdk.media.MediaManager.FileListState;
import dji.sdk.media.MediaManager.FileListStateListener;
import dji.sdk.media.order.MediaRequest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public abstract class FileListHandlerBase {
    private final String TAG;
    protected int cameraIndex;
    protected DJIAlbumManager jBA;
    protected final ReentrantReadWriteLock jBB;
    private final Callback jBC;
    protected List jBD;
    protected List jBE;
    protected List jBF;
    protected List jBG;
    private List jBH;
    private static final String jBI;
    private final MediaManagerStateMachine jBy;
    private FileListState jBz;
    protected StorageLocation storageLocation;

    private MediaFile GY(int v) {
    }

    public boolean Kkkkkkkkkkkkkkkkkkkkkkkkk(boolean z, boolean z1) {
        boolean z2;
        if(z) {
            this.jBB.writeLock().lock();
        }
        try {
            z2 = this.jBz != FileListState.RESET && this.jBz != FileListState.UNKNOWN || (z1);
            if(z2) {
                if(this.jBD != null && !this.jBD.isEmpty()) {
                    for(Object object0: this.jBD) {
                        ((MediaFile)object0).setValid(false);
                    }
                    this.jBD.clear();
                }
                this.jBy.sendMessage(MediaManagerStateMachine.MSG_REVERT_TO_RESET);
            }
        }
        catch(Throwable throwable0) {
            if(z) {
                this.jBB.writeLock().unlock();
            }
            throw throwable0;
        }
        if(z) {
            this.jBB.writeLock().unlock();
        }
        return z2;
    }

    protected abstract void Wwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback arg1);

    protected abstract void Wwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback arg1);

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    static MediaManagerStateMachine Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileListHandlerBase fileListHandlerBase0) {
        return fileListHandlerBase0.jBy;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, CompletionCallbackWithTwoParam commonCallbacks$CompletionCallbackWithTwoParam0) {
    }

    protected Storage Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StorageLocation settingsDefinitions$StorageLocation0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileListHandlerBase fileListHandlerBase0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, CompletionCallbackWithTwoParam commonCallbacks$CompletionCallbackWithTwoParam0) {
    }

    private DJIDataCallBack Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1, FileListState mediaManager$FileListState0, CompletionCallbackWithTwoParam commonCallbacks$CompletionCallbackWithTwoParam0) {

        class dji.internal.media.FileListHandlerBase.6 implements DJIDataCallBack {
            final FileListHandlerBase jBJ;
            final FileListState jBM;
            final List jBN;
            final List jBO;
            final CompletionCallbackWithTwoParam jpQ;

            dji.internal.media.FileListHandlerBase.6(FileListHandlerBase fileListHandlerBase0, List list0, List list1, FileListState mediaManager$FileListState0, CompletionCallbackWithTwoParam commonCallbacks$CompletionCallbackWithTwoParam0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileListHandlerBase fileListHandlerBase0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileListHandlerBase fileListHandlerBase0, List list0, List list1, FileListState mediaManager$FileListState0, CompletionCallbackWithTwoParam commonCallbacks$CompletionCallbackWithTwoParam0, Ccode ccode0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, FileListState mediaManager$FileListState0, CompletionCallbackWithTwoParam commonCallbacks$CompletionCallbackWithTwoParam0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1, FileListState mediaManager$FileListState0, CompletionCallbackWithTwoParam commonCallbacks$CompletionCallbackWithTwoParam0, Ccode ccode0) {
        ArrayList arrayList0 = ccode0 == null ? null : DataCameraDeleteFile.getInstance().getFailIndexes();
        this.jBB.writeLock().lock();
        if(arrayList0 != null) {
            try {
                Iterator iterator0 = list0.iterator();
                Iterator iterator1 = arrayList0.iterator();
            label_5:
                while(iterator1.hasNext()) {
                    Object object0 = iterator1.next();
                    int v = (int)(((Integer)object0));
                    while(true) {
                    label_8:
                        if(!iterator0.hasNext()) {
                            continue label_5;
                        }
                        Object object1 = iterator0.next();
                        Integer integer0 = (Integer)object1;
                        if(((int)integer0) != v) {
                            goto label_8;
                        }
                        iterator0.remove();
                        this.jBG.add(integer0);
                    }
                }
            label_15:
                this.fM(list0);
                goto label_20;
            }
            catch(Throwable throwable0) {
                this.jBB.writeLock().unlock();
                throw throwable0;
            }
        }
        goto label_15;
    label_20:
        this.jBB.writeLock().unlock();
        if(list1.size() > 0) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list1, mediaManager$FileListState0, commonCallbacks$CompletionCallbackWithTwoParam0);
            return;
        }
        if(mediaManager$FileListState0 == FileListState.INCOMPLETE) {
            this.jBy.sendMessage(MediaManagerStateMachine.MSG_UPDATE_TO_INCOMPLETE);
        }
        if(mediaManager$FileListState0 == FileListState.UP_TO_DATE) {
            this.jBy.sendMessage(MediaManagerStateMachine.MSG_UPDATE_TO_UP_TO_DATE);
        }
        if(this.jBG.size() == 0) {
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWithTwoParam0, this.jBG, null);
            return;
        }
        if(ccode0 != null) {
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWithTwoParam0, DJICameraError.getDJIError(ccode0));
            return;
        }
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWithTwoParam0, this.jBG, DJICameraError.COULD_NOT_DELETE_ALL_FILES);
    }

    protected DJIAlbumPullListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.media.FileListHandlerBase.2 implements DJIAlbumPullListener {
            final FileListHandlerBase jBJ;
            final boolean jBK;
            final CompletionCallback val$callback;

            dji.internal.media.FileListHandlerBase.2(FileListHandlerBase fileListHandlerBase0, boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1, long v2) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumDirInfo dJIAlbumDirInfo0) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAlbumPullErrorType dJIAlbumPullErrorType0) {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void onStart() {
            }

            @Override  // dji.logic.album.manager.DJIAlbumInterface$DJIAlbumPullListener
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileListStateListener mediaManager$FileListStateListener0) {
        if(this.jBH != null && (this.jBH.contains(mediaManager$FileListStateListener0))) {
            this.jBH.remove(mediaManager$FileListStateListener0);
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, CompletionCallbackWithTwoParam commonCallbacks$CompletionCallbackWithTwoParam0) {
    }

    private DJIDataCallBack Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileListState mediaManager$FileListState0, int v, String s, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.media.FileListHandlerBase.3 implements DJIDataCallBack {
            final FileListHandlerBase jBJ;
            final String jBL;
            final FileListState jBM;
            final CompletionCallback val$callback;
            final int val$index;

            dji.internal.media.FileListHandlerBase.3(FileListHandlerBase fileListHandlerBase0, int v, String s, CompletionCallback commonCallbacks$CompletionCallback0, FileListState mediaManager$FileListState0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                FileListHandlerBase.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jBJ).sendMessage(MediaManagerStateMachine.MSG_RENAMING_FILE_FAILED);
                DJIError dJIError0 = DJIError.getDJIError(ccode0);
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private DJIDataCallBack Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1, CompletionCallbackWithTwoParam commonCallbacks$CompletionCallbackWithTwoParam0) {
        return new DJIDataCallBack(list0, list1, commonCallbacks$CompletionCallbackWithTwoParam0) {
            final FileListHandlerBase jBJ;
            final List jBN;
            final List jBO;
            final CompletionCallbackWithTwoParam jpQ;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        };
    }

    private DJIDataCallBack Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1, FileListState mediaManager$FileListState0, CompletionCallbackWithTwoParam commonCallbacks$CompletionCallbackWithTwoParam0) {

        class dji.internal.media.FileListHandlerBase.4 implements DJIDataCallBack {
            final FileListHandlerBase jBJ;
            final FileListState jBM;
            final List jBN;
            final List jBO;
            final CompletionCallbackWithTwoParam jpQ;

            dji.internal.media.FileListHandlerBase.4(FileListHandlerBase fileListHandlerBase0, List list0, List list1, FileListState mediaManager$FileListState0, CompletionCallbackWithTwoParam commonCallbacks$CompletionCallbackWithTwoParam0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                FileListHandlerBase.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jBJ, this.jBN, this.jBO, this.jBM, this.jpQ, null);
            }
        }

    }

    static MediaFile Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileListHandlerBase fileListHandlerBase0, int v) {
        return fileListHandlerBase0.GY(v);
    }

    private FileListState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaManagerBaseState mediaManagerBaseState0) {
    }

    static FileListState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileListHandlerBase fileListHandlerBase0) {
        return fileListHandlerBase0.jBz;
    }

    static FileListState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileListHandlerBase fileListHandlerBase0, MediaManagerBaseState mediaManagerBaseState0) {
    }

    static FileListState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileListHandlerBase fileListHandlerBase0, FileListState mediaManager$FileListState0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileListHandlerBase fileListHandlerBase0, List list0, List list1, CompletionCallbackWithTwoParam commonCallbacks$CompletionCallbackWithTwoParam0, Ccode ccode0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileListHandlerBase fileListHandlerBase0, List list0, List list1, FileListState mediaManager$FileListState0, CompletionCallbackWithTwoParam commonCallbacks$CompletionCallbackWithTwoParam0, Ccode ccode0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, FileListState mediaManager$FileListState0, CompletionCallbackWithTwoParam commonCallbacks$CompletionCallbackWithTwoParam0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1, CompletionCallbackWithTwoParam commonCallbacks$CompletionCallbackWithTwoParam0, Ccode ccode0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1, FileListState mediaManager$FileListState0, CompletionCallbackWithTwoParam commonCallbacks$CompletionCallbackWithTwoParam0, Ccode ccode0) {
    }

    protected abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, CompletionCallback arg2);

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, String s, CompletionCallback commonCallbacks$CompletionCallback0) {
        if(TextUtils.isEmpty(s)) {
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJIError.COMMON_PARAM_INVALID);
            return;
        }
        if(this.jBz != FileListState.DELETING && this.jBz != FileListState.SYNCING && this.jBz != FileListState.RENAMING) {
            if(this.jBz == FileListState.RESET) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJICameraError.MEDIA_FILE_RESET);
                return;
            }
            this.jBB.readLock().lock();
            try {
                MediaFile mediaFile0 = this.GY(v);
            }
            catch(Throwable throwable0) {
                this.jBB.readLock().unlock();
                throw throwable0;
            }
            this.jBB.readLock().unlock();
            if(mediaFile0 == null) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJIAccessoryAggregationError.FILE_NOT_EXIST_ERROR);
                return;
            }
            FileListState mediaManager$FileListState0 = this.jBz;
            this.jBy.sendMessage(MediaManagerStateMachine.MSG_RENAMING_FILE);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, s, this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mediaManager$FileListState0, v, s, commonCallbacks$CompletionCallback0));
            return;
        }
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJIError.COMMON_SYSTEM_BUSY);
    }

    protected abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, String arg2, DJIDataCallBack arg3);

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileListStateListener mediaManager$FileListStateListener0) {
    }

    protected abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MediaRequest arg1, CompletionCallbackWith arg2);

    protected abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arg1, DJIDataCallBack arg2);

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, CompletionCallbackWithTwoParam commonCallbacks$CompletionCallbackWithTwoParam0) {
    }

    protected abstract void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean arg1, DJIAlbumDirInfo arg2);

    public List dbA() {
    }

    public FileListState dbB() {
    }

    public boolean dbC() {
    }

    public void dbD() {
    }

    protected boolean dbE() {
    }

    protected int dbF() {
    }

    private void dbG() {

        class dji.internal.media.FileListHandlerBase.7 implements Runnable {
            final FileListHandlerBase jBJ;
            final FileListStateListener jBP;

            dji.internal.media.FileListHandlerBase.7(FileListStateListener mediaManager$FileListStateListener0) {
                FileListHandlerBase.this = fileListHandlerBase0;
                this.jBP = mediaManager$FileListStateListener0;
                super();
            }

            @Override
            public void run() {
                FileListState mediaManager$FileListState0 = FileListHandlerBase.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileListHandlerBase.this);
                this.jBP.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mediaManager$FileListState0);
            }
        }

    }

    public void destroy() {
    }

    private void fL(List list0) {
    }

    private void fM(List list0) {
    }

    class dji.internal.media.FileListHandlerBase.8 {
        static final int[] jBQ;

        static {
        }
    }

}

