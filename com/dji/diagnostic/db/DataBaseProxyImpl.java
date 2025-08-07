package com.dji.diagnostic.db;

import android.content.Context;
import com.dji.diagnostic.db.dao.DaoMaster.DevOpenHelper;
import com.dji.diagnostic.db.dao.DaoMaster;
import com.dji.diagnostic.db.dao.DaoSession;
import com.dji.diagnostic.db.dao.TableFaqEntityDao;
import com.dji.diagnostic.db.dao.TableHmsEntityDao;
import com.dji.diagnostic.db.dao.TableLogRecordEntityDao.Properties;
import com.dji.diagnostic.db.dao.TableLogRecordEntityDao;
import com.dji.diagnostic.db.dao.TableModuleEntityDao;
import com.dji.diagnostic.db.dao.TableTypeEntityDao;
import com.dji.diagnostic.db.dao.TableVersionEntityDao;
import com.dji.diagnostic.db.entity.TableFaqEntity;
import com.dji.diagnostic.db.entity.TableLogRecordEntity;
import com.dji.diagnostic.db.model.TableFaqModel;
import com.dji.diagnostic.db.model.TableHmsModel;
import com.dji.diagnostic.db.model.TableModuleModel;
import com.dji.diagnostic.db.model.TableVersionModel;
import com.dji.diagnostic.db.util.DBOpenHelper;
import com.dji.diagnostic.db.util.DBTransformUtil;
import com.dji.diagnostic.faq.model.ModuleModel;
import com.dji.diagnostic.log.manager.model.LogRecord;
import com.dji.diagnostic.log.manager.model.UploadStatus;
import dji.log.DJILog;
import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.io.reactivex.SingleEmitter;
import dji.thirdparty.io.reactivex.SingleOnSubscribe;
import dji.thirdparty.io.reactivex.functions.Consumer;
import dji.thirdparty.io.reactivex.schedulers.Schedulers;
import java.util.List;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.query.QueryBuilder;
import org.greenrobot.greendao.query.WhereCondition;

public class DataBaseProxyImpl implements DataBaseProxy {
    private static String TAG;
    private static final String bVX;
    private static final String bVY;
    private TableVersionEntityDao bVZ;
    private TableTypeEntityDao bWa;
    private TableModuleEntityDao bWb;
    private TableHmsEntityDao bWc;
    private TableFaqEntityDao bWd;
    private TableLogRecordEntityDao bWe;
    private volatile boolean bWf;
    private int bWg;

    static {
        DataBaseProxyImpl.TAG = DataBaseProxyImpl.class.getName();
    }

