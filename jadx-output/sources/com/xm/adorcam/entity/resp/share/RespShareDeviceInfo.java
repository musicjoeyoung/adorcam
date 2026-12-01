package com.xm.adorcam.entity.resp.share;

import com.xm.adorcam.entity.resp.DeviceInfoJson;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class RespShareDeviceInfo implements Serializable {
    private boolean added;
    private List<DeviceInfoJson> camera_list;
    private boolean deviceBox;
    private boolean deviceSelect;
    private String device_did;
    private String device_name;
    private String device_sn;
    private int device_type;
    private boolean selectBox;

    public boolean isSelectBox() {
        return this.selectBox;
    }

    public void setSelectBox(boolean z) {
        this.selectBox = z;
    }

    public String getDevice_name() {
        return this.device_name;
    }

    public void setDevice_name(String str) {
        this.device_name = str;
    }

    public boolean isDeviceBox() {
        return this.deviceBox;
    }

    public void setDeviceBox(boolean z) {
        this.deviceBox = z;
    }

    public boolean isDeviceSelect() {
        return this.deviceSelect;
    }

    public void setDeviceSelect(boolean z) {
        this.deviceSelect = z;
    }

    public boolean isAdded() {
        return this.added;
    }

    public void setAdded(boolean z) {
        this.added = z;
    }

    public String getDevice_did() {
        return this.device_did;
    }

    public void setDevice_did(String str) {
        this.device_did = str;
    }

    public String getDevice_sn() {
        return this.device_sn;
    }

    public void setDevice_sn(String str) {
        this.device_sn = str;
    }

    public int getDevice_type() {
        return this.device_type;
    }

    public void setDevice_type(int i) {
        this.device_type = i;
    }

    public List<DeviceInfoJson> getCamera_list() {
        return this.camera_list;
    }

    public void setCamera_list(List<DeviceInfoJson> list) {
        this.camera_list = list;
    }
}
