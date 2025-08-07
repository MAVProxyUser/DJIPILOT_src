package com.dji.industry.pilot.data.repository.impl;

import com.dji.industry.pandora.utils.CollectionUtil;
import com.dji.industry.pilot.data.cache.converter.MissionType;
import com.dji.industry.pilot.data.cache.dao.DroneInfoEntityDao;
import com.dji.industry.pilot.data.cache.dao.EdgePointEntityDao;
import com.dji.industry.pilot.data.cache.dao.MappingCameraEntityDao;
import com.dji.industry.pilot.data.cache.dao.MappingMissionEntityDao;
import com.dji.industry.pilot.data.cache.dao.MappingWaylineEntityDao;
import com.dji.industry.pilot.data.cache.dao.MissionExecutionRecordEntityDao;
import com.dji.industry.pilot.data.cache.dao.MissionInfoEntityDao;
import com.dji.industry.pilot.data.cache.dao.StripCameraEntityDao;
import com.dji.industry.pilot.data.cache.dao.StripEdgePointEntityDao;
import com.dji.industry.pilot.data.cache.dao.StripMissionEntityDao;
import com.dji.industry.pilot.data.cache.dao.StripWaylineEntityDao;
import com.dji.industry.pilot.data.cache.dao.WaylineEntityDao;
import com.dji.industry.pilot.data.cache.dao.WaypointActionEntityDao;
import com.dji.industry.pilot.data.cache.dao.WaypointEntityDao;
import com.dji.industry.pilot.data.cache.dao.WaypointMissionEntityDao.Properties;
import com.dji.industry.pilot.data.cache.dao.WaypointMissionEntityDao;
import com.dji.industry.pilot.data.cache.po.MissionExecutionRecordEntity;
import com.dji.industry.pilot.data.cache.po.MissionInfoEntity;
import com.dji.industry.pilot.data.cache.po.WaypointActionEntity;
import com.dji.industry.pilot.data.cache.po.WaypointEntity;
import com.dji.industry.pilot.data.cache.po.WaypointMissionEntity;
import com.dji.industry.pilot.data.cache.po.missionflight.EdgePointEntity;
import com.dji.industry.pilot.data.cache.po.missionflight.MappingCameraEntity;
import com.dji.industry.pilot.data.cache.po.missionflight.MappingMissionEntity;
import com.dji.industry.pilot.data.cache.po.missionflight.StripEdgePointEntity;
import com.dji.industry.pilot.data.model.DroneInfoModel;
import com.dji.industry.pilot.data.model.MissionExecutionRecordModel;
import com.dji.industry.pilot.data.model.MissionInfoModel;
import com.dji.industry.pilot.data.model.WaylineModel;
import com.dji.industry.pilot.data.model.WaypointActionModel;
import com.dji.industry.pilot.data.model.WaypointMissionModel;
import com.dji.industry.pilot.data.model.WaypointModel;
import com.dji.industry.pilot.data.model.missionflight.EdgePointModel;
import com.dji.industry.pilot.data.model.missionflight.Mapping2DWaylineModel;
import com.dji.industry.pilot.data.model.missionflight.MappingCameraModel;
import com.dji.industry.pilot.data.model.missionflight.MappingMissionModel;
import com.dji.industry.pilot.data.model.missionflight.StripEdgePointModel;
import com.dji.industry.pilot.data.model.missionflight.StripMissionModel;
import com.dji.industry.pilot.data.model.missionflight.StripWaylineModel;
import com.dji.industry.pilot.data.repository.MissionFlightRepository;
import com.dji.industry.pilot.data.utils.ModelUtil;
import io.reactivex.Completable;
import io.reactivex.CompletableEmitter;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.schedulers.Schedulers;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import org.greenrobot.greendao.Property;
import org.greenrobot.greendao.query.Query;
import org.greenrobot.greendao.query.WhereCondition;

public class MissionFlightDataRepository extends NetworkDataRepository implements MissionFlightRepository {
    private static final String TAG;
    private static final String cRC;
    private final MissionInfoEntityDao cRD;
    private final WaypointMissionEntityDao cRE;
    private final WaylineEntityDao cRF;
    private final DroneInfoEntityDao cRG;
    private final WaypointEntityDao cRH;
    private final WaypointActionEntityDao cRI;
    private final MappingMissionEntityDao cRJ;
    private final MappingWaylineEntityDao cRK;
    private final EdgePointEntityDao cRL;
    private final MappingCameraEntityDao cRM;
    private final MissionExecutionRecordEntityDao cRN;
    private final StripMissionEntityDao cRO;
    private final StripEdgePointEntityDao cRP;
    private final StripCameraEntityDao cRQ;
    private final StripWaylineEntityDao cRR;
    private Collator cRS;
    private Pattern cRT;

    private void IIlll(List list0) {
    }

    private List IIllll(List list0) {
    }

