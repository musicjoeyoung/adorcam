package com.xmitech.sdk.utlis;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.media.AudioRecord;
import android.media.AudioTrack;
import android.media.audiofx.AcousticEchoCanceler;
import android.media.audiofx.NoiseSuppressor;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import com.xm.sdk.struct.APPToDevS;
import com.xmitech.media.sdk.Apm;
import com.xmitech.sdk.AudioFrame;
import com.xmitech.sdk.H264Frame;
import com.xmitech.sdk.VideoBasic;
import com.xmitech.sdk.frame.FrameAV;
import com.xmitech.sdk.frame.VideoFrame;
import com.xmitech.sdk.interfaces.AVFilterListener;
import com.xmitech.sdk.interfaces.VideoPackagedListener;
import com.xmitech.sdk.log.LogCodec;
import com.yuv.display.MyBitmapFactory;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes2.dex */
public class k {
    private static Context e0;
    static com.xmitech.sdk.utlis.a<byte[]> f0 = new com.xmitech.sdk.utlis.a<>();
    static com.xmitech.sdk.utlis.a<FrameAV> g0 = new com.xmitech.sdk.utlis.a<>();
    static com.xmitech.sdk.utlis.a<H264Frame> h0 = new com.xmitech.sdk.utlis.a<>();
    static com.xmitech.sdk.utlis.a<H264Frame> i0 = new com.xmitech.sdk.utlis.a<>();
    static com.xmitech.sdk.utlis.a<FrameAV> j0 = new com.xmitech.sdk.utlis.a<>();
    public byte[] A;
    f B;
    g C;
    d D;
    private AudioTrack E;
    boolean F;
    boolean G;
    boolean H;
    boolean I;
    int J;
    int K;
    boolean L;
    boolean M;
    boolean N;
    private long O;
    private long P;
    private long Q;
    private long R;
    private long S;
    private long T;
    private double U;
    private int V;
    com.xmitech.sdk.utlis.e W;
    com.xmitech.sdk.utlis.e X;
    com.xmitech.sdk.utlis.e Y;
    private int Z;
    AVFilterListener a;
    int a0;
    com.xmitech.sdk.utlis.d b;
    com.xmitech.sdk.utlis.c b0;
    com.xmitech.sdk.utlis.b c0;
    private int d;
    com.xmitech.sdk.utlis.e d0;
    private com.xmitech.media.sdk.a j;
    private TextureView k;
    private Surface l;
    private SurfaceHolder m;
    private SurfaceHolder.Callback n;
    private boolean o;
    private int p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f1132q;
    private Apm r;
    h u;
    e v;
    private int w;
    private int x;
    private String y;
    public AudioRecord z;
    private int c = 1;
    private int e = 10;
    private int f = 100;
    private int g = 10;
    private int h = 1;
    private int i = 80;
    private boolean s = true;
    private boolean t = false;

    class a implements TextureView.SurfaceTextureListener {
        final /* synthetic */ String a;

        a(String str) {
            this.a = str;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            LogCodec.log("TextureView H265 ---------> onSurfaceTextureAvailable");
            k.this.p = i;
            k.this.f1132q = i2;
            if (k.this.l != null) {
                k.this.l.release();
            }
            k.this.a(surfaceTexture, this.a);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            LogCodec.log("TextureView H265 ---------> onSurfaceTextureDestroyed");
            if (k.this.l == null) {
                return false;
            }
            k.this.l.release();
            return false;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            LogCodec.log("TextureView H265 ---------> onSurfaceTextureSizeChanged");
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    }

    class b implements SurfaceHolder.Callback {
        b() {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            LogCodec.log("H265 ---------> surfaceChanged");
            k.this.p = i2;
            k.this.f1132q = i3;
            LogCodec.log("H265 ---------> holderWidth :" + k.this.p);
            LogCodec.log("H265 ---------> holderHeight :" + k.this.f1132q);
            k kVar = k.this;
            kVar.l = kVar.m.getSurface();
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        }
    }

    class c implements com.xmitech.sdk.utlis.b.InterfaceC0086b {
        c() {
        }

        @Override // com.xmitech.sdk.utlis.b.InterfaceC0086b
        public void a(byte[] bArr, int i, int i2) {
            if (k.this.s) {
                if (bArr == null || !k.this.G) {
                    return;
                }
            } else if (bArr == null || !k.this.G) {
                return;
            }
            k.f0.a(bArr);
        }
    }

