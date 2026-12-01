package com.xmitech.sdk;

import android.content.Context;
import android.view.SurfaceView;
import android.view.TextureView;
import com.xmitech.media.sdk.CodecWrapper;
import com.xmitech.sdk.frame.FrameAV;
import com.xmitech.sdk.frame.VideoFrame;
import com.xmitech.sdk.interfaces.AVFilterListener;
import com.xmitech.sdk.interfaces.VideoPackagedListener;
import com.xmitech.sdk.log.LogCodec;
import com.xmitech.sdk.utlis.k;

/* JADX INFO: loaded from: classes2.dex */
public class XmMovieViewController {
    private static Context b;
    k a = new k();

    public XmMovieViewController() {
        LogCodec.log("XmMovieViewController-------------------->Create:" + this.a.toString());
    }

    public static synchronized byte[] h264ToRGB(byte[] bArr) {
        return k.b(bArr);
    }

    public static void init(Context context) {
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            b = applicationContext;
            k.a(applicationContext);
        }
        CodecWrapper.setContext(b);
    }

    public void InputMP4AAC(FrameAV frameAV) {
        this.a.b(frameAV);
    }

    public void InputMP4H264(H264Frame h264Frame) {
        this.a.b(h264Frame);
    }

    public void InputMediaAudio(FrameAV frameAV) {
        this.a.a(frameAV);
    }

    public void InputMediaG711(byte[] bArr) {
        this.a.a(bArr);
    }

    public void InputMediaH264(H264Frame h264Frame) {
        this.a.a(h264Frame);
    }

    @Deprecated
    public boolean SnapImageFile(String str, int i) {
        return false;
    }

    public void enableAudio(boolean z) {
        this.a.a(z);
    }

    public void enableMicDB(boolean z) {
        this.a.b(z);
    }

    public void forceClose() {
        this.a.a();
    }

    @Deprecated
    public boolean getBitmap(String str, int i) {
        return false;
    }

    public String getVersion() {
        return k.c();
    }

    public int[] getVideoResolution() {
        return this.a.d();
    }

    public k getXmitech() {
        return this.a;
    }

    @Deprecated
    public void initAudioRecordAndTrack() {
        this.a.e();
    }

    public void initAudioRecordAndTrack(int i, int i2) {
        this.a.a(i, i2);
    }

    public void inputMP4Video(VideoFrame videoFrame) {
        this.a.c(videoFrame);
    }

    public void inputVideoFrame(VideoFrame videoFrame) {
        this.a.a(videoFrame);
    }

    public boolean isAECAailable() {
        if (this.a.b()) {
            return true;
        }
        return this.a.h();
    }

    public boolean isEnableAudio() {
        return this.a.i();
    }

    public boolean isNSAvailable() {
        if (this.a.b()) {
            return true;
        }
        return this.a.j();
    }

    public boolean isPlay() {
        return this.a.k();
    }

    public boolean isRecord() {
        return this.a.l();
    }

    public boolean isTalkback() {
        return this.a.m();
    }

    public void play() {
        this.a.n();
    }

    public void releaseAudio() {
        this.a.p();
    }

    @Deprecated
    public void releaseVideo() {
    }

    public void setAECM(boolean z) {
        this.a.c(z);
    }

    public void setAudioFrame(AudioFrame audioFrame) {
        this.a.a(audioFrame);
    }

    public void setFilterListener(AVFilterListener aVFilterListener) {
        k kVar = this.a;
        if (kVar != null) {
            kVar.a(aVFilterListener);
        }
    }

    public void setRotate(int i) {
        this.a.b(i);
    }

    public void setSurfaceView(SurfaceView surfaceView) {
        this.a.b(surfaceView);
    }

    public void setTextureView(TextureView textureView, String str) {
        this.a.b(textureView, str);
    }

    public void setVideoFrame(VideoFrame videoFrame) {
        this.a.b(videoFrame);
    }

    public void setVideoPackagedListener(VideoPackagedListener videoPackagedListener) {
        this.a.a(videoPackagedListener);
    }

    public void snapImageRgb() {
        this.a.d(true);
    }

    public void startRecordMP4File(String str, int i) {
        this.a.a(str, i);
    }

    public void startRecordMP4File(String str, int i, int i2) {
        this.a.a(str, i, i2);
    }

    public void startRecordToMP4(String str, int i, int i2, int i3) {
        this.a.a(str, i, i2, i3);
    }

    public void startRecordToMP4(String str, int i, int i2, int i3, int i4) {
        this.a.a(str, i, i2, i3, i4);
    }

    public void stop() {
        this.a.s();
    }

    public void stopRecordToMP4() {
        this.a.v();
    }

    public void stopRecordToMP4(boolean z) {
        this.a.e(z);
    }

    public void talkback(boolean z) {
        this.a.f(z);
    }
}
