package com.xmitech.sdk.utlis;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.util.Log;
import android.view.Surface;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    private int a = 8000;
    private String b = "audio/mp4a-latm";
    private MediaCodec c;
    private MediaCodec.BufferInfo d;

    public d() {
        a();
    }

    private void a() {
        try {
            MediaFormat mediaFormatCreateAudioFormat = MediaFormat.createAudioFormat("audio/mp4a-latm", this.a, 1);
            mediaFormatCreateAudioFormat.setInteger("bitrate", 48000);
            mediaFormatCreateAudioFormat.setInteger("channel-count", 1);
            mediaFormatCreateAudioFormat.setInteger("channel-mask", 16);
            mediaFormatCreateAudioFormat.setInteger("aac-profile", 2);
            mediaFormatCreateAudioFormat.setInteger("max-input-size", 8000);
            MediaCodec mediaCodecCreateEncoderByType = MediaCodec.createEncoderByType(this.b);
            this.c = mediaCodecCreateEncoderByType;
            mediaCodecCreateEncoderByType.configure(mediaFormatCreateAudioFormat, (Surface) null, (MediaCrypto) null, 1);
            this.d = new MediaCodec.BufferInfo();
        } catch (IOException e) {
            e.printStackTrace();
        }
        MediaCodec mediaCodec = this.c;
        if (mediaCodec == null) {
            Log.e("AudioRecorder", "create mediaEncode failed");
        } else {
            mediaCodec.start();
            this.d = new MediaCodec.BufferInfo();
        }
    }

    private void a(byte[] bArr, int i) {
        bArr[0] = -1;
        bArr[1] = -15;
        bArr[2] = (byte) 108;
        bArr[3] = (byte) ((i >> 11) + 64);
        bArr[4] = (byte) ((i & 2047) >> 3);
        bArr[5] = (byte) (((i & 7) << 5) + 31);
        bArr[6] = -4;
    }

    public byte[] a(byte[] bArr) {
        int iDequeueInputBuffer = this.c.dequeueInputBuffer(-1L);
        if (iDequeueInputBuffer >= 0) {
            ByteBuffer byteBuffer = this.c.getInputBuffers()[iDequeueInputBuffer];
            byteBuffer.clear();
            byteBuffer.put(bArr);
            this.c.queueInputBuffer(iDequeueInputBuffer, 0, bArr.length, 0L, 0);
        }
        int iDequeueOutputBuffer = this.c.dequeueOutputBuffer(this.d, 0L);
        byte[] bArr2 = null;
        while (iDequeueOutputBuffer > 0) {
            int i = this.d.size;
            int i2 = i + 7;
            ByteBuffer byteBuffer2 = this.c.getOutputBuffers()[iDequeueOutputBuffer];
            byteBuffer2.position(this.d.offset);
            byteBuffer2.limit(this.d.offset + i);
            byte[] bArr3 = new byte[i2];
            a(bArr3, i2);
            byteBuffer2.get(bArr3, 7, i);
            byteBuffer2.position(this.d.offset);
            this.c.releaseOutputBuffer(iDequeueOutputBuffer, false);
            iDequeueOutputBuffer = this.c.dequeueOutputBuffer(this.d, 0L);
            bArr2 = bArr3;
        }
        return bArr2;
    }

    public void b() {
        try {
            this.c.stop();
            this.c.release();
            a();
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
    }
}
