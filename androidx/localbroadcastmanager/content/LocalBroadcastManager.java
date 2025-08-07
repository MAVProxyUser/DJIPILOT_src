package androidx.localbroadcastmanager.content;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

public final class LocalBroadcastManager {
    static final class BroadcastRecord {
        final ArrayList asT;
        final Intent intent;

        BroadcastRecord(Intent intent0, ArrayList arrayList0) {
        }
    }

    static final class ReceiverRecord {
        boolean asU;
        boolean asV;
        final IntentFilter filter;
        final BroadcastReceiver receiver;

        ReceiverRecord(IntentFilter intentFilter0, BroadcastReceiver broadcastReceiver0) {
            this.filter = intentFilter0;
            this.receiver = broadcastReceiver0;
        }

        @Override
        public String toString() {
        }
    }

    private static final boolean DEBUG;
    private static final String TAG;
    private final HashMap asN;
    private final HashMap asO;
    private final ArrayList asP;
    static final int asQ;
    private static LocalBroadcastManager asR;
    private final Context mAppContext;
    private final Handler mHandler;
    private static final Object mLock;

    static {
    }

    private LocalBroadcastManager(Context context0) {
        this.asN = new HashMap();
        this.asO = new HashMap();
        this.asP = new ArrayList();
        this.mAppContext = context0;
        this.mHandler = new Handler(context0.getMainLooper()) {
            final LocalBroadcastManager asS;

            @Override  // android.os.Handler
            public void handleMessage(Message message0) {
                if(message0.what != 1) {
                    super.handleMessage(message0);
                    return;
                }
                this.asS.lj();
            }
        };
    }

    public void Wwwwwwwwwwwwwwwwwwwwww(Intent intent0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwww(Intent intent0) {
        String s6;
        ArrayList arrayList3;
        String s5;
        String s4;
        ArrayList arrayList2;
        int v2;
        HashMap hashMap0 = this.asN;
        synchronized(hashMap0) {
            String s = intent0.getAction();
            String s1 = intent0.resolveTypeIfNeeded(this.mAppContext.getContentResolver());
            Uri uri0 = intent0.getData();
            String s2 = intent0.getScheme();
            Set set0 = intent0.getCategories();
            int v = (intent0.getFlags() & 8) == 0 ? 0 : 1;
            if(v != 0) {
                Log.v("LocalBroadcastManager", "Resolving type " + s1 + " scheme " + s2 + " of intent " + intent0);
            }
            String s3 = intent0.getAction();
            ArrayList arrayList0 = (ArrayList)this.asO.get(s3);
            if(arrayList0 != null) {
                if(v != 0) {
                    Log.v("LocalBroadcastManager", "Action list: " + arrayList0);
                }
                ArrayList arrayList1 = null;
                int v1 = 0;
                while(v1 < arrayList0.size()) {
                    ReceiverRecord localBroadcastManager$ReceiverRecord0 = (ReceiverRecord)arrayList0.get(v1);
                    if(v != 0) {
                        Log.v("LocalBroadcastManager", "Matching against filter " + localBroadcastManager$ReceiverRecord0.filter);
                    }
                    if(localBroadcastManager$ReceiverRecord0.asU) {
                        if(v != 0) {
                            Log.v("LocalBroadcastManager", "  Filter\'s target already added");
                        }
                        v2 = v1;
                        arrayList2 = arrayList0;
                        s4 = s;
                        s5 = s1;
                        arrayList3 = arrayList1;
                        goto label_56;
                    }
                    else {
                        s4 = s;
                        arrayList3 = arrayList1;
                        v2 = v1;
                        arrayList2 = arrayList0;
                        s5 = s1;
                        int v3 = localBroadcastManager$ReceiverRecord0.filter.match(s, s1, s2, uri0, set0, "LocalBroadcastManager");
                        if(v3 >= 0) {
                            if(v != 0) {
                                Log.v("LocalBroadcastManager", "  Filter matched!  match=0x" + Integer.toHexString(v3));
                            }
                            arrayList1 = arrayList3 == null ? new ArrayList() : arrayList3;
                            arrayList1.add(localBroadcastManager$ReceiverRecord0);
                            localBroadcastManager$ReceiverRecord0.asU = true;
                            goto label_57;
                        }
                        if(v != 0) {
                            switch(v3) {
                                case -4: {
                                    s6 = "category";
                                    break;
                                }
                                case -3: {
                                    s6 = "action";
                                    break;
                                }
                                case -2: {
                                    s6 = "data";
                                    break;
                                }
                                case -1: {
                                    s6 = "type";
                                    break;
                                }
                                default: {
                                    s6 = "unknown reason";
                                }
                            }
                            Log.v("LocalBroadcastManager", "  Filter did not match: " + s6);
                        }
                    label_56:
                        arrayList1 = arrayList3;
                    }
                label_57:
                    v1 = v2 + 1;
                    s = s4;
                    arrayList0 = arrayList2;
                    s1 = s5;
                }
                if(arrayList1 == null) {
                    return false;
                }
                for(int v4 = 0; v4 < arrayList1.size(); ++v4) {
                    ((ReceiverRecord)arrayList1.get(v4)).asU = false;
                }
                BroadcastRecord localBroadcastManager$BroadcastRecord0 = new BroadcastRecord(intent0, arrayList1);
                this.asP.add(localBroadcastManager$BroadcastRecord0);
                if(!this.mHandler.hasMessages(1)) {
                    this.mHandler.sendEmptyMessage(1);
                }
                return true;
            }
            return false;
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BroadcastReceiver broadcastReceiver0, IntentFilter intentFilter0) {
    }

    public static LocalBroadcastManager getInstance(Context context0) {
    }

    void lj() {
        BroadcastRecord[] arr_localBroadcastManager$BroadcastRecord;
    label_0:
        HashMap hashMap0 = this.asN;
        synchronized(hashMap0) {
            int v = this.asP.size();
            if(v <= 0) {
                return;
            }
            arr_localBroadcastManager$BroadcastRecord = new BroadcastRecord[v];
            this.asP.toArray(arr_localBroadcastManager$BroadcastRecord);
            this.asP.clear();
        }
        int v1 = 0;
        while(true) {
            if(v1 >= arr_localBroadcastManager$BroadcastRecord.length) {
                goto label_0;
            }
            BroadcastRecord localBroadcastManager$BroadcastRecord0 = arr_localBroadcastManager$BroadcastRecord[v1];
            int v2 = localBroadcastManager$BroadcastRecord0.asT.size();
            for(int v3 = 0; v3 < v2; ++v3) {
                ReceiverRecord localBroadcastManager$ReceiverRecord0 = (ReceiverRecord)localBroadcastManager$BroadcastRecord0.asT.get(v3);
                if(!localBroadcastManager$ReceiverRecord0.asV) {
                    localBroadcastManager$ReceiverRecord0.receiver.onReceive(this.mAppContext, localBroadcastManager$BroadcastRecord0.intent);
                }
            }
            ++v1;
        }
    }

    public void unregisterReceiver(BroadcastReceiver broadcastReceiver0) {
    }
}

