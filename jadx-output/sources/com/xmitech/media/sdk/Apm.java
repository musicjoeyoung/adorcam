package com.xmitech.media.sdk;

import com.amoment.audio.JNISoundTouch;
import com.xmitech.sdk.log.LogCodec;
import com.xmitech.sdk.utlis.k;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public class Apm extends JNISoundTouch {
    private boolean _init;
    private long objData;

    public enum a {
        QuietEarpieceOrHeadset,
        Earpiece,
        LoudEarpiece,
        Speakerphone,
        LoudSpeakerphone
    }

    public enum b {
        LowSuppression,
        ModerateSuppression,
        HighSuppression
    }

    public enum c {
        AdaptiveAnalog,
        AdaptiveDigital,
        FixedDigital
    }

    public enum d {
        Low,
        Moderate,
        High,
        VeryHigh
    }

    public enum e {
        VeryLowLikelihood,
        LowLikelihood,
        ModerateLikelihood,
        HighLikelihood
    }

    static {
        System.loadLibrary("XMApm");
    }

    public Apm(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) throws Exception {
        this._init = false;
        if (Create(z8, z2, z3, z4, z5, z6, z7)) {
            this._init = true;
        } else {
            LogCodec.log("----->_apm init -->false");
            throw new Exception("create apm failed!");
        }
    }

    private native boolean Create(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7);

    private native void Destroy();

    private native int ProcessReverseStream(short[] sArr, int i);

    private native int ProcessReverseStreamEx();

    private native int ProcessStream(short[] sArr, int i);

    private native int ProcessStreamEx();

    private native int aec_clock_drift_compensation_enable(boolean z);

    private native int aec_enable(boolean z);

    private native int aec_set_suppression_level(int i);

    private native int aecm_enable(boolean z);

    private native int aecm_set_suppression_level(int i);

    private native int agc_enable(boolean z);

    private native int agc_enable_limiter(boolean z);

    private native int agc_set_analog_level_limits(int i, int i2);

    private native int agc_set_compression_gain_db(int i);

    private native int agc_set_mode(int i);

    private native int agc_set_stream_analog_level(int i);

    private native int agc_set_target_level_dbfs(int i);

    private native int agc_stream_analog_level();

    private native int high_pass_filter_enable(boolean z);

    private native byte[] initData(byte[] bArr, int i);

    private native int nativeCaptureStreamCacheDirectBufferAddress(ByteBuffer byteBuffer);

    private native int nativeRenderStreamCacheDirectBufferAddress(ByteBuffer byteBuffer);

    private native int ns_enable(boolean z);

    private native int ns_set_level(int i);

    private native int set_stream_delay_ms(int i);

    private native int vad_enable(boolean z);

    private native int vad_set_likelihood(int i);

    private native boolean vad_stream_has_voice();

    public int AEC(boolean z) {
        return aec_enable(z);
    }

    public int AECClockDriftCompensation(boolean z) {
        return aec_clock_drift_compensation_enable(z);
    }

    public int AECM(boolean z) {
        return aecm_enable(z);
    }

    public int AECMSetSuppressionLevel(a aVar) {
        return aecm_set_suppression_level(aVar.ordinal());
    }

    public int AECSetSuppressionLevel(b bVar) {
        return aec_set_suppression_level(bVar.ordinal());
    }

    public int AGC(boolean z) {
        return agc_enable(z);
    }

    public int AGCEnableLimiter(boolean z) {
        return agc_enable_limiter(z);
    }

    public int AGCSetAnalogLevelLimits(int i, int i2) {
        return agc_set_analog_level_limits(i, i2);
    }

    public int AGCSetMode(c cVar) {
        return agc_set_mode(cVar.ordinal());
    }

    public int AGCSetStreamAnalogLevel(int i) {
        return agc_set_stream_analog_level(i);
    }

    public int AGCSetTargetLevelDbfs(int i) {
        return agc_set_target_level_dbfs(i);
    }

    public int AGCSetcompressionGainDb(int i) {
        return agc_set_compression_gain_db(i);
    }

    public int AGCStreamAnalogLevel() {
        return agc_stream_analog_level();
    }

    public int CaptureStreamCacheDirectBufferAddress(ByteBuffer byteBuffer) {
        return nativeCaptureStreamCacheDirectBufferAddress(byteBuffer);
    }

    public int HighPassFilter(boolean z) {
        return high_pass_filter_enable(z);
    }

    public int NS(boolean z) {
        return ns_enable(z);
    }

    public int NSSetLevel(d dVar) {
        return ns_set_level(dVar.ordinal());
    }

    public int ProcessCaptureStream() {
        return ProcessStreamEx();
    }

    public int ProcessCaptureStream(short[] sArr, int i) {
        return ProcessStream(sArr, i);
    }

    public int ProcessRenderStream() {
        return ProcessReverseStreamEx();
    }

    public int ProcessRenderStream(short[] sArr, int i) {
        return ProcessReverseStream(sArr, i);
    }

    public int RenderStreamCacheDirectBufferAddress(ByteBuffer byteBuffer) {
        return nativeRenderStreamCacheDirectBufferAddress(byteBuffer);
    }

    public int SetStreamDelay(int i) {
        return set_stream_delay_ms(i);
    }

    public int VAD(boolean z) {
        return vad_enable(z);
    }

    public boolean VADHasVoice() {
        return vad_stream_has_voice();
    }

    public int VADSetLikeHood(e eVar) {
        return vad_set_likelihood(eVar.ordinal());
    }

    public void close() {
        if (this._init) {
            Destroy();
            this._init = false;
        }
    }

    public byte[] decodeData(byte[] bArr, int i) {
        return initData(bArr, i);
    }

    protected void finalize() throws Throwable {
        super.finalize();
        LogCodec.log("finalize------>");
        close();
    }

    public boolean getInit() {
        return this._init;
    }

    public String getVersion() {
        return k.c();
    }
}
