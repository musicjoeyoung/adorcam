package com.xmitech.sdk.utlis;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;
import com.xmitech.sdk.log.LogCodec;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private static int d = 8000;
    private MediaCodec a;
    MediaCodec.BufferInfo b;
    InterfaceC0086b c;

    /* JADX INFO: renamed from: com.xmitech.sdk.utlis.b$b, reason: collision with other inner class name */
    public interface InterfaceC0086b {
        void a(byte[] bArr, int i, int i2);
    }

    private static class c {
        private static b a = new b();
    }

    private b() {
    }

    public static b a() {
        return c.a;
    }

    private synchronized boolean a(int i) {
        try {
            LogCodec.log("AacDecode  ----> start ");
            if (this.a != null) {
                LogCodec.log("AacDecode  ----> mDecoder!=null ");
            }
            d = i;
            LogCodec.log("sampleRate--->" + i);
            this.a = MediaCodec.createDecoderByType("audio/mp4a-latm");
            MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat("audio/mp4a-latm", i, 1);
            mediaFormatCreateAudioFormat.setInteger("channel-count", 1);
            mediaFormatCreateAudioFormat.setInteger("bitrate", d);
            mediaFormatCreateAudioFormat.setInteger("is-adts", 1);
            mediaFormatCreateAudioFormat.setInteger("aac-profile", 2);
            int i2 = d == 16000 ? 8 : 11;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(2);
            byteBufferAllocate.put(0, (byte) ((i2 >> 1) | 16));
            byteBufferAllocate.put(1, (byte) (((i2 & 1) << 7) | 8));
            mediaFormatCreateAudioFormat.setByteBuffer("csd-0", byteBufferAllocate);
            this.a.configure(mediaFormatCreateAudioFormat, (Surface) null, (MediaCrypto) null, 0);
            this.b = new MediaCodec.BufferInfo();
            MediaCodec mediaCodec = this.a;
            if (mediaCodec == null) {
                return false;
            }
            mediaCodec.start();
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    public void a(InterfaceC0086b interfaceC0086b) {
        this.c = interfaceC0086b;
    }

    public synchronized void a(byte[] bArr, int i, int i2) {
        try {
            MediaCodec mediaCodec = this.a;
            if (mediaCodec == null) {
                LogCodec.log("aac codec ------>");
                return;
            }
            try {
                ByteBuffer[] outputBuffers = mediaCodec.getOutputBuffers();
                ByteBuffer[] inputBuffers = this.a.getInputBuffers();
                int iDequeueInputBuffer = this.a.dequeueInputBuffer(-1L);
                if (iDequeueInputBuffer >= 0) {
                    ByteBuffer byteBuffer = inputBuffers[iDequeueInputBuffer];
                    byteBuffer.clear();
                    byteBuffer.put(bArr, i, i2);
                    this.a.queueInputBuffer(iDequeueInputBuffer, 0, i2, 0L, 0);
                }
                MediaCodec mediaCodec2 = this.a;
                while (true) {
                    int iDequeueOutputBuffer = mediaCodec2.dequeueOutputBuffer(this.b, 0L);
                    if (iDequeueOutputBuffer < 0) {
                        break;
                    }
                    ByteBuffer byteBuffer2 = outputBuffers[iDequeueOutputBuffer];
                    byte[] bArr2 = new byte[this.b.size];
                    byteBuffer2.get(bArr2);
                    byteBuffer2.clear();
                    InterfaceC0086b interfaceC0086b = this.c;
                    if (interfaceC0086b != null) {
                        interfaceC0086b.a(bArr2, 0, this.b.size);
                    }
                    this.a.releaseOutputBuffer(iDequeueOutputBuffer, false);
                    mediaCodec2 = this.a;
                }
            } catch (Exception e) {
                LogCodec.log(e);
                a(d);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void b() {
        try {
            LogCodec.log("AacDecode  ----> stop ");
            MediaCodec mediaCodec = this.a;
            if (mediaCodec != null) {
                mediaCodec.stop();
                this.a.release();
                this.a = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void b(int i) {
        a(i);
    }
}
