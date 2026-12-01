package com.googlecode.mp4parser.h264.model;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class ScalingMatrix {
    public ScalingList[] a;
    public ScalingList[] b;

    public String toString() {
        StringBuilder sb = new StringBuilder("ScalingMatrix{ScalingList4x4=");
        ScalingList[] scalingListArr = this.a;
        sb.append(scalingListArr == null ? null : Arrays.asList(scalingListArr));
        sb.append("\n, ScalingList8x8=");
        ScalingList[] scalingListArr2 = this.b;
        sb.append(scalingListArr2 != null ? Arrays.asList(scalingListArr2) : null);
        sb.append("\n}");
        return sb.toString();
    }
}
