package com.dji.industry.pilot.data.entity;

import com.dji.industry.pilot.data.cache.po.UserEntity;
import com.dji.industry.pilot.domain.model.User;

public class UserModel {
    private final String DEFAULT_NAME;
    private Boolean active;
    private String areaCode;
    private String cookieKey;
    private String cookieName;
    private String email;
    private Boolean innerEmail;
    private String nickName;
    private String registerPhone;
    private Integer role;
    private Boolean subscription;
    private String token;
    private Long userId;
    private Long validity;
    private String vipLevel;

    public UserModel() {
    }

    public UserModel(Long long0, String s, String s1, String s2, String s3, Boolean boolean0, String s4, String s5, String s6, Boolean boolean1, Boolean boolean2, String s7, Integer integer0, Long long1) {
        this.DEFAULT_NAME = "UNKNOWN";
        this.userId = long0;
        this.nickName = s;
        this.token = s1;
        this.cookieName = s2;
        this.cookieKey = s3;
        this.active = boolean0;
        this.email = s4;
        this.registerPhone = s5;
        this.areaCode = s6;
        this.innerEmail = boolean1;
        this.subscription = boolean2;
        this.vipLevel = s7;
        this.role = integer0;
        this.validity = long1;
    }

    public static UserModel fromDo(User user0) {
    }

    public Boolean getActive() {
    }

    public String getAreaCode() {
    }

    public String getCookieKey() {
    }

    public String getCookieName() {
    }

    public String getEmail() {
    }

    public Boolean getInnerEmail() {
    }

    public String getNickName() {
    }

    public String getRegisterPhone() {
    }

    public int getRole() {
    }

    public Boolean getSubscription() {
        return this.subscription;
    }

    public String getToken() {
    }

    public Long getUserId() {
        return this.userId;
    }

    public Long getValidity() {
    }

    public String getVipLevel() {
    }

    public void setActive(Boolean boolean0) {
    }

    public void setAreaCode(String s) {
    }

    public void setCookieKey(String s) {
        this.cookieKey = s;
    }

    public void setCookieName(String s) {
    }

    public void setEmail(String s) {
    }

    public void setInnerEmail(Boolean boolean0) {
    }

    public void setNickName(String s) {
    }

    public void setRegisterPhone(String s) {
    }

    public void setRole(int v) {
    }

    public void setSubscription(Boolean boolean0) {
    }

    public void setToken(String s) {
    }

    public void setUserId(Long long0) {
    }

    public void setValidity(Long long0) {
    }

    public void setVipLevel(String s) {
    }

    public User toDo() {
    }

    public UserEntity toPo() {
    }

    @Override
    public String toString() {
    }
}

