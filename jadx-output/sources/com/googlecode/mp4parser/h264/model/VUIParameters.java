package com.googlecode.mp4parser.h264.model;

/* JADX INFO: loaded from: classes3.dex */
public class VUIParameters {
    public boolean a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public boolean f;
    public int g;
    public boolean h;
    public boolean i;
    public int j;
    public int k;
    public int l;
    public boolean m;
    public int n;
    public int o;
    public boolean p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1118q;
    public int r;
    public boolean s;
    public boolean t;
    public boolean u;
    public HRDParameters v;
    public HRDParameters w;
    public BitstreamRestriction x;
    public AspectRatio y;

    public static class BitstreamRestriction {
        public int a;
        public int b;
        public int c;
        public int d;
        public int e;
        public int f;
    }

    public String toString() {
        return "VUIParameters{\naspect_ratio_info_present_flag=" + this.a + "\n, sar_width=" + this.b + "\n, sar_height=" + this.c + "\n, overscan_info_present_flag=" + this.d + "\n, overscan_appropriate_flag=" + this.e + "\n, video_signal_type_present_flag=" + this.f + "\n, video_format=" + this.g + "\n, video_full_range_flag=" + this.h + "\n, colour_description_present_flag=" + this.i + "\n, colour_primaries=" + this.j + "\n, transfer_characteristics=" + this.k + "\n, matrix_coefficients=" + this.l + "\n, chroma_loc_info_present_flag=" + this.m + "\n, chroma_sample_loc_type_top_field=" + this.n + "\n, chroma_sample_loc_type_bottom_field=" + this.o + "\n, timing_info_present_flag=" + this.p + "\n, num_units_in_tick=" + this.f1118q + "\n, time_scale=" + this.r + "\n, fixed_frame_rate_flag=" + this.s + "\n, low_delay_hrd_flag=" + this.t + "\n, pic_struct_present_flag=" + this.u + "\n, nalHRDParams=" + this.v + "\n, vclHRDParams=" + this.w + "\n, bitstreamRestriction=" + this.x + "\n, aspect_ratio=" + this.y + "\n}";
    }
}
