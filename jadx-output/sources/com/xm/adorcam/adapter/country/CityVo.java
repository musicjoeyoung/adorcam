package com.xm.adorcam.adapter.country;

/* JADX INFO: loaded from: classes2.dex */
public class CityVo {
    private String cityId;
    private String cityName;
    private String cityType;
    private String parentId;
    private String pinYin;

    public String getPinYin() {
        return this.pinYin;
    }

    public void setPinYin(String str) {
        this.pinYin = str;
    }

    public CityVo() {
    }

    public CityVo(String str, String str2, String str3, String str4) {
        this.cityId = str;
        this.cityName = str2;
        this.parentId = str3;
        this.cityType = str4;
    }

    public String getCityId() {
        return this.cityId;
    }

    public void setCityId(String str) {
        this.cityId = str;
    }

    public String getCityName() {
        return this.cityName;
    }

    public void setCityName(String str) {
        this.cityName = str;
    }

    public String getParentId() {
        return this.parentId;
    }

    public void setParentId(String str) {
        this.parentId = str;
    }

    public String getCityType() {
        return this.cityType;
    }

    public void setCityType(String str) {
        this.cityType = str;
    }

    public String toString() {
        return "CityVo[cityId = + " + this.cityId + ", cityName = " + this.cityName + ", parentId = " + this.parentId + ", cityType = " + this.cityType + "]\n";
    }
}