    private List IIlllll(List list0) {
    }

    private List IIllllll(List list0) {
        List list1 = new ArrayList();
        if(list0 != null && !list0.isEmpty()) {
            StringBuilder stringBuilder0 = new StringBuilder();
            stringBuilder0.append("(");
            for(int v = 0; v < list0.size(); ++v) {
                Long long0 = (Long)list0.get(v);
                stringBuilder0.append("\"");
                stringBuilder0.append(long0);
                stringBuilder0.append("\"");
                if(v != list0.size() - 1) {
                    stringBuilder0.append(",");
                }
            }
            stringBuilder0.append(")");
            Query query0 = this.cRE.queryRawCreate("WHERE T.\"INFO_ID\" IN " + stringBuilder0.toString(), new Object[0]);
            List list2 = query0.list();
            if(list2 != null) {
                for(Object object0: list2) {
                    Collections.sort(((WaypointMissionEntity)object0).Yg(), -..Lambda.MissionFlightDataRepository.orwXJYK44VKVuLjWAYiG5EzrlTY.INSTANCE);
                }
            }
            return ModelUtil.Kkkkkkkkkkkkkkkkkkkkkk(query0.list());
        }
        return list1;
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Single IIlllllllll(long v) {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Single Il(long v) {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Single Ill(long v) {
        return Single.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.MissionFlightDataRepository.DgUbW24tCmCBdflJMW3U6w8KCkU(this, v)).Wwwwwwwwwwwwwwwwwww(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Single Illl(long v) {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Completable Illll(long v) {
        MappingMissionEntity mappingMissionEntity0 = (MappingMissionEntity)this.cRJ.load(Long.valueOf(v));
        return mappingMissionEntity0 == null ? Completable.ehq() : Completable.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.MissionFlightDataRepository.DKFW25aPuLvK3y4Ocfbr0ibDF6g(this, mappingMissionEntity0)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Completable Illlllll(long v) {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Completable Illllllll(long v) {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Completable Illllllllllllll(List list0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Completable Illlllllllllllll(List list0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Completable Illllllllllllllll(List list0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Completable Illlllllllllllllll(List list0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Single Illllllllllllllllll(List list0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Completable Illlllllllllllllllll(List list0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Completable Illllllllllllllllllll(List list0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Single Illlllllllllllllllllll(List list0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Single Illllllllllllllllllllll(List list0) {
        return Single.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.MissionFlightDataRepository.Ct5tkt9NbMAb6PRHTg2WhZZw2-4(this, list0)).Wwwwwwwwwwwwwwwwwww(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Completable Illlllllllllllllllllllll(List list0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Completable Illllllllllllllllllllllll(List list0) {
        if(list0 != null && !list0.isEmpty()) {
            List list1 = this.IIllllll(list0);
            if(list1 != null && !list1.isEmpty()) {
                WaypointMissionModel waypointMissionModel0 = (WaypointMissionModel)list1.get(list1.size() - 1);
                for(Object object0: list1) {
                    WaypointMissionModel waypointMissionModel1 = (WaypointMissionModel)object0;
                    if(waypointMissionModel0.equals(waypointMissionModel1)) {
                        return Completable.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.MissionFlightDataRepository.vizZM8frr9uG35Y6bwDPNxkfZTo(this, waypointMissionModel1)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Schedulers.ekL());
                    }
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointMissionModel1);
                }
                return null;
            }
            return Completable.ehq();
        }
        return Completable.ehq();
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Completable Kkkkkkkkkkk(Long long0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Completable Kkkkkkkkkkkk(Long long0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Completable Kkkkkkkkkkkkk(Long long0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Completable Kkkkkkkkkkkkkk(Long long0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Completable Kkkkkkkkkkkkkkk(Long long0) {
    }

    private String O00(String s, String s1) {
        if(s.contains(s1)) {
            s = s.replace(s1, s1 + s1);
        }
        if(s.contains("%")) {
            s = s.replace("%", s1 + "%");
        }
        return s.contains("_") ? s.replace("_", s1 + "_") : s;
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Completable O00(long v) {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Single O000(long v) {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Single O0000(long v) {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Single O00000(long v) {
    }

    private void OO00(long v) throws Exception {
    }

    private static WaypointMissionModel Wwwwwwwwwwww(Throwable throwable0) throws Exception {
    }

    private static MappingMissionModel Wwwwwwwwwwwww(Throwable throwable0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwww(SingleEmitter singleEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwww(SingleEmitter singleEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwww(SingleEmitter singleEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwww(SingleEmitter singleEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwww(SingleEmitter singleEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwww(SingleEmitter singleEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwww(SingleEmitter singleEmitter0) throws Exception {
        List list0 = ModelUtil.Kkkkkkkkkkkkkkkkkkkkkk(this.cRE.queryBuilder().orderDesc(new Property[]{Properties.bWu}).list());
        if(!singleEmitter0.isDisposed()) {
            singleEmitter0.onSuccess(list0);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwww(SingleEmitter singleEmitter0) throws Exception {
        List list0 = ModelUtil.Kkkkkkkkkkkkkkkkkkkkkk(this.cRD.queryBuilder().where(com.dji.industry.pilot.data.cache.dao.MissionInfoEntityDao.Properties.cFQ.eq(Integer.valueOf(0)), new WhereCondition[0]).list());
        this.IIlll(list0);
        if(!singleEmitter0.isDisposed()) {
            singleEmitter0.onSuccess(list0);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwww(SingleEmitter singleEmitter0) throws Exception {
        List list0 = ModelUtil.Kkkkkkkkkkkkkkkkkkkkkk(this.cRD.queryBuilder().where(com.dji.industry.pilot.data.cache.dao.MissionInfoEntityDao.Properties.cFQ.eq(Integer.valueOf(0)), new WhereCondition[0]).orderDesc(new Property[]{com.dji.industry.pilot.data.cache.dao.MissionInfoEntityDao.Properties.bWR}).list());
        if(!singleEmitter0.isDisposed()) {
            singleEmitter0.onSuccess(list0);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(SingleEmitter singleEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(SingleEmitter singleEmitter0) throws Exception {
        List list0 = ModelUtil.Kkkkkkkkkkkkkkkkkkkkkk(this.cRD.queryBuilder().where(com.dji.industry.pilot.data.cache.dao.MissionInfoEntityDao.Properties.cFQ.eq(Integer.valueOf(0)), new WhereCondition[]{com.dji.industry.pilot.data.cache.dao.MissionInfoEntityDao.Properties.cGv.eq(Integer.valueOf(1))}).orderDesc(new Property[]{com.dji.industry.pilot.data.cache.dao.MissionInfoEntityDao.Properties.bWR}).list());
        if(!singleEmitter0.isDisposed()) {
            singleEmitter0.onSuccess(list0);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, SingleEmitter singleEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraModel mappingCameraModel0) {
        if(mappingCameraModel0 != null) {
            if(mappingCameraModel0.Ny() != null) {
                MappingCameraEntity mappingCameraEntity0 = mappingCameraModel0.abe();
                this.cRM.insertOrReplace(mappingCameraEntity0);
                return;
            }
            String s = mappingCameraModel0.getName();
            Long long0 = null;
            int v = 0;
            while(v == 0) {
                List list0 = this.cRM.queryBuilder().where(com.dji.industry.pilot.data.cache.dao.MappingCameraEntityDao.Properties.cEV.eq(s), new WhereCondition[0]).list();
                if(CollectionUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0)) {
                    for(Object object0: list0) {
                        MappingCameraEntity mappingCameraEntity1 = (MappingCameraEntity)object0;
                        if(!mappingCameraEntity1.Yl().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mappingCameraModel0)) {
                            continue;
                        }
                        long0 = mappingCameraEntity1.Ny();
                        v = 1;
                        break;
                    }
                    if(v != 0) {
                        continue;
                    }
                    s = this.fg(s);
                    continue;
                }
                v = 1;
            }
            mappingCameraModel0.setName(s);
            if(long0 == null) {
                MappingCameraEntity mappingCameraEntity2 = mappingCameraModel0.abe();
                mappingCameraModel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long.valueOf(this.cRM.insertOrReplace(mappingCameraEntity2)));
                return;
            }
            mappingCameraModel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(long0);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleEmitter singleEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, CompletableEmitter completableEmitter0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, SingleEmitter singleEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraModel mappingCameraModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleEmitter singleEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, CompletableEmitter completableEmitter0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, SingleEmitter singleEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionInfoModel missionInfoModel0) {
        if(missionInfoModel0 != null) {
            MissionInfoEntity missionInfoEntity0 = missionInfoModel0.aah();
            this.cRD.delete(missionInfoEntity0);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleEmitter singleEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, SingleEmitter singleEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, CompletableEmitter completableEmitter0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1) {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short v) {
        return Single.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.MissionFlightDataRepository.rfH_nEG_aQpL2B-6MIz0-3D4lYs(this, v)).Wwwwwwwwwwwwwwwwwww(Schedulers.ekL()).Kkkkkkkkk(new -..Lambda.kbr6SJHE6NfU8NvjY2LsqLAZsWE(this)).Kkkkkk(-..Lambda.MissionFlightDataRepository.II5Fp5FchdPVSlljhZwVWHK9lUo.INSTANCE);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, SingleEmitter singleEmitter0) throws Exception {
        MappingMissionEntity mappingMissionEntity0 = (MappingMissionEntity)this.cRJ.load(Long.valueOf(v));
        MappingMissionModel mappingMissionModel0 = mappingMissionEntity0 == null ? null : mappingMissionEntity0.Ys();
        if(!singleEmitter0.isDisposed()) {
            if(mappingMissionModel0 != null) {
                singleEmitter0.onSuccess(mappingMissionModel0);
                return;
            }
            singleEmitter0.onError(new Exception("Not found."));
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionInfoModel missionInfoModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleEmitter singleEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0, List list0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, SingleEmitter singleEmitter0) throws Exception {
        List list0 = this.cRM.queryBuilder().where(com.dji.industry.pilot.data.cache.dao.MappingCameraEntityDao.Properties.cEV.eq(s), new WhereCondition[0]).list();
        MappingCameraEntity mappingCameraEntity0 = CollectionUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0) ? ((MappingCameraEntity)list0.get(0)) : null;
        if(!singleEmitter0.isDisposed()) {
            if(mappingCameraEntity0 != null) {
                singleEmitter0.onSuccess(mappingCameraEntity0.Yl());
                return;
            }
            singleEmitter0.onError(new RuntimeException("Not Found!"));
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, CompletableEmitter completableEmitter0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1) {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, SingleEmitter singleEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaylineModel waylineModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Mapping2DWaylineModel mapping2DWaylineModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripWaylineModel stripWaylineModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SingleEmitter singleEmitter0) throws Exception {
        List list0 = this.cRN.queryBuilder().orderDesc(new Property[]{com.dji.industry.pilot.data.cache.dao.MissionExecutionRecordEntityDao.Properties.cGb}).limit(1).list();
        if(CollectionUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0)) {
            singleEmitter0.onSuccess(((MissionExecutionRecordEntity)list0.get(0)).Xc());
            return;
        }
        singleEmitter0.onError(new RuntimeException("Not Found!"));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0, List list0) {
        List list1 = CollectionUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0, -..Lambda.AVuAQ-sS4jjFeyjRb1h-rr6FXGg.INSTANCE);
        for(Object object0: this.cRL.queryBuilder().where(com.dji.industry.pilot.data.cache.dao.EdgePointEntityDao.Properties.cEd.eq(long0), new WhereCondition[0]).list()) {
            EdgePointEntity edgePointEntity0 = (EdgePointEntity)object0;
            if(list1.contains(edgePointEntity0.Ny())) {
                continue;
            }
            this.cRL.delete(edgePointEntity0);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, SingleEmitter singleEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, SingleEmitter singleEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short v, SingleEmitter singleEmitter0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionInfoModel missionInfoModel0) {
        return Completable.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.MissionFlightDataRepository.q4L8P3YRyAQvoioNx5k3LLmho7U(this, missionInfoModel0)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short v) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointEntity waypointEntity0, WaypointEntity waypointEntity1) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EdgePointEntity edgePointEntity0, EdgePointEntity edgePointEntity1) {
        return ((int)edgePointEntity0.WA()) - ((int)edgePointEntity1.WA());
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripEdgePointEntity stripEdgePointEntity0, StripEdgePointEntity stripEdgePointEntity1) {
    }

    private Long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionExecutionRecordModel missionExecutionRecordModel0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, SingleEmitter singleEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaylineModel waylineModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionModel waypointMissionModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionModel waypointMissionModel0, CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Mapping2DWaylineModel mapping2DWaylineModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraModel mappingCameraModel0, CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingMissionModel mappingMissionModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingMissionModel mappingMissionModel0, CompletableEmitter completableEmitter0) throws Exception {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mappingMissionModel0);
        if(!completableEmitter0.isDisposed()) {
            completableEmitter0.onComplete();
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripMissionModel stripMissionModel0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stripMissionModel0.abn());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stripMissionModel0.aaz());
        List list0 = stripMissionModel0.Yv();
        if(CollectionUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0)) {
            for(Object object0: list0) {
                StripEdgePointEntity stripEdgePointEntity0 = ((StripEdgePointModel)object0).abl();
                this.cRP.delete(stripEdgePointEntity0);
            }
        }
        this.cRO.deleteByKey(stripMissionModel0.Ny());
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripMissionModel stripMissionModel0, CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripWaylineModel stripWaylineModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0, CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0, List list0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0, CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, SingleEmitter singleEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short v, SingleEmitter singleEmitter0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraModel mappingCameraModel0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, MissionType missionType0) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionEntity waypointActionEntity0, WaypointActionEntity waypointActionEntity1) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointEntity waypointEntity0, WaypointEntity waypointEntity1) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EdgePointEntity edgePointEntity0, EdgePointEntity edgePointEntity1) {
        return ((int)edgePointEntity0.WA()) - ((int)edgePointEntity1.WA());
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripEdgePointEntity stripEdgePointEntity0, StripEdgePointEntity stripEdgePointEntity1) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionInfoModel missionInfoModel0, MissionInfoModel missionInfoModel1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, long v1, SingleEmitter singleEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, SingleEmitter singleEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionType missionType0, String s, SingleEmitter singleEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionType missionType0, String s, String s1, SingleEmitter singleEmitter0) throws Exception {
        List list0 = ModelUtil.Kkkkkkkkkkkkkkkkkkkkkk(this.cRD.queryRawCreate((missionType0 == null ? "WHERE T.\"NAME\" LIKE \'%" + s + "%\' ESCAPE \'" + s1 + "\' ORDER BY T.\'UPDATE_TIME\' DESC" : "WHERE T.\"NAME\" LIKE \'%" + s + "%\' ESCAPE \'" + s1 + "\' AND T.\"TYPE\"=" + missionType0.value() + " ORDER BY T.\'UPDATE_TIME\' DESC"), new Object[0]).list());
        if(!singleEmitter0.isDisposed()) {
            singleEmitter0.onSuccess(list0);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionEntity waypointMissionEntity0, CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingMissionEntity mappingMissionEntity0, CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DroneInfoModel droneInfoModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionInfoModel missionInfoModel0, CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionModel waypointActionModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActionModel waypointActionModel0, Long long0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionModel waypointMissionModel0, CompletableEmitter completableEmitter0) throws Exception {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointMissionModel0);
        if(!completableEmitter0.isDisposed()) {
            completableEmitter0.onComplete();
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointModel waypointModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointModel waypointModel0, Long long0) {
        if(waypointModel0 != null) {
            WaypointEntity waypointEntity0 = waypointModel0.aaJ();
            waypointEntity0.Kkkkkkkkkkkkkkkkkkkkkkk(long0);
            Long long1 = this.cRH.insertOrReplace(waypointEntity0);
            waypointModel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(long1);
            List list0 = waypointModel0.getActions();
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long1, list0);
            if(CollectionUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0)) {
                for(int v = 0; v < list0.size(); ++v) {
                    WaypointActionModel waypointActionModel0 = (WaypointActionModel)list0.get(v);
                    waypointActionModel0.setIndex(v);
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointActionModel0, long1);
                }
            }
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EdgePointModel edgePointModel0, Long long0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraModel mappingCameraModel0, CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingMissionModel mappingMissionModel0, CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripEdgePointModel stripEdgePointModel0, Long long0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripMissionModel stripMissionModel0, CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0, CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0, List list0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ArrayList arrayList0, CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, CompletableEmitter completableEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, SingleEmitter singleEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short v, SingleEmitter singleEmitter0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, int v, int v1, SingleEmitter singleEmitter0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionModel waypointMissionModel0) {
        return waypointMissionModel0 == null ? Completable.ehq() : Completable.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.MissionFlightDataRepository.hRFHX9sBXdT5zQiWjVKRpwvfaOI(this, waypointMissionModel0)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionModel waypointMissionModel0, Long long0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraModel mappingCameraModel0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingMissionModel mappingMissionModel0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingMissionModel mappingMissionModel0, Long long0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripMissionModel stripMissionModel0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Completable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripMissionModel stripMissionModel0, Long long0) {
        return this.Kkkkkkkkkkk(long0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stripMissionModel0)).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, MissionType missionType0, boolean z) {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionExecutionRecordModel missionExecutionRecordModel0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, MissionType missionType0) {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Single Za() {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Single Zb() {
        return Single.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.MissionFlightDataRepository.KQH14SCAr2UhoRPmFDPMTpTXCOI(this)).Wwwwwwwwwwwwwwwwwww(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Single Zc() {
        return Single.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.MissionFlightDataRepository.7T5VSjZYEMYbzf3ZdrO79WeBP7s(this)).Wwwwwwwwwwwwwwwwwww(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Single Zd() {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Single Ze() {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Single Zf() {
        return Single.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.MissionFlightDataRepository.mCQNZlG0-To5Q8CJXf8_Btv8V0I(this)).Wwwwwwwwwwwwwwwwwww(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Single Zg() {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Single afM() {
    }

    private void aif() {
        this.cRS = Collator.getInstance(Locale.getDefault());
        this.cRS.setStrength(0);
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Single eA(String s) {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Single eB(String s) {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Single ez(String s) {
        return Single.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.MissionFlightDataRepository.vomTm9S6_xRdDCiQcQW3yteEh6M(this, s)).Wwwwwwwwwwwwwwwwwww(Schedulers.ekL());
    }

    private String fg(String s) {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Single kT(int v) {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Single kU(int v) {
        return v == 4 ? Single.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.MissionFlightDataRepository.76JM-A4I1pv002BewbgACJKlKc8(this)).Wwwwwwwwwwwwwwwwwww(Schedulers.ekL()) : Single.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.MissionFlightDataRepository.1YUchodbNu8L0lw3QPzppyPmc3I(this)).Wwwwwwwwwwwwwwwwwww(Schedulers.ekL());
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Single kV(int v) {
    }

    @Override  // com.dji.industry.pilot.data.repository.MissionFlightRepository
    public Single kW(int v) {
    }

    public static int lambda$-Yi2TrDHORI7iYhxTweXnNF3lUQ(MissionFlightDataRepository missionFlightDataRepository0, MissionInfoModel missionInfoModel0, MissionInfoModel missionInfoModel1) {
    }

    public static void lambda$-rdfP4imcIeZPT3zxBbW3N9au_4(MissionFlightDataRepository missionFlightDataRepository0, List list0, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$1EALXUIpvucXzX2UGXDswh4wJ6E(MissionFlightDataRepository missionFlightDataRepository0, ArrayList arrayList0, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$1Jxij3iVB4Lzed5qiFGjENAaZqc(MissionFlightDataRepository missionFlightDataRepository0, MissionType missionType0, String s, String s1, SingleEmitter singleEmitter0) {
    }

    public static void lambda$1YUchodbNu8L0lw3QPzppyPmc3I(MissionFlightDataRepository missionFlightDataRepository0, SingleEmitter singleEmitter0) {
    }

    public static void lambda$1dLkgzDsAeDrINrSTPXSfxcbWgg(MissionFlightDataRepository missionFlightDataRepository0, SingleEmitter singleEmitter0) {
    }

    public static void lambda$2PrSovtRJVV4qdXQ0hGBTmRmvzY(MissionFlightDataRepository missionFlightDataRepository0, MappingCameraModel mappingCameraModel0, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$2oL4H1tV-AodAnrSRo1LihqKGmg(MissionFlightDataRepository missionFlightDataRepository0, ArrayList arrayList0, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$43TT0cmcVatCBDWp3gYoQlSe77w(MissionFlightDataRepository missionFlightDataRepository0, long v, SingleEmitter singleEmitter0) {
    }

    public static void lambda$6YRW-r7o5NmEmgkQKXtByNyGdvg(MissionFlightDataRepository missionFlightDataRepository0, List list0, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$6fjTiVDXKdcKxw0DfbZVuN09P8I(MissionFlightDataRepository missionFlightDataRepository0, List list0, SingleEmitter singleEmitter0) {
    }

    public static void lambda$7T5VSjZYEMYbzf3ZdrO79WeBP7s(MissionFlightDataRepository missionFlightDataRepository0, SingleEmitter singleEmitter0) {
    }

    public static void lambda$9Tkm2IUdahPV8xSEE3CdtOx7umw(MissionFlightDataRepository missionFlightDataRepository0, SingleEmitter singleEmitter0) {
    }

    public static void lambda$A74O39PbTGNUYUmoxI9Zyp9I32g(MissionFlightDataRepository missionFlightDataRepository0, List list0, CompletableEmitter completableEmitter0) {
        missionFlightDataRepository0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0, completableEmitter0);
    }

    public static int lambda$ACLHuKfawiCgv0exPpQpRGBZP8c(WaypointActionEntity waypointActionEntity0, WaypointActionEntity waypointActionEntity1) {
    }

    public static WaypointMissionModel lambda$AaHmbC11G-bIeBnq4LDRlfj2-6E(Throwable throwable0) {
    }

    public static void lambda$Anp1OGXNtey7YazkO4YtBNkttiU(MissionFlightDataRepository missionFlightDataRepository0, SingleEmitter singleEmitter0) {
    }

    public static void lambda$Bftm4fUR-689UKtsyrvD8AmSmnA(MissionFlightDataRepository missionFlightDataRepository0, StripMissionModel stripMissionModel0, CompletableEmitter completableEmitter0) {
        missionFlightDataRepository0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stripMissionModel0, completableEmitter0);
    }

    public static void lambda$BlXgFmk1JDvwsR1ZImS3MQDQTbE(MissionFlightDataRepository missionFlightDataRepository0, long v, CompletableEmitter completableEmitter0) {
        missionFlightDataRepository0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, completableEmitter0);
    }

    public static void lambda$Ct5tkt9NbMAb6PRHTg2WhZZw2-4(MissionFlightDataRepository missionFlightDataRepository0, List list0, SingleEmitter singleEmitter0) {
    }

    public static void lambda$DKFW25aPuLvK3y4Ocfbr0ibDF6g(MissionFlightDataRepository missionFlightDataRepository0, MappingMissionEntity mappingMissionEntity0, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$DgUbW24tCmCBdflJMW3U6w8KCkU(MissionFlightDataRepository missionFlightDataRepository0, long v, SingleEmitter singleEmitter0) {
    }

    public static void lambda$F93KkvsuU3ImUMFMxs9mLv0WDkA(MissionFlightDataRepository missionFlightDataRepository0, SingleEmitter singleEmitter0) {
        missionFlightDataRepository0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(singleEmitter0);
    }

    public static MappingMissionModel lambda$II5Fp5FchdPVSlljhZwVWHK9lUo(Throwable throwable0) {
    }

    public static void lambda$KQH14SCAr2UhoRPmFDPMTpTXCOI(MissionFlightDataRepository missionFlightDataRepository0, SingleEmitter singleEmitter0) {
    }

    public static void lambda$M6-cpXaZmngJdnrCN9m30dbXSeI(MissionFlightDataRepository missionFlightDataRepository0, StripMissionModel stripMissionModel0, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$M_ZmIuJT6LWO8dnhiGhFxPZ1KoM(MissionFlightDataRepository missionFlightDataRepository0, MappingMissionModel mappingMissionModel0, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$N-PTN_uXN9SoSkB2Mm3epAqrLJQ(MissionFlightDataRepository missionFlightDataRepository0, short v, SingleEmitter singleEmitter0) {
    }

    public static void lambda$PKWaoFyt6v0_szcDxDewFVKxH5E(MissionFlightDataRepository missionFlightDataRepository0, long v, SingleEmitter singleEmitter0) {
    }

    public static void lambda$PdtDvWRlpIfDXSCB85zNr4PxH_c(MissionFlightDataRepository missionFlightDataRepository0, long v, SingleEmitter singleEmitter0) {
    }

    public static int lambda$Q0r4MVTEKyAecX5n8GhkB0w8LwM(StripEdgePointEntity stripEdgePointEntity0, StripEdgePointEntity stripEdgePointEntity1) {
    }

    public static int lambda$Sa1yluN_e1yUYAkWrlXwnJchx4g(EdgePointEntity edgePointEntity0, EdgePointEntity edgePointEntity1) {
    }

    public static void lambda$Sb96ecV4yI6cvOHK6gMnHVUchC8(MissionFlightDataRepository missionFlightDataRepository0, SingleEmitter singleEmitter0) {
    }

    public static void lambda$T1Q0mAg80SnveAV33t-r8B_DmzA(MissionFlightDataRepository missionFlightDataRepository0, short v, SingleEmitter singleEmitter0) {
        missionFlightDataRepository0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, singleEmitter0);
    }

    public static void lambda$TllA1LnczOl7c5pfv3KLDfW7PH8(MissionFlightDataRepository missionFlightDataRepository0, SingleEmitter singleEmitter0) {
    }

    public static void lambda$WERiaZ0okd5cekLPMSCJ234tOeM(MissionFlightDataRepository missionFlightDataRepository0, SingleEmitter singleEmitter0) {
    }

    public static void lambda$Wsb0C8ZpHLfYzIvq165WmiP86i0(MissionFlightDataRepository missionFlightDataRepository0, SingleEmitter singleEmitter0) {
        missionFlightDataRepository0.Wwwwwwwwwwwwwwwwwww(singleEmitter0);
    }

    public static void lambda$ZRIVsha3qMCwIpKfSp6AIlKs63M(MissionFlightDataRepository missionFlightDataRepository0, long v) {
    }

    public static int lambda$_SVLEl1OvA-g-3s97GJfYxyGbw8(WaypointEntity waypointEntity0, WaypointEntity waypointEntity1) {
    }

    public static int lambda$aK11KjgIs3zEwwaQmuHm5uh_iR8(StripEdgePointEntity stripEdgePointEntity0, StripEdgePointEntity stripEdgePointEntity1) {
    }

    public static void lambda$bUr7M1Q67kHV25c5wXAlcNy84E0(MissionFlightDataRepository missionFlightDataRepository0, String s, SingleEmitter singleEmitter0) {
    }

    public static void lambda$cSFx3shxwQxCVJzTuTaLogGgkFg(MissionFlightDataRepository missionFlightDataRepository0, List list0, CompletableEmitter completableEmitter0) {
        missionFlightDataRepository0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(list0, completableEmitter0);
    }

    public static void lambda$ceXfG1Lq1asXwtoZ1d1Vjw5w4hQ(MissionFlightDataRepository missionFlightDataRepository0, String s, SingleEmitter singleEmitter0) {
    }

    public static void lambda$eaaD8fF6JrR1Si13oTd2SqCk9KE(MissionFlightDataRepository missionFlightDataRepository0, MissionType missionType0, String s, SingleEmitter singleEmitter0) {
        missionFlightDataRepository0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(missionType0, s, singleEmitter0);
    }

    public static void lambda$gTFuuXD6Whdq8uxrfz2hCPBUTNg(MissionFlightDataRepository missionFlightDataRepository0, long v, SingleEmitter singleEmitter0) {
    }

    public static void lambda$hRFHX9sBXdT5zQiWjVKRpwvfaOI(MissionFlightDataRepository missionFlightDataRepository0, WaypointMissionModel waypointMissionModel0, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$i06rjD_edgjgUhcmwrUH7AQj21M(MissionFlightDataRepository missionFlightDataRepository0, long v, SingleEmitter singleEmitter0) {
    }

    public static void lambda$jkZ1CmOrZH0yKt-OVA_rlnq8Xl0(MissionFlightDataRepository missionFlightDataRepository0, Long long0, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$jtCH3ZRNOjMOcm3ZIsoTOsXyaZc(MissionFlightDataRepository missionFlightDataRepository0, List list0, SingleEmitter singleEmitter0) {
    }

    public static void lambda$lWojqnTcy73sAQh_pw6-yXmMsy0(MissionFlightDataRepository missionFlightDataRepository0, SingleEmitter singleEmitter0) {
    }

    public static void lambda$mCQNZlG0-To5Q8CJXf8_Btv8V0I(MissionFlightDataRepository missionFlightDataRepository0, SingleEmitter singleEmitter0) {
    }

    public static void lambda$mw6eTCVqUi8QfqkHhNv6RgqiuM0(MissionFlightDataRepository missionFlightDataRepository0, MappingMissionModel mappingMissionModel0, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$ooAzQla5Drsk8xOnalFeCyA74ek(MissionFlightDataRepository missionFlightDataRepository0, List list0, CompletableEmitter completableEmitter0) {
    }

    public static int lambda$orwXJYK44VKVuLjWAYiG5EzrlTY(WaypointEntity waypointEntity0, WaypointEntity waypointEntity1) {
    }

    public static void lambda$pCWrCEtw2JmeYkW5J5Z0T3W00P8(MissionFlightDataRepository missionFlightDataRepository0, long v, SingleEmitter singleEmitter0) {
        missionFlightDataRepository0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(v, singleEmitter0);
    }

    public static void lambda$pwRAtQ3roZI8dC4d0WpUnOpXCx0(MissionFlightDataRepository missionFlightDataRepository0, MappingCameraModel mappingCameraModel0, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$q4L8P3YRyAQvoioNx5k3LLmho7U(MissionFlightDataRepository missionFlightDataRepository0, MissionInfoModel missionInfoModel0, CompletableEmitter completableEmitter0) {
        missionFlightDataRepository0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(missionInfoModel0, completableEmitter0);
    }

    public static void lambda$qAfsFolUWznWHTLje8enTi1IfCg(MissionFlightDataRepository missionFlightDataRepository0, List list0, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$qfRT4-kvtH_wYAwVgImh5beidts(MissionFlightDataRepository missionFlightDataRepository0, boolean z, int v, int v1, SingleEmitter singleEmitter0) {
    }

    public static void lambda$qxrrIvJxYYs-QWYa1B_uwMxFCt0(MissionFlightDataRepository missionFlightDataRepository0, long v, long v1) {
    }

    public static void lambda$rfH_nEG_aQpL2B-6MIz0-3D4lYs(MissionFlightDataRepository missionFlightDataRepository0, short v, SingleEmitter singleEmitter0) {
    }

    public static void lambda$srfWsWhFJotAV6j0hutmEnn1vH8(MissionFlightDataRepository missionFlightDataRepository0, WaypointMissionEntity waypointMissionEntity0, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$tGyrjdJ4gqah1po9EUMlF8OcDGs(MissionFlightDataRepository missionFlightDataRepository0, List list0, CompletableEmitter completableEmitter0) {
    }

    public static Long lambda$tV9wszRB2uCX8zZALy8I3T4tEYM(MissionFlightDataRepository missionFlightDataRepository0, MissionExecutionRecordModel missionExecutionRecordModel0) {
    }

    public static void lambda$tjNPNm3H6UuzJLUtEuY0Ozmz9j0(MissionFlightDataRepository missionFlightDataRepository0, List list0, CompletableEmitter completableEmitter0) {
        missionFlightDataRepository0.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(list0, completableEmitter0);
    }

    public static void lambda$vizZM8frr9uG35Y6bwDPNxkfZTo(MissionFlightDataRepository missionFlightDataRepository0, WaypointMissionModel waypointMissionModel0, CompletableEmitter completableEmitter0) {
    }

    public static void lambda$vomTm9S6_xRdDCiQcQW3yteEh6M(MissionFlightDataRepository missionFlightDataRepository0, String s, SingleEmitter singleEmitter0) {
    }

    public static void lambda$wc6Vgocz5AS4EmaMwv0DpEePLNk(MissionFlightDataRepository missionFlightDataRepository0, SingleEmitter singleEmitter0) {
    }

    public static int lambda$xCUoyEp0_ujMbfr-XFBwk0HX1mQ(EdgePointEntity edgePointEntity0, EdgePointEntity edgePointEntity1) {
        return MissionFlightDataRepository.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(edgePointEntity0, edgePointEntity1);
    }

    public static void lambda$yG_0YN1tHjQ_z7-G2s90hVyF8Yg(MissionFlightDataRepository missionFlightDataRepository0, SingleEmitter singleEmitter0) {
    }
}