    private class d extends Thread {
        private d() {
        }

        /* synthetic */ d(k kVar, a aVar) {
            this();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            while (true) {
                k kVar = k.this;
                if (!kVar.F) {
                    kVar.D = null;
                    k.g0.a();
                    k.this.X.a();
                    k.this.a("AudioPCMThread------>Release");
                    return;
                }
                if (kVar.X.c() >= 320) {
                    try {
                        if (k.this.Z == 0) {
                            byte[] bArrA = k.this.X.a(APPToDevS.xMP2P_CMD_GET_VIDEOMODE);
                            byte[] bArrDecodeG711a = com.xmitech.media.sdk.b.b().decodeG711a(bArrA, bArrA.length);
                            if (k.this.s) {
                                if (k.this.r != null && k.this.r.getInit() && bArrDecodeG711a != null) {
                                    k kVar2 = k.this;
                                    if (kVar2.I) {
                                        kVar2.W.a(bArrDecodeG711a);
                                    }
                                    if (k.this.G) {
                                        k.f0.a(bArrDecodeG711a);
                                    }
                                }
                            } else if (bArrDecodeG711a != null) {
                                if (k.this.G) {
                                    k.f0.a(bArrDecodeG711a);
                                }
                                k kVar3 = k.this;
                                if (kVar3.I) {
                                    kVar3.W.a(bArrDecodeG711a);
                                }
                            }
                        } else {
                            int unused = k.this.Z;
                        }
                    } catch (Exception unused2) {
                    }
                } else {
                    try {
                        Thread.sleep(40L);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }

    public class e extends Thread {
        public e() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            LogCodec.log("AudioRTCThread--->" + k.this.I);
            k kVar = k.this;
            kVar.a0 = 0;
            com.xmitech.sdk.utlis.d dVar = kVar.b;
            if (dVar != null) {
                dVar.b();
            }
            while (true) {
                k kVar2 = k.this;
                boolean z = kVar2.I;
                com.xmitech.sdk.utlis.e eVar = kVar2.W;
                if (!z) {
                    eVar.a();
                    k.j0.a();
                    LogCodec.log("AudioRTCThread------>Release");
                    return;
                } else if (eVar.c() >= 640) {
                    try {
                        k kVar3 = k.this;
                        k.this.c(kVar3.b.a(kVar3.W.a(640)));
                    } catch (Exception unused) {
                    }
                } else {
                    try {
                        Thread.sleep(70L);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }

    public class f extends Thread {
        public f() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            k.this.e();
            AudioRecord audioRecord = k.this.z;
            if (audioRecord == null) {
                return;
            }
            try {
                audioRecord.startRecording();
            } catch (Exception e) {
                LogCodec.log(e);
            }
            int i = k.this.i;
            short[] sArr = new short[i];
            byte[] bArr = new byte[k.this.i * 2];
            LogCodec.log("initAudioRecordAndTrack-->" + k.this.i);
            while (k.this.z.getRecordingState() == 3) {
                if (!k.this.s) {
                    k kVar = k.this;
                    AudioRecord audioRecord2 = kVar.z;
                    byte[] bArr2 = kVar.A;
                    audioRecord2.read(bArr2, 0, bArr2.length);
                    k kVar2 = k.this;
                    kVar2.a(kVar2.A, 0);
                } else if (k.this.z.read(sArr, 0, i) == i) {
                    for (int i2 = 0; i2 < k.this.h; i2++) {
                        int i3 = (i2 * i) / k.this.h;
                        if (k.this.r != null && k.this.r.getInit()) {
                            k.this.r.SetStreamDelay(60);
                            k.this.r.ProcessCaptureStream(sArr, i3);
                        }
                    }
                    ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).asShortBuffer().put(sArr);
                    if (k.this.Z == 1) {
                        k.this.a(bArr, 0);
                    } else {
                        k.this.Y.a(bArr);
                        if (k.this.Y.c() >= 640) {
                            k.this.a(k.this.Y.a(640), 0);
                        }
                    }
                }
            }
            k.this.Y.a();
        }
    }

    public class g extends Thread {
        public g() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            int i;
            short[] sArr;
            k kVar;
            AudioTrack audioTrack;
            int length;
            super.run();
            LogCodec.log("mAudioTrack----->go");
            k.f0.a();
            k.this.d0.a();
            try {
                k.this.E.play();
                while (true) {
                    kVar = k.this;
                    if (!kVar.G || !kVar.F) {
                        break;
                    }
                    if (k.f0.b() > 0) {
                        try {
                            byte[] bArrA = k.f0.a(0);
                            k.f0.b(0);
                            if (bArrA != null) {
                                if (k.this.s) {
                                    if (k.this.t) {
                                        k.this.d0.a(bArrA);
                                        while (k.this.d0.c() > k.this.i * 2) {
                                            k kVar2 = k.this;
                                            ByteBuffer.wrap(kVar2.d0.a(kVar2.i * 2)).order(ByteOrder.LITTLE_ENDIAN).asShortBuffer().get(sArr);
                                            if (k.this.r != null && k.this.r.getInit()) {
                                                for (int i2 = 0; i2 < k.this.h; i2++) {
                                                    k.this.r.ProcessRenderStream(sArr, (i2 * i) / k.this.h);
                                                }
                                            }
                                            try {
                                                if (k.this.E.getState() == 1) {
                                                    k.this.E.write(sArr, 0, i);
                                                }
                                            } catch (Exception unused) {
                                            }
                                        }
                                    } else if (k.this.E.getState() == 1) {
                                        audioTrack = k.this.E;
                                        length = bArrA.length;
                                        audioTrack.write(bArrA, 0, length);
                                    }
                                } else if (k.this.E.getState() == 1) {
                                    audioTrack = k.this.E;
                                    length = bArrA.length;
                                    audioTrack.write(bArrA, 0, length);
                                }
                            }
                        } catch (Exception unused2) {
                        }
                    } else {
                        k.this.a(40L);
                    }
                }
            } catch (Exception unused3) {
                LogCodec.log("mAudioTrack----->error");
            }
            i = k.this.i;
            sArr = new short[i];
            kVar.G = false;
            k.f0.a();
            k.this.a("AudioTrackThread------>Release");
        }
    }

    public class h extends Thread {
        public h() {
        }

        /* JADX WARN: Code duplicated, block: B:30:0x00ba  */
        /* JADX WARN: Code duplicated, block: B:32:0x00dc  */
        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            H264Frame h264FrameA;
            Exception e;
            AVFilterListener aVFilterListener;
            super.run();
            LogCodec.log("VideoThread play--> 1_创建---------->" + getName());
            k.h0.a();
            while (k.this.H) {
                if (k.h0.b() > 0) {
                    try {
                        h264FrameA = k.h0.a(0);
                        try {
                            k.h0.b(0);
                        } catch (Exception e2) {
                            e = e2;
                            LogCodec.log(e);
                        }
                    } catch (Exception e3) {
                        h264FrameA = null;
                        e = e3;
                    }
                    if (h264FrameA != null) {
                        if (h264FrameA.getFrameModel() == 10) {
                            aVFilterListener = k.this.a;
                            if (aVFilterListener != null) {
                                aVFilterListener.onVideoFrameUsed(h264FrameA);
                            }
                        } else {
                            k.this.S = h264FrameA.getFrameTimeStamp() - k.this.Q;
                            if (h264FrameA.getFrameModel() == 1) {
                                k.this.j.decodeStream(h264FrameA.getH264(), h264FrameA.getH264().length, h264FrameA.getFrameModel());
                            } else {
                                k.this.j.decodeStream(h264FrameA.getH264(), h264FrameA.getH264().length, h264FrameA.getFrameModel());
                            }
                            k kVar = k.this;
                            if (kVar.J == kVar.j.a()[0]) {
                                k kVar2 = k.this;
                                if (kVar2.K != kVar2.j.a()[1]) {
                                    k kVar3 = k.this;
                                    kVar3.J = kVar3.j.a()[0];
                                    k kVar4 = k.this;
                                    kVar4.K = kVar4.j.a()[1];
                                    if (k.this.a != null) {
                                        VideoBasic videoBasic = new VideoBasic();
                                        videoBasic.setWidth(k.this.J);
                                        videoBasic.setHeight(k.this.K);
                                        k.this.a.onCodecNotify(101, videoBasic);
                                    }
                                }
                            } else {
                                k kVar5 = k.this;
                                kVar5.J = kVar5.j.a()[0];
                                k kVar6 = k.this;
                                kVar6.K = kVar6.j.a()[1];
                                if (k.this.a != null) {
                                    VideoBasic videoBasic2 = new VideoBasic();
                                    videoBasic2.setWidth(k.this.J);
                                    videoBasic2.setHeight(k.this.K);
                                    k.this.a.onCodecNotify(101, videoBasic2);
                                }
                            }
                            k kVar7 = k.this;
                            kVar7.a(kVar7.J, kVar7.K, false);
                            if (k.this.V == 0) {
                                k.this.R = System.currentTimeMillis() - k.this.O;
                                k.this.O = System.currentTimeMillis();
                                k kVar8 = k.this;
                                kVar8.T = kVar8.S - k.this.R;
                                if (k.this.R < 0) {
                                    k.this.R = System.currentTimeMillis();
                                    k.this.Q = h264FrameA.getFrameTimeStamp();
                                } else if (k.this.S < 500 && k.this.S > k.this.R) {
                                    k.this.T -= 20;
                                    try {
                                        if (k.this.T < 0) {
                                            k.this.T = 0L;
                                        }
                                        Thread.sleep(k.this.T);
                                    } catch (InterruptedException e4) {
                                        e4.printStackTrace();
                                    }
                                }
                            } else {
                                k.this.R = System.currentTimeMillis() - k.this.P;
                                if (k.this.R >= 0) {
                                    try {
                                        if (k.this.R < k.this.U) {
                                            k kVar9 = k.this;
                                            kVar9.T = (long) (kVar9.U - k.this.R);
                                            if (k.this.T < 0) {
                                                k.this.T = 0L;
                                            }
                                            Thread.sleep(k.this.T);
                                        }
                                    } catch (InterruptedException e5) {
                                        e5.printStackTrace();
                                    }
                                }
                                k.this.P = System.currentTimeMillis();
                            }
                            k.this.Q = h264FrameA.getFrameTimeStamp();
                            H264Frame h264Frame = new H264Frame();
                            h264Frame.setFrameTimeStamp(h264FrameA.getFrameTimeStamp());
                            h264Frame.setFrameRate(h264FrameA.getFrameRate());
                            h264Frame.setFrameModel(h264FrameA.getFrameModel());
                            h264Frame.setSize(h264FrameA.getH264().length);
                            aVFilterListener = k.this.a;
                            if (aVFilterListener != null) {
                                aVFilterListener.onVideoFrameUsed(h264FrameA);
                            }
                        }
                    }
                } else if (k.h0 == null) {
                    LogCodec.log("VideoThread 3_销毁---------->Null" + getName());
                    break;
                } else {
                    try {
                        Thread.sleep(10L);
                    } catch (InterruptedException e6) {
                        e6.printStackTrace();
                    }
                }
            }
            LogCodec.log("VideoThread 3_销毁---------->" + getName());
            k kVar10 = k.this;
            kVar10.a(kVar10.J, kVar10.K, true);
            k.this.j.release();
            k.this.j = null;
            k kVar11 = k.this;
            kVar11.u = null;
            if (kVar11.H) {
                LogCodec.log("VideoThread rePlay---->");
                k.this.g();
                k kVar12 = k.this;
                kVar12.H = true;
                kVar12.u = kVar12.new h();
                k.this.u.start();
            }
        }
    }

    public k() {
        this.d = 8000;
        new com.xmitech.sdk.utlis.a();
        this.M = false;
        this.O = 0L;
        this.P = 0L;
        this.Q = 0L;
        this.R = 0L;
        this.S = 0L;
        this.T = 0L;
        this.U = 59.4d;
        this.W = new com.xmitech.sdk.utlis.e();
        this.X = new com.xmitech.sdk.utlis.e(16000);
        this.Y = new com.xmitech.sdk.utlis.e(16000);
        this.Z = 0;
        this.c0 = com.xmitech.sdk.utlis.b.a();
        this.d0 = new com.xmitech.sdk.utlis.e();
        this.d = 8000;
        this.j = new com.xmitech.media.sdk.a(null);
        if (this.b == null) {
            this.b = new com.xmitech.sdk.utlis.d();
        }
        if (this.s) {
            o();
            a(this.d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, int i2, boolean z) {
        com.xmitech.media.sdk.a aVar = this.j;
        if (aVar == null) {
            return;
        }
        if (z) {
            if (this.a == null) {
                return;
            }
            this.o = false;
            byte[] frame = aVar.getFrame();
            if (frame == null) {
                this.a.onLastFrameRgbData(null, 0, 0, true);
                return;
            }
            int[] iArrConvertByteToColor = MyBitmapFactory.convertByteToColor(frame);
            if (iArrConvertByteToColor == null) {
                this.a.onLastFrameRgbData(null, 0, 0, true);
                return;
            } else {
                this.a.onLastFrameRgbData(iArrConvertByteToColor, i, i2, true);
                return;
            }
        }
        if (!this.o || this.a == null) {
            return;
        }
        this.o = false;
        byte[] frame2 = aVar.getFrame();
        if (frame2 == null) {
            this.a.onLastFrameRgbData(null, 0, 0, false);
            return;
        }
        int[] iArrConvertByteToColor2 = MyBitmapFactory.convertByteToColor(frame2);
        if (iArrConvertByteToColor2 == null) {
            this.a.onLastFrameRgbData(null, 0, 0, false);
        } else {
            this.a.onLastFrameRgbData(iArrConvertByteToColor2, i, i2, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(long j) {
        try {
            Thread.sleep(j);
        } catch (Exception unused) {
        }
    }

    public static void a(Context context) {
        e0 = context;
        com.xmitech.sdk.a.a.a(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(SurfaceTexture surfaceTexture, String str) {
        if (surfaceTexture != null) {
            this.l = new Surface(surfaceTexture);
            i.a().a(this.l, this.p, this.f1132q, str);
        }
    }

    private void a(SurfaceView surfaceView) {
        this.n = new b();
        SurfaceHolder holder = surfaceView.getHolder();
        this.m = holder;
        holder.addCallback(this.n);
        if (this.j != null) {
            Surface surface = this.m.getSurface();
            this.l = surface;
            this.j.setSurface(surface);
        }
    }

    private void a(TextureView textureView, String str) {
        a(this.k.getSurfaceTexture(), str);
        this.k.setSurfaceTextureListener(new a(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        LogCodec.log(str);
    }

    public static synchronized byte[] b(byte[] bArr) {
        com.xmitech.media.sdk.a aVar = new com.xmitech.media.sdk.a(null);
        aVar.h264ToRGB(bArr, bArr.length);
        aVar.h264ToRGB(bArr, bArr.length);
        byte[] frame = aVar.getFrame();
        if (frame == null) {
            aVar.release();
            return null;
        }
        byte[] bArrCreateRGB = MyBitmapFactory.createRGB(frame, aVar.a()[0], aVar.a()[1]);
        aVar.release();
        return bArrCreateRGB;
    }

    public static String c() {
        return "v1.2.1-20201202";
    }

    private void c(H264Frame h264Frame) {
        if (this.M) {
            if (h264Frame.getFrameModel() == 1 && !this.N) {
                this.N = true;
                com.xmitech.sdk.a.a.a().a(this.y, this.w, this.x);
                com.xmitech.sdk.a.a.a().b(h264Frame.getH264());
            } else if (this.N) {
                com.xmitech.sdk.a.a.a().b(h264Frame.getH264());
            }
        }
        if (h264Frame.getFrameRate() != this.w) {
            com.xmitech.sdk.a.a.a().a(h264Frame.getFrameRate());
        }
    }

    private void c(FrameAV frameAV) {
        if (this.N && frameAV.getFrameType() == 1) {
            c(frameAV.getFrameData());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(byte[] bArr) {
        if (bArr != null) {
            this.a0++;
            com.xmitech.sdk.a.a.a().a(bArr);
        }
    }

    private void d(VideoFrame videoFrame) {
        if (this.M) {
            if (videoFrame.getFrameModel() == 1 && !this.N) {
                this.N = true;
                com.xmitech.sdk.a.a.a().a(this.y, this.w, this.x);
                com.xmitech.sdk.a.a.a().b(videoFrame.getBuff());
            } else if (this.N) {
                com.xmitech.sdk.a.a.a().b(videoFrame.getBuff());
            }
        }
        if (videoFrame.getFrameRate() != this.w) {
            com.xmitech.sdk.a.a.a().a(videoFrame.getFrameRate());
        }
    }

    private void f() {
        int i = this.d;
        int minBufferSize = AudioTrack.getMinBufferSize(i, 4, 2);
        if (this.z == null) {
            this.E = new AudioTrack(3, i, 4, 2, minBufferSize, 1);
        } else {
            this.E = new AudioTrack(3, i, 4, 2, minBufferSize, 1, this.z.getAudioSessionId());
        }
        this.c0.b(this.d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        com.xmitech.media.sdk.a aVar;
        if (this.j == null) {
            if (this.m != null) {
                LogCodec.log("play-->mHolder!=null");
                aVar = new com.xmitech.media.sdk.a(this.m.getSurface());
            } else {
                LogCodec.log("play-->mHolder==null");
                aVar = new com.xmitech.media.sdk.a(null);
            }
            this.j = aVar;
        }
    }

    private void r() {
        g gVar;
        f0.a();
        this.G = true;
        AudioTrack audioTrack = this.E;
        if (audioTrack == null || audioTrack.getState() != 1) {
            AudioTrack audioTrack2 = this.E;
            if (audioTrack2 == null || audioTrack2.getState() != 3) {
                f();
                AudioTrack audioTrack3 = this.E;
                if (audioTrack3 != null && audioTrack3.getState() == 1) {
                    this.E.play();
                }
                this.C = null;
                gVar = new g();
            }
            LogCodec.log("startAudioTrack----->" + this.G);
            this.c0.a(new c());
        }
        this.E.play();
        this.C = null;
        gVar = new g();
        this.C = gVar;
        gVar.start();
        LogCodec.log("startAudioTrack----->" + this.G);
        this.c0.a(new c());
    }

    private void u() {
        this.G = false;
        AudioTrack audioTrack = this.E;
        if (audioTrack == null || audioTrack.getState() != 3) {
            return;
        }
        this.E.stop();
    }

    public void a() {
    }

    public void a(int i) {
        boolean z = i == 16000;
        this.i = (this.c * this.d) / this.f;
        try {
            Apm apm = this.r;
            if (apm == null || !apm.getInit()) {
                Apm apm2 = new Apm(false, false, false, false, false, false, false, z);
                this.r = apm2;
                apm2.HighPassFilter(true);
                this.r.AECMSetSuppressionLevel(Apm.a.Speakerphone);
                this.r.AECM(true);
                this.r.NS(true);
                this.r.NSSetLevel(Apm.d.High);
                this.r.AGCSetAnalogLevelLimits(30, 255);
                this.r.AGCStreamAnalogLevel();
                this.r.AGCSetMode(Apm.c.FixedDigital);
                this.r.AGCSetTargetLevelDbfs(5);
                this.r.AGCSetcompressionGainDb(30);
                this.r.AGCEnableLimiter(true);
                this.r.AGC(true);
            }
        } catch (Exception unused) {
            this.s = false;
        }
    }

    public void a(int i, int i2) {
        AcousticEchoCanceler acousticEchoCancelerCreate;
        this.Z = i;
        this.d = i2;
        this.i = (this.c * i2) / this.f;
        LogCodec.log("initAudioRecordAndTrack---->" + i2);
        int minBufferSize = AudioRecord.getMinBufferSize(i2, 16, 2);
        LogCodec.log("init size=" + minBufferSize);
        this.A = new byte[minBufferSize];
        this.z = new AudioRecord(7, i2, 16, 2, minBufferSize * 4);
        try {
            if (!h() || (acousticEchoCancelerCreate = AcousticEchoCanceler.create(this.z.getAudioSessionId())) == null) {
                return;
            }
            acousticEchoCancelerCreate.setEnabled(true);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void a(AudioFrame audioFrame) {
        this.d = audioFrame.getSampRate();
        this.Z = audioFrame.getFrameType() == 3 ? 1 : 0;
        if (this.s) {
            o();
            a(this.d);
        }
    }

    public void a(H264Frame h264Frame) {
        if (h264Frame.getFrameRate() != this.V) {
            this.V = h264Frame.getFrameRate();
            if (h264Frame.getFrameRate() != 0) {
                this.U = ((double) (1000 / this.V)) * 0.7d;
            }
        }
        if (this.H) {
            h0.a(h264Frame);
        }
        c(h264Frame);
    }

    public void a(FrameAV frameAV) {
        if (this.F) {
            this.Z = frameAV.getFrameType();
            if (frameAV.getFrameType() != 1) {
                this.X.a(frameAV.getFrameData());
            } else if (this.G) {
                this.c0.a(frameAV.getFrameData(), 0, frameAV.getFrameData().length);
            }
        }
        c(frameAV);
    }

    public void a(VideoFrame videoFrame) {
        com.xmitech.sdk.b.a.b().a(videoFrame);
        d(videoFrame);
    }

    public void a(AVFilterListener aVFilterListener) {
        this.a = aVFilterListener;
        com.xmitech.sdk.a.a.a().a(aVFilterListener);
        i.a().a(aVFilterListener);
    }

    public void a(VideoPackagedListener videoPackagedListener) {
        com.xmitech.sdk.a.a.a().a(videoPackagedListener);
    }

    public void a(String str, int i) {
        this.y = str;
        this.w = i;
    }

    public void a(String str, int i, int i2) {
        this.y = str;
        this.w = i;
        this.x = i2;
    }

    public void a(String str, int i, int i2, int i3) {
        if (this.D != null || this.F) {
            this.F = true;
        } else {
            this.F = true;
            g0.a();
            d dVar = new d(this, null);
            this.D = dVar;
            dVar.start();
        }
        if (this.M || this.I) {
            return;
        }
        j0.a();
        this.y = str;
        this.w = i3;
        this.M = true;
        this.I = true;
        i0.a();
        e eVar = new e();
        this.v = eVar;
        eVar.start();
    }

    public void a(String str, int i, int i2, int i3, int i4) {
        this.x = i4;
        if (this.D != null || this.F) {
            this.F = true;
        } else {
            this.F = true;
            g0.a();
            d dVar = new d(this, null);
            this.D = dVar;
            dVar.start();
        }
        if (this.M || this.I) {
            return;
        }
        j0.a();
        this.y = str;
        this.w = i3;
        this.M = true;
        this.I = true;
        i0.a();
        e eVar = new e();
        this.v = eVar;
        eVar.start();
    }

    public void a(boolean z) {
        if (z) {
            r();
        } else {
            u();
        }
    }

    public void a(byte[] bArr) {
        if (this.F) {
            this.Z = 0;
            this.X.a(bArr);
        }
    }

    public void a(byte[] bArr, int i) {
        byte[] bArrEncodePCM;
        AudioFrame audioFrame = new AudioFrame();
        if (this.L) {
            audioFrame.AudioDB = b(bArr, bArr.length);
        }
        com.xmitech.media.sdk.a aVar = this.j;
        if (aVar == null) {
            return;
        }
        if (this.Z == 1) {
            bArrEncodePCM = this.b0.a(bArr);
            audioFrame.frameType = 3;
        } else {
            bArrEncodePCM = aVar.encodePCM(bArr, bArr.length);
            audioFrame.frameType = 1;
        }
        if (bArrEncodePCM != null) {
            audioFrame.AudioBuff = bArrEncodePCM;
            AVFilterListener aVFilterListener = this.a;
            if (aVFilterListener != null) {
                aVFilterListener.onAudioRecordData(audioFrame);
            }
        }
    }

    public int b(byte[] bArr, int i) {
        int i2 = i / 2;
        short[] sArr = new short[i2];
        ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).asShortBuffer().get(sArr);
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            short s = sArr[i4];
            i3 += s * s;
        }
        if (i3 == 0) {
            return 0;
        }
        return (int) (Math.log10((i3 / i) + 1) * 10.0d);
    }

    public void b(int i) {
        com.xmitech.media.sdk.a aVar = this.j;
        if (aVar != null) {
            aVar.setRotate(i);
        }
    }

    public void b(SurfaceView surfaceView) {
        SurfaceHolder surfaceHolder;
        if (surfaceView == null) {
            LogCodec.log("mSurfaceView----->null");
            return;
        }
        a(surfaceView);
        com.xmitech.media.sdk.a aVar = this.j;
        if (aVar == null || (surfaceHolder = this.m) == null) {
            return;
        }
        aVar.a(surfaceHolder.getSurface());
    }

    public void b(TextureView textureView, String str) {
        if (textureView != null) {
            this.k = textureView;
        }
        a(this.k, str);
    }

    public void b(H264Frame h264Frame) {
        if (!this.M) {
            this.M = true;
        }
        if (h264Frame.getFrameModel() == 1 && !this.N) {
            this.N = true;
            com.xmitech.sdk.a.a.a().a(this.y, this.w, this.x);
            com.xmitech.sdk.a.a.a().b(h264Frame.getH264());
        } else if (this.N) {
            com.xmitech.sdk.a.a.a().b(h264Frame.getH264());
        }
        if (h264Frame.getFrameRate() != this.w) {
            com.xmitech.sdk.a.a.a().a(h264Frame.getFrameRate());
        }
    }

    public void b(FrameAV frameAV) {
        if (frameAV.getFrameType() == 1) {
            c(frameAV.getFrameData());
        }
    }

    public void b(VideoFrame videoFrame) {
        videoFrame.getFrameType();
    }

    public void b(boolean z) {
        this.L = z;
    }

    public boolean b() {
        return this.s;
    }

    public void c(VideoFrame videoFrame) {
        if (!this.M) {
            this.M = true;
        }
        if (videoFrame.getFrameModel() == 1 && !this.N) {
            this.N = true;
            com.xmitech.sdk.a.a.a().a(this.y, this.w, this.x);
            com.xmitech.sdk.a.a.a().b(videoFrame.getBuff());
        } else if (this.N) {
            com.xmitech.sdk.a.a.a().b(videoFrame.getBuff());
        }
        if (videoFrame.getFrameRate() != this.w) {
            com.xmitech.sdk.a.a.a().a(videoFrame.getFrameRate());
        }
    }

    public void c(boolean z) {
        this.t = z;
    }

    public void d(boolean z) {
        this.o = z;
    }

    public int[] d() {
        com.xmitech.media.sdk.a aVar = this.j;
        return aVar != null ? aVar.a() : new int[2];
    }

    public void e() {
        AcousticEchoCanceler acousticEchoCancelerCreate;
        int i = this.d;
        this.i = (this.c * i) / this.f;
        int minBufferSize = AudioRecord.getMinBufferSize(i, 16, 2);
        this.A = new byte[minBufferSize];
        this.z = new AudioRecord(7, i, 16, 2, minBufferSize * 4);
        try {
            if (!h() || (acousticEchoCancelerCreate = AcousticEchoCanceler.create(this.z.getAudioSessionId())) == null) {
                return;
            }
            acousticEchoCancelerCreate.setEnabled(true);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void e(boolean z) {
        this.N = false;
        if (!this.H) {
            this.F = false;
        }
        this.I = false;
        com.xmitech.sdk.a.a.a().a(z);
        this.M = false;
    }

    public void f(boolean z) {
        if (z) {
            q();
        } else {
            t();
        }
    }

    public boolean h() {
        return AcousticEchoCanceler.isAvailable();
    }

    public boolean i() {
        return this.G;
    }

    public boolean j() {
        return NoiseSuppressor.isAvailable();
    }

    public boolean k() {
        return this.H;
    }

    public boolean l() {
        return this.M;
    }

    public boolean m() {
        AudioRecord audioRecord = this.z;
        return audioRecord != null && audioRecord.getRecordingState() == 3;
    }

    public void n() {
        if (this.u != null || this.H) {
            this.H = true;
        } else {
            g();
            this.H = true;
            h hVar = new h();
            this.u = hVar;
            hVar.start();
        }
        if (this.D != null || this.F) {
            this.F = true;
            return;
        }
        g0.a();
        this.F = true;
        d dVar = new d(this, null);
        this.D = dVar;
        dVar.start();
    }

    public void o() {
        Apm apm;
        if (!this.s || (apm = this.r) == null) {
            return;
        }
        apm.close();
    }

    public void p() {
        this.F = false;
        AudioRecord audioRecord = this.z;
        if (audioRecord != null) {
            if (audioRecord.getRecordingState() == 3) {
                this.z.stop();
            }
            this.z.release();
        }
        AudioTrack audioTrack = this.E;
        if (audioTrack != null) {
            if (audioTrack.getState() == 3) {
                this.E.stop();
            }
            this.E.release();
        }
        com.xmitech.sdk.utlis.c cVar = this.b0;
        if (cVar != null) {
            cVar.b();
        }
        LogCodec.log("releaseAudio -->");
        com.xmitech.sdk.utlis.b bVar = this.c0;
        if (bVar != null) {
            bVar.b();
        }
        o();
    }

    public void q() {
        AudioRecord audioRecord = this.z;
        if (audioRecord != null && audioRecord.getRecordingState() == 3) {
            LogCodec.log("已经在录音----->");
            return;
        }
        f fVar = new f();
        this.B = fVar;
        fVar.start();
        this.b0 = new com.xmitech.sdk.utlis.c(this.d);
    }

    public void s() {
        this.H = false;
        this.F = false;
        this.G = false;
        i.a().b();
        LogCodec.log("2_ stop开始销毁Thread---------->");
    }

    public void t() {
        AudioRecord audioRecord;
        if (this.B == null || (audioRecord = this.z) == null || audioRecord.getRecordingState() != 3) {
            return;
        }
        this.z.stop();
    }

    public void v() {
        this.N = false;
        if (!this.H) {
            this.F = false;
        }
        this.I = false;
        com.xmitech.sdk.a.a.a().b();
        this.M = false;
    }
}
