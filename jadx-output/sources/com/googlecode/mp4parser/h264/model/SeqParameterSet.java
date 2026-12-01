package com.googlecode.mp4parser.h264.model;

import com.googlecode.mp4parser.h264.read.CAVLCReader;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public class SeqParameterSet extends BitstreamElement {
    public int A;
    public int B;
    public int C;
    public boolean D;
    public boolean E;
    public boolean F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int[] K;
    public VUIParameters L;
    public ScalingMatrix M;
    public int N;
    public int a;
    public boolean b;
    public boolean c;
    public boolean d;
    public int e;
    public boolean f;
    public boolean g;
    public boolean h;
    public ChromaFormat i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public boolean p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f1117q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public int x;
    public int y;
    public boolean z;

    public static SeqParameterSet a(InputStream inputStream) {
        CAVLCReader cAVLCReader = new CAVLCReader(inputStream);
        SeqParameterSet seqParameterSet = new SeqParameterSet();
        seqParameterSet.f1117q = (int) cAVLCReader.a(8, "SPS: profile_idc");
        seqParameterSet.r = cAVLCReader.a("SPS: constraint_set_0_flag");
        seqParameterSet.s = cAVLCReader.a("SPS: constraint_set_1_flag");
        seqParameterSet.t = cAVLCReader.a("SPS: constraint_set_2_flag");
        seqParameterSet.u = cAVLCReader.a("SPS: constraint_set_3_flag");
        seqParameterSet.v = cAVLCReader.a("SPS: constraint_set_4_flag");
        seqParameterSet.w = cAVLCReader.a("SPS: constraint_set_5_flag");
        cAVLCReader.a(2, "SPS: reserved_zero_2bits");
        seqParameterSet.x = (int) cAVLCReader.a(8, "SPS: level_idc");
        seqParameterSet.y = cAVLCReader.c("SPS: seq_parameter_set_id");
        int i = seqParameterSet.f1117q;
        if (i == 100 || i == 110 || i == 122 || i == 144) {
            ChromaFormat chromaFormatA = ChromaFormat.a(cAVLCReader.c("SPS: chroma_format_idc"));
            seqParameterSet.i = chromaFormatA;
            if (chromaFormatA == ChromaFormat.g) {
                seqParameterSet.z = cAVLCReader.a("SPS: residual_color_transform_flag");
            }
            seqParameterSet.n = cAVLCReader.c("SPS: bit_depth_luma_minus8");
            seqParameterSet.o = cAVLCReader.c("SPS: bit_depth_chroma_minus8");
            seqParameterSet.p = cAVLCReader.a("SPS: qpprime_y_zero_transform_bypass_flag");
            if (cAVLCReader.a("SPS: seq_scaling_matrix_present_lag")) {
                a(cAVLCReader, seqParameterSet);
            }
        } else {
            seqParameterSet.i = ChromaFormat.e;
        }
        seqParameterSet.j = cAVLCReader.c("SPS: log2_max_frame_num_minus4");
        int iC = cAVLCReader.c("SPS: pic_order_cnt_type");
        seqParameterSet.a = iC;
        if (iC == 0) {
            seqParameterSet.k = cAVLCReader.c("SPS: log2_max_pic_order_cnt_lsb_minus4");
        } else if (iC == 1) {
            seqParameterSet.c = cAVLCReader.a("SPS: delta_pic_order_always_zero_flag");
            seqParameterSet.A = cAVLCReader.b("SPS: offset_for_non_ref_pic");
            seqParameterSet.B = cAVLCReader.b("SPS: offset_for_top_to_bottom_field");
            int iC2 = cAVLCReader.c("SPS: num_ref_frames_in_pic_order_cnt_cycle");
            seqParameterSet.N = iC2;
            seqParameterSet.K = new int[iC2];
            for (int i2 = 0; i2 < seqParameterSet.N; i2++) {
                seqParameterSet.K[i2] = cAVLCReader.b("SPS: offsetForRefFrame [" + i2 + "]");
            }
        }
        seqParameterSet.C = cAVLCReader.c("SPS: num_ref_frames");
        seqParameterSet.D = cAVLCReader.a("SPS: gaps_in_frame_num_value_allowed_flag");
        seqParameterSet.m = cAVLCReader.c("SPS: pic_width_in_mbs_minus1");
        seqParameterSet.l = cAVLCReader.c("SPS: pic_height_in_map_units_minus1");
        boolean zA = cAVLCReader.a("SPS: frame_mbs_only_flag");
        seqParameterSet.E = zA;
        if (!zA) {
            seqParameterSet.g = cAVLCReader.a("SPS: mb_adaptive_frame_field_flag");
        }
        seqParameterSet.h = cAVLCReader.a("SPS: direct_8x8_inference_flag");
        boolean zA2 = cAVLCReader.a("SPS: frame_cropping_flag");
        seqParameterSet.F = zA2;
        if (zA2) {
            seqParameterSet.G = cAVLCReader.c("SPS: frame_crop_left_offset");
            seqParameterSet.H = cAVLCReader.c("SPS: frame_crop_right_offset");
            seqParameterSet.I = cAVLCReader.c("SPS: frame_crop_top_offset");
            seqParameterSet.J = cAVLCReader.c("SPS: frame_crop_bottom_offset");
        }
        if (cAVLCReader.a("SPS: vui_parameters_present_flag")) {
            seqParameterSet.L = a(cAVLCReader);
        }
        cAVLCReader.e();
        return seqParameterSet;
    }

    private static VUIParameters a(CAVLCReader cAVLCReader) {
        VUIParameters vUIParameters = new VUIParameters();
        boolean zA = cAVLCReader.a("VUI: aspect_ratio_info_present_flag");
        vUIParameters.a = zA;
        if (zA) {
            AspectRatio aspectRatioA = AspectRatio.a((int) cAVLCReader.a(8, "VUI: aspect_ratio"));
            vUIParameters.y = aspectRatioA;
            if (aspectRatioA == AspectRatio.b) {
                vUIParameters.b = (int) cAVLCReader.a(16, "VUI: sar_width");
                vUIParameters.c = (int) cAVLCReader.a(16, "VUI: sar_height");
            }
        }
        boolean zA2 = cAVLCReader.a("VUI: overscan_info_present_flag");
        vUIParameters.d = zA2;
        if (zA2) {
            vUIParameters.e = cAVLCReader.a("VUI: overscan_appropriate_flag");
        }
        boolean zA3 = cAVLCReader.a("VUI: video_signal_type_present_flag");
        vUIParameters.f = zA3;
        if (zA3) {
            vUIParameters.g = (int) cAVLCReader.a(3, "VUI: video_format");
            vUIParameters.h = cAVLCReader.a("VUI: video_full_range_flag");
            boolean zA4 = cAVLCReader.a("VUI: colour_description_present_flag");
            vUIParameters.i = zA4;
            if (zA4) {
                vUIParameters.j = (int) cAVLCReader.a(8, "VUI: colour_primaries");
                vUIParameters.k = (int) cAVLCReader.a(8, "VUI: transfer_characteristics");
                vUIParameters.l = (int) cAVLCReader.a(8, "VUI: matrix_coefficients");
            }
        }
        boolean zA5 = cAVLCReader.a("VUI: chroma_loc_info_present_flag");
        vUIParameters.m = zA5;
        if (zA5) {
            vUIParameters.n = cAVLCReader.c("VUI chroma_sample_loc_type_top_field");
            vUIParameters.o = cAVLCReader.c("VUI chroma_sample_loc_type_bottom_field");
        }
        boolean zA6 = cAVLCReader.a("VUI: timing_info_present_flag");
        vUIParameters.p = zA6;
        if (zA6) {
            vUIParameters.f1118q = (int) cAVLCReader.a(32, "VUI: num_units_in_tick");
            vUIParameters.r = (int) cAVLCReader.a(32, "VUI: time_scale");
            vUIParameters.s = cAVLCReader.a("VUI: fixed_frame_rate_flag");
        }
        boolean zA7 = cAVLCReader.a("VUI: nal_hrd_parameters_present_flag");
        if (zA7) {
            vUIParameters.v = b(cAVLCReader);
        }
        boolean zA8 = cAVLCReader.a("VUI: vcl_hrd_parameters_present_flag");
        if (zA8) {
            vUIParameters.w = b(cAVLCReader);
        }
        if (zA7 || zA8) {
            vUIParameters.t = cAVLCReader.a("VUI: low_delay_hrd_flag");
        }
        vUIParameters.u = cAVLCReader.a("VUI: pic_struct_present_flag");
        if (cAVLCReader.a("VUI: bitstream_restriction_flag")) {
            vUIParameters.x = new VUIParameters.BitstreamRestriction();
            cAVLCReader.a("VUI: motion_vectors_over_pic_boundaries_flag");
            vUIParameters.x.a = cAVLCReader.c("VUI max_bytes_per_pic_denom");
            vUIParameters.x.b = cAVLCReader.c("VUI max_bits_per_mb_denom");
            vUIParameters.x.c = cAVLCReader.c("VUI log2_max_mv_length_horizontal");
            vUIParameters.x.d = cAVLCReader.c("VUI log2_max_mv_length_vertical");
            vUIParameters.x.e = cAVLCReader.c("VUI num_reorder_frames");
            vUIParameters.x.f = cAVLCReader.c("VUI max_dec_frame_buffering");
        }
        return vUIParameters;
    }

    private static void a(CAVLCReader cAVLCReader, SeqParameterSet seqParameterSet) {
        seqParameterSet.M = new ScalingMatrix();
        for (int i = 0; i < 8; i++) {
            if (cAVLCReader.a("SPS: seqScalingListPresentFlag")) {
                ScalingMatrix scalingMatrix = seqParameterSet.M;
                ScalingList[] scalingListArr = new ScalingList[8];
                scalingMatrix.a = scalingListArr;
                ScalingList[] scalingListArr2 = new ScalingList[8];
                scalingMatrix.b = scalingListArr2;
                if (i < 6) {
                    scalingListArr[i] = ScalingList.a(cAVLCReader, 16);
                } else {
                    scalingListArr2[i - 6] = ScalingList.a(cAVLCReader, 64);
                }
            }
        }
    }

    private static HRDParameters b(CAVLCReader cAVLCReader) {
        HRDParameters hRDParameters = new HRDParameters();
        hRDParameters.a = cAVLCReader.c("SPS: cpb_cnt_minus1");
        hRDParameters.b = (int) cAVLCReader.a(4, "HRD: bit_rate_scale");
        hRDParameters.c = (int) cAVLCReader.a(4, "HRD: cpb_size_scale");
        int i = hRDParameters.a + 1;
        hRDParameters.d = new int[i];
        hRDParameters.e = new int[i];
        hRDParameters.f = new boolean[i];
        for (int i2 = 0; i2 <= hRDParameters.a; i2++) {
            hRDParameters.d[i2] = cAVLCReader.c("HRD: bit_rate_value_minus1");
            hRDParameters.e[i2] = cAVLCReader.c("HRD: cpb_size_value_minus1");
            hRDParameters.f[i2] = cAVLCReader.a("HRD: cbr_flag");
        }
        hRDParameters.g = (int) cAVLCReader.a(5, "HRD: initial_cpb_removal_delay_length_minus1");
        hRDParameters.h = (int) cAVLCReader.a(5, "HRD: cpb_removal_delay_length_minus1");
        hRDParameters.i = (int) cAVLCReader.a(5, "HRD: dpb_output_delay_length_minus1");
        hRDParameters.j = (int) cAVLCReader.a(5, "HRD: time_offset_length");
        return hRDParameters;
    }

    public String toString() {
        return "SeqParameterSet{ \n        pic_order_cnt_type=" + this.a + ", \n        field_pic_flag=" + this.b + ", \n        delta_pic_order_always_zero_flag=" + this.c + ", \n        weighted_pred_flag=" + this.d + ", \n        weighted_bipred_idc=" + this.e + ", \n        entropy_coding_mode_flag=" + this.f + ", \n        mb_adaptive_frame_field_flag=" + this.g + ", \n        direct_8x8_inference_flag=" + this.h + ", \n        chroma_format_idc=" + this.i + ", \n        log2_max_frame_num_minus4=" + this.j + ", \n        log2_max_pic_order_cnt_lsb_minus4=" + this.k + ", \n        pic_height_in_map_units_minus1=" + this.l + ", \n        pic_width_in_mbs_minus1=" + this.m + ", \n        bit_depth_luma_minus8=" + this.n + ", \n        bit_depth_chroma_minus8=" + this.o + ", \n        qpprime_y_zero_transform_bypass_flag=" + this.p + ", \n        profile_idc=" + this.f1117q + ", \n        constraint_set_0_flag=" + this.r + ", \n        constraint_set_1_flag=" + this.s + ", \n        constraint_set_2_flag=" + this.t + ", \n        constraint_set_3_flag=" + this.u + ", \n        constraint_set_4_flag=" + this.v + ", \n        constraint_set_5_flag=" + this.w + ", \n        level_idc=" + this.x + ", \n        seq_parameter_set_id=" + this.y + ", \n        residual_color_transform_flag=" + this.z + ", \n        offset_for_non_ref_pic=" + this.A + ", \n        offset_for_top_to_bottom_field=" + this.B + ", \n        num_ref_frames=" + this.C + ", \n        gaps_in_frame_num_value_allowed_flag=" + this.D + ", \n        frame_mbs_only_flag=" + this.E + ", \n        frame_cropping_flag=" + this.F + ", \n        frame_crop_left_offset=" + this.G + ", \n        frame_crop_right_offset=" + this.H + ", \n        frame_crop_top_offset=" + this.I + ", \n        frame_crop_bottom_offset=" + this.J + ", \n        offsetForRefFrame=" + this.K + ", \n        vuiParams=" + this.L + ", \n        scalingMatrix=" + this.M + ", \n        num_ref_frames_in_pic_order_cnt_cycle=" + this.N + '}';
    }
}
