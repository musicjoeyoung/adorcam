package com.xm.adorcam.entity;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DeviceInfo implements Serializable {
    private int battery;
    private int cameraChannel;
    private int cameraType;
    private int chargeMode;
    private String cloubUrl;
    private int cloud_status;
    private String countries;
    private String curSsid;
    private String deviceDid;
    private String deviceItems;
    private String deviceModel;
    private String deviceSn;
    private int deviceType;
    private int event;
    private int eventNum;
    private String ipAddr;
    private String language;
    private int latestVersion;
    private int lightStatus;
    private String macAddr;
    private int micVol;
    private int motion;
    private String name;
    private int online_status;
    private String pic;
    private int radarSen;
    private String serviceString;
    private int shareLevel;
    private int snoozed;
    private long snoozedEnd;
    private long snoozedStart;
    private int tamperState;
    private int timeFormat;
    private List<TinkleBean> tinkle_list;
    private int updateStatus;
    private int usbStatus;
    private int videoFlip;
    private int wdrStatus;
    private int wifi;
    private int cardState = -1;
    private long cardFree = -1;
    private long cardUsed = -1;
    private long cardTotal = -1;
    private int sceneMode = -1;
    private int snoozedState = -1;
    private int networkType = -1;
    private int autoConnect = -1;
    private int recordState = -1;
    private int pushState = -1;
    private int speakerVol = -1;
    private int speakerAlarmVol = -1;
    private int cameraOn = -1;
    private int micState = -1;
    private int speakerState = -1;
    private int pirState = -1;
    private int pirSen = -1;
    private int pirDetectType = -1;
    private int radarStatus = -1;
    private int workMode = -1;
    private int clipLength = -1;
    private int reTrigger = -1;
    private int companyLogo = -1;
    private int osdLogo = -1;
    private int visionState = -1;
    private int spotlightBri = -1;
    private int videoQuality = -1;
    private int videoWidth = -1;
    private int videoHeight = -1;
    private int zone = -1;
    private long protectedTime = -1;
    private int motionsNum = -1;
    private String p2pPassword = "admin";

    public int getOnline_status() {
        return this.online_status;
    }

    public void setOnline_status(int i) {
        this.online_status = i;
    }

    public List<TinkleBean> getTinkle_list() {
        return this.tinkle_list;
    }

    public void setTinkle_list(List<TinkleBean> list) {
        this.tinkle_list = list;
    }

    public int getCloud_status() {
        return this.cloud_status;
    }

    public void setCloud_status(int i) {
        this.cloud_status = i;
    }

    public String getCloubUrl() {
        return this.cloubUrl;
    }

    public void setCloubUrl(String str) {
        this.cloubUrl = str;
    }

    public int getLightStatus() {
        return this.lightStatus;
    }

    public void setLightStatus(int i) {
        this.lightStatus = i;
    }

    public int getMicVol() {
        return this.micVol;
    }

    public void setMicVol(int i) {
        this.micVol = i;
    }

    public int getUpdateStatus() {
        return this.updateStatus;
    }

    public void setUpdateStatus(int i) {
        this.updateStatus = i;
    }

    public int getWdrStatus() {
        return this.wdrStatus;
    }

    public void setWdrStatus(int i) {
        this.wdrStatus = i;
    }

    public int getVideoFlip() {
        return this.videoFlip;
    }

    public void setVideoFlip(int i) {
        this.videoFlip = i;
    }

    public int getTamperState() {
        return this.tamperState;
    }

    public void setTamperState(int i) {
        this.tamperState = i;
    }

    public int getCameraType() {
        return this.cameraType;
    }

    public void setCameraType(int i) {
        this.cameraType = i;
    }

    public int getRadarStatus() {
        return this.radarStatus;
    }

    public void setRadarStatus(int i) {
        this.radarStatus = i;
    }

    public int getRadarSen() {
        return this.radarSen;
    }

    public void setRadarSen(int i) {
        this.radarSen = i;
    }

    public int getSnoozedState() {
        return this.snoozedState;
    }

    public void setSnoozedState(int i) {
        this.snoozedState = i;
    }

    public long getCardFree() {
        return this.cardFree;
    }

    public void setCardFree(long j) {
        this.cardFree = j;
    }

    public long getCardUsed() {
        return this.cardUsed;
    }

    public void setCardUsed(long j) {
        this.cardUsed = j;
    }

    public long getCardTotal() {
        return this.cardTotal;
    }

    public void setCardTotal(long j) {
        this.cardTotal = j;
    }

    public int getMotionsNum() {
        return this.motionsNum;
    }

    public void setMotionsNum(int i) {
        this.motionsNum = i;
    }

    public long getProtectedTime() {
        return this.protectedTime;
    }

    public void setProtectedTime(long j) {
        this.protectedTime = j;
    }

    public int getZone() {
        return this.zone;
    }

    public void setZone(int i) {
        this.zone = i;
    }

    public String getCountries() {
        return this.countries;
    }

    public void setCountries(String str) {
        this.countries = str;
    }

    public int getTimeFormat() {
        return this.timeFormat;
    }

    public void setTimeFormat(int i) {
        this.timeFormat = i;
    }

    public List<DeviceInfo> getDeviceItems() {
        return (List) new Gson().fromJson(this.deviceItems, new TypeToken<List<DeviceInfo>>() { // from class: com.xm.adorcam.entity.DeviceInfo.1
        }.getType());
    }

    public void setDeviceItems(List<DeviceInfo> list) {
        this.deviceItems = new Gson().toJson(list);
    }

    public int getVideoQuality() {
        return this.videoQuality;
    }

    public void setVideoQuality(int i) {
        this.videoQuality = i;
    }

    public int getSpotlightBri() {
        return this.spotlightBri;
    }

    public void setSpotlightBri(int i) {
        this.spotlightBri = i;
    }

    public String getCurSsid() {
        return this.curSsid;
    }

    public void setCurSsid(String str) {
        this.curSsid = str;
    }

    public int getNetworkType() {
        return this.networkType;
    }

    public void setNetworkType(int i) {
        this.networkType = i;
    }

    public int getShareLevel() {
        return this.shareLevel;
    }

    public void setShareLevel(int i) {
        this.shareLevel = i;
    }

    public int getVisionState() {
        return this.visionState;
    }

    public void setVisionState(int i) {
        this.visionState = i;
    }

    public int getCameraOn() {
        return this.cameraOn;
    }

    public void setCameraOn(int i) {
        this.cameraOn = i;
    }

    public int getOsdLogo() {
        return this.osdLogo;
    }

    public void setOsdLogo(int i) {
        this.osdLogo = i;
    }

    public void setDeviceModel(String str) {
        this.deviceModel = str;
    }

    public String getDeviceModel() {
        return this.deviceModel;
    }

    public int getPirState() {
        return this.pirState;
    }

    public void setPirState(int i) {
        this.pirState = i;
    }

    public int getPirSen() {
        return this.pirSen;
    }

    public void setPirSen(int i) {
        this.pirSen = i;
    }

    public int getClipLength() {
        return this.clipLength;
    }

    public void setClipLength(int i) {
        this.clipLength = i;
    }

    public int getReTrigger() {
        return this.reTrigger;
    }

    public void setReTrigger(int i) {
        this.reTrigger = i;
    }

    public int getWorkMode() {
        return this.workMode;
    }

    public void setWorkMode(int i) {
        this.workMode = i;
    }

    public int getSpeakerState() {
        return this.speakerState;
    }

    public void setSpeakerState(int i) {
        this.speakerState = i;
    }

    public int getMicState() {
        return this.micState;
    }

    public void setMicState(int i) {
        this.micState = i;
    }

    public int getSpeakerVol() {
        return this.speakerVol;
    }

    public void setSpeakerVol(int i) {
        this.speakerVol = i;
    }

    public int getSpeakerAlarmVol() {
        return this.speakerAlarmVol;
    }

    public void setSpeakerAlarmVol(int i) {
        this.speakerAlarmVol = i;
    }

    public long getSnoozedStart() {
        return this.snoozedStart;
    }

    public void setSnoozedStart(long j) {
        this.snoozedStart = j;
    }

    public long getSnoozedEnd() {
        return this.snoozedEnd;
    }

    public void setSnoozedEnd(long j) {
        this.snoozedEnd = j;
    }

    public int getChargeMode() {
        return this.chargeMode;
    }

    public void setChargeMode(int i) {
        this.chargeMode = i;
    }

    public int getSceneMode() {
        return this.sceneMode;
    }

    public void setSceneMode(int i) {
        this.sceneMode = i;
    }

    public int getEventNum() {
        return this.eventNum;
    }

    public void setEventNum(int i) {
        this.eventNum = i;
    }

    public int getLatestVersion() {
        return this.latestVersion;
    }

    public void setLatestVersion(int i) {
        this.latestVersion = i;
    }

    public int getMotion() {
        return this.motion;
    }

    public void setMotion(int i) {
        this.motion = i;
    }

    public int getUsbStatus() {
        return this.usbStatus;
    }

    public void setUsbStatus(int i) {
        this.usbStatus = i;
    }

    public String getP2pPassword() {
        return this.p2pPassword;
    }

    public void setP2pPassword(String str) {
        this.p2pPassword = str;
    }

    public int getSnoozed() {
        return this.snoozed;
    }

    public void setSnoozed(int i) {
        this.snoozed = i;
    }

    public int getDeviceType() {
        return this.deviceType;
    }

    public void setDeviceType(int i) {
        this.deviceType = i;
    }

    public String getServiceString() {
        return this.serviceString;
    }

    public void setServiceString(String str) {
        this.serviceString = str;
    }

    public int getCameraChannel() {
        return this.cameraChannel;
    }

    public void setCameraChannel(int i) {
        this.cameraChannel = i;
    }

    public String getDeviceDid() {
        return this.deviceDid;
    }

    public void setDeviceDid(String str) {
        this.deviceDid = str;
    }

    public String getPic() {
        return this.pic;
    }

    public void setPic(String str) {
        this.pic = str;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public int getBattery() {
        return this.battery;
    }

    public void setBattery(int i) {
        this.battery = i;
    }

    public int getWifi() {
        return this.wifi;
    }

    public void setWifi(int i) {
        this.wifi = i;
    }

    public int getEvent() {
        return this.event;
    }

    public void setEvent(int i) {
        this.event = i;
    }

    public String getDeviceSn() {
        return this.deviceSn;
    }

    public void setDeviceSn(String str) {
        this.deviceSn = str;
    }

    public int getCardState() {
        return this.cardState;
    }

    public void setCardState(int i) {
        this.cardState = i;
    }

    public int getRecordState() {
        return this.recordState;
    }

    public void setRecordState(int i) {
        this.recordState = i;
    }

    public int getPushState() {
        return this.pushState;
    }

    public void setPushState(int i) {
        this.pushState = i;
    }

    public void setIpAddr(String str) {
        this.ipAddr = str;
    }

    public String getIpAddr() {
        return this.ipAddr;
    }

    public void setMacAddr(String str) {
        this.macAddr = str;
    }

    public String getMacAddr() {
        return this.macAddr;
    }

    public String toString() {
        return "DeviceInfo{deviceModel = " + this.deviceModel + ", name = " + this.name + ", battery = " + this.battery + ", wifi = " + this.wifi + ", event = " + this.event + ", deviceSn = " + this.deviceSn + ", pic = " + this.pic + ", deviceDid = " + this.deviceDid + ", cameraChannel = " + this.cameraChannel + ", serviceString = " + this.serviceString + ", deviceType = " + this.deviceType + ", snoozed = " + this.snoozed + ", shareLevel = " + this.shareLevel + ", p2pPassword = " + this.p2pPassword + ", cardState = " + this.cardState + ", ipAddr = " + this.ipAddr + ", macAddr = " + this.macAddr + '}';
    }
}
