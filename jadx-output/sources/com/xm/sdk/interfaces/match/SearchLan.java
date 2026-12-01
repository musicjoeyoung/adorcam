package com.xm.sdk.interfaces.match;

import com.xm.sdk.bean.DevSearchInfo;
import com.xm.sdk.bean.c;
import com.xm.sdk.interfaces.SearchLanListener;
import com.xm.sdk.log.XMLog;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class SearchLan {
    public static final int DEST_PORT = 5001;
    static byte[] h = new byte[500];
    private static DatagramPacket i;
    public static boolean isSearch;
    private static DatagramSocket j;
    static DatagramPacket k;
    private SearchLanListener a;
    long b;
    private String d;
    b f;
    a g;
    c c = new c();
    String e = "";

    class a extends Thread {
        a() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            byte[] bArr = new byte[500];
            SearchLan.k = new DatagramPacket(bArr, 500);
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (SearchLan.isSearch) {
                try {
                    Thread.sleep(200L);
                    try {
                        SearchLan.j.setSoTimeout(1000);
                    } catch (SocketException unused) {
                    }
                    try {
                        SearchLan.j.receive(SearchLan.k);
                    } catch (IOException unused2) {
                    }
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                int length = SearchLan.k.getLength();
                byte[] bArr2 = new byte[length];
                System.arraycopy(bArr, 0, bArr2, 0, length);
                byte[] bArr3 = new byte[4];
                System.arraycopy(bArr, 0, bArr3, 0, 4);
                if (com.xm.sdk.a.a.a(bArr3) == 296362683) {
                    SearchLan.this.c.a(bArr2);
                    SearchLan searchLan = SearchLan.this;
                    com.xm.sdk.interfaces.match.a aVarA = searchLan.a(searchLan.c.a(16));
                    if (aVarA != null && aVarA.b() > 0) {
                        SearchLan.this.a(aVarA.a(), SearchLan.this.c.a(aVarA.b()));
                    }
                }
                if (System.currentTimeMillis() - jCurrentTimeMillis > SearchLan.this.b) {
                    SearchLan.isSearch = false;
                    XMLog.log(2, "udpPacket Thread-->over");
                }
            }
            if (SearchLan.j != null) {
                SearchLan.j.close();
            }
            if (SearchLan.this.a != null) {
                SearchLan.this.a.onSearchTimeOut();
            }
        }
    }

    class b extends Thread {
        b() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                byte[] bArrB = com.xm.sdk.struct.a.b(SearchLan.this.e);
                SearchLan.i.setData(bArrB);
                SearchLan.i.setLength(bArrB.length);
                SearchLan.i.setPort(5001);
                SearchLan.i.setAddress(InetAddress.getByName(SearchLan.this.d));
                int i = (int) (SearchLan.this.b / 500);
                if (i <= 0) {
                    i = 20;
                }
                while (SearchLan.isSearch) {
                    SearchLan.j.send(SearchLan.i);
                    Thread.sleep(500L);
                    i--;
                    if (i <= 0) {
                        return;
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    static {
        byte[] bArr = h;
        i = new DatagramPacket(bArr, bArr.length);
        k = null;
    }

    public SearchLan(SearchLanListener searchLanListener) {
        new ArrayList();
        this.a = searchLanListener;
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
            j = new DatagramSocket();
            b bVar = new b();
            this.f = bVar;
            bVar.start();
            a aVar = new a();
            this.g = aVar;
            aVar.start();
        } catch (SocketException e) {
            e.printStackTrace();
            XMLog.log(5, "Search online device-->error:" + e.getMessage());
            isSearch = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(int i2, byte[] bArr) {
        if (i2 != 279) {
            return true;
        }
        try {
            this.a.onSearchLan(new String(bArr, "utf-8").trim());
            stopSearch();
            return true;
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return true;
        }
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
                int i2 = 40;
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
                    i2 = 72;
                }
                byte[] bArr6 = new byte[16];
                System.arraycopy(bArr, i2, bArr6, 0, 16);
                devSearchInfo.setmIP(new String(bArr6).trim());
                byte[] bArr7 = new byte[16];
                System.arraycopy(bArr, i2 + 16, bArr7, 0, 16);
                devSearchInfo.setmDevType(new String(bArr7).trim());
                byte[] bArr8 = new byte[16];
                System.arraycopy(bArr, i2 + 32, bArr8, 0, 16);
                devSearchInfo.setmVersion(new String(bArr8).trim());
                byte[] bArr9 = new byte[4];
                System.arraycopy(bArr, i2 + 48, bArr9, 0, 4);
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
        this.c.a();
        a();
    }

    public void startSearch(String str, String str2) {
        this.b = 6000L;
        isSearch = true;
        new ArrayList();
        this.d = str;
        this.e = str2;
        this.c.a();
        a();
    }

    public void stopSearch() {
        isSearch = false;
    }
}
