package com.p2p.pppp_api;

/* JADX INFO: loaded from: classes3.dex */
public class st_PPCS_NetInfo {
    byte bFlagInternet = 0;
    byte bFlagHostResolved = 0;
    byte bFlagServerHello = 0;
    byte NAT_Type = 0;
    byte[] MyLanIP = new byte[16];
    byte[] MyWanIP = new byte[16];

    public String getMyLanIP() {
        return st_PPCS_Session.bytes2Str(this.MyLanIP);
    }

    public String getMyWanIP() {
        return st_PPCS_Session.bytes2Str(this.MyWanIP);
    }
}
