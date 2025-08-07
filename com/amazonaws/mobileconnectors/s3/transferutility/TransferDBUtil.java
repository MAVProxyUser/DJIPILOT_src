package com.amazonaws.mobileconnectors.s3.transferutility;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.amazonaws.logging.Log;
import com.amazonaws.services.s3.model.CannedAccessControlList;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.UploadPartRequest;
import com.google.gson.Gson;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

class TransferDBUtil {
    private static final Object LOCK;
    private static final Log LOGGER;
    private static final String QUERY_PLACE_HOLDER_STRING;
    private Gson gson;
    private static TransferDBBase transferDBBase;

    static {
    }

    public TransferDBUtil(Context context0) {
    }

    public int bulkInsertTransferRecords(ContentValues[] arr_contentValues) {
    }

    public int cancelAllWithType(TransferType transferType0) {
    }

    public boolean checkWaitingForNetworkPartRequestsFromDB(int v) {
    }

    public void closeDB() {
        Object object0 = TransferDBUtil.LOCK;
        synchronized(object0) {
            if(TransferDBUtil.transferDBBase != null) {
                TransferDBUtil.transferDBBase.closeDBHelper();
            }
            return;
        }
    }

    private String createPlaceholders(int v) {
    }

    public int deleteTransferRecords(int v) {
        return TransferDBUtil.transferDBBase.delete(this.getRecordUri(v), null, null);
    }

    public ContentValues generateContentValuesForMultiPartUpload(String s, String s1, File file0, long v, int v1, String s2, long v2, int v3, ObjectMetadata objectMetadata0, CannedAccessControlList cannedAccessControlList0, TransferUtilityOptions transferUtilityOptions0) {
    }

    private ContentValues generateContentValuesForObjectMetadata(ObjectMetadata objectMetadata0) {
    }

    private ContentValues generateContentValuesForSinglePartTransfer(TransferType transferType0, String s, String s1, File file0, ObjectMetadata objectMetadata0, CannedAccessControlList cannedAccessControlList0, TransferUtilityOptions transferUtilityOptions0) {
    }

    public Uri getContentUri() {
    }

    public List getNonCompletedPartRequestsFromDB(int v, String s) {
        List list0 = new ArrayList();
        Cursor cursor0 = null;
        try {
            cursor0 = TransferDBUtil.transferDBBase.query(this.getPartUri(v), null, null, null, null);
            while(cursor0.moveToNext()) {
                TransferState transferState0 = TransferState.getState(cursor0.getString(cursor0.getColumnIndexOrThrow("state")));
                if(TransferState.PART_COMPLETED.equals(transferState0)) {
                    continue;
                }
                ((ArrayList)list0).add(new UploadPartRequest().withId(cursor0.getInt(cursor0.getColumnIndexOrThrow("_id"))).withMainUploadId(cursor0.getInt(cursor0.getColumnIndexOrThrow("main_upload_id"))).withBucketName(cursor0.getString(cursor0.getColumnIndexOrThrow("bucket_name"))).withKey(cursor0.getString(cursor0.getColumnIndexOrThrow("key"))).withUploadId(s).withFile(new File(cursor0.getString(cursor0.getColumnIndexOrThrow("file")))).withFileOffset(cursor0.getLong(cursor0.getColumnIndexOrThrow("file_offset"))).withPartNumber(cursor0.getInt(cursor0.getColumnIndexOrThrow("part_num"))).withPartSize(cursor0.getLong(cursor0.getColumnIndexOrThrow("bytes_total"))).withLastPart(1 == cursor0.getInt(cursor0.getColumnIndexOrThrow("is_last_part"))));
            }
        }
        catch(Throwable throwable0) {
            if(cursor0 != null) {
                cursor0.close();
            }
            throw throwable0;
        }
        if(cursor0 != null) {
            cursor0.close();
        }
        return list0;
    }

    public Uri getPartUri(int v) {
    }

    public Uri getRecordUri(int v) {
    }

    public Uri getStateUri(TransferState transferState0) {
    }

    TransferRecord getTransferById(int v) {
    }

    static TransferDBBase getTransferDBBase(Context context0) {
    }

    public Uri insertMultipartUploadRecord(String s, String s1, File file0, long v, int v1, String s2, long v2, int v3, TransferUtilityOptions transferUtilityOptions0) {
    }

    public Uri insertSingleTransferRecord(TransferType transferType0, String s, String s1, File file0, TransferUtilityOptions transferUtilityOptions0) {
        return this.insertSingleTransferRecord(transferType0, s, s1, file0, new ObjectMetadata(), transferUtilityOptions0);
    }

    public Uri insertSingleTransferRecord(TransferType transferType0, String s, String s1, File file0, ObjectMetadata objectMetadata0, TransferUtilityOptions transferUtilityOptions0) {
    }

    public Uri insertSingleTransferRecord(TransferType transferType0, String s, String s1, File file0, ObjectMetadata objectMetadata0, CannedAccessControlList cannedAccessControlList0, TransferUtilityOptions transferUtilityOptions0) {
    }

    public int pauseAllWithType(TransferType transferType0) {
    }

    public Cursor queryAllTransfersWithType(TransferType transferType0) {
    }

    public long queryBytesTransferredByMainUploadId(int v) {
    }

    public long queryBytesTransferredOfPartNum(int v, int v1) {
    }

    public List queryPartETagsOfUpload(int v) {
    }

    public Cursor queryTransferById(int v) {
    }

    public Cursor queryTransfersWithTypeAndState(TransferType transferType0, TransferState transferState0) {
    }

    public Cursor queryTransfersWithTypeAndStates(TransferType transferType0, TransferState[] arr_transferState) {
    }

    public int setAllRunningRecordsToPausedBeforeShutdownService() {
    }

    public int updateBytesTotalForDownload(int v, long v1) {
        ContentValues contentValues0 = new ContentValues();
        contentValues0.put("bytes_total", Long.valueOf(v1));
        return TransferDBUtil.transferDBBase.update(this.getRecordUri(v), contentValues0, null, null);
    }

    public int updateBytesTransferred(int v, long v1) {
    }

    public int updateETag(int v, String s) {
    }

    public int updateMultipartId(int v, String s) {
    }

    public int updateNetworkConnected() {
    }

    public int updateNetworkDisconnected() {
    }

    public int updateState(int v, TransferState transferState0) {
    }

    public int updateStateAndNotifyUpdate(int v, TransferState transferState0) {
    }

    public int updateTransferRecord(TransferRecord transferRecord0) {
    }
}

