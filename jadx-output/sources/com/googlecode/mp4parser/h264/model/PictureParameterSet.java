package com.googlecode.mp4parser.h264.model;

import com.googlecode.mp4parser.h264.read.CAVLCReader;
import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public class PictureParameterSet extends BitstreamElement {
    public boolean a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public boolean g;
    public int h;
    public int i;
    public boolean j;
    public int k;
    public int l;
    public int m;
    public int n;
    public boolean o;
    public boolean p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f1116q;
    public int[] r;
    public int[] s;
    public int[] t;
    public boolean u;
    public int[] v;
    public PPSExt w;

    public static class PPSExt {
        public boolean a;
        public ScalingMatrix b = new ScalingMatrix();
        public int c;
        public boolean[] d;

        public String toString() {
            return "PPSExt{transform_8x8_mode_flag=" + this.a + ", scalindMatrix=" + this.b + ", second_chroma_qp_index_offset=" + this.c + ", pic_scaling_list_present_flag=" + this.d + '}';
        }
    }

    public static PictureParameterSet a(InputStream inputStream) {
        CAVLCReader cAVLCReader = new CAVLCReader(inputStream);
        PictureParameterSet pictureParameterSet = new PictureParameterSet();
        pictureParameterSet.e = cAVLCReader.c("PPS: pic_parameter_set_id");
        pictureParameterSet.f = cAVLCReader.c("PPS: seq_parameter_set_id");
        pictureParameterSet.a = cAVLCReader.a("PPS: entropy_coding_mode_flag");
        pictureParameterSet.g = cAVLCReader.a("PPS: pic_order_present_flag");
        int iC = cAVLCReader.c("PPS: num_slice_groups_minus1");
        pictureParameterSet.h = iC;
        if (iC > 0) {
            int iC2 = cAVLCReader.c("PPS: slice_group_map_type");
            pictureParameterSet.i = iC2;
            int i = 1;
            int i2 = pictureParameterSet.h + 1;
            pictureParameterSet.r = new int[i2];
            pictureParameterSet.s = new int[i2];
            pictureParameterSet.t = new int[i2];
            if (iC2 == 0) {
                for (int i3 = 0; i3 <= pictureParameterSet.h; i3++) {
                    pictureParameterSet.t[i3] = cAVLCReader.c("PPS: run_length_minus1");
                }
            } else if (iC2 == 2) {
                for (int i4 = 0; i4 < pictureParameterSet.h; i4++) {
                    pictureParameterSet.r[i4] = cAVLCReader.c("PPS: top_left");
                    pictureParameterSet.s[i4] = cAVLCReader.c("PPS: bottom_right");
                }
            } else if (iC2 == 3 || iC2 == 4 || iC2 == 5) {
                pictureParameterSet.u = cAVLCReader.a("PPS: slice_group_change_direction_flag");
                pictureParameterSet.d = cAVLCReader.c("PPS: slice_group_change_rate_minus1");
            } else if (iC2 == 6) {
                if (i2 > 4) {
                    i = 3;
                } else if (i2 > 2) {
                    i = 2;
                }
                int iC3 = cAVLCReader.c("PPS: pic_size_in_map_units_minus1");
                pictureParameterSet.v = new int[iC3 + 1];
                for (int i5 = 0; i5 <= iC3; i5++) {
                    pictureParameterSet.v[i5] = cAVLCReader.b(i, "PPS: slice_group_id [" + i5 + "]f");
                }
            }
        }
        pictureParameterSet.b = cAVLCReader.c("PPS: num_ref_idx_l0_active_minus1");
        pictureParameterSet.c = cAVLCReader.c("PPS: num_ref_idx_l1_active_minus1");
        pictureParameterSet.j = cAVLCReader.a("PPS: weighted_pred_flag");
        pictureParameterSet.k = (int) cAVLCReader.a(2, "PPS: weighted_bipred_idc");
        pictureParameterSet.l = cAVLCReader.b("PPS: pic_init_qp_minus26");
        pictureParameterSet.m = cAVLCReader.b("PPS: pic_init_qs_minus26");
        pictureParameterSet.n = cAVLCReader.b("PPS: chroma_qp_index_offset");
        pictureParameterSet.o = cAVLCReader.a("PPS: deblocking_filter_control_present_flag");
        pictureParameterSet.p = cAVLCReader.a("PPS: constrained_intra_pred_flag");
        pictureParameterSet.f1116q = cAVLCReader.a("PPS: redundant_pic_cnt_present_flag");
        if (cAVLCReader.b()) {
            PPSExt pPSExt = new PPSExt();
            pictureParameterSet.w = pPSExt;
            pPSExt.a = cAVLCReader.a("PPS: transform_8x8_mode_flag");
            if (cAVLCReader.a("PPS: pic_scaling_matrix_present_flag")) {
                for (int i6 = 0; i6 < ((pictureParameterSet.w.a ? 1 : 0) * 2) + 6; i6++) {
                    if (cAVLCReader.a("PPS: pic_scaling_list_present_flag")) {
                        ScalingMatrix scalingMatrix = pictureParameterSet.w.b;
                        ScalingList[] scalingListArr = new ScalingList[8];
                        scalingMatrix.a = scalingListArr;
                        ScalingList[] scalingListArr2 = new ScalingList[8];
                        scalingMatrix.b = scalingListArr2;
                        if (i6 < 6) {
                            scalingListArr[i6] = ScalingList.a(cAVLCReader, 16);
                        } else {
                            scalingListArr2[i6 - 6] = ScalingList.a(cAVLCReader, 64);
                        }
                    }
                }
            }
            pictureParameterSet.w.c = cAVLCReader.b("PPS: second_chroma_qp_index_offset");
        }
        cAVLCReader.e();
        return pictureParameterSet;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PictureParameterSet pictureParameterSet = (PictureParameterSet) obj;
        if (!Arrays.equals(this.s, pictureParameterSet.s) || this.n != pictureParameterSet.n || this.p != pictureParameterSet.p || this.o != pictureParameterSet.o || this.a != pictureParameterSet.a) {
            return false;
        }
        PPSExt pPSExt = this.w;
        if (pPSExt == null) {
            if (pictureParameterSet.w != null) {
                return false;
            }
        } else if (!pPSExt.equals(pictureParameterSet.w)) {
            return false;
        }
        return this.b == pictureParameterSet.b && this.c == pictureParameterSet.c && this.h == pictureParameterSet.h && this.l == pictureParameterSet.l && this.m == pictureParameterSet.m && this.g == pictureParameterSet.g && this.e == pictureParameterSet.e && this.f1116q == pictureParameterSet.f1116q && Arrays.equals(this.t, pictureParameterSet.t) && this.f == pictureParameterSet.f && this.u == pictureParameterSet.u && this.d == pictureParameterSet.d && Arrays.equals(this.v, pictureParameterSet.v) && this.i == pictureParameterSet.i && Arrays.equals(this.r, pictureParameterSet.r) && this.k == pictureParameterSet.k && this.j == pictureParameterSet.j;
    }

    public int hashCode() {
        int iHashCode = (((((((((Arrays.hashCode(this.s) + 31) * 31) + this.n) * 31) + (this.p ? 1231 : 1237)) * 31) + (this.o ? 1231 : 1237)) * 31) + (this.a ? 1231 : 1237)) * 31;
        PPSExt pPSExt = this.w;
        return ((((((((((((((((((((((((((((((((((iHashCode + (pPSExt == null ? 0 : pPSExt.hashCode())) * 31) + this.b) * 31) + this.c) * 31) + this.h) * 31) + this.l) * 31) + this.m) * 31) + (this.g ? 1231 : 1237)) * 31) + this.e) * 31) + (this.f1116q ? 1231 : 1237)) * 31) + Arrays.hashCode(this.t)) * 31) + this.f) * 31) + (this.u ? 1231 : 1237)) * 31) + this.d) * 31) + Arrays.hashCode(this.v)) * 31) + this.i) * 31) + Arrays.hashCode(this.r)) * 31) + this.k) * 31) + (this.j ? 1231 : 1237);
    }

    public String toString() {
        return "PictureParameterSet{\n       entropy_coding_mode_flag=" + this.a + ",\n       num_ref_idx_l0_active_minus1=" + this.b + ",\n       num_ref_idx_l1_active_minus1=" + this.c + ",\n       slice_group_change_rate_minus1=" + this.d + ",\n       pic_parameter_set_id=" + this.e + ",\n       seq_parameter_set_id=" + this.f + ",\n       pic_order_present_flag=" + this.g + ",\n       num_slice_groups_minus1=" + this.h + ",\n       slice_group_map_type=" + this.i + ",\n       weighted_pred_flag=" + this.j + ",\n       weighted_bipred_idc=" + this.k + ",\n       pic_init_qp_minus26=" + this.l + ",\n       pic_init_qs_minus26=" + this.m + ",\n       chroma_qp_index_offset=" + this.n + ",\n       deblocking_filter_control_present_flag=" + this.o + ",\n       constrained_intra_pred_flag=" + this.p + ",\n       redundant_pic_cnt_present_flag=" + this.f1116q + ",\n       top_left=" + this.r + ",\n       bottom_right=" + this.s + ",\n       run_length_minus1=" + this.t + ",\n       slice_group_change_direction_flag=" + this.u + ",\n       slice_group_id=" + this.v + ",\n       extended=" + this.w + '}';
    }
}
