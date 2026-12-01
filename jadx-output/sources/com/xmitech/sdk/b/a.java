package com.xmitech.sdk.b;

import com.xmitech.sdk.frame.VideoFrame;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    com.xmitech.sdk.utlis.a<VideoFrame> a = new com.xmitech.sdk.utlis.a<>();

    /* JADX INFO: renamed from: com.xmitech.sdk.b.a$a, reason: collision with other inner class name */
    private static class C0085a {
        private static a a = new a();
    }

    public static a b() {
        return C0085a.a;
    }

    public void a() {
        this.a.a();
    }

    public void a(VideoFrame videoFrame) {
        this.a.a(videoFrame);
    }

    public VideoFrame c() {
        try {
            return this.a.a(0);
        } catch (Exception unused) {
            return null;
        }
    }

    public int d() {
        return this.a.b();
    }

    public void e() {
        try {
            this.a.b(0);
        } catch (Exception unused) {
        }
    }
}
