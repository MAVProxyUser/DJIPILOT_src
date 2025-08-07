package com.dji.industry.pilot.data.cache.po;

import com.dji.industry.pilot.data.cache.dao.DaoSession;
import com.dji.industry.pilot.data.cache.dao.IOConfigOnBoardEntityDao;
import com.dji.industry.pilot.data.model.IOConfigOnBoard;
import java.util.List;

public class IOConfigOnBoardEntity {
    private Long bXd;
    private transient DaoSession cEM;
    private Long cIg;
    private List cIh;
    private transient IOConfigOnBoardEntityDao cIi;
    private Long id;
    private String name;
    private int productType;
    private Long userId;

    public IOConfigOnBoardEntity() {
    }

    public IOConfigOnBoardEntity(Long long0, String s, Long long1, Long long2, Long long3, int v) {
    }

    public IOConfigOnBoardEntity(String s, Long long0, Long long1, Long long2, int v) {
    }

    public Long NS() {
    }

    public Long Ny() {
    }

    public IOConfigOnBoard Wt() {
    }

    public Long Wu() {
    }

    public int Wv() {
    }

    public List Ww() {
    }

    public void Www(Long long0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) {
        this.bXd = long0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0) {
    }

    public static IOConfigOnBoardEntity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOConfigOnBoard iOConfigOnBoard0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DaoSession daoSession0) {
        this.cEM = daoSession0;
        this.cIi = daoSession0 == null ? null : daoSession0.Vy();
    }

    public void Wx() {
    }

    public void delete() {
    }

    public String getName() {
    }

    public Long getUserId() {
    }

    public void js(int v) {
    }

    public void refresh() {
    }

    public void setName(String s) {
    }

    public void setUserId(Long long0) {
    }

    public void update() {
    }
}

