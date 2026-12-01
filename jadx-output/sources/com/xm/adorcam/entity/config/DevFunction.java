package com.xm.adorcam.entity.config;

/* JADX INFO: loaded from: classes2.dex */
public class DevFunction {
    private boolean audio;
    private boolean autoNight;
    private boolean cameraOn;
    private boolean deviceInfo;
    private boolean deviceName;
    private boolean indicatorLight;
    private boolean motion;
    private boolean mountGuide;
    private boolean network;
    private boolean nightVision;
    private boolean power;
    private boolean quality;
    private boolean reboot;
    private boolean remove;
    private boolean snooze;
    private boolean spotlight;
    private boolean storage;
    private boolean time;
    private int watermark;
    private boolean wideDynaRange;

    public boolean isIndicatorLight() {
        return this.indicatorLight;
    }

    public void setIndicatorLight(boolean z) {
        this.indicatorLight = z;
    }

    public boolean isWideDynaRange() {
        return this.wideDynaRange;
    }

    public void setWideDynaRange(boolean z) {
        this.wideDynaRange = z;
    }

    public int getWatermark() {
        return this.watermark;
    }

    public void setWatermark(int i) {
        this.watermark = i;
    }

    public boolean isCameraOn() {
        return this.cameraOn;
    }

    public void setCameraOn(boolean z) {
        this.cameraOn = z;
    }

    public boolean isNetwork() {
        return this.network;
    }

    public void setNetwork(boolean z) {
        this.network = z;
    }

    public boolean isDeviceName() {
        return this.deviceName;
    }

    public void setDeviceName(boolean z) {
        this.deviceName = z;
    }

    public boolean isAutoNight() {
        return this.autoNight;
    }

    public void setAutoNight(boolean z) {
        this.autoNight = z;
    }

    public boolean isSnooze() {
        return this.snooze;
    }

    public void setSnooze(boolean z) {
        this.snooze = z;
    }

    public boolean isSpotlight() {
        return this.spotlight;
    }

    public void setSpotlight(boolean z) {
        this.spotlight = z;
    }

    public boolean isPower() {
        return this.power;
    }

    public void setPower(boolean z) {
        this.power = z;
    }

    public boolean isQuality() {
        return this.quality;
    }

    public void setQuality(boolean z) {
        this.quality = z;
    }

    public boolean isMotion() {
        return this.motion;
    }

    public void setMotion(boolean z) {
        this.motion = z;
    }

    public boolean isNightVision() {
        return this.nightVision;
    }

    public void setNightVision(boolean z) {
        this.nightVision = z;
    }

    public boolean isAudio() {
        return this.audio;
    }

    public void setAudio(boolean z) {
        this.audio = z;
    }

    public boolean isDeviceInfo() {
        return this.deviceInfo;
    }

    public void setDeviceInfo(boolean z) {
        this.deviceInfo = z;
    }

    public boolean isMountGuide() {
        return this.mountGuide;
    }

    public void setMountGuide(boolean z) {
        this.mountGuide = z;
    }

    public boolean isRemove() {
        return this.remove;
    }

    public void setRemove(boolean z) {
        this.remove = z;
    }

    public boolean isReboot() {
        return this.reboot;
    }

    public void setReboot(boolean z) {
        this.reboot = z;
    }

    public boolean isTime() {
        return this.time;
    }

    public void setTime(boolean z) {
        this.time = z;
    }

    public boolean isStorage() {
        return this.storage;
    }

    public void setStorage(boolean z) {
        this.storage = z;
    }

    public String toString() {
        return "DevFunction{cameraOn=" + this.cameraOn + ", network=" + this.network + ", deviceName=" + this.deviceName + ", autoNight=" + this.autoNight + ", snooze=" + this.snooze + ", spotlight=" + this.spotlight + ", power=" + this.power + ", quality=" + this.quality + ", motion=" + this.motion + ", watermark=" + this.watermark + ", nightVision=" + this.nightVision + ", audio=" + this.audio + ", deviceInfo=" + this.deviceInfo + ", mountGuide=" + this.mountGuide + ", remove=" + this.remove + ", reboot=" + this.reboot + ", time=" + this.time + ", storage=" + this.storage + '}';
    }
}
