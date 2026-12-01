package com.xm.sdk.apis;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.p2p.pppp_api.PPCS_APIs;
import com.p2p.pppp_api.st_PPCS_Session;
import com.xiaomi.mipush.sdk.Constants;
import com.xm.sdk.bean.CameraSceneInfo;
import com.xm.sdk.bean.ParamConnectDev;
import com.xm.sdk.bean.ParamConnectP2P;
import com.xm.sdk.bean.ParamInitDev;
import com.xm.sdk.bean.SystemUtil;
import com.xm.sdk.bean.p2p.ConnectInfo;
import com.xm.sdk.bean.p2p.P2PInfo;
import com.xm.sdk.bean.p2p.ResponseInfo;
import com.xm.sdk.callback.OnCustomReadCallback;
import com.xm.sdk.callback.OnCustomSendCallback;
import com.xm.sdk.callback.OnJpegStreamCallback;
import com.xm.sdk.callback.SignaCallback;
import com.xm.sdk.interfaces.av.AVDataFilter;
import com.xm.sdk.interfaces.av.StreamListener;
import com.xm.sdk.log.XMLog;
import com.xm.sdk.struct.APPToDevS;
import com.xm.sdk.struct.stream.AVStreamHeader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.List;
import java.util.Queue;
import kotlin.UShort;
import org.eclipse.paho.client.mqttv3.DisconnectedBufferOptions;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    SignaCallback A;
    boolean B;
    int H;
    boolean K;
    private c M;
    private Handler O;
    d P;
    OnCustomReadCallback Q;
    private f R;
    boolean S;
    private OnJpegStreamCallback W;
    private com.xm.sdk.interfaces.a X;
    private int b;
    private String c;
    private String d;
    StreamListener f;
    com.xm.sdk.interfaces.av.c g;
    com.xm.sdk.interfaces.av.a h;
    com.xm.sdk.interfaces.av.e i;
    com.xm.sdk.interfaces.av.d j;
    k k;
    g l;
    h m;
    l n;
    j o;
    i p;
    ConnectInfo y;
    AVDataFilter z;
    private int a = -1;
    private HashMap<Integer, ResponseInfo> e = new HashMap<>();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    boolean f1130q = false;
    boolean r = false;
    boolean s = false;
    boolean t = false;
    boolean u = false;
    boolean v = false;
    boolean w = false;
    private boolean x = true;
    com.xm.sdk.bean.a C = new com.xm.sdk.bean.a();
    Queue<Object> D = new ArrayDeque();
    com.xm.sdk.bean.b<Object> E = new com.xm.sdk.bean.b<>();
    boolean F = false;
    int G = 1;
    int I = 0;
    byte[] J = null;
    byte[] L = com.xm.sdk.a.a.a(1437226410);
    int N = 0;
    int T = 0;
    boolean U = false;
    private e V = new e(this, null);

    class a extends Handler {
        a() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            JSONObject jSONObject;
            b bVar;
            SignaCallback signaCallback;
            super.handleMessage(message);
            Bundle data = message.getData();
            int i = data.getInt("valueType");
            int i2 = data.getInt("cmdCode");
            byte[] byteArray = data.getByteArray("DataBuff");
            try {
                if (i == 1437226410) {
                    if (byteArray == null) {
                        b bVar2 = b.this;
                        bVar2.A.callbackAPPToDev(bVar2.d, i2, new JSONObject());
                        return;
                    }
                    String str = new String(byteArray, "utf-8");
                    if (str.equals("")) {
                        return;
                    }
                    JSONObject jSONObject2 = new JSONObject(str);
                    b bVar3 = b.this;
                    bVar3.A.callbackAPPToDev(bVar3.d, i2, jSONObject2);
                    return;
                }
                if (i == 1438340539 && b.this.a(i2)) {
                    String string = byteArray == null ? new JSONObject().toString() : new String(byteArray, "utf-8");
                    if (string == null || string.equals("")) {
                        jSONObject = new JSONObject();
                        bVar = b.this;
                        signaCallback = bVar.A;
                    } else {
                        jSONObject = new JSONObject(string);
                        bVar = b.this;
                        signaCallback = bVar.A;
                    }
                    signaCallback.callbackDevToAPP(bVar.d, i2, jSONObject);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.xm.sdk.apis.b$b, reason: collision with other inner class name */
    class RunnableC0083b implements Runnable {
        final /* synthetic */ ParamConnectP2P a;
        final /* synthetic */ ParamConnectDev b;

        RunnableC0083b(b bVar, ParamConnectP2P paramConnectP2P, ParamConnectDev paramConnectDev) {
            this.a = paramConnectP2P;
            this.b = paramConnectDev;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            com.xm.sdk.bean.p2p.c cVarA = com.xm.sdk.bean.p2p.a.a(this.a.getServiceString(), this.b.getUserName());
            if (cVarA != null) {
                try {
                    com.xm.sdk.b.a.a(cVarA);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    class c {
        c(b bVar) {
        }
    }

    class d implements Runnable {
        byte[] d;
        int[] e;
        AVStreamHeader f;
        public boolean a = false;
        byte[] b = new byte[24];
        int[] c = {24};
        private int g = 1;

        d() {
        }

        private void a(int i, int i2, int i3) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("CommId", i);
                if (i == 1 || i == 2) {
                    jSONObject.put("TotalPacket", i2);
                    jSONObject.put("CurPacket", i3);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            b.this.sendCustomCommandID(9999, jSONObject.toString().getBytes());
        }

        @Override // java.lang.Runnable
        public void run() {
            while (this.a) {
                if (b.this.a > 0) {
                    int[] iArr = new int[1];
                    if (PPCS_APIs.PPCS_Check_Buffer(b.this.a, (byte) 3, new int[1], iArr) >= 0) {
                        AVStreamHeader aVStreamHeader = this.f;
                        if (aVStreamHeader == null && iArr[0] >= 24) {
                            PPCS_APIs.PPCS_Read(b.this.a, (byte) 3, this.b, this.c, 1000);
                            AVStreamHeader aVStreamHeaderB = com.xm.sdk.struct.a.b(this.b);
                            this.f = aVStreamHeaderB;
                            if (aVStreamHeaderB == null) {
                                a(0, 0, 0);
                            }
                        } else if (aVStreamHeader == null || iArr[0] < aVStreamHeader.m_PacketDataSize) {
                            try {
                                Thread.sleep(100L);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                        } else {
                            XMLog.log("cur >>> " + this.f.m_CurPacketNum);
                            int i = this.f.m_PacketDataSize;
                            this.d = new byte[i];
                            this.e = new int[]{i};
                            PPCS_APIs.PPCS_Read(b.this.a, (byte) 3, this.d, this.e, 1000);
                            AVStreamHeader aVStreamHeader2 = this.f;
                            int i2 = aVStreamHeader2.m_CurPacketNum;
                            int i3 = this.g;
                            if (i2 >= i3) {
                                int i4 = aVStreamHeader2.m_PacketCnt;
                                if (i3 == i2) {
                                    if (i4 == i2) {
                                        this.g = 1;
                                        a(3, 0, 0);
                                    } else {
                                        this.g = i3 + 1;
                                        if (i2 % 10 == 0) {
                                            a(2, i4, i2);
                                        }
                                    }
                                    OnCustomReadCallback onCustomReadCallback = b.this.Q;
                                    if (onCustomReadCallback != null) {
                                        byte[] bArr = this.d;
                                        AVStreamHeader aVStreamHeader3 = this.f;
                                        onCustomReadCallback.onReadData(bArr, aVStreamHeader3.m_PacketCnt, aVStreamHeader3.m_CurPacketNum);
                                    }
                                } else {
                                    a(1, i4, i2);
                                }
                            }
                            this.f = null;
                        }
                    }
                }
            }
        }
    }

    private class e {
        byte[] a;
        private int b;
        private boolean c;
        private int d;
        private com.xm.sdk.bean.c e;
        private StringBuffer f;
        private com.xm.sdk.bean.c g;

        private e() {
            this.a = new byte[]{-1, -39};
            this.f = new StringBuffer();
            this.g = new com.xm.sdk.bean.c(102400);
        }

        /* synthetic */ e(b bVar, com.xm.sdk.apis.a aVar) {
            this();
        }

        public void a() {
            this.c = false;
            this.b = 1;
            this.d = 0;
            com.xm.sdk.bean.c cVar = this.e;
            if (cVar == null) {
                this.e = new com.xm.sdk.bean.c(1048576);
            } else {
                cVar.a();
            }
        }

        public synchronized void a(AVStreamHeader aVStreamHeader, byte[] bArr) {
            StringBuffer stringBuffer;
            String str;
            int i;
            com.xm.sdk.bean.c cVar;
            if (bArr == null || aVStreamHeader == null) {
                return;
            }
            StringBuffer stringBuffer2 = this.f;
            stringBuffer2.delete(0, stringBuffer2.length());
            if (aVStreamHeader.m_CurPacketNum == 1) {
                a();
                this.d = aVStreamHeader.m_FrameNum;
                this.c = true;
                this.f.append("------------------------:\n");
                this.f.append(Integer.toHexString(bArr[0] & 255)).append(" ");
                this.f.append(Integer.toHexString(bArr[1] & 255)).append(" ");
                this.f.append(Integer.toHexString(bArr[2] & 255)).append(" ");
                this.f.append(Integer.toHexString(bArr[3] & 255)).append(" ");
                this.f.append("\n");
            }
            this.f.append(" f:" + this.d + " i:" + this.b + " pack:" + aVStreamHeader.m_CurPacketNum + " pack_cnt:" + aVStreamHeader.m_PacketCnt + " ds:" + bArr.length + " as:" + aVStreamHeader.m_PacketDataSize);
            this.f.append("\n");
            if (this.c && (i = this.b) == aVStreamHeader.m_CurPacketNum && (cVar = this.e) != null && this.d == aVStreamHeader.m_FrameNum) {
                this.b = i + 1;
                cVar.a(bArr);
                stringBuffer = this.f;
                str = "store\n";
            } else {
                a();
                stringBuffer = this.f;
                str = "lose\n";
            }
            stringBuffer.append(str);
            if (aVStreamHeader.isLastPack()) {
                if (this.c) {
                    this.e.a(this.a);
                    if (b.this.W != null) {
                        com.xm.sdk.bean.c cVar2 = this.e;
                        b.this.W.onJpegResult(aVStreamHeader.m_FrameNum, cVar2.a(cVar2.c()));
                    }
                }
                this.d = 0;
            }
            if (b.this.X != null) {
                b.this.X.a("frame:" + aVStreamHeader.m_FrameNum, this.f.toString());
            }
        }

        public void a(byte[] bArr, byte[] bArr2) {
            com.xm.sdk.bean.c cVar = this.g;
            if (cVar == null) {
                return;
            }
            if (cVar.c() <= 99328) {
                if (bArr != null) {
                    this.g.a(bArr);
                }
                this.g.a(bArr2);
            } else {
                com.xm.sdk.bean.c cVar2 = this.g;
                b.this.X.a(cVar2.a(cVar2.c()));
                this.g = null;
            }
        }
    }

    private class f implements Runnable {
        File a;
        OnCustomSendCallback b;
        InputStream c;
        private byte[] e;
        public boolean f;
        public boolean g;
        int k;
        private int d = 4072;
        private int h = 0;
        int i = 0;
        int j = 0;
        private boolean l = true;
        private int m = 0;

        class a extends Thread {
            final /* synthetic */ int a;

            a(int i) {
                this.a = i;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    Thread.sleep(200L);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                InputStream inputStream = f.this.c;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                        f.this.c = new FileInputStream(f.this.a);
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                }
                f.this.h = 0;
                f fVar = f.this;
                fVar.i = this.a * fVar.d;
                f fVar2 = f.this;
                fVar2.k = 0;
                fVar2.m = this.a + 1;
                f.this.g = true;
            }
        }

        public f(File file, OnCustomSendCallback onCustomSendCallback) {
            this.a = file;
            this.b = onCustomSendCallback;
        }

        public void a(int i) {
            this.g = false;
            new a(i).start();
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.c = new FileInputStream(this.a);
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
            InputStream inputStream = this.c;
            if (inputStream == null) {
                OnCustomSendCallback onCustomSendCallback = this.b;
                if (onCustomSendCallback != null) {
                    onCustomSendCallback.onSendResult(0, 0, 0);
                    return;
                }
                return;
            }
            this.e = new byte[this.d];
            this.k = 0;
            this.f = true;
            this.g = true;
            try {
                this.j = inputStream.available();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
            int i = this.j;
            int i2 = this.d;
            int i3 = i / i2;
            if (i % i2 > 0) {
                i3++;
            }
            while (this.f) {
                try {
                    if (this.g) {
                        int i4 = this.c.read(this.e);
                        if (i4 > 0) {
                            this.h = 0;
                            int i5 = this.k + 1;
                            this.k = i5;
                            if (i5 >= this.m) {
                                this.i += i4;
                                if (i5 == 12 && this.l) {
                                    this.l = false;
                                } else {
                                    b.this.a(i3, i5, i4, this.e);
                                    int i6 = this.k;
                                    if (i6 > 0 && i6 % 10 == 0) {
                                        this.g = false;
                                    }
                                    if (this.i >= this.j) {
                                        break;
                                    }
                                }
                            }
                        } else {
                            continue;
                        }
                    } else {
                        try {
                            this.h++;
                            Thread.sleep(100L);
                            if (this.h >= 50) {
                                OnCustomSendCallback onCustomSendCallback2 = this.b;
                                if (onCustomSendCallback2 == null) {
                                    break;
                                }
                                onCustomSendCallback2.onSendResult(-1, 0, 0);
                                break;
                            }
                            continue;
                        } catch (InterruptedException e3) {
                            e3.printStackTrace();
                        }
                    }
                } catch (IOException e4) {
                    e4.printStackTrace();
                    return;
                }
            }
            this.c.close();
            b.this.R = null;
        }
    }

    class g extends Thread {
        g() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (true) {
                b bVar = b.this;
                if (!bVar.f1130q && !bVar.s && !bVar.u) {
                    return;
                } else {
                    bVar.h();
                }
            }
        }
    }

    class h extends Thread {
        h() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            int[] iArr = {0};
            while (true) {
                b bVar = b.this;
                if (!bVar.r && !bVar.t) {
                    XMLog.log("ThreadAudioAVData stop -->" + b.this.m);
                    b.this.m = null;
                    return;
                }
                if (bVar.a != -1) {
                    byte[] bArr = new byte[24];
                    iArr[0] = 24;
                    if (PPCS_APIs.PPCS_Read(b.this.a, (byte) 2, bArr, iArr, 3000) >= 0) {
                        b bVar2 = b.this;
                        if (bVar2.S) {
                            bVar2.b(bArr);
                        } else {
                            bVar2.a(bArr, (byte) 2);
                        }
                    } else {
                        try {
                            Thread.sleep(100L);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        }
    }

    class i extends Thread {
        i() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            b.this.N = 0;
            while (true) {
                b bVar = b.this;
                if (!bVar.w) {
                    bVar.p = null;
                    return;
                }
                bVar.N++;
                try {
                    Thread.sleep(3000L);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                b.this.b(0, APPToDevS.xMP2P_CMD_HEART_BEATS);
            }
        }
    }

    class j extends Thread {
        j() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (true) {
                b bVar = b.this;
                if (!bVar.v) {
                    break;
                }
                if (!bVar.B) {
                    bVar.stopConnectDevice();
                    break;
                }
                int[] iArr = new int[1];
                int iPPCS_Check_Buffer = PPCS_APIs.PPCS_Check_Buffer(bVar.a, (byte) 0, new int[1], iArr);
                if (iPPCS_Check_Buffer < 0) {
                    b.this.stopConnectDevice();
                    b.this.b(iPPCS_Check_Buffer);
                    return;
                }
                b.this.a(iArr[0], iPPCS_Check_Buffer);
            }
            b.this.e.clear();
        }
    }

    class k extends Thread {
        k() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            setPriority(9);
            b.this.V.a();
            b bVar = b.this;
            bVar.M = new c(bVar);
            b bVar2 = b.this;
            bVar2.K = false;
            bVar2.C.a();
            b.this.D.clear();
            b bVar3 = b.this;
            bVar3.G = 1;
            bVar3.H = 2048;
            bVar3.I = 0;
            bVar3.J = null;
            while (true) {
                b bVar4 = b.this;
                if (!bVar4.f1130q && !bVar4.s && !bVar4.u) {
                    bVar4.k = null;
                    bVar4.l = null;
                    XMLog.log(2, "ThreadRecvAVData---> over");
                    return;
                } else if (bVar4.a != -1) {
                    b.this.m();
                }
            }
        }
    }

    class l extends Thread {
        l() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            b.this.F = false;
            while (true) {
                b bVar = b.this;
                if (!bVar.F) {
                    bVar.E.a();
                    return;
                } else if (bVar.a != -1 && b.this.E.b() <= 0) {
                    try {
                        Thread.sleep(1000L);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }

    public b() {
    }

    public b(StreamListener streamListener) {
        SignaCallback signaCallback;
        if (streamListener == null) {
            this.f = null;
            return;
        }
        this.f = streamListener;
        if (this.A == null) {
            signaCallback = new SignaCallback(streamListener);
        } else {
            this.A = null;
            signaCallback = new SignaCallback(streamListener);
        }
        this.A = signaCallback;
        if (this.g != null) {
            this.h.a(0);
            this.g.a(0);
            this.i.a(0);
        }
        this.g = new com.xm.sdk.interfaces.av.c(streamListener);
        this.h = new com.xm.sdk.interfaces.av.a(streamListener);
        this.i = new com.xm.sdk.interfaces.av.e();
        this.h.a(this.z);
        this.g.a(this.z);
    }

    private int a() {
        int[] iArr = new int[1];
        PPCS_APIs.PPCS_Check_Buffer(this.a, (byte) 2, iArr, new int[1]);
        return iArr[0];
    }

    private int a(byte b, int i2, byte[] bArr) {
        if (bArr == null) {
            return -100;
        }
        ResponseInfo responseInfo = new ResponseInfo();
        String str = new String(bArr);
        responseInfo.setRequestBody(str);
        responseInfo.setRequestTime(System.currentTimeMillis());
        XMLog.log(i2 + "----->" + str);
        if (!this.S) {
            byte[] bArrA = com.xm.sdk.struct.a.a((short) i2, bArr);
            int iPPCS_Write = PPCS_APIs.PPCS_Write(this.a, b, bArrA, bArrA.length);
            this.e.put(Integer.valueOf(i2), responseInfo);
            return iPPCS_Write;
        }
        byte[] bArrB = com.xm.sdk.struct.a.b((short) i2, bArr);
        int iPPCS_Write2 = PPCS_APIs.PPCS_Write(this.a, b, bArrB, bArrB.length);
        if (i2 != 2001 || i2 != 100) {
            this.e.put(Integer.valueOf(i2), responseInfo);
        }
        return iPPCS_Write2;
    }

    private int a(ParamConnectDev paramConnectDev, ParamConnectP2P paramConnectP2P) {
        int iPPCS_Connect;
        XMLog.log("ForceClose start connect --->");
        this.U = true;
        ConnectInfo connectInfo = new ConnectInfo();
        this.y = connectInfo;
        connectInfo.setStartTime(System.currentTimeMillis());
        this.y.setSn(paramConnectDev.getSn());
        this.y.setDid(paramConnectDev.getDid());
        this.y.setConnectType(paramConnectP2P.getConnectMode());
        com.xm.sdk.struct.a.c(paramConnectDev.getDid());
        this.T = 0;
        paramConnectDev.getUserName();
        paramConnectDev.getPassword();
        if (Thread.currentThread().getName().contains("main")) {
            this.x = true;
            f();
        } else {
            this.x = false;
        }
        this.a = -1;
        this.d = paramConnectDev.getDid();
        String sn = paramConnectDev.getSn();
        this.c = sn;
        com.xm.sdk.struct.c.b.b(sn);
        if (this.d != null && a(paramConnectDev.getDid())) {
            this.S = true;
        }
        this.b = paramConnectDev.getChannel();
        if (paramConnectP2P.getServiceString() == null || paramConnectP2P.getServiceString().isEmpty()) {
            iPPCS_Connect = PPCS_APIs.PPCS_Connect(paramConnectDev.getDid(), paramConnectP2P.getConnectMode(), paramConnectP2P.getUdpPort());
        } else {
            com.xm.sdk.c.b.a(new RunnableC0083b(this, paramConnectP2P, paramConnectDev));
            iPPCS_Connect = PPCS_APIs.PPCS_ConnectByServer(paramConnectDev.getDid(), paramConnectP2P.getConnectMode(), paramConnectP2P.getUdpPort(), paramConnectP2P.getServiceString());
        }
        this.a = iPPCS_Connect;
        this.y.setEndTime(System.currentTimeMillis());
        if (this.z != null) {
            System.currentTimeMillis();
            ConnectInfo connectInfo2 = this.y;
            connectInfo2.setTimeConsume(connectInfo2.getEndTime() - this.y.getStartTime());
            this.y.setSession(this.a);
            if (this.a >= 0) {
                this.y.setP2PInfo(getSessionInfo());
            }
            this.z.p2pConnectInfo(this.y);
        }
        int i2 = this.a;
        if (i2 < 0) {
            return i2;
        }
        this.B = true;
        return i2;
    }

    private int a(AVStreamHeader aVStreamHeader) {
        String strTrim;
        String strTrim2;
        StreamListener streamListener;
        int i2 = aVStreamHeader.m_PacketDataSize;
        byte[] bArr = new byte[i2];
        int iPPCS_Read = PPCS_APIs.PPCS_Read(this.a, (byte) 1, bArr, new int[]{i2}, -1);
        byte[] bArr2 = new byte[40];
        System.arraycopy(bArr, 0, bArr2, 0, 40);
        byte[] bArr3 = new byte[4];
        System.arraycopy(bArr2, 0, bArr3, 0, 4);
        if (com.xm.sdk.a.a.a(bArr3) != 1437226410) {
            return -1;
        }
        byte[] bArr4 = new byte[4];
        System.arraycopy(bArr2, 4, bArr4, 0, 4);
        int iA = com.xm.sdk.a.a.a(bArr4);
        byte[] bArr5 = new byte[4];
        System.arraycopy(bArr2, 8, bArr5, 0, 4);
        int iA2 = com.xm.sdk.a.a.a(bArr5);
        byte[] bArr6 = new byte[4];
        System.arraycopy(bArr2, 12, bArr6, 0, 4);
        int iA3 = com.xm.sdk.a.a.a(bArr6);
        byte[] bArr7 = new byte[4];
        System.arraycopy(bArr2, 16, bArr7, 0, 4);
        int iA4 = com.xm.sdk.a.a.a(bArr7);
        byte[] bArr8 = new byte[9];
        System.arraycopy(bArr2, 20, bArr8, 0, 9);
        try {
            strTrim = new String(bArr8, "utf-8").trim();
        } catch (UnsupportedEncodingException e2) {
            e2.printStackTrace();
            strTrim = null;
        }
        byte[] bArr9 = new byte[11];
        System.arraycopy(bArr2, 29, bArr9, 0, 11);
        try {
            strTrim2 = new String(bArr9, "utf-8").trim();
        } catch (UnsupportedEncodingException e3) {
            e3.printStackTrace();
            strTrim2 = null;
        }
        byte[] bArr10 = new byte[iA2];
        System.arraycopy(bArr, 40, bArr10, 0, iA2);
        if (this.j == null) {
            this.j = new com.xm.sdk.interfaces.av.d();
        }
        byte[] bArrA = this.j.a(bArr10, aVStreamHeader.m_Sign, aVStreamHeader.m_Cmd, aVStreamHeader.m_PacketCnt, aVStreamHeader.m_CurPacketNum);
        if (bArrA == null && iA4 != 0) {
            return 0;
        }
        if (iA4 == 1) {
            streamListener = this.f;
            if (bArrA == null) {
                streamListener.onPhotoDataRet(iA3, iA, iA2, null, iA4, "", "");
                this.u = false;
                return -999;
            }
            if (iPPCS_Read >= 0) {
                streamListener.onPhotoDataRet(iA3, iA, iA2, bArrA, iA4, strTrim2, strTrim);
            }
            this.u = false;
            return -999;
        }
        streamListener = this.f;
        streamListener.onPhotoDataRet(iA3, iA, iA2, null, iA4, "", "");
        this.u = false;
        return -999;
    }

    private int a(String str, int i2, byte b, String str2, String str3) {
        XMLog.log("ForceClose start connect --->");
        com.xm.sdk.struct.c.b.c(str);
        com.xm.sdk.struct.a.c(str);
        this.T = 0;
        if (Thread.currentThread().getName().contains("main")) {
            this.x = true;
            f();
        } else {
            this.x = false;
        }
        this.a = -1;
        this.d = str;
        if (str != null && a(str)) {
            this.S = true;
        }
        this.b = i2;
        if (this.a < 0) {
            int iPPCS_Connect = PPCS_APIs.PPCS_Connect(str, b, 0);
            this.a = iPPCS_Connect;
            if (iPPCS_Connect < 0) {
                return iPPCS_Connect;
            }
            this.B = true;
        }
        return this.a;
    }

    private int a(String str, String str2, int i2, int i3, int i4) {
        String str3 = "";
        for (int i5 = 0; i5 < 6; i5++) {
            str3 = str3 + String.valueOf((int) (Math.random() * 10.0d));
        }
        return a((byte) 0, 1, com.xm.sdk.struct.c.a.a(str, str3, com.xm.sdk.a.b.a(str + Constants.COLON_SEPARATOR + str3 + Constants.COLON_SEPARATOR + str2), i2, i3, i4));
    }

    private int a(String str, String str2, String str3) {
        JSONObject jSONObject = new JSONObject();
        String str4 = "";
        for (int i2 = 0; i2 < 6; i2++) {
            str4 = str4 + String.valueOf((int) (Math.random() * 10.0d));
        }
        try {
            jSONObject.put("username", str);
            jSONObject.put("timestamp", System.currentTimeMillis());
            jSONObject.put("random", str4);
            jSONObject.put("user_id", str3);
            jSONObject.put("auth", com.xm.sdk.a.b.a(str + Constants.COLON_SEPARATOR + str4 + Constants.COLON_SEPARATOR + str2));
            jSONObject.put("video", 0);
            jSONObject.put("mic", 0);
            jSONObject.put("res", 1);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return a((byte) 0, 1, jSONObject.toString().getBytes());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2, int i3) {
        int[] iArr = {24};
        byte[] bArr = new byte[this.S ? 16 : 24];
        int length = bArr.length;
        iArr[0] = length;
        if (i2 < length || i3 < 0) {
            try {
                Thread.sleep(50L);
                return;
            } catch (InterruptedException e2) {
                e2.printStackTrace();
                return;
            }
        }
        if (PPCS_APIs.PPCS_Read(this.a, (byte) 0, bArr, iArr, -1) >= 0) {
            if (this.S) {
                c(bArr);
            } else {
                d(bArr);
            }
        }
    }

    private void a(int i2, int i3, byte[] bArr) {
        SignaCallback signaCallback;
        ResponseInfo responseInfo;
        if (this.f == null || (signaCallback = this.A) == null) {
            return;
        }
        if (this.x) {
            Message messageObtainMessage = this.O.obtainMessage();
            Bundle bundle = new Bundle();
            bundle.putInt("valueType", i2);
            bundle.putInt("cmdCode", i3);
            bundle.putByteArray("DataBuff", bArr);
            messageObtainMessage.setData(bundle);
            messageObtainMessage.sendToTarget();
            return;
        }
        try {
            if (i2 != 1437226410) {
                if (i2 == 1438340539 && a(i3)) {
                    if (bArr == null) {
                        this.A.callbackDevToAPP(this.d, i3, new JSONObject());
                        return;
                    }
                    String str = new String(bArr, "utf-8");
                    if (str.equals("")) {
                        this.A.callbackDevToAPP(this.d, i3, new JSONObject());
                        return;
                    } else {
                        this.A.callbackDevToAPP(this.d, i3, new JSONObject(str));
                        return;
                    }
                }
                return;
            }
            if (bArr == null) {
                signaCallback.callbackAPPToDev(this.d, i3, new JSONObject());
                return;
            }
            String str2 = new String(bArr, "utf-8");
            if (str2.equals("")) {
                return;
            }
            this.A.callbackAPPToDev(this.d, i3, new JSONObject(str2));
            try {
                if (this.z == null || (responseInfo = this.e.get(Integer.valueOf(i3))) == null) {
                    return;
                }
                responseInfo.setResponseTime(System.currentTimeMillis());
                responseInfo.setResponseBody(str2);
                responseInfo.setCmd(i3);
                responseInfo.setSession(this.a);
                responseInfo.setTimeConsume(responseInfo.getResponseTime() - responseInfo.getRequestTime());
                this.z.p2pRequestData(responseInfo);
                this.e.remove(Integer.valueOf(i3));
            } catch (Exception unused) {
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(int i2) {
        return true;
    }

    private boolean a(String str) {
        return str.startsWith("ZTZF") || str.startsWith("DDMPP") || str.startsWith("DMS");
    }

    private byte[] a(byte[] bArr) {
        if (bArr.length <= 320) {
            return bArr;
        }
        byte[] bArr2 = new byte[APPToDevS.xMP2P_CMD_GET_VIDEOMODE];
        System.arraycopy(bArr, 0, bArr2, 0, APPToDevS.xMP2P_CMD_GET_VIDEOMODE);
        return bArr2;
    }

    private int b() {
        this.r = false;
        return this.S ? a((byte) 0, 5, com.xm.sdk.struct.c.a.b(this.b)) : a((byte) 0, 9, c(this.b).toString().getBytes());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int b(int i2, int i3) {
        short s = (short) i3;
        if (this.S) {
            byte[] bArrB = com.xm.sdk.struct.a.b(s);
            return PPCS_APIs.PPCS_Write(this.a, (byte) i2, bArrB, bArrB.length);
        }
        byte[] bArrA = com.xm.sdk.struct.a.a(s);
        return PPCS_APIs.PPCS_Write(this.a, (byte) i2, bArrA, bArrA.length);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i2) {
        StreamListener streamListener = this.f;
        if (streamListener != null) {
            streamListener.onConnectfailed(i2);
        }
    }

    public static final String byte2hex(byte[] bArr) {
        StringBuilder sb;
        if (bArr == null) {
            throw new IllegalArgumentException("Argument b ( byte array ) is null! ");
        }
        String string = "";
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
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

    private int c(byte[] bArr) {
        if (bArr == null) {
            return -9302;
        }
        byte[] bArr2 = new byte[4];
        System.arraycopy(bArr, 0, bArr2, 0, 4);
        int iA = com.xm.sdk.a.a.a(bArr2);
        if (iA != 1438340539 && iA != 1437226410) {
            return -9303;
        }
        byte[] bArr3 = new byte[2];
        System.arraycopy(bArr, 4, bArr3, 0, 2);
        short sC = com.xm.sdk.a.a.c(bArr3);
        byte[] bArr4 = new byte[4];
        System.arraycopy(bArr, 12, bArr4, 0, 4);
        int iC = com.xm.sdk.a.a.c(bArr4);
        if (iC > 0) {
            byte[] bArr5 = new byte[iC];
            if (PPCS_APIs.PPCS_Read(this.a, (byte) 0, bArr5, new int[]{iC}, -1) >= 0) {
                a(iA, sC, bArr5);
            }
        } else {
            a(iA, sC, (byte[]) null);
        }
        return 0;
    }

    private void c() {
        this.s = false;
        this.t = false;
    }

    private int d(byte[] bArr) {
        byte[] bArrA;
        if (bArr == null) {
            return -9302;
        }
        AVStreamHeader aVStreamHeaderB = com.xm.sdk.struct.a.b(bArr);
        if (aVStreamHeaderB == null) {
            return -2;
        }
        int i2 = aVStreamHeaderB.m_PacketDataSize;
        if (i2 > 0) {
            byte[] bArr2 = new byte[i2];
            if (PPCS_APIs.PPCS_Read(this.a, (byte) 0, bArr2, new int[]{i2}, -1) >= 0 && (bArrA = this.i.a(bArr2, 0, aVStreamHeaderB.m_PacketCnt, aVStreamHeaderB.m_CurPacketNum, aVStreamHeaderB.m_TimeStamp, aVStreamHeaderB.m_PacketDataSize)) != null) {
                a(aVStreamHeaderB.m_Sign, (short) aVStreamHeaderB.m_Cmd, bArrA);
            }
        } else {
            a(aVStreamHeaderB.m_Sign, (short) aVStreamHeaderB.m_Cmd, (byte[]) null);
        }
        return 0;
    }

    private void d() {
        c();
        a(1438340539, 101, (byte[]) null);
    }

    private void e() {
        int[] iArr = {1024};
        byte[] bArr = new byte[iArr[0]];
        PPCS_APIs.PPCS_Read(this.a, (byte) 1, bArr, iArr, 500);
        if (iArr[0] > 0) {
            synchronized (this.f) {
                this.C.a(bArr, iArr[0]);
            }
        } else {
            try {
                Thread.sleep(30L);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    private void f() {
        if (this.O != null) {
            return;
        }
        this.O = new a();
    }

    private int g() {
        int iA = this.S ? a((byte) 0, 4, com.xm.sdk.struct.c.a.e(this.b)) : a((byte) 0, 8, c(this.b).toString().getBytes());
        if (iA >= 0) {
            i();
        }
        return iA;
    }

    public static AVStreamHeader getAVStreamHeader(byte[] bArr) {
        AVStreamHeader aVStreamHeader = new AVStreamHeader();
        byte[] bArr2 = new byte[4];
        System.arraycopy(bArr, 0, bArr2, 0, 4);
        int iA = com.xm.sdk.a.a.a(bArr2);
        aVStreamHeader.m_Sign = iA;
        if (iA != 1437226410 && iA != 1438340539) {
            return null;
        }
        byte[] bArr3 = new byte[1];
        System.arraycopy(bArr, 4, bArr3, 0, 1);
        aVStreamHeader.m_EnType = com.xm.sdk.a.a.a(bArr3[0]);
        byte[] bArr4 = new byte[1];
        System.arraycopy(bArr, 5, bArr4, 0, 1);
        aVStreamHeader.m_VideoFrameModel = bArr4[0] & 255;
        byte[] bArr5 = new byte[2];
        System.arraycopy(bArr, 6, bArr5, 0, 2);
        aVStreamHeader.m_FrameNum = com.xm.sdk.a.a.c(bArr5) & UShort.MAX_VALUE;
        byte[] bArr6 = new byte[1];
        System.arraycopy(bArr, 15, bArr6, 0, 1);
        aVStreamHeader.m_AVFrameRate = com.xm.sdk.a.a.c(bArr6[0]);
        byte[] bArr7 = new byte[8];
        System.arraycopy(bArr, 16, bArr7, 0, 8);
        aVStreamHeader.m_TimeStamp = com.xm.sdk.a.a.b(bArr7);
        if (aVStreamHeader.m_VideoFrameModel == 1) {
            byte[] bArr8 = new byte[1];
            System.arraycopy(bArr, 14, bArr8, 0, 1);
            aVStreamHeader.m_FrameType = com.xm.sdk.a.a.a(bArr8[0]);
            aVStreamHeader.setResolution(com.xm.sdk.a.a.b(bArr8[0]));
        }
        aVStreamHeader.m_VideoType = com.xm.sdk.a.a.a(bArr6[0], 7);
        byte[] bArr9 = new byte[2];
        System.arraycopy(bArr, 14, bArr9, 0, 2);
        aVStreamHeader.m_Cmd = com.xm.sdk.a.a.c(bArr9);
        byte[] bArr10 = new byte[2];
        System.arraycopy(bArr, 8, bArr10, 0, 2);
        aVStreamHeader.m_PacketCnt = com.xm.sdk.a.a.c(bArr10);
        byte[] bArr11 = new byte[2];
        System.arraycopy(bArr, 10, bArr11, 0, 2);
        aVStreamHeader.m_CurPacketNum = com.xm.sdk.a.a.c(bArr11);
        byte[] bArr12 = new byte[2];
        System.arraycopy(bArr, 12, bArr12, 0, 2);
        aVStreamHeader.m_PacketDataSize = com.xm.sdk.a.a.c(bArr12) & UShort.MAX_VALUE;
        return aVStreamHeader;
    }

    public static int getByteIndexOf(byte[] bArr, byte[] bArr2, int i2, int i3) {
        if (bArr != null && bArr2 != null && bArr.length != 0 && bArr2.length != 0) {
            if (i3 > bArr.length) {
                i3 = bArr.length;
            }
            while (i2 < i3) {
                if (bArr[i2] == bArr2[0] && bArr2.length + i2 < i3) {
                    int i4 = 1;
                    while (i4 < bArr2.length && bArr[i2 + i4] == bArr2[i4]) {
                        i4++;
                    }
                    if (i4 == bArr2.length) {
                        return i2;
                    }
                }
                i2++;
            }
        }
        return -1;
    }

    public static String getLocalVersionName(Context context) {
        StringBuilder sb = new StringBuilder();
        if (context == null) {
            return sb.toString();
        }
        try {
            sb.append(SystemUtil.getAppName(context));
            sb.append("/");
            sb.append(SystemUtil.getPackageName(context));
            sb.append("/");
            sb.append(SystemUtil.getVersionName(context));
        } catch (Exception unused) {
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:23:0x0050 A[Catch: all -> 0x007f, TryCatch #3 {, blocks: (B:11:0x0018, B:13:0x0020, B:15:0x002a, B:17:0x0033, B:30:0x0063, B:20:0x0038, B:21:0x003c, B:23:0x0050, B:32:0x0065, B:25:0x0058, B:26:0x005d), top: B:50:0x0018, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0056 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x0058 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0066, code lost:
    
        r10.G = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006e, code lost:
    
        if (r10.C.c() < 24) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0070, code lost:
    
        r0 = r10.C.a(24);
        r10.J = r0;
        r10.I = a(r0, (byte) 1, false);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void h() {
        /*
            r10 = this;
            int r0 = r10.a
            r1 = -1
            if (r0 == r1) goto L8c
        L5:
            com.xm.sdk.bean.a r0 = r10.C     // Catch: java.lang.Exception -> L88
            int r0 = r0.c()     // Catch: java.lang.Exception -> L88
            r2 = 24
            if (r0 < r2) goto L82
            int r0 = r10.a     // Catch: java.lang.Exception -> L88
            if (r0 > 0) goto L15
            goto L82
        L15:
            com.xm.sdk.interfaces.av.StreamListener r0 = r10.f     // Catch: java.lang.Exception -> L88
            monitor-enter(r0)     // Catch: java.lang.Exception -> L88
            int r3 = r10.I     // Catch: java.lang.Throwable -> L7f
            r4 = 30
            r6 = 0
            r7 = 1
            if (r3 <= 0) goto L3c
            com.xm.sdk.bean.a r3 = r10.C     // Catch: java.lang.Throwable -> L7f
            int r3 = r3.c()     // Catch: java.lang.Throwable -> L7f
            int r8 = r10.I     // Catch: java.lang.Throwable -> L7f
            if (r3 < r8) goto L33
            byte[] r3 = r10.J     // Catch: java.lang.Throwable -> L7f
            int r3 = r10.a(r3, r7, r6)     // Catch: java.lang.Throwable -> L7f
            r10.I = r3     // Catch: java.lang.Throwable -> L7f
            goto L3c
        L33:
            java.lang.Thread.sleep(r4)     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L7f
            goto L63
        L37:
            r1 = move-exception
        L38:
            r1.printStackTrace()     // Catch: java.lang.Throwable -> L7f
            goto L63
        L3c:
            com.xm.sdk.bean.a r3 = r10.C     // Catch: java.lang.Throwable -> L7f
            int r3 = r3.c()     // Catch: java.lang.Throwable -> L7f
            com.xm.sdk.bean.a r8 = r10.C     // Catch: java.lang.Throwable -> L7f
            byte[] r8 = r8.a(r3, r7)     // Catch: java.lang.Throwable -> L7f
            byte[] r9 = r10.L     // Catch: java.lang.Throwable -> L7f
            int r3 = getByteIndexOf(r8, r9, r6, r3)     // Catch: java.lang.Throwable -> L7f
            if (r3 <= 0) goto L56
            com.xm.sdk.bean.a r4 = r10.C     // Catch: java.lang.Throwable -> L7f
            r4.a(r3)     // Catch: java.lang.Throwable -> L7f
            goto L65
        L56:
            if (r3 != r1) goto L65
            int r1 = r10.G     // Catch: java.lang.Throwable -> L7f
            int r1 = r1 + r7
            r10.G = r1     // Catch: java.lang.Throwable -> L7f
            java.lang.Thread.sleep(r4)     // Catch: java.lang.Exception -> L61 java.lang.Throwable -> L7f
            goto L63
        L61:
            r1 = move-exception
            goto L38
        L63:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L7f
            goto L82
        L65:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L7f
            r10.G = r7     // Catch: java.lang.Exception -> L88
            com.xm.sdk.bean.a r0 = r10.C     // Catch: java.lang.Exception -> L88
            int r0 = r0.c()     // Catch: java.lang.Exception -> L88
            if (r0 < r2) goto L5
            com.xm.sdk.bean.a r0 = r10.C     // Catch: java.lang.Exception -> L88
            byte[] r0 = r0.a(r2)     // Catch: java.lang.Exception -> L88
            r10.J = r0     // Catch: java.lang.Exception -> L88
            int r0 = r10.a(r0, r7, r6)     // Catch: java.lang.Exception -> L88
            r10.I = r0     // Catch: java.lang.Exception -> L88
            goto L5
        L7f:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L7f
            throw r1     // Catch: java.lang.Exception -> L88
        L82:
            r0 = 20
            java.lang.Thread.sleep(r0)     // Catch: java.lang.Exception -> L88
            goto L8c
        L88:
            r0 = move-exception
            r0.printStackTrace()
        L8c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xm.sdk.apis.b.h():void");
    }

    private void i() {
        if (this.m != null || this.r || this.t) {
            this.r = true;
            return;
        }
        this.r = true;
        h hVar = new h();
        this.m = hVar;
        hVar.start();
        l lVar = new l();
        this.n = lVar;
        lVar.start();
    }

    private void l() {
        if (this.k != null || this.f1130q || this.u || this.s) {
            this.f1130q = true;
        } else {
            this.f1130q = true;
            k kVar = new k();
            this.k = kVar;
            kVar.start();
            g gVar = new g();
            this.l = gVar;
            gVar.start();
        }
        this.F = true;
        XMLog.log("m_video_live_Running 2=" + this.f1130q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        if (this.K) {
            e();
            return;
        }
        byte[] bArr = new byte[24];
        if (PPCS_APIs.PPCS_Read(this.a, (byte) 1, bArr, new int[]{24}, 3000) >= 0) {
            if (a(bArr, (byte) 1, true) < 0) {
                this.K = true;
            }
        } else {
            try {
                Thread.sleep(30L);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public static void setContext(Context context) {
        if (context != null) {
            context.getApplicationContext();
        }
    }

    protected static void setUploadLog(boolean z) {
    }

    protected int a(int i2, int i3, int i4, byte[] bArr) {
        if (bArr == null) {
            return 0;
        }
        XMLog.log("总包数：" + i2 + "当前包：" + i3 + "包长度：" + i4);
        byte[] bArrA = com.xm.sdk.a.a.a(1437226410);
        byte[] bArrA2 = com.xm.sdk.a.a.a((short) i2);
        byte[] bArrA3 = com.xm.sdk.a.a.a((short) i3);
        byte[] bArrA4 = com.xm.sdk.a.a.a((short) i4);
        byte[] bArrA5 = com.xm.sdk.a.a.a((short) 3);
        int i5 = i4 + 24;
        byte[] bArr2 = new byte[i5];
        System.arraycopy(bArrA, 0, bArr2, 0, bArrA.length);
        System.arraycopy(new byte[]{0}, 0, bArr2, 4, 1);
        System.arraycopy(new byte[]{-32}, 0, bArr2, 5, 1);
        System.arraycopy(bArrA2, 0, bArr2, 8, bArrA2.length);
        System.arraycopy(bArrA3, 0, bArr2, 10, bArrA3.length);
        System.arraycopy(bArrA4, 0, bArr2, 12, bArrA4.length);
        System.arraycopy(bArrA5, 0, bArr2, 14, bArrA5.length);
        System.arraycopy(bArr, 0, bArr2, 24, i4);
        System.arraycopy(bArr2, 0, new byte[24], 0, 24);
        return PPCS_APIs.PPCS_Write(this.a, (byte) 3, bArr2, i5);
    }

    protected int a(int i2, byte[] bArr) {
        if (a() < 10240) {
            return PPCS_APIs.PPCS_Write(this.a, (byte) i2, bArr, bArr.length);
        }
        return -9999;
    }

    protected int a(long j2, int i2, int i3) {
        return a((byte) 0, 313, com.xm.sdk.struct.c.b.a(j2, 500, i2, i3));
    }

    protected int a(String str, int i2) {
        JSONObject json = getJSON(str);
        try {
            json.put("auto_connect", i2);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return a((byte) 0, APPToDevS.xMP2P_CMD_SET_CONNECT_WIFI_STATUS, json.toString().getBytes());
    }

    protected int a(byte[] bArr, byte b, boolean z) {
        AVStreamHeader aVStreamHeaderB = com.xm.sdk.struct.a.b(bArr);
        if (aVStreamHeaderB == null) {
            XMLog.log("获取视频流-->空数据 2");
            return -2;
        }
        int i2 = aVStreamHeaderB.m_PacketDataSize;
        byte[] bArrA = new byte[i2];
        int[] iArr = {i2};
        if (aVStreamHeaderB.m_FrameType == 4) {
            d();
            StreamListener streamListener = this.f;
            if (streamListener != null) {
                aVStreamHeaderB.m_FrameType = 10;
                streamListener.onVideoDataAVStreamHeader(new byte[0], 0, aVStreamHeaderB);
            }
            return 0;
        }
        int i3 = aVStreamHeaderB.m_VideoFrameModel;
        if (i3 == 6) {
            PPCS_APIs.PPCS_Read(this.a, b, bArrA, iArr, 10000);
            this.V.a(aVStreamHeaderB, bArrA);
            this.V.a((byte[]) null, bArrA);
            return iArr[0];
        }
        if (i3 != 1) {
            if (i3 != 224 || aVStreamHeaderB.m_Cmd != 10) {
                return -999;
            }
            d();
            return -999;
        }
        if (z) {
            PPCS_APIs.PPCS_Read(this.a, b, bArrA, iArr, 10000);
        } else {
            int iC = this.C.c();
            int i4 = aVStreamHeaderB.m_PacketDataSize;
            if (iC < i4) {
                return i4;
            }
            bArrA = this.C.a(i4);
        }
        if (iArr[0] <= 0) {
            return -999;
        }
        com.xm.sdk.interfaces.av.c cVar = this.g;
        int i5 = aVStreamHeaderB.m_FrameType;
        int i6 = aVStreamHeaderB.m_AVFrameRate;
        int[] iArr2 = aVStreamHeaderB.m_VideoResolution;
        cVar.a(bArrA, 0, 0, 0, i5, i6, iArr2[0], iArr2[1], aVStreamHeaderB.m_PacketCnt, aVStreamHeaderB.m_CurPacketNum, aVStreamHeaderB.m_TimeStamp, aVStreamHeaderB.m_PacketDataSize, aVStreamHeaderB);
        return 0;
    }

    protected int a(byte[] bArr, int i2, int i3, int i4) {
        if (this.S) {
            return a(2, com.xm.sdk.struct.a.e(bArr));
        }
        if (com.xm.sdk.struct.b.a != 8) {
            byte[] bArrA = com.xm.sdk.struct.a.a(bArr, i2, this.T + 1);
            this.T++;
            return a(2, bArrA);
        }
        byte[] bArrA2 = com.xm.sdk.struct.a.a(bArr, i2, this.T + 1);
        byte[] bArrA3 = com.xm.sdk.a.a.a(this.T);
        System.arraycopy(bArrA3, 0, bArrA2, bArr.length + 24, bArrA3.length);
        this.T++;
        return a(2, bArrA2);
    }

    protected void a(byte[] bArr, byte b) {
        AVStreamHeader aVStreamHeaderB = com.xm.sdk.struct.a.b(bArr);
        if (aVStreamHeaderB == null) {
            return;
        }
        int i2 = aVStreamHeaderB.m_FrameType;
        int i3 = aVStreamHeaderB.m_PacketDataSize;
        if (i3 <= 0) {
            return;
        }
        byte[] bArr2 = new byte[i3];
        int iPPCS_Read = PPCS_APIs.PPCS_Read(this.a, b, bArr2, new int[]{i3}, DisconnectedBufferOptions.DISCONNECTED_BUFFER_SIZE_DEFAULT);
        byte[] bArrA = com.xm.sdk.struct.b.a == 8 ? a(bArr2) : bArr2;
        if (iPPCS_Read < 0 || this.f == null) {
            return;
        }
        this.h.a(bArrA, 0, aVStreamHeaderB.m_PacketCnt, aVStreamHeaderB.m_CurPacketNum, aVStreamHeaderB.m_TimeStamp, aVStreamHeaderB.m_PacketDataSize, aVStreamHeaderB);
    }

    protected int addCamera() {
        return a((byte) 0, 26, com.xm.sdk.struct.c.b.b(this.b));
    }

    protected void b(byte[] bArr) {
        AVStreamHeader aVStreamHeaderC;
        int i2;
        if (bArr == null || (aVStreamHeaderC = com.xm.sdk.struct.a.c(bArr)) == null || (i2 = aVStreamHeaderC.m_PacketDataSize) <= 0) {
            return;
        }
        byte[] bArrA = new byte[i2];
        System.arraycopy(bArr, 12, bArrA, 0, i2);
        if (com.xm.sdk.struct.b.a == 8) {
            bArrA = a(bArrA);
        }
        this.f.onAudioData(bArrA, aVStreamHeaderC.m_PacketDataSize, aVStreamHeaderC.m_TimeStamp);
    }

    protected JSONObject c(int i2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("channel", i2);
            jSONObject.put("camera_sn", this.c);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    public void cancelSendCustomData() {
        f fVar = this.R;
        if (fVar != null) {
            fVar.g = false;
            fVar.f = false;
            com.xm.sdk.c.b.b(fVar);
            this.R = null;
        }
    }

    protected int changeDevicePassword(String str, String str2, String str3) {
        String strA = com.xm.sdk.a.c.a(6);
        return a((byte) 0, 301, com.xm.sdk.struct.c.b.a(str, strA, com.xm.sdk.a.b.a(str + Constants.COLON_SEPARATOR + strA + Constants.COLON_SEPARATOR + str2), str3));
    }

    protected int cleanTinkle(String str, String str2) {
        JSONObject jSONObjectC = c(this.b);
        try {
            jSONObjectC.put("camera_sn", this.c);
            jSONObjectC.put("tinkle_sn", str);
            jSONObjectC.put("mac", str2);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return a((byte) 0, APPToDevS.XMP2P_CMD_SET_DINGTONE_DELETE, jSONObjectC.toString().getBytes());
    }

    protected int clearCameraMatchInfo(int i2, int i3) {
        return a((byte) 0, 1001, com.xm.sdk.struct.c.b.e(i2, i3));
    }

    protected int closeCameraMic() {
        return a((byte) 0, 5, c(this.b).toString().getBytes());
    }

    protected int closeCameraSpeaker() {
        return a((byte) 0, 7, c(this.b).toString().getBytes());
    }

    protected int configTinkleMode(String str) {
        JSONObject jSONObjectC = c(this.b);
        try {
            jSONObjectC.put("camera_sn", this.c);
            jSONObjectC.put("token", str);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return a((byte) 0, APPToDevS.XMP2P_CMD_SET_DINGTONE_MODEL, jSONObjectC.toString().getBytes());
    }

    protected int configTinkleMusic(int i2, int i3) {
        JSONObject jSONObjectC = c(this.b);
        try {
            jSONObjectC.put("custom_id", this.c);
            jSONObjectC.put(com.xm.adorcam.common.Constants.Intent.INTENT_POSITION_KEY, i2);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return a((byte) 0, APPToDevS.XMP2P_CMD_SET_DINGTONE_VOICE_TYPE, jSONObjectC.toString().getBytes());
    }

    protected int configWIFI(String str, String str2) {
        return a((byte) 0, 312, com.xm.sdk.struct.c.b.a(str, str2, 3, this.b));
    }

    protected int configWIFI(String str, String str2, int i2) {
        return a((byte) 0, 312, com.xm.sdk.struct.c.b.a(str, str2, i2, this.b));
    }

    protected int ctrlMotorPTZ(int i2, int i3, int i4, short s, short s2) {
        JSONObject jSONObjectC = c(this.b);
        try {
            jSONObjectC.put(com.xm.adorcam.common.Constants.JsonKey.JSON_CTRL_KEY, i2);
            jSONObjectC.put("motor", i3);
            jSONObjectC.put("direction", i4);
            jSONObjectC.put("steps", (int) s);
            jSONObjectC.put("speed", (int) s2);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return a((byte) 0, APPToDevS.xMP2P_CMD_SET_DEVICE_SHAKING, jSONObjectC.toString().getBytes());
    }

    protected int ctrlMotorPTZ(String str) {
        JSONObject jSONObjectC = c(this.b);
        try {
            jSONObjectC.put("camera_sn", str);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return a((byte) 0, APPToDevS.xMP2P_CMD_QUICK_REPLY_UPDATE, jSONObjectC.toString().getBytes());
    }

    protected int ctrlRecord(int i2, int i3) {
        return a((byte) 0, 316, com.xm.sdk.struct.c.b.b(i2, i3));
    }

    protected int d(int i2) {
        return a((byte) 0, APPToDevS.xMP2P_CMD_GET_VIDEORATE, com.xm.sdk.struct.c.b.O(i2));
    }

    protected int debugMode(int i2, int i3) {
        JSONObject json = getJSON();
        try {
            json.put(com.xm.adorcam.common.Constants.Config.CONFIG_DEBUG_KEY, i3);
            json.put("type", "DSP");
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return a((byte) 0, APPToDevS.xMP2P_CMD_DEVICE_DEBUG, json.toString().getBytes());
    }

    protected int deleteRecFileOfStorage(String str, String str2) {
        return a((byte) 0, 120, com.xm.sdk.struct.c.b.a(str, str2));
    }

    protected int deleteRecFileOfStorage(String str, List<String> list) {
        return a((byte) 0, 120, com.xm.sdk.struct.c.b.a(str, list));
    }

    protected int factoryDevice() {
        return a((byte) 0, 1000, com.xm.sdk.struct.c.b.b(this.b));
    }

    public int filterVideo(AVStreamHeader aVStreamHeader, byte[] bArr) {
        int i2 = aVStreamHeader.m_FrameType;
        if (i2 == 4) {
            d();
            StreamListener streamListener = this.f;
            if (streamListener != null) {
                aVStreamHeader.m_FrameType = 10;
                streamListener.onVideoDataAVStreamHeader(new byte[0], 0, aVStreamHeader);
            }
            return 0;
        }
        int i3 = aVStreamHeader.m_VideoFrameModel;
        if (i3 == 7) {
            a(aVStreamHeader);
            return -999;
        }
        if (i3 == 1) {
            com.xm.sdk.interfaces.av.c cVar = this.g;
            int i4 = aVStreamHeader.m_AVFrameRate;
            int[] iArr = aVStreamHeader.m_VideoResolution;
            cVar.a(bArr, 0, 0, 0, i2, i4, iArr[0], iArr[1], aVStreamHeader.m_PacketCnt, aVStreamHeader.m_CurPacketNum, aVStreamHeader.m_TimeStamp, aVStreamHeader.m_PacketDataSize, aVStreamHeader);
            return 0;
        }
        if (i3 != 224 || aVStreamHeader.m_Cmd != 10) {
            return -999;
        }
        d();
        return -999;
    }

    protected int formatSDCard() {
        return this.S ? b(0, 42) : a((byte) 0, 302, com.xm.sdk.struct.c.b.b(this.b));
    }

    protected int gatewayRegister(int i2) {
        return a((byte) 0, 1005, com.xm.sdk.struct.c.b.d(i2));
    }

    protected int getAlarmSoundStatus(int i2) {
        return a((byte) 0, APPToDevS.xMP2P_CMD_GET_ALARMSOUNDSTATUS, com.xm.sdk.struct.c.b.j(i2));
    }

    protected int getAlarmTime(int i2) {
        return a((byte) 0, APPToDevS.xMP2P_CMD_GET_ALARMTIME, com.xm.sdk.struct.c.b.k(i2));
    }

    protected int getAllTimeRecordParam(int i2) {
        return a((byte) 0, 122, com.xm.sdk.struct.c.b.l(i2));
    }

    protected int getArmStatus(int i2) {
        return a((byte) 0, 108, com.xm.sdk.struct.c.b.n(i2));
    }

    protected int getArmingInfo(int i2) {
        return a((byte) 0, 107, com.xm.sdk.struct.c.b.m(i2));
    }

    protected int getAudioRecCalFlag(int i2) {
        return a((byte) 0, APPToDevS.xMP2P_CMD_GET_RECAIFLAG, com.xm.sdk.struct.c.b.H(i2));
    }

    protected int getBaseStationTone() {
        return a((byte) 0, APPToDevS.xMP2P_CMD_GET_DEVICE_SOUND_STATUS, com.xm.sdk.struct.c.b.u(this.b));
    }

    protected int getCameraAutoAnswer(int i2) {
        return a((byte) 0, APPToDevS.xMP2P_CMD_GET_AUTO_ANSWER, com.xm.sdk.struct.c.b.p(i2));
    }

    protected int getCameraBattery(int i2) {
        return a((byte) 0, 101, com.xm.sdk.struct.c.b.q(i2));
    }

    protected int getCameraInfo(int i2) {
        return a((byte) 0, 103, com.xm.sdk.struct.c.b.f(i2));
    }

    protected int getCameraLockStatus(int i2) {
        return a((byte) 0, 113, com.xm.sdk.struct.c.b.r(i2));
    }

    protected int getCameraSignal(int i2) {
        return a((byte) 0, 123, com.xm.sdk.struct.c.b.q(i2));
    }

    protected int getCameraStatusList(List<String> list) {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        for (int i2 = 0; i2 < list.size(); i2++) {
            jSONArray.put(list.get(i2));
        }
        try {
            jSONObject.put("sn_list", jSONArray);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return a((byte) 0, APPToDevS.xMP2P_CMD_GET_CAMERA_LIST, jSONObject.toString().getBytes());
    }

    protected int getCameraTamperAlarm(int i2) {
        return a((byte) 0, APPToDevS.XMP2P_CMD_GET_TAMPER_ALARM, com.xm.sdk.struct.c.b.a(i2));
    }

    protected int getCameraTone(int i2) {
        return a((byte) 0, APPToDevS.xMP2P_CMD_GET_CAMERA_SOUND_STATUS, com.xm.sdk.struct.c.b.s(i2));
    }

    protected int getCameraUSBStatus(int i2) {
        return a((byte) 0, 124, com.xm.sdk.struct.c.b.L(i2));
    }

    protected int getCameraVideoMode(int i2) {
        return a((byte) 0, APPToDevS.xMP2P_CMD_GET_VIDEOMODE, com.xm.sdk.struct.c.b.N(i2));
    }

    protected int getCameraVolume(int i2) {
        return a((byte) 0, APPToDevS.xMP2P_CMD_GET_DSP_VOL, com.xm.sdk.struct.c.b.v(i2));
    }

    public String getConnectDID() {
        return this.d;
    }

    protected int getCorridorLightsMode(int i2) {
        return a((byte) 0, APPToDevS.xMP2P_CMD_GET_LIGHTMODE, com.xm.sdk.struct.c.b.z(i2));
    }

    protected int getCorridorLightsSwitch(int i2) {
        return a((byte) 0, 351, com.xm.sdk.struct.c.b.A(i2));
    }

    protected int getDSPStatus() {
        return a((byte) 0, APPToDevS.xMP2P_CMD_GET_DSP_STATUS, getJSON().toString().getBytes());
    }

    protected int getDeviceAudioVol(int i2) {
        return a((byte) 0, APPToDevS.xMP2P_CMD_GET_AUDIOVOL, com.xm.sdk.struct.c.b.o(i2));
    }

    protected int getDeviceConnectedSessionNum() {
        return a((byte) 0, 121, com.xm.sdk.struct.c.b.c());
    }

    protected int getDeviceInformation() {
        return this.S ? b(0, 10) : a((byte) 0, 100, com.xm.sdk.struct.c.b.b(this.b));
    }

    protected int getDeviceTime() {
        return a((byte) 0, 315, com.xm.sdk.struct.c.b.d());
    }

    protected int getIRMode(int i2) {
        return a((byte) 0, 110, com.xm.sdk.struct.c.b.x(i2));
    }

    public JSONObject getJSON() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("camera_sn", this.c);
            jSONObject.put("channel", this.b);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    public JSONObject getJSON(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("camera_sn", str);
            jSONObject.put("channel", this.b);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    protected int getLightSwitch(int i2) {
        return a((byte) 0, APPToDevS.xMP2P_CMD_GET_LEDCTRL, com.xm.sdk.struct.c.b.y(i2));
    }

    protected int getMirrorMode(int i2) {
        return a((byte) 0, 109, com.xm.sdk.struct.c.b.C(i2));
    }

    protected int getMotionDetectParam(int i2) {
        return a((byte) 0, 105, com.xm.sdk.struct.c.b.B(i2));
    }

    protected int getMotionDetectStatus(int i2) {
        return a((byte) 0, 106, com.xm.sdk.struct.c.b.m(i2));
    }

    protected int getMotionDetectionLevel(int i2) {
        return a((byte) 0, APPToDevS.xMP2P_CMD_GET_SADTHR, com.xm.sdk.struct.c.b.K(i2));
    }

    protected int getOSDDisplay(int i2) {
        return a((byte) 0, APPToDevS.xMP2P_CMD_GET_IFOSDDISPLAY, com.xm.sdk.struct.c.b.w(i2));
    }

    protected int getPIRSensitivity(int i2) {
        return a((byte) 0, 112, com.xm.sdk.struct.c.b.E(i2));
    }

    protected int getPIRSwitch(int i2) {
        return a((byte) 0, 111, com.xm.sdk.struct.c.b.D(i2));
    }

    protected int getPlanAlarmSwitch(int i2) {
        return a((byte) 0, APPToDevS.xMP2P_CMD_GET_PLANALARM, com.xm.sdk.struct.c.b.F(i2));
    }

    protected int getPresButtonLed(int i2, int i3) {
        return a((byte) 0, APPToDevS.xMP2P_CMD_GET_PRES_BUTTON_LED, com.xm.sdk.struct.c.b.g(i2, i3));
    }

    protected int getRecFileTime(int i2) {
        return a((byte) 0, APPToDevS.xMP2P_CMD_GET_RECFILETIME, com.xm.sdk.struct.c.b.I(i2));
    }

    protected int getRecMode(int i2) {
        return a((byte) 0, APPToDevS.xMP2P_CMD_GET_RECMODE, com.xm.sdk.struct.c.b.J(i2));
    }

    protected int getRecordFileCfgLen() {
        return a((byte) 0, 104, com.xm.sdk.struct.c.b.b(this.b));
    }

    protected int getSDCardInformation() {
        return a((byte) 0, 102, com.xm.sdk.struct.c.b.b(this.b));
    }

    protected int getSDCardRecycleFlag(int i2) {
        return a((byte) 0, APPToDevS.xMP2P_CMD_GET_CIRCFLAG, com.xm.sdk.struct.c.b.t(i2));
    }

    @Deprecated
    public st_PPCS_Session getSeesionInfo() {
        Log.e("m_handleSession", "m_handleSession---->" + this.a);
        st_PPCS_Session st_ppcs_session = new st_PPCS_Session();
        if (PPCS_APIs.PPCS_Check(this.a, st_ppcs_session) == 0) {
            return st_ppcs_session;
        }
        return null;
    }

    public P2PInfo getSessionInfo() {
        Log.e("m_handleSession", "m_handleSession---->" + this.a);
        st_PPCS_Session st_ppcs_session = new st_PPCS_Session();
        if (PPCS_APIs.PPCS_Check(this.a, st_ppcs_session) != 0) {
            return null;
        }
        P2PInfo p2PInfo = new P2PInfo();
        p2PInfo.setLocalAddress(st_ppcs_session.getMyLocalIP());
        p2PInfo.setLocalAddressPort(st_ppcs_session.getMyLocalPort());
        p2PInfo.setMode(st_ppcs_session.getMode());
        p2PInfo.setRemoteAddress(st_ppcs_session.getRemoteIP());
        p2PInfo.setRemoteAddressPort(st_ppcs_session.getRemotePort());
        p2PInfo.setWanAddress(st_ppcs_session.getMyWanIP());
        p2PInfo.setWanAddressPort(st_ppcs_session.getMyWanPort());
        return p2PInfo;
    }

    protected int getUpdateStatus() {
        return a((byte) 0, 115, com.xm.sdk.struct.c.b.b(this.b));
    }

    public String getVersion() {
        return "1.3.3-20210313";
    }

    protected int getVideoFrameRate(int i2) {
        return a((byte) 0, APPToDevS.xMP2P_CMD_GET_VIDEO_FRAME_RATE, com.xm.sdk.struct.c.b.P(i2));
    }

    protected int getVideoSCATTR(int i2) {
        return a((byte) 0, APPToDevS.xMP2P_CMD_GET_VIDEOCSCATTR, com.xm.sdk.struct.c.b.M(i2));
    }

    protected int getWiFiListInfo(int i2, boolean z) {
        return a((byte) 0, 14, com.xm.sdk.struct.c.b.a(i2, z));
    }

    public boolean isConnected(int i2) {
        st_PPCS_Session st_ppcs_session = new st_PPCS_Session();
        XMLog.loginStartTime = System.currentTimeMillis();
        if (PPCS_APIs.PPCS_Check(i2, st_ppcs_session) != 0) {
            return false;
        }
        this.a = i2;
        if (Thread.currentThread().getName().contains("main")) {
            this.x = true;
            f();
        } else {
            this.x = false;
        }
        this.B = true;
        k();
        return true;
    }

    public void isResetDev(int i2) {
    }

    protected void j() {
        if (this.w) {
            return;
        }
        this.w = true;
        if (this.p == null) {
            i iVar = new i();
            this.p = iVar;
            iVar.start();
        }
    }

    protected void k() {
        if (!this.v) {
            if (this.i == null) {
                this.i = new com.xm.sdk.interfaces.av.e();
            }
            this.v = true;
            j jVar = new j();
            this.o = jVar;
            jVar.start();
        }
        if (this.S) {
            return;
        }
        j();
    }

    protected int lockCamera(int i2, int i3) {
        return a((byte) 0, 400, com.xm.sdk.struct.c.b.c(i3, i2));
    }

    protected int manualRecordVideo(int i2, int i3) {
        return a((byte) 0, 901, com.xm.sdk.struct.c.b.d(i3, i2));
    }

    protected int manualSnapshot(int i2, int i3, int i4, long j2, int i5, int i6) {
        return a((byte) 0, 900, com.xm.sdk.struct.c.b.a(i2, i3, i4, j2, i5, i6));
    }

    protected int mqttCtrl(int i2) {
        JSONObject jSONObjectC = c(this.b);
        try {
            jSONObjectC.put(com.xm.adorcam.common.Constants.JsonKey.JSON_CTRL_KEY, i2);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return a((byte) 0, 29, jSONObjectC.toString().getBytes());
    }

    protected int notifyGateWayNewVersion() {
        return this.S ? a((byte) 0, 40, com.xm.sdk.struct.c.a.g(this.b)) : a((byte) 0, 1004, com.xm.sdk.struct.c.b.e(this.b));
    }

    protected int notifyGateWayNewVersion(int i2) {
        return this.S ? a((byte) 0, 40, com.xm.sdk.struct.c.a.g(i2)) : a((byte) 0, 1004, com.xm.sdk.struct.c.b.e(i2));
    }

    protected int notifyGateWayNewVersion(String str, int i2, int i3) {
        return a((byte) 0, 1002, com.xm.sdk.struct.c.b.a(str, i2, i3));
    }

    protected int notifyTinkleCheckVersion() {
        JSONObject jSONObjectC = c(this.b);
        try {
            jSONObjectC.put("camera_sn", this.c);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return a((byte) 0, APPToDevS.XMP2P_CMD_SET_DINGTONE_CHECK_UPDATES, jSONObjectC.toString().getBytes());
    }

    protected int notifyTinkleSyncRing() {
        JSONObject jSONObjectC = c(this.b);
        try {
            jSONObjectC.put("camera_sn", this.c);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return a((byte) 0, APPToDevS.XMP2P_CMD_SET_DINGTONE_BELL_REFRESH, jSONObjectC.toString().getBytes());
    }

    protected int openCameraMic() {
        return a((byte) 0, 4, c(this.b).toString().getBytes());
    }

    protected int openCameraSpeaker() {
        return a((byte) 0, 6, c(this.b).toString().getBytes());
    }

    protected int optionSDCard(int i2) {
        JSONObject json = getJSON();
        try {
            json.put("option", i2);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return a((byte) 0, 23, json.toString().getBytes());
    }

    protected int playDeviceRecordVideo(String str, String str2, int i2, int i3) {
        int iA = a((byte) 0, 200, com.xm.sdk.struct.c.b.a(i3, str, str2, i2));
        if (iA >= 0) {
            if (this.k != null || this.f1130q || this.u || this.s) {
                this.s = true;
            } else {
                this.s = true;
                k kVar = new k();
                this.k = kVar;
                kVar.start();
                g gVar = new g();
                this.l = gVar;
                gVar.start();
            }
            this.F = true;
            if (this.m != null || this.t || this.r) {
                this.t = true;
            } else {
                this.t = true;
                h hVar = new h();
                this.m = hVar;
                hVar.start();
                l lVar = new l();
                this.n = lVar;
                lVar.start();
            }
        }
        return iA;
    }

    protected int playQuickReply(String str, long j2) {
        JSONObject jSONObjectC = c(this.b);
        try {
            jSONObjectC.put("camera_sn", str);
            jSONObjectC.put("quick_id", j2);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return a((byte) 0, APPToDevS.xMP2P_CMD_QUICK_REPLY_PLAY, jSONObjectC.toString().getBytes());
    }

    protected int playRecOffsetCtrl(int i2, int i3) {
        return a((byte) 0, 202, com.xm.sdk.struct.c.b.b(this.b, i2, i3));
    }

    protected int playRecViewCtrl(int i2, int i3, int i4) {
        if (i3 == 3) {
            c();
            return 0;
        }
        int iA = a((byte) 0, 201, com.xm.sdk.struct.c.b.a(i2, i3, i4));
        if (i3 == 0 && iA >= 0) {
            if (this.k != null || this.f1130q || this.u || this.s) {
                this.f1130q = true;
            } else {
                this.s = true;
                k kVar = new k();
                this.k = kVar;
                kVar.start();
                g gVar = new g();
                this.l = gVar;
                gVar.start();
            }
            this.F = true;
            if (this.m != null || this.t || this.r) {
                this.t = true;
            } else {
                this.t = true;
                h hVar = new h();
                this.m = hVar;
                hVar.start();
                l lVar = new l();
                this.n = lVar;
                lVar.start();
            }
        }
        return iA;
    }

    protected int rebootDevice() {
        return a((byte) 0, 314, com.xm.sdk.struct.c.b.b(this.b));
    }

    protected int resetCameraParamWithChannel(int i2) {
        return a((byte) 0, 1003, com.xm.sdk.struct.c.b.g(i2));
    }

    protected int searchRecordDateList() {
        return a((byte) 0, 116, com.xm.sdk.struct.c.b.b(this.b));
    }

    protected int searchRecordFileList(int i2, String str, int i3) {
        return a((byte) 0, 117, com.xm.sdk.struct.c.b.a(i3, str, i2));
    }

    public int sendCustomCommandID(int i2, byte[] bArr) {
        return a((byte) 0, i2, bArr);
    }

    protected int sendCustomData(File file, OnCustomSendCallback onCustomSendCallback) {
        if (file == null) {
            return 0;
        }
        SignaCallback signaCallback = this.A;
        if (signaCallback != null) {
            signaCallback.setOnCustomSendCallback(onCustomSendCallback);
        }
        if (this.R != null) {
            return -1;
        }
        if (this.a <= 0) {
            return -2;
        }
        f fVar = new f(file, onCustomSendCallback);
        this.R = fVar;
        com.xm.sdk.c.b.b(fVar);
        com.xm.sdk.c.b.a(this.R);
        return 1;
    }

    protected void setAVDataFilter(AVDataFilter aVDataFilter) {
        this.z = aVDataFilter;
    }

    public int setAlarmReTriggerTime(int i2) {
        JSONObject json = getJSON();
        try {
            json.put(com.xm.adorcam.common.Constants.JsonKey.JSON_RE_TRIGGER_KEY, i2);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return a((byte) 0, APPToDevS.xMP2P_CMD_SET_ALARMTIME, json.toString().getBytes());
    }

    protected int setAlarmSoundStatus(int i2, int i3, int i4) {
        return a((byte) 0, 353, com.xm.sdk.struct.c.b.c(i2, i3, i4));
    }

    protected int setAlarmSoundStatus(int i2, int i3, int i4, int i5) {
        return a((byte) 0, 353, com.xm.sdk.struct.c.b.a(i2, i3, i4, i5));
    }

    protected int setAlarmTime(int i2, int i3) {
        return a((byte) 0, APPToDevS.xMP2P_CMD_SET_ALARMTIME, com.xm.sdk.struct.c.b.i(i2, i3));
    }

    protected int setArmingInfo(int i2, JSONArray jSONArray, int i3) {
        return a((byte) 0, 311, com.xm.sdk.struct.c.b.a(i3, i2, jSONArray));
    }

    protected int setAudioRecCalFlag(int i2, int i3) {
        return a((byte) 0, APPToDevS.xMP2P_CMD_SET_RECAIFLAG, com.xm.sdk.struct.c.b.v(i2, i3));
    }

    protected int setBaseStationTone(int i2) {
        return a((byte) 0, APPToDevS.xMP2P_CMD_SET_DEVICE_SOUND_STATUS, com.xm.sdk.struct.c.b.n(this.b, i2));
    }

    protected int setBitRate(int i2, int i3) {
        return this.S ? a((byte) 0, 306, com.xm.sdk.struct.c.a.a(i3, i2)) : a((byte) 0, 306, com.xm.sdk.struct.c.b.k(i3, i2));
    }

    protected int setCameraAlarmVolume(int i2, int i3) {
        return a((byte) 0, 21, com.xm.sdk.struct.c.b.j(i2, i3));
    }

    protected int setCameraAutoAnswer(int i2) {
        return a((byte) 0, APPToDevS.xMP2P_CMD_SET_AUTO_ANSWER, com.xm.sdk.struct.c.b.Q(i2));
    }

    protected int setCameraBackgroundMode(int i2, int i3, int i4) {
        if (this.S) {
            return a((byte) 0, 401, com.xm.sdk.struct.c.a.a(i2, i3, i4));
        }
        return -999999;
    }

    protected int setCameraScreenBrightness(int i2) {
        return a((byte) 0, 43, com.xm.sdk.struct.c.b.i(i2));
    }

    protected int setCameraSwitch(int i2, int i3) {
        JSONObject json = getJSON();
        try {
            json.put("camera_on", i3);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return a((byte) 0, 17, json.toString().getBytes());
    }

    protected int setCameraTamperAlarm(int i2, int i3) {
        return a((byte) 0, APPToDevS.XMP2P_CMD_SET_TAMPER_ALARM, com.xm.sdk.struct.c.b.a(i2, i3));
    }

    protected int setCameraTone(int i2, int i3) {
        return a((byte) 0, APPToDevS.xMP2P_CMD_SET_CAMERA_SOUND_STATUS, com.xm.sdk.struct.c.b.l(i2, i3));
    }

    protected int setCameraVideoMode(int i2, int i3) {
        return a((byte) 0, APPToDevS.xMP2P_CMD_SET_VIDEOMODE, com.xm.sdk.struct.c.b.A(i3, i2));
    }

    protected int setCameraVolume(int i2, int i3) {
        return a((byte) 0, APPToDevS.xMP2P_CMD_SET_DSP_VOL, com.xm.sdk.struct.c.b.o(i2, i3));
    }

    public int setCameraWorkMode(int i2, int i3, int i4) {
        JSONObject json = getJSON();
        try {
            json.put("work_mode", i2);
            json.put(com.xm.adorcam.common.Constants.JsonKey.JSON_CLIP_LENGTH_KEY, i3);
            json.put(com.xm.adorcam.common.Constants.JsonKey.JSON_RE_TRIGGER_KEY, i4);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return a((byte) 0, 25, json.toString().getBytes());
    }

    protected int setChargeMode(int i2) {
        JSONObject json = getJSON();
        try {
            json.put("mode", i2);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return a((byte) 0, APPToDevS.xMP2P_CMD_SET_CHARGE_MODE, json.toString().getBytes());
    }

    protected void setComDefaultChannel(int i2) {
        this.b = i2;
    }

    protected int setCorridorLightsMode(int i2, int i3, int i4) {
        return a((byte) 0, 349, com.xm.sdk.struct.c.b.d(i2, i3, i4));
    }

    protected int setCorridorLightsSwitch(int i2, int i3) {
        return a((byte) 0, APPToDevS.xMP2P_CMD_CTR_LIGHT, com.xm.sdk.struct.c.b.f(i2, i3));
    }

    protected int setDeviceAudioVol(int i2, int i3) {
        return a((byte) 0, APPToDevS.xMP2P_CMD_SET_AUDIOVOL, com.xm.sdk.struct.c.b.j(i2, i3));
    }

    protected int setDeviceMicVol(int i2) {
        JSONObject jSONObjectC = c(this.b);
        try {
            jSONObjectC.put("volume", i2);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return a((byte) 0, APPToDevS.xMP2P_CMD_SET_DEVICE_MIC_VOL, jSONObjectC.toString().getBytes());
    }

    protected int setDeviceSceneMode(int i2, List<CameraSceneInfo> list) {
        JSONObject json = getJSON();
        try {
            json.put("scene_mode", i2);
            JSONArray jSONArray = new JSONArray();
            if (list != null) {
                for (CameraSceneInfo cameraSceneInfo : list) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("camera_sn", cameraSceneInfo.getCameraSn());
                    jSONObject.put("record_state", cameraSceneInfo.isRecordState());
                    jSONObject.put("push_state", cameraSceneInfo.isPushState());
                    jSONObject.put("camera_alarm_state", cameraSceneInfo.isCameraAlarmState());
                    jSONObject.put("base_alarm_state", cameraSceneInfo.isBaseAlarmState());
                    jSONArray.put(jSONObject);
                }
            }
            json.put("camera_scene", jSONArray);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return a((byte) 0, 16, json.toString().getBytes());
    }

    protected int setGravitySensor(int i2) {
        return a((byte) 0, APPToDevS.xMP2P_CMD_SET_GRAVITY_SENSOR, com.xm.sdk.struct.c.b.c(i2));
    }

    protected int setGravitySensor(String str, int i2) {
        return a((byte) 0, APPToDevS.xMP2P_CMD_SET_GRAVITY_SENSOR, com.xm.sdk.struct.c.b.a(str, i2));
    }

    protected int setIRMode(int i2, int i3) {
        return a((byte) 0, 308, com.xm.sdk.struct.c.b.q(i3, i2));
    }

    protected int setIRMode(int i2, int i3, int i4, int i5) {
        return a((byte) 0, 308, com.xm.sdk.struct.c.b.b(i3, i2, i4, i5));
    }

    protected void setJpegStreamCallback(OnJpegStreamCallback onJpegStreamCallback) {
        this.W = onJpegStreamCallback;
    }

    protected int setLightSwitch(int i2, int i3) {
        return a((byte) 0, APPToDevS.xMP2P_CMD_SET_LEDCTRL, com.xm.sdk.struct.c.b.r(i2, i3));
    }

    public void setLogOutSteamListener(com.xm.sdk.interfaces.a aVar) {
        this.X = aVar;
    }

    protected int setMagnetSensor(int i2) {
        return a((byte) 0, APPToDevS.XMP2P_CMD_SET_TAMPER_ALARM, com.xm.sdk.struct.c.b.c(i2));
    }

    protected int setMagnetSensor(String str, int i2) {
        return a((byte) 0, APPToDevS.XMP2P_CMD_SET_TAMPER_ALARM, com.xm.sdk.struct.c.b.a(str, i2));
    }

    protected int setMirrorMode(int i2, int i3) {
        return a((byte) 0, 307, com.xm.sdk.struct.c.b.s(i3, i2));
    }

    protected int setMotionDetectParam(int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        return a((byte) 0, 304, com.xm.sdk.struct.c.b.a(i10, i2, i3, i4, i5, i6, i7, i8, i9));
    }

    protected int setMotionDetectParam(int i2, int i3, int i4, JSONArray jSONArray) {
        return a((byte) 0, 304, com.xm.sdk.struct.c.b.a(i2, this.c, i4, i3, jSONArray));
    }

    protected int setMotionDetectionLevel(int i2, int i3) {
        return a((byte) 0, APPToDevS.xMP2P_CMD_SET_SADTHR, com.xm.sdk.struct.c.b.z(i2, i3));
    }

    protected int setOSDDisplay(int i2, int i3) {
        return a((byte) 0, APPToDevS.xMP2P_CMD_SET_IFOSDDISPLAY, com.xm.sdk.struct.c.b.p(i2, i3));
    }

    protected int setPIRSensitivity(int i2, int i3) {
        return a((byte) 0, 310, com.xm.sdk.struct.c.b.u(i3, i2));
    }

    protected int setPIRSwitch(int i2, int i3) {
        return a((byte) 0, 309, com.xm.sdk.struct.c.b.t(i3, i2));
    }

    protected int setPlanAlarmSwitch(int i2, int i3, int i4, int i5) {
        return a((byte) 0, APPToDevS.xMP2P_CMD_SET_PLANALARM, com.xm.sdk.struct.c.b.c(i2, i3, i4, i5));
    }

    protected int setPowerFreq(int i2) {
        JSONObject json = getJSON();
        try {
            json.put("freq", i2);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return a((byte) 0, 128, json.toString().getBytes());
    }

    protected int setPresButtonLed(int i2, int i3, int i4) {
        return a((byte) 0, APPToDevS.xMP2P_CMD_SET_PRES_BUTTON_LED, com.xm.sdk.struct.c.b.e(i2, i3, i4));
    }

    protected int setRadarSensitivity(int i2, int i3) {
        return a((byte) 0, 126, com.xm.sdk.struct.c.b.f(this.b, i2, i3));
    }

    protected int setRecFileLengthByTime(int i2, int i3, int i4) {
        return a((byte) 0, 303, com.xm.sdk.struct.c.b.g(i2, i3, i4));
    }

    protected int setRecFileTime(int i2, int i3) {
        return a((byte) 0, APPToDevS.xMP2P_CMD_SET_RECFILETIME, com.xm.sdk.struct.c.b.w(i2, i3));
    }

    protected int setRecMode(int i2, int i3) {
        return a((byte) 0, APPToDevS.xMP2P_CMD_SET_RECMODE, com.xm.sdk.struct.c.b.x(i2, i3));
    }

    protected int setRecMode(int i2, int i3, int i4, int i5) {
        return a((byte) 0, APPToDevS.xMP2P_CMD_SET_RECMODE, com.xm.sdk.struct.c.b.d(i2, i3, i4, i5));
    }

    protected int setResolution(int i2, int i3) {
        return this.S ? a((byte) 0, 305, com.xm.sdk.struct.c.a.b(i3, i2)) : a((byte) 0, 305, com.xm.sdk.struct.c.b.y(i3, i2));
    }

    protected int setSDCardRecycleFlag(int i2, int i3) {
        return a((byte) 0, APPToDevS.xMP2P_CMD_SET_CIRCFLAG, com.xm.sdk.struct.c.b.m(i2, i3));
    }

    protected int setSpotlight(int i2, int i3, int i4) {
        JSONObject jSONObjectC = c(this.b);
        try {
            jSONObjectC.put(com.xm.adorcam.common.Constants.JsonKey.JSON_CTRL_KEY, i2);
            if (i3 > 0) {
                jSONObjectC.put("spotlight_bri", i3);
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return i4 != 1 ? a((byte) 0, 27, jSONObjectC.toString().getBytes()) : a((byte) 0, 28, jSONObjectC.toString().getBytes());
    }

    public void setStreamListener(StreamListener streamListener) {
        SignaCallback signaCallback;
        if (streamListener == null) {
            this.f = null;
            return;
        }
        this.f = streamListener;
        if (this.A == null) {
            signaCallback = new SignaCallback(streamListener);
        } else {
            this.A = null;
            signaCallback = new SignaCallback(streamListener);
        }
        this.A = signaCallback;
        com.xm.sdk.interfaces.av.c cVar = this.g;
        if (cVar != null) {
            cVar.a(0);
            this.h.a(0);
            this.i.a(0);
        }
        this.g = new com.xm.sdk.interfaces.av.c(streamListener);
        this.h = new com.xm.sdk.interfaces.av.a(streamListener);
        this.i = new com.xm.sdk.interfaces.av.e();
        this.h.a(this.z);
        this.g.a(this.z);
    }

    protected int setTinkleVolume(int i2) {
        JSONObject jSONObjectC = c(this.b);
        try {
            jSONObjectC.put("camera_sn", this.c);
            jSONObjectC.put("volume", i2);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return a((byte) 0, APPToDevS.XMP2P_CMD_SET_DINGTONE_VOLUME, jSONObjectC.toString().getBytes());
    }

    protected int setToneLanguage(int i2) {
        return a((byte) 0, 300, com.xm.sdk.struct.c.b.R(i2));
    }

    protected int setVideoQuality(int i2, int i3) {
        return a((byte) 0, APPToDevS.xMP2P_CMD_SET_VIDEORATE, com.xm.sdk.struct.c.b.B(i3, i2));
    }

    public int setVideoResolution(int i2, int i3) {
        return a((byte) 0, 13, com.xm.sdk.struct.c.b.C(i3, i2));
    }

    protected int setVideoSCATTR(int i2, int i3, int i4, int i5, int i6) {
        return a((byte) 0, APPToDevS.xMP2P_CMD_SET_VIDEOCSCATTR, com.xm.sdk.struct.c.b.a(i2, i3, i4, i5, i6));
    }

    protected int setVoiceCode(String str) {
        JSONObject jSONObjectC = c(this.b);
        try {
            jSONObjectC.put(com.xm.adorcam.common.Constants.VOICE_CODE, str);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return a((byte) 0, APPToDevS.xMP2P_CMD_SET_VOICE_CODE, jSONObjectC.toString().getBytes());
    }

    protected int setWiFiConnectStatus(int i2) {
        return a(this.c, i2);
    }

    protected int setWideDynaRange(int i2) {
        return a((byte) 0, 127, com.xm.sdk.struct.c.b.T(i2));
    }

    public int setxMP2P_CMD_SET_OPT_CHANNEL(int i2) {
        return a((byte) 0, 12, c(i2).toString().getBytes());
    }

    protected int startAudioStream() {
        return g();
    }

    protected int startConnectDevice(ParamConnectDev paramConnectDev, ParamConnectP2P paramConnectP2P) {
        if (a(paramConnectDev, paramConnectP2P) > 0) {
            k();
            a(paramConnectDev.getUserName(), paramConnectDev.getPassword(), paramConnectDev.getUserId());
        } else {
            b(this.a);
        }
        return this.a;
    }

    protected int startConnectDevice(ParamConnectDev paramConnectDev, ParamConnectP2P paramConnectP2P, ParamInitDev paramInitDev) {
        if (a(paramConnectDev, paramConnectP2P) > 0) {
            k();
            if (paramInitDev == null) {
                a(paramConnectDev.getUserName(), paramConnectDev.getPassword(), paramConnectDev.getUserId());
                return this.a;
            }
            a(paramConnectDev.getUserName(), paramConnectDev.getPassword(), paramInitDev.getEnableVideo(), paramInitDev.getEnableMic(), paramInitDev.getRes());
            if (paramInitDev.getEnableVideo() == 1) {
                l();
            }
            if (paramInitDev.getEnableMic() == 1) {
                i();
            }
        } else {
            b(this.a);
        }
        return this.a;
    }

    @Deprecated
    protected int startConnectDevice(String str, int i2, byte b, String str2, String str3) {
        if (a(str, i2, b, str2, str3) > 0) {
            k();
            a(str2, str3, "");
        } else {
            b(this.a);
        }
        return this.a;
    }

    @Deprecated
    protected int startConnectDevice(String str, int i2, byte b, String str2, String str3, int i3, int i4, int i5) {
        if (a(str, i2, b, str2, str3) > 0) {
            k();
            a(str2, str3, i3, i4, i5);
            if (i3 == 1) {
                l();
            }
            if (i4 == 1) {
                i();
            }
        } else {
            b(this.a);
        }
        return this.a;
    }

    @Deprecated
    protected int startConnectDevice(String str, int i2, String str2, String str3) {
        if (a(str, i2, (byte) 14, str2, str3) > 0) {
            k();
            a(str2, str3, "");
        } else {
            b(this.a);
        }
        return this.a;
    }

    public void startCustomChannelReadThread(OnCustomReadCallback onCustomReadCallback) {
        if (this.P == null) {
            this.Q = onCustomReadCallback;
            d dVar = new d();
            this.P = dVar;
            dVar.a = true;
            com.xm.sdk.c.b.b(dVar);
            com.xm.sdk.c.b.a(this.P);
        }
    }

    protected int startFetchRecThumb(String str, String str2, int i2) {
        int iA = a((byte) 0, 118, com.xm.sdk.struct.c.b.a(i2, str, str2));
        if (iA >= 0) {
            if (this.k != null || this.f1130q || this.u || this.s) {
                this.f1130q = true;
            } else {
                this.u = true;
                k kVar = new k();
                this.k = kVar;
                kVar.start();
                g gVar = new g();
                this.l = gVar;
                gVar.start();
            }
            this.F = true;
        }
        return iA;
    }

    protected int startTalkback() {
        return this.S ? a((byte) 0, 6, com.xm.sdk.struct.c.a.f(this.b)) : a((byte) 0, 10, c(this.b).toString().getBytes());
    }

    protected int startVideoStream() {
        int iA = a((byte) 0, 2, c(this.b).toString().getBytes());
        if (iA >= 0) {
            l();
        }
        return iA;
    }

    protected int stopAudioStream() {
        return b();
    }

    protected int stopConnectDevice() {
        com.xm.sdk.interfaces.av.c cVar = this.g;
        if (cVar != null) {
            cVar.a(0);
            this.h.a(0);
            com.xm.sdk.interfaces.av.e eVar = this.i;
            if (eVar != null) {
                eVar.a(0);
            }
        }
        this.v = false;
        this.f1130q = false;
        this.F = false;
        this.r = false;
        this.s = false;
        this.t = false;
        this.u = false;
        this.k = null;
        this.l = null;
        this.w = false;
        this.B = false;
        XMLog.log("ForceClose--------->m_handleSession=" + this.a);
        XMLog.log("ForceClose--------->connectting=" + this.U);
        int i2 = this.a;
        if (i2 < 0) {
            if (this.U) {
                PPCS_APIs.PPCS_Connect_Break();
                this.U = false;
            }
            return this.a;
        }
        int iPPCS_ForceClose = PPCS_APIs.PPCS_ForceClose(i2);
        this.U = false;
        XMLog.log("ForceClose--------->m_handleSession=" + this.a + ", close=" + iPPCS_ForceClose);
        this.a = -1;
        return iPPCS_ForceClose;
    }

    public void stopCustomChannelReadThread() {
        d dVar = this.P;
        if (dVar != null) {
            dVar.a = false;
            com.xm.sdk.c.b.b(dVar);
            this.P = null;
            this.Q = null;
        }
        SignaCallback signaCallback = this.A;
        if (signaCallback != null) {
            signaCallback.setOnCustomSendCallback(null);
        }
    }

    protected int stopFetchRecThumb() {
        return a((byte) 0, 119, com.xm.sdk.struct.c.b.b(this.b));
    }

    protected void stopStreamComCtrlBuffer() {
        com.xm.sdk.interfaces.av.c cVar = this.g;
        if (cVar != null) {
            cVar.a(0);
            this.h.a(0);
            this.i.a(0);
        }
        this.f1130q = false;
        this.F = false;
        this.r = false;
        this.s = false;
        this.t = false;
        this.u = false;
        this.v = false;
        this.k = null;
        this.l = null;
        this.w = false;
    }

    protected int stopTalkback() {
        return this.S ? a((byte) 0, 7, com.xm.sdk.struct.c.a.c(this.b)) : a((byte) 0, 11, c(this.b).toString().getBytes());
    }

    protected int stopVideoStream() {
        this.f1130q = false;
        this.F = false;
        XMLog.log(2, "m_TreadSeparateVideoData---> over  1");
        this.k = null;
        this.l = null;
        return a((byte) 0, 3, c(this.b).toString().getBytes());
    }

    protected int syncDeviceInfo() {
        return this.S ? a((byte) 0, 41, com.xm.sdk.struct.c.a.d(this.b)) : a((byte) 0, 41, com.xm.sdk.struct.c.b.h(this.b));
    }

    protected int syncDeviceTime(long j2, int i2, String str, int i3) {
        return a((byte) 0, 313, com.xm.sdk.struct.c.b.a(j2, i2, str, i3));
    }

    protected int syncDevicetime() {
        return a((byte) 0, 313, com.xm.sdk.struct.c.b.a(com.xm.sdk.a.d.b(), 500, com.xm.sdk.a.d.c(), com.xm.sdk.a.d.a()));
    }

    protected int syncQuickVoice() {
        return a((byte) 0, APPToDevS.xMP2P_CMD_SYNC_DOOR_VOICE, com.xm.sdk.struct.c.b.b());
    }

    public void updateCustomSendState(int i2, int i3, int i4) {
        f fVar = this.R;
        if (fVar == null) {
            return;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                return;
            }
            fVar.g = true;
        } else {
            if (i4 < 0 || i4 >= i3) {
                return;
            }
            fVar.a(i4);
        }
    }

    protected int uploadDeviceLog(int i2) {
        return a((byte) 0, 2000, com.xm.sdk.struct.c.b.b(i2));
    }

    protected int xMP2P_CMD_GET_DOMAN() {
        return a((byte) 0, 5001, com.xm.sdk.struct.c.b.b(this.b));
    }

    protected int xMP2P_CMD_GET_PLANRECORDINFO(int i2) {
        return a((byte) 0, 318, com.xm.sdk.struct.c.b.G(i2));
    }

    protected int xMP2P_CMD_GET_SESSION_NUM(int i2) {
        return a((byte) 0, 122, com.xm.sdk.struct.c.b.f(i2));
    }

    protected int xMP2P_CMD_GET_VIDEOAREAPTZ(int i2, int i3) {
        return a((byte) 0, APPToDevS.xMP2P_CMD_GET_VIDEOAREAPTZ, com.xm.sdk.struct.c.b.h(i2, i3));
    }

    protected int xMP2P_CMD_SET_DOMAN(String str) {
        return a((byte) 0, APPToDevS.xMP2P_CMD_SET_DOMAN, com.xm.sdk.struct.c.b.d(str));
    }

    protected int xMP2P_CMD_SET_PLANRECORDINFO(int i2) {
        return a((byte) 0, 317, com.xm.sdk.struct.c.b.S(i2));
    }

    protected int xMP2P_CMD_SET_VIDEOAREAPTZ(int i2, int i3, int i4, int i5, int i6, int i7) {
        return a((byte) 0, APPToDevS.xMP2P_CMD_SET_VIDEOAREAPTZ, com.xm.sdk.struct.c.b.a(i2, i3, i4, i5, i6, i7));
    }
}
