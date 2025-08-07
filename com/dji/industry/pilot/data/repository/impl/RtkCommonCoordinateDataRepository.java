package com.dji.industry.pilot.data.repository.impl;

import com.dji.industry.pilot.data.cache.dao.RtkCommonCoordinateEntityDao;
import com.dji.industry.pilot.data.cache.po.RtkCommonCoordinateEntity;
import com.dji.industry.pilot.data.repository.RtkCommonCoordinateRepository;
import java.util.List;

public class RtkCommonCoordinateDataRepository implements RtkCommonCoordinateRepository {
    private RtkCommonCoordinateEntityDao cRZ;
    private final int cSa;

    @Override  // com.dji.industry.pilot.data.repository.RtkCommonCoordinateRepository
    public RtkCommonCoordinateEntity O0(long v) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, String s) {
        for(Object object0: list0) {
            if(!s.equals(((RtkCommonCoordinateEntity)object0).getName())) {
                continue;
            }
            return true;
        }
        return false;
    }

    @Override  // com.dji.industry.pilot.data.repository.RtkCommonCoordinateRepository
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, String s, double f, double f1, float f2) {
    }

    @Override  // com.dji.industry.pilot.data.repository.RtkCommonCoordinateRepository
    public boolean ahi() {
    }

    @Override  // com.dji.industry.pilot.data.repository.RtkCommonCoordinateRepository
    public String ahj() {
    }

    @Override  // com.dji.industry.pilot.data.repository.RtkCommonCoordinateRepository
    public void delete(String s) {
    }

    @Override  // com.dji.industry.pilot.data.repository.RtkCommonCoordinateRepository
    public boolean fe(String s) {
    }

    @Override  // com.dji.industry.pilot.data.repository.RtkCommonCoordinateRepository
    public List loadAll() {
    }
}

