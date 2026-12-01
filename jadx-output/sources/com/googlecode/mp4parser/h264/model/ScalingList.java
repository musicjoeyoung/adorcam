package com.googlecode.mp4parser.h264.model;

import com.googlecode.mp4parser.h264.read.CAVLCReader;

/* JADX INFO: loaded from: classes3.dex */
public class ScalingList {
    public int[] a;
    public boolean b;

    public static ScalingList a(CAVLCReader cAVLCReader, int i) {
        ScalingList scalingList = new ScalingList();
        scalingList.a = new int[i];
        int iB = 8;
        int i2 = 8;
        int i3 = 0;
        while (i3 < i) {
            if (iB != 0) {
                iB = ((cAVLCReader.b("deltaScale") + i2) + 256) % 256;
                scalingList.b = i3 == 0 && iB == 0;
            }
            int[] iArr = scalingList.a;
            if (iB != 0) {
                i2 = iB;
            }
            iArr[i3] = i2;
            i3++;
        }
        return scalingList;
    }

    public String toString() {
        return "ScalingList{scalingList=" + this.a + ", useDefaultScalingMatrixFlag=" + this.b + '}';
    }
}