    private void Illll(Context context0) {
        Single.create(new SingleOnSubscribe(context0) {
            final DataBaseProxyImpl bWh;
            final Context val$context;

            @Override  // dji.thirdparty.io.reactivex.SingleOnSubscribe
            public void subscribe(SingleEmitter singleEmitter0) throws Exception {
            }
        }).onErrorReturn(-..Lambda.DataBaseProxyImpl.YoR0wIDIyN2R648jd7yoNm6K9sU.INSTANCE).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new Consumer(context0) {
            final DataBaseProxyImpl bWh;
            final Context val$context;

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
                DJILog.e(DataBaseProxyImpl.access$000(), "init database " + (boolean0.booleanValue() ? "success" : "failed"), new Object[0]);
                DataBaseProxyImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bWh, boolean0.booleanValue());
                if(!DataBaseProxyImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bWh)) {
                    return;
                }
                DaoSession daoSession0 = new DaoMaster(new DBOpenHelper(this.val$context.getApplicationContext(), "FAQ_DB.db").getWritableDatabase()).Nq();
                DataBaseProxyImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bWh, daoSession0.Nw());
                DataBaseProxyImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bWh, daoSession0.Nv());
                DataBaseProxyImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bWh, daoSession0.Nu());
                DataBaseProxyImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bWh, daoSession0.Ns());
                DataBaseProxyImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bWh, daoSession0.Nr());
                TableLogRecordEntityDao tableLogRecordEntityDao0 = new DaoMaster(new DevOpenHelper(this.val$context.getApplicationContext(), "LOG_RECORD_DB.db").getWritableDatabase()).Nq().Nt();
                DataBaseProxyImpl.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.bWh, tableLogRecordEntityDao0);
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        });
    }

    @Override  // com.dji.diagnostic.db.DataBaseProxy
    public void Illlll(Context context0) {
        this.Illll(context0);
    }

    @Override  // com.dji.diagnostic.db.DataBaseProxy
    public void Illlllllllllllllll(String s, String s1) {
    }

    @Override  // com.dji.diagnostic.db.DataBaseProxy
    public List M(boolean z) {
    }

    @Override  // com.dji.diagnostic.db.DataBaseProxy
    public void Nm() {
    }

    @Override  // com.dji.diagnostic.db.DataBaseProxy
    public TableVersionModel Nn() {
    }

    @Override  // com.dji.diagnostic.db.DataBaseProxy
    public List No() {
    }

    @Override  // com.dji.diagnostic.db.DataBaseProxy
    public List Np() {
    }

    private static Boolean Wwwwwwwwwwwwwwwwwwwwwwwwww(Throwable throwable0) throws Exception {
    }

    static TableFaqEntityDao Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataBaseProxyImpl dataBaseProxyImpl0, TableFaqEntityDao tableFaqEntityDao0) {
    }

    static TableHmsEntityDao Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataBaseProxyImpl dataBaseProxyImpl0, TableHmsEntityDao tableHmsEntityDao0) {
    }

    static TableLogRecordEntityDao Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataBaseProxyImpl dataBaseProxyImpl0, TableLogRecordEntityDao tableLogRecordEntityDao0) {
        dataBaseProxyImpl0.bWe = tableLogRecordEntityDao0;
        return tableLogRecordEntityDao0;
    }

    static TableModuleEntityDao Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataBaseProxyImpl dataBaseProxyImpl0, TableModuleEntityDao tableModuleEntityDao0) {
    }

    static TableTypeEntityDao Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataBaseProxyImpl dataBaseProxyImpl0, TableTypeEntityDao tableTypeEntityDao0) {
    }

    static TableVersionEntityDao Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataBaseProxyImpl dataBaseProxyImpl0, TableVersionEntityDao tableVersionEntityDao0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataBaseProxyImpl dataBaseProxyImpl0) {
        return dataBaseProxyImpl0.bWf;
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataBaseProxyImpl dataBaseProxyImpl0, boolean z) {
    }

    @Override  // com.dji.diagnostic.db.DataBaseProxy
    public TableModuleModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ModuleModel moduleModel0) {
    }

    @Override  // com.dji.diagnostic.db.DataBaseProxy
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogRecord logRecord0) {
    }

    @Override  // com.dji.diagnostic.db.DataBaseProxy
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, UploadStatus uploadStatus0) {
        if(!this.bWf) {
            return;
        }
        List list0 = this.bWe.queryBuilder().where(Properties.bWI.eq(s), new WhereCondition[0]).list();
        if(list0 != null && !list0.isEmpty()) {
            TableLogRecordEntity tableLogRecordEntity0 = (TableLogRecordEntity)list0.get(0);
            tableLogRecordEntity0.setStatus(uploadStatus0.getStatus());
            this.bWe.update(tableLogRecordEntity0);
        }
    }

    static String access$000() {
    }

    @Override  // com.dji.diagnostic.db.DataBaseProxy
    public void bA(String s) {
    }

    @Override  // com.dji.diagnostic.db.DataBaseProxy
    public List bx(String s) {
    }

    @Override  // com.dji.diagnostic.db.DataBaseProxy
    public TableHmsModel by(String s) {
    }

    @Override  // com.dji.diagnostic.db.DataBaseProxy
    public TableFaqModel bz(String s) {
        if(!this.bWf) {
            return null;
        }
        List list0 = this.bWd.queryBuilder().where(com.dji.diagnostic.db.dao.TableFaqEntityDao.Properties.bWx.eq(s), new WhereCondition[0]).list();
        return list0 == null || (list0.isEmpty()) ? null : ((TableFaqEntity)list0.get(0)).NE();
    }

    @Override  // com.dji.diagnostic.db.DataBaseProxy
    public List fd(int v) {
        this.bWg = v;
        if(!this.bWf) {
            return null;
        }
        QueryBuilder queryBuilder0 = this.bWb.queryBuilder();
        queryBuilder0.where(com.dji.diagnostic.db.dao.TableModuleEntityDao.Properties.bWv.eq(Integer.valueOf(this.bWg)), new WhereCondition[0]).orderDesc(new Property[]{com.dji.diagnostic.db.dao.TableModuleEntityDao.Properties.bWy});
        return DBTransformUtil.Kkkkkkkkkkkkkkkkkkkkkk(queryBuilder0.list());
    }

    public static Boolean lambda$YoR0wIDIyN2R648jd7yoNm6K9sU(Throwable throwable0) {
        return DataBaseProxyImpl.Wwwwwwwwwwwwwwwwwwwwwwwwww(throwable0);
    }
}

