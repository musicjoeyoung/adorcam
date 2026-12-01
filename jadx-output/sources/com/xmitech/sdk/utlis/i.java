package com.xmitech.sdk.utlis;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import com.xmitech.sdk.H264Frame;
import com.xmitech.sdk.VideoBasic;
import com.xmitech.sdk.frame.VideoFrame;
import com.xmitech.sdk.interfaces.AVFilterListener;
import com.xmitech.sdk.log.LogCodec;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public class i {
    private MediaCodec a;
    MediaCodec.BufferInfo b;
    private b c;
    private int d;
    private int e;
    AVFilterListener f;
    private int o;
    private long g = 0;
    private long h = 0;
    private long i = 0;
    private long j = 0;
    private long k = 0;
    private long l = 0;
    private long m = 100;
    private double n = 59.4d;
    boolean p = false;

    private static class a {
        private static i a = new i();
    }

    public class b extends Thread {
        public b() {
        }

        /* JADX WARN: Code duplicated, block: B:34:0x0109 A[Catch: InterruptedException -> 0x0114, TRY_LEAVE, TryCatch #1 {InterruptedException -> 0x0114, blocks: (B:32:0x00ff, B:34:0x0109), top: B:65:0x00ff }] */
        /* JADX WARN: Code duplicated, block: B:51:0x016d A[Catch: InterruptedException -> 0x0148, TRY_LEAVE, TryCatch #2 {InterruptedException -> 0x0148, blocks: (B:42:0x0136, B:43:0x0144, B:49:0x0160, B:51:0x016d, B:47:0x014c, B:48:0x0153), top: B:67:0x0136 }] */
        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            i iVar;
            double d;
            long j;
            i iVar2;
            long j2;
            super.run();
            LogCodec.log("VideoThread play--> 1_创建---------->" + getName());
            com.xmitech.sdk.b.a.b().a();
            while (true) {
                i iVar3 = i.this;
                VideoFrame videoFrameC = null;
                if (!iVar3.p) {
                    iVar3.c = null;
                    LogCodec.log("VideoThread 3_销毁---------->" + getName());
                    return;
                }
                int iD = com.xmitech.sdk.b.a.b().d();
                if (iD > 0) {
                    try {
                        videoFrameC = com.xmitech.sdk.b.a.b().c();
                        com.xmitech.sdk.b.a.b().e();
                    } catch (Exception e) {
                        LogCodec.log(e);
                    }
                    if (videoFrameC != null && videoFrameC.getFrameModel() != 10) {
                        i.this.k = videoFrameC.getFrameTimeStamp() - i.this.i;
                        i.this.a(videoFrameC, 0, videoFrameC.getBuff().length);
                        long j3 = 20;
                        if (i.this.o == 0) {
                            i.this.j = System.currentTimeMillis() - i.this.g;
                            i.this.g = System.currentTimeMillis();
                            i iVar4 = i.this;
                            iVar4.l = iVar4.k - i.this.j;
                            if (i.this.j < 0) {
                                i.this.j = System.currentTimeMillis();
                                i.this.i = videoFrameC.getFrameTimeStamp();
                            } else if (i.this.k < 500 && i.this.k > i.this.j) {
                                if (iD > 30) {
                                    i.this.l -= 20;
                                }
                                try {
                                    if (iD > 50) {
                                        iVar2 = i.this;
                                        j2 = iVar2.l - 20;
                                    } else if (iD < 10) {
                                        iVar2 = i.this;
                                        j2 = iVar2.m;
                                    } else if (i.this.l > 0) {
                                        Thread.sleep(i.this.l);
                                    }
                                    if (i.this.l > 0) {
                                        Thread.sleep(i.this.l);
                                    }
                                } catch (InterruptedException e2) {
                                    e2.printStackTrace();
                                }
                                iVar2.l = j2;
                            }
                        } else {
                            i.this.j = System.currentTimeMillis() - i.this.h;
                            if (i.this.j >= 0) {
                                if (iD > 50) {
                                    try {
                                        iVar = i.this;
                                        d = iVar.n - i.this.j;
                                    } catch (InterruptedException e3) {
                                        e3.printStackTrace();
                                    }
                                } else {
                                    if (iD < 10) {
                                        iVar = i.this;
                                        j = iVar.m;
                                    } else {
                                        iVar = i.this;
                                        d = iVar.n;
                                        j3 = i.this.j;
                                    }
                                    iVar.l = j;
                                    if (i.this.l > 0) {
                                        Thread.sleep(i.this.l);
                                    }
                                }
                                j = (long) (d - j3);
                                iVar.l = j;
                                if (i.this.l > 0) {
                                    Thread.sleep(i.this.l);
                                }
                            }
                            i.this.h = System.currentTimeMillis();
                        }
                        i.this.i = videoFrameC.getFrameTimeStamp();
                        H264Frame h264Frame = new H264Frame();
                        h264Frame.setFrameTimeStamp(videoFrameC.getFrameTimeStamp());
                        h264Frame.setFrameRate(videoFrameC.getFrameRate());
                        h264Frame.setFrameModel(videoFrameC.getFrameModel());
                        h264Frame.setSize(videoFrameC.getBuff().length);
                    }
                } else {
                    try {
                        Thread.sleep(50L);
                    } catch (InterruptedException e4) {
                        e4.printStackTrace();
                    }
                }
            }
        }
    }

    public static i a() {
        return a.a;
    }

    public void a(Surface surface, int i, int i2, String str) {
        LogCodec.log("H265 ---------> init ");
        if (this.a != null) {
            b();
        }
        try {
            LogCodec.log("H265 ---------> createDecoderByType ");
            this.a = MediaCodec.createDecoderByType(str);
            if (this.c != null || this.p) {
                this.p = true;
            } else {
                this.p = true;
                b bVar = new b();
                this.c = bVar;
                bVar.start();
            }
            MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(str, i, i2);
            if (this.a != null) {
                LogCodec.log("H265 ---------> configure ");
                this.a.configure(mediaFormatCreateVideoFormat, surface, (MediaCrypto) null, 0);
                this.b = new MediaCodec.BufferInfo();
                this.a.start();
            }
        } catch (IOException e) {
            e.printStackTrace();
            LogCodec.log(e);
        }
    }

    public void a(VideoFrame videoFrame, int i, int i2) {
        try {
            int iDequeueInputBuffer = this.a.dequeueInputBuffer(10L);
            if (iDequeueInputBuffer >= 0) {
                ByteBuffer inputBuffer = this.a.getInputBuffer(iDequeueInputBuffer);
                inputBuffer.clear();
                inputBuffer.put(videoFrame.getBuff(), i, i2);
                this.a.queueInputBuffer(iDequeueInputBuffer, 0, i2, 0L, 0);
            }
            int iDequeueOutputBuffer = this.a.dequeueOutputBuffer(this.b, 10L);
            while (iDequeueOutputBuffer >= 0) {
                this.a.releaseOutputBuffer(iDequeueOutputBuffer, true);
                iDequeueOutputBuffer = this.a.dequeueOutputBuffer(this.b, 0L);
            }
            MediaFormat outputFormat = this.a.getOutputFormat();
            int integer = outputFormat.getInteger("width");
            int integer2 = outputFormat.getInteger("height");
            if (this.d != integer || this.e != integer2) {
                LogCodec.log("H265 ---------> mediaW " + integer);
                LogCodec.log("H265 ---------> mediaH " + integer2);
                this.d = integer;
                this.e = integer2;
                if (this.f != null) {
                    VideoBasic videoBasic = new VideoBasic();
                    videoBasic.setWidth(this.d);
                    videoBasic.setHeight(this.e);
                    this.f.onCodecNotify(101, videoBasic);
                }
            }
            H264Frame h264Frame = new H264Frame();
            h264Frame.setFrameTimeStamp(videoFrame.getFrameTimeStamp());
            h264Frame.setFrameRate(videoFrame.getFrameRate());
            h264Frame.setFrameModel(videoFrame.getFrameModel());
            h264Frame.setSize(videoFrame.getBuff().length);
            AVFilterListener aVFilterListener = this.f;
            if (aVFilterListener != null) {
                aVFilterListener.onVideoFrameUsed(h264Frame);
            }
        } catch (Exception e) {
            LogCodec.log(e);
        }
    }

    public void a(AVFilterListener aVFilterListener) {
        this.f = aVFilterListener;
    }

    public void b() {
        LogCodec.log("H265 ---------> stopCodec");
        this.p = false;
        try {
            MediaCodec mediaCodec = this.a;
            if (mediaCodec != null) {
                mediaCodec.stop();
                this.a.release();
            }
            this.a = null;
        } catch (Exception e) {
            e.printStackTrace();
            this.a = null;
        }
    }
}
