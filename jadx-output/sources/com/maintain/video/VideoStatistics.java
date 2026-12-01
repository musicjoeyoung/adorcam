package com.maintain.video;

import com.maintain.frame.FrameInfo;
import com.xm.sdk.bean.b;
import com.xm.sdk.log.XMLog;

/* JADX INFO: loaded from: classes3.dex */
public class VideoStatistics {
    b<FrameInfo> a = new b<>();
    long b;
    long c;
    long d;
    long e;
    long f;
    long g;
    boolean h;

    private static class SingletonHolder {
        private static VideoStatistics a = new VideoStatistics();

        private SingletonHolder() {
        }
    }

    private class StatisticsThread extends Thread {
        final /* synthetic */ VideoStatistics a;

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (true) {
                VideoStatistics videoStatistics = this.a;
                if (!videoStatistics.h) {
                    return;
                }
                if (videoStatistics.a.b() > 0) {
                    try {
                        FrameInfo frameInfoA = this.a.a.a(0);
                        this.a.a.b(0);
                        this.a.c++;
                        if (frameInfoA.getStatus() == 0) {
                            this.a.b += frameInfoA.getSize();
                        } else {
                            this.a.g++;
                        }
                        int type = frameInfoA.getType();
                        if (type == 1) {
                            this.a.d++;
                        } else if (type != 2) {
                            this.a.f++;
                        } else {
                            this.a.e++;
                        }
                    } catch (Exception e) {
                        XMLog.log(e);
                    }
                } else {
                    try {
                        Thread.sleep(500L);
                    } catch (InterruptedException e2) {
                        e2.printStackTrace();
                    }
                }
            }
        }
    }

    public static VideoStatistics getInstance() {
        return SingletonHolder.a;
    }

    public void addFrameInfo(FrameInfo frameInfo) {
        this.a.a(frameInfo);
    }

    public void clean() {
        this.c = 0L;
        this.h = false;
        this.b = 0L;
        this.d = 0L;
        this.e = 0L;
        this.f = 0L;
        this.g = 0L;
        this.a.a();
    }
}
