package com.dji.industry.pilot.data.cache.po;

import com.dji.industry.pilot.data.cache.dao.DaoSession;
import com.dji.industry.pilot.data.cache.dao.FlightRecordEntityDao;
import java.util.List;
import org.greenrobot.greendao.DaoException;

public class FlightRecordEntity {
    private transient DaoSession cEM;
    private transient FlightRecordEntityDao cIf;
    private Integer currentPage;
    private List fileList;
    private Long id;
    private Integer pageSize;
    private Integer totalCount;
    private Integer totalPage;

    public FlightRecordEntity() {
    }

    public FlightRecordEntity(Long long0, Integer integer0, Integer integer1, Integer integer2, Integer integer3) {
    }

    public Long Ny() {
    }

    public void Ws() {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DaoSession daoSession0) {
    }

    public void delete() {
        FlightRecordEntityDao flightRecordEntityDao0 = this.cIf;
        if(flightRecordEntityDao0 != null) {
            flightRecordEntityDao0.delete(this);
            return;
        }
        throw new DaoException("Entity is detached from DAO context");
    }

    public Integer getCurrentPage() {
    }

    public List getFileList() {
        if(this.fileList == null) {
            DaoSession daoSession0 = this.cEM;
            if(daoSession0 != null) {
                List list0 = daoSession0.Vx().Wwwwwwwwwwwwwwwwwwwwww(this.id);
                synchronized(this) {
                    if(this.fileList == null) {
                        this.fileList = list0;
                    }
                    return this.fileList;
                }
            }
            throw new DaoException("Entity is detached from DAO context");
        }
        return this.fileList;
    }

    public Integer getPageSize() {
    }

    public Integer getTotalCount() {
    }

    public Integer getTotalPage() {
    }

    public void refresh() {
    }

    public void setCurrentPage(Integer integer0) {
    }

    public void setPageSize(Integer integer0) {
    }

    public void setTotalCount(Integer integer0) {
    }

    public void setTotalPage(Integer integer0) {
        this.totalPage = integer0;
    }

    public void update() {
        FlightRecordEntityDao flightRecordEntityDao0 = this.cIf;
        if(flightRecordEntityDao0 != null) {
            flightRecordEntityDao0.update(this);
            return;
        }
        throw new DaoException("Entity is detached from DAO context");
    }
}

