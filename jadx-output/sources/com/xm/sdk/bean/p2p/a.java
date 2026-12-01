package com.xm.sdk.bean.p2p;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static c a(String str) {
        c cVar = new c();
        cVar.d("https://api.cn.xmitech.net/v1/mqtt/hook/wakeup/app_key");
        cVar.a(System.currentTimeMillis());
        cVar.a("syxobvnYdw6M1wRV");
        cVar.c(str);
        StringBuilder sb = new StringBuilder();
        sb.append(com.xm.sdk.c.a.a(str + cVar.d() + "syxobvnYdw6M1wRVsiq4QF7AkEJRUCvG672voajDJCArTXPZ"));
        sb.append("");
        cVar.b(sb.toString().toLowerCase());
        return cVar;
    }

    public static c a(String str, String str2) {
        str.hashCode();
        str.hashCode();
        switch (str) {
            case "EBGDEJBJKEJLGHJKEIHCFMEDHENOHINHHHFOBCCGAAJOLJKNDIAFDDPGGELGIGLNAJNDKJCNPJNDAL":
            case "EBGDEJBJKGJFGJJGEFGAFCENHIMKHEJMCAEIFNCGAAMFLEOACHAOGMLGHPPAIDKNFLJNKPGHOPNPEICFMPNCJJEHJHPGENCEAC":
            case "EBGJEBBBKAJIGEJCFIHKFCFACEJAHCNIDFEDBAHLAGNKKNOADHFPCMLJHNLDMOKDEIJAKCDKKIIFBCHONEMGNFAJJOOLEKCCEBCCHGFEMNKOFFGJ":
            case "EBGDEJBJKGJFGJJGEFGAFCENHIMKHENIGBFHBDCHABJFLIKMDHADDFPAGILIIILIAINCKBDPOMNMBACFIN":
                return a(str2);
            default:
                return null;
        }
    }
}
