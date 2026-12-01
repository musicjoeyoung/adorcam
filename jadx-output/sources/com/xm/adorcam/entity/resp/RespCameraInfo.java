package com.xm.adorcam.entity.resp;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public class RespCameraInfo implements Serializable {
    private int camera_channel;
    private RespCameraCodec camera_codec;
    private String camera_model;
    private String camera_name;
    private boolean camera_online;
    private String camera_sn;
    private int camera_type;
    private int charge_mode;
    private int cloud_status;
    private String device_did;
    private String device_sn;
    private int event_num;
    private int light_status;
    private int mirror_mode;
    private int online_status;
    private int radar_sen;
    private int tamper_state;
    private int wide_dyna_range;
    private int company_logo = -1;
    private int osd_logo = -1;
    private int camera_on = -1;
    private int mic_state = -1;
    private int speaker_state = -1;
    private int speaker_vol = -1;
    private int speaker_alarm_vol = -1;
    private int mic_vol = -1;
    private int vision_state = -1;
    private int spotlight_bri = -1;
    private int work_mode = -1;
    private int clip_length = -1;
    private int re_trigger = -1;
    private int pir_state = -1;
    private int pir_sen = -1;
    private int pir_detect_type = -1;
    private int radar_status = -1;
    private int scene_mode = -1;
    private int record_state = -1;
    private int push_state = -1;
    private int camera_alarm_state = -1;
    private int base_alarm_state = -1;
    private int battery = -1;
    private int wifi_signal = -200;
    private int usb_status = 0;
    private int video_quality = -1;
    private int video_width = -1;
    private int video_height = -1;
    private int snoozed_state = -1;
    private long snoozed_start = 0;
    private long snoozed_end = 0;

    public int getCloud_status() {
        return this.cloud_status;
    }

    public void setCloud_status(int i) {
        this.cloud_status = i;
    }

    public int getOnline_status() {
        return this.online_status;
    }

    public void setOnline_status(int i) {
        this.online_status = i;
    }

    public int getCharge_mode() {
        return this.charge_mode;
    }

    public void setCharge_mode(int i) {
        this.charge_mode = i;
    }

    public int getMirror_mode() {
        return this.mirror_mode;
    }

    public void setMirror_mode(int i) {
        this.mirror_mode = i;
    }

    public int getLight_status() {
        return this.light_status;
    }

    public void setLight_status(int i) {
        this.light_status = i;
    }

    public int getWide_dyna_range() {
        return this.wide_dyna_range;
    }

    public void setWide_dyna_range(int i) {
        this.wide_dyna_range = i;
    }

    public int getTamper_state() {
        return this.tamper_state;
    }

    public void setTamper_state(int i) {
        this.tamper_state = i;
    }

    public int getCamera_type() {
        return this.camera_type;
    }

    public void setCamera_type(int i) {
        this.camera_type = i;
    }

    public int getRadar_status() {
        return this.radar_status;
    }

    public void setRadar_status(int i) {
        this.radar_status = i;
    }

    public int getRadar_sen() {
        return this.radar_sen;
    }

    public void setRadar_sen(int i) {
        this.radar_sen = i;
    }

    public int getEvent_num() {
        return this.event_num;
    }

    public void setEvent_num(int i) {
        this.event_num = i;
    }

    public int getUsb_status() {
        return this.usb_status;
    }

    public void setUsb_status(int i) {
        this.usb_status = i;
    }

    public int getSnoozed_state() {
        return this.snoozed_state;
    }

    public void setSnoozed_state(int i) {
        this.snoozed_state = i;
    }

    public long getSnoozed_start() {
        return this.snoozed_start;
    }

    public void setSnoozed_start(long j) {
        this.snoozed_start = j;
    }

    public long getSnoozed_end() {
        return this.snoozed_end;
    }

    public void setSnoozed_end(long j) {
        this.snoozed_end = j;
    }

    public int getBattery() {
        return this.battery;
    }

    public void setBattery(int i) {
        this.battery = i;
    }

    public int getWifi_signal() {
        return this.wifi_signal;
    }

    public void setWifi_signal(int i) {
        this.wifi_signal = i;
    }

    public int getScene_mode() {
        return this.scene_mode;
    }

    public void setScene_mode(int i) {
        this.scene_mode = i;
    }

    public int getPir_state() {
        return this.pir_state;
    }

    public void setPir_state(int i) {
        this.pir_state = i;
    }

    public int getPir_sen() {
        return this.pir_sen;
    }

    public void setPir_sen(int i) {
        this.pir_sen = i;
    }

    public int getPir_detect_type() {
        return this.pir_detect_type;
    }

    public void setPir_detect_type(int i) {
        this.pir_detect_type = i;
    }

    public int getWork_mode() {
        return this.work_mode;
    }

    public void setWork_mode(int i) {
        this.work_mode = i;
    }

    public int getClip_length() {
        return this.clip_length;
    }

    public void setClip_length(int i) {
        this.clip_length = i;
    }

    public int getRe_trigger() {
        return this.re_trigger;
    }

    public void setRe_trigger(int i) {
        this.re_trigger = i;
    }

    public int getSpeaker_vol() {
        return this.speaker_vol;
    }

    public int getVideo_quality() {
        return this.video_quality;
    }

    public void setVideo_quality(int i) {
        this.video_quality = i;
    }

    public int getVideo_width() {
        return this.video_width;
    }

    public void setVideo_width(int i) {
        this.video_width = i;
    }

    public int getVideo_height() {
        return this.video_height;
    }

    public void setVideo_height(int i) {
        this.video_height = i;
    }

    public void setSpeaker_vol(int i) {
        this.speaker_vol = i;
    }

    public int getSpeaker_alarm_vol() {
        return this.speaker_alarm_vol;
    }

    public void setSpeaker_alarm_vol(int i) {
        this.speaker_alarm_vol = i;
    }

    public RespCameraCodec getCamera_codec() {
        return this.camera_codec;
    }

    public void setCamera_codec(RespCameraCodec respCameraCodec) {
        this.camera_codec = respCameraCodec;
    }

    public String getCamera_sn() {
        return this.camera_sn;
    }

    public void setCamera_sn(String str) {
        this.camera_sn = str;
    }

    public String getDevice_sn() {
        return this.device_sn;
    }

    public void setDevice_sn(String str) {
        this.device_sn = str;
    }

    public String getDevice_did() {
        return this.device_did;
    }

    public void setDevice_did(String str) {
        this.device_did = str;
    }

    public String getCamera_model() {
        return this.camera_model;
    }

    public void setCamera_model(String str) {
        this.camera_model = str;
    }

    public boolean isCamera_online() {
        return this.camera_online;
    }

    public void setCamera_online(boolean z) {
        this.camera_online = z;
    }

    public int getCamera_channel() {
        return this.camera_channel;
    }

    public void setCamera_channel(int i) {
        this.camera_channel = i;
    }

    public String getCamera_name() {
        return this.camera_name;
    }

    public void setCamera_name(String str) {
        this.camera_name = str;
    }

    public int getCompany_logo() {
        return this.company_logo;
    }

    public void setCompany_logo(int i) {
        this.company_logo = i;
    }

    public int getOsd_logo() {
        return this.osd_logo;
    }

    public void setOsd_logo(int i) {
        this.osd_logo = i;
    }

    public int getCamera_on() {
        return this.camera_on;
    }

    public void setCamera_on(int i) {
        this.camera_on = i;
    }

    public int getMic_state() {
        return this.mic_state;
    }

    public void setMic_state(int i) {
        this.mic_state = i;
    }

    public int getSpeaker_state() {
        return this.speaker_state;
    }

    public void setSpeaker_state(int i) {
        this.speaker_state = i;
    }

    public int getVision_state() {
        return this.vision_state;
    }

    public void setVision_state(int i) {
        this.vision_state = i;
    }

    public int getSpotlight_bri() {
        return this.spotlight_bri;
    }

    public void setSpotlight_bri(int i) {
        this.spotlight_bri = i;
    }

    public int getRecord_state() {
        return this.record_state;
    }

    public void setRecord_state(int i) {
        this.record_state = i;
    }

    public int getPush_state() {
        return this.push_state;
    }

    public void setPush_state(int i) {
        this.push_state = i;
    }

    public int getCamera_alarm_state() {
        return this.camera_alarm_state;
    }

    public void setCamera_alarm_state(int i) {
        this.camera_alarm_state = i;
    }

    public int getBase_alarm_state() {
        return this.base_alarm_state;
    }

    public void setBase_alarm_state(int i) {
        this.base_alarm_state = i;
    }

    public int getMic_vol() {
        return this.mic_vol;
    }

    public void setMic_vol(int i) {
        this.mic_vol = i;
    }

    public String toString() {
        return "RespCameraInfo{camera_channel=" + this.camera_channel + ", camera_name='" + this.camera_name + "', camera_model='" + this.camera_model + "', camera_online=" + this.camera_online + ", device_sn='" + this.device_sn + "', device_did='" + this.device_did + "', camera_sn='" + this.camera_sn + "', camera_codec=" + this.camera_codec + ", company_logo=" + this.company_logo + ", osd_logo=" + this.osd_logo + ", camera_on=" + this.camera_on + ", mic_state=" + this.mic_state + ", speaker_state=" + this.speaker_state + ", speaker_vol=" + this.speaker_vol + ", speaker_alarm_vol=" + this.speaker_alarm_vol + ", vision_state=" + this.vision_state + ", spotlight_bri=" + this.spotlight_bri + ", work_mode=" + this.work_mode + ", clip_length=" + this.clip_length + ", re_trigger=" + this.re_trigger + ", pir_state=" + this.pir_state + ", pir_sen=" + this.pir_sen + ", pir_detect_type=" + this.pir_detect_type + ", scene_mode=" + this.scene_mode + ", record_state=" + this.record_state + ", push_state=" + this.push_state + ", camera_alarm_state=" + this.camera_alarm_state + ", base_alarm_state=" + this.base_alarm_state + ", battery=" + this.battery + ", wifi_signal=" + this.wifi_signal + ", usb_status=" + this.usb_status + ", snoozed_state=" + this.snoozed_state + ", snoozed_start=" + this.snoozed_start + ", snoozed_end=" + this.snoozed_end + ", event_num=" + this.event_num + '}';
    }
}
