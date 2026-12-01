package com.xm.adorcam.entity;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public class PlayHistoryInfo implements Serializable {
    private int camera_channel;
    private String camera_sn;
    private String device_did;
    private long end_time;
    private long event_id;
    private int event_type;
    private String file_date;
    private boolean local_state;
    private String service_string;
    private long start_time;

    public String getService_string() {
        return this.service_string;
    }

    public void setService_string(String str) {
        this.service_string = str;
    }

    public String getFile_date() {
        return this.file_date;
    }

    public void setFile_date(String str) {
        this.file_date = str;
    }

    public String getDevice_did() {
        return this.device_did;
    }

    public void setDevice_did(String str) {
        this.device_did = str;
    }

    public long getEvent_id() {
        return this.event_id;
    }

    public void setEvent_id(long j) {
        this.event_id = j;
    }

    public int getEvent_type() {
        return this.event_type;
    }

    public void setEvent_type(int i) {
        this.event_type = i;
    }

    public String getCamera_sn() {
        return this.camera_sn;
    }

    public void setCamera_sn(String str) {
        this.camera_sn = str;
    }

    public long getStart_time() {
        return this.start_time;
    }

    public void setStart_time(long j) {
        this.start_time = j;
    }

    public long getEnd_time() {
        return this.end_time;
    }

    public void setEnd_time(long j) {
        this.end_time = j;
    }

    public boolean isLocal_state() {
        return this.local_state;
    }

    public void setLocal_state(boolean z) {
        this.local_state = z;
    }

    public int getCamera_channel() {
        return this.camera_channel;
    }

    public void setCamera_channel(int i) {
        this.camera_channel = i;
    }
}
