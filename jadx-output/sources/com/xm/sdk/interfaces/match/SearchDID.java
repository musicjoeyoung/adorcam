package com.xm.sdk.interfaces.match;

import com.xm.sdk.bean.DevSearchInfo;
import com.xm.sdk.bean.c;
import com.xm.sdk.interfaces.SearchDIDListener;
import com.xm.sdk.log.XMLog;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class SearchDID {
    public static final String DEST_IP = "255.255.255.255";
    public static final int DEST_PORT = 5001;
    public static boolean isSearch;
    static byte[] j = new byte[500];
    private static DatagramPacket k;
    private static DatagramSocket l;
    static DatagramPacket m;
    private SearchDIDListener a;
    long b;
    String c;
    int f;
    b g;
    a h;
    c d = new c();
    String e = "";
    ArrayList<DevSearchInfo> i = new ArrayList<>();

    class a extends Thread {
        a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            byte[] bArr = new byte[500];
            SearchDID.m = new DatagramPacket(bArr, 500);
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (SearchDID.isSearch) {
                try {
                    Thread.sleep(200L);
                    try {
                        SearchDID.l.setSoTimeout(1000);
                    } catch (SocketException unused) {
                    }
                    try {
                        SearchDID.l.receive(SearchDID.m);
                    } catch (IOException unused2) {
                    }
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                int length = SearchDID.m.getLength();
                byte[] bArr2 = new byte[length];
                System.arraycopy(bArr, 0, bArr2, 0, length);
                byte[] bArr3 = new byte[4];
                System.arraycopy(bArr, 0, bArr3, 0, 4);
                int iA = com.xm.sdk.a.a.a(bArr3);
                if (iA == 1437226410) {
                    DevSearchInfo info = SearchDID.getInfo(bArr2);
                    if (SearchDID.this.a(info)) {
                        SearchDID.this.a.onSearchNewDevice(info);
                    }
                } else if (iA == 296362683) {
                    SearchDID.this.d.a(bArr2);
                    SearchDID searchDID = SearchDID.this;
                    com.xm.sdk.interfaces.match.a aVarA = searchDID.a(searchDID.d.a(16));
                    if (aVarA != null && aVarA.b() > 0) {
                        SearchDID.this.a(aVarA.a(), SearchDID.this.d.a(aVarA.b()));
                    }
                }
                if (System.currentTimeMillis() - jCurrentTimeMillis > SearchDID.this.b) {
                    SearchDID.isSearch = false;
                    SearchDID.l.close();
                    SearchDID.this.a.onSearchTimeOut();
                    XMLog.log(2, "udpPacket Thread-->over");
                }
            }
        }
    }

    class b extends Thread {
        b() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            byte[] bArrA;
            try {
                SearchDID searchDID = SearchDID.this;
                int i = searchDID.f;
                if (i > 0 || searchDID.c != null) {
                    String str = searchDID.c;
                    bArrA = str != null ? com.xm.sdk.struct.a.a(searchDID.e, i, str) : com.xm.sdk.struct.a.a(searchDID.e, i);
                } else {
                    bArrA = com.xm.sdk.struct.a.a(searchDID.e);
                }
                SearchDID.k.setData(bArrA);
                SearchDID.k.setLength(bArrA.length);
                SearchDID.k.setPort(5001);
                SearchDID.k.setAddress(InetAddress.getByName(SearchDID.DEST_IP));
                int i2 = (int) (SearchDID.this.b / 200);
                if (i2 <= 0) {
                    i2 = 20;
                }
                while (SearchDID.isSearch) {
                    SearchDID.l.send(SearchDID.k);
                    Thread.sleep(200L);
                    i2--;
                    if (i2 <= 0) {
                        return;
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    static {
        byte[] bArr = j;
        k = new DatagramPacket(bArr, bArr.length);
        m = null;
    }

    public SearchDID(SearchDIDListener searchDIDListener) {
        this.a = searchDIDListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public com.xm.sdk.interfaces.match.a a(byte[] bArr) {
        com.xm.sdk.interfaces.match.a aVar = new com.xm.sdk.interfaces.match.a();
        byte[] bArr2 = new byte[4];
        System.arraycopy(bArr, 0, bArr2, 0, 4);
        if (com.xm.sdk.a.a.a(bArr2) != 296362683) {
            return null;
        }
        byte[] bArr3 = new byte[4];
        System.arraycopy(bArr, 4, bArr3, 0, 4);
        aVar.a(com.xm.sdk.a.a.a(bArr3));
        byte[] bArr4 = new byte[4];
        System.arraycopy(bArr, 8, bArr4, 0, 4);
        aVar.b(com.xm.sdk.a.a.a(bArr4));
        byte[] bArr5 = new byte[4];
        System.arraycopy(bArr, 12, bArr5, 0, 4);
        aVar.c(com.xm.sdk.a.a.a(bArr5));
        return aVar;
    }

    private void a() {
        try {
            l = new DatagramSocket();
            b bVar = new b();
            this.g = bVar;
            bVar.start();
            a aVar = new a();
            this.h = aVar;
            aVar.start();
        } catch (SocketException e) {
            e.printStackTrace();
            XMLog.log(5, "Search online device-->error:" + e.getMessage());
            isSearch = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(int i, byte[] bArr) {
        byte[] bArr2 = new byte[32];
        System.arraycopy(bArr, 0, bArr2, 0, 32);
        XMLog.log("cmd type --->" + i);
        try {
            String strTrim = new String(bArr2, "utf-8").trim();
            XMLog.log(2, "get SN-->" + strTrim);
            DevSearchInfo devSearchInfo = new DevSearchInfo();
            devSearchInfo.sn = strTrim;
            devSearchInfo.setmDID(strTrim);
            if (bArr.length > 32 && i == 513) {
                byte[] bArr3 = new byte[4];
                System.arraycopy(bArr, 32, bArr3, 0, 4);
                int iA = com.xm.sdk.a.a.a(bArr3);
                XMLog.log("类型----》" + iA);
                devSearchInfo.setType(iA);
            }
            if (!a(devSearchInfo)) {
                return true;
            }
            this.a.onSearchNewDevice(devSearchInfo);
            return true;
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(DevSearchInfo devSearchInfo) {
        if (devSearchInfo == null) {
            return false;
        }
        for (int i = 0; i < this.i.size(); i++) {
            if (this.i.get(i).getDID().equals(devSearchInfo.getDID())) {
                XMLog.log(2, "exist id-->" + devSearchInfo.getDID());
                return false;
            }
        }
        this.i.add(devSearchInfo);
        return true;
    }

    public static final String byte2hex(byte[] bArr) {
        StringBuilder sb;
        if (bArr == null) {
            throw new IllegalArgumentException("Argument b ( byte array ) is null! ");
        }
        String string = "";
        for (byte b2 : bArr) {
            String hexString = Integer.toHexString(b2 & 255);
            if (hexString.length() == 1) {
                sb = new StringBuilder();
                sb.append(string);
                string = "0";
            } else {
                sb = new StringBuilder();
            }
            sb.append(string);
            sb.append(hexString);
            string = sb.toString();
        }
        return string.toUpperCase();
    }

    public static DevSearchInfo getInfo(byte[] bArr) {
        String str;
        DevSearchInfo devSearchInfo = new DevSearchInfo();
        byte[] bArr2 = new byte[4];
        System.arraycopy(bArr, 0, bArr2, 0, 4);
        if (com.xm.sdk.a.a.a(bArr2) != 1437226410) {
            str = "get info error-->Parsing error," + byte2hex(bArr);
        } else {
            byte[] bArr3 = new byte[2];
            System.arraycopy(bArr, 4, bArr3, 0, 2);
            if (com.xm.sdk.a.a.c(bArr3) > 0) {
                System.arraycopy(bArr, 6, new byte[1], 0, 1);
                System.arraycopy(bArr, 7, new byte[1], 0, 1);
                byte[] bArr4 = new byte[32];
                System.arraycopy(bArr, 8, bArr4, 0, 32);
                try {
                    devSearchInfo.setmDID(new String(bArr4, "utf-8").trim());
                } catch (UnsupportedEncodingException e) {
                    e.printStackTrace();
                    XMLog.log(e);
                }
                int i = 40;
                if (bArr.length > 110) {
                    XMLog.log("data.length ---->" + bArr.length);
                    byte[] bArr5 = new byte[32];
                    System.arraycopy(bArr, 40, bArr5, 0, 32);
                    try {
                        devSearchInfo.sn = new String(bArr5, "utf-8").trim();
                        XMLog.log("bean.sn ---->" + devSearchInfo.sn);
                    } catch (UnsupportedEncodingException e2) {
                        e2.printStackTrace();
                        XMLog.log(e2);
                    }
                    i = 72;
                }
                byte[] bArr6 = new byte[16];
                System.arraycopy(bArr, i, bArr6, 0, 16);
                devSearchInfo.setmIP(new String(bArr6).trim());
                byte[] bArr7 = new byte[16];
                System.arraycopy(bArr, i + 16, bArr7, 0, 16);
                devSearchInfo.setmDevType(new String(bArr7).trim());
                byte[] bArr8 = new byte[16];
                System.arraycopy(bArr, i + 32, bArr8, 0, 16);
                devSearchInfo.setmVersion(new String(bArr8).trim());
                byte[] bArr9 = new byte[4];
                System.arraycopy(bArr, i + 48, bArr9, 0, 4);
                devSearchInfo.setmOLine(com.xm.sdk.a.a.a(bArr9));
                return devSearchInfo;
            }
            str = "get info size--> <=0";
        }
        XMLog.log(5, str);
        return null;
    }

    public void startSearch() {
        this.b = 6000L;
        isSearch = true;
        this.i = new ArrayList<>();
        this.d.a();
        a();
    }

    public void startSearch(long j2) {
        this.b = j2;
        isSearch = true;
        this.i = new ArrayList<>();
        a();
    }

    public void startSearch(String str) {
        this.b = 6000L;
        isSearch = true;
        this.i = new ArrayList<>();
        this.e = str;
        this.d.a();
        a();
    }

    public void startSearch(String str, int i) {
        this.b = 6000L;
        isSearch = true;
        this.i = new ArrayList<>();
        this.e = str;
        this.d.a();
        this.f = i;
        this.c = null;
        a();
    }

    public void startSearch(String str, int i, String str2) {
        this.b = 6000L;
        isSearch = true;
        this.i = new ArrayList<>();
        this.e = str;
        this.d.a();
        this.f = i;
        this.c = str2;
        a();
    }

    public void stopSearch() {
        isSearch = false;
    }
}
