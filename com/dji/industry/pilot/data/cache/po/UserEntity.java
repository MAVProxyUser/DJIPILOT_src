package com.dji.industry.pilot.data.cache.po;

import com.dji.industry.pandora.utils.ConvertUtil;
import com.dji.industry.pilot.domain.model.User;

public class UserEntity {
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

    public UserEntity() {
    }

    public UserEntity(Long long0, String s, String s1, String s2, String s3, Boolean boolean0, String s4, String s5, String s6, Boolean boolean1, Boolean boolean2, String s7, Integer integer0, Long long1) {
    }

    public void Wwwwww(Integer integer0) {
    }

    public static UserEntity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(User user0) {
    }

    public Integer Xn() {
    }

    public Boolean getActive() {
    }

    public String getAreaCode() {
    }

    public String getCookieKey() {
        return this.cookieKey;
    }

    public String getCookieName() {
    }

    public String getEmail() {
    }

    public Boolean getInnerEmail() {
        return this.innerEmail;
    }

    public String getNickName() {
    }

    public String getRegisterPhone() {
    }

    public Boolean getSubscription() {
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
        User user0 = new User();
        user0.O0000000000(ConvertUtil.toLong(this.userId));
        user0.setNickName(this.nickName);
        user0.setToken(this.token);
        user0.setActive(ConvertUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.active));
        user0.setEmail(this.email);
        user0.setRegisterPhone(this.registerPhone);
        user0.setAreaCode(this.areaCode);
        user0.di(ConvertUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.innerEmail));
        user0.dj(ConvertUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.subscription));
        user0.setRole(ConvertUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(this.role));
        user0.Sssssssssss(ConvertUtil.toLong(this.validity));
        return user0;
    }

    @Override
    public String toString() {
    }
}

