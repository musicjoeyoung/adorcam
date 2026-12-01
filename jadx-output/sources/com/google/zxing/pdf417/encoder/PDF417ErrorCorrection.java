package com.google.zxing.pdf417.encoder;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.FrameMetricsAggregator;
import androidx.core.view.InputDeviceCompat;
import com.alibaba.fastjson.asm.Opcodes;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.internal.ViewUtils;
import com.google.zxing.WriterException;
import com.google.zxing.pdf417.PDF417Common;
import com.mylhyl.circledialog.params.PopupParams;
import com.xm.adorcam.common.Constants;
import com.xm.sdk.struct.APPToDevS;

/* JADX INFO: loaded from: classes3.dex */
final class PDF417ErrorCorrection {
    private static final int[][] EC_COEFFICIENTS = {new int[]{27, 917}, new int[]{522, 568, 723, 809}, new int[]{237, 308, 436, 284, 646, 653, 428, APPToDevS.xMP2P_CMD_QUICK_REPLY_UPDATE}, new int[]{274, 562, 232, 755, 599, 524, 801, 132, 295, 116, 442, 428, 295, 42, Opcodes.ARETURN, 65}, new int[]{APPToDevS.xMP2P_CMD_GET_DEVICE_SOUND_STATUS, 575, 922, 525, Opcodes.ARETURN, 586, 640, APPToDevS.xMP2P_CMD_SET_VIDEORATE, 536, 742, 677, 742, 687, 284, Opcodes.INSTANCEOF, 517, BaseQuickAdapter.HEADER_VIEW, 494, 263, 147, 593, 800, 571, APPToDevS.xMP2P_CMD_GET_VIDEOMODE, 803, 133, 231, 390, 685, APPToDevS.xMP2P_CMD_GET_ALARMTIME, 63, 410}, new int[]{539, TypedValues.CycleType.TYPE_CUSTOM_WAVE_SHAPE, 6, 93, 862, 771, 453, 106, TypedValues.MotionType.TYPE_QUANTIZE_MOTIONSTEPS, 287, 107, TypedValues.PositionType.TYPE_SIZE_PERCENT, 733, 877, APPToDevS.XMP2P_CMD_SET_DINGTONE_MODEL, TypedValues.MotionType.TYPE_QUANTIZE_INTERPOLATOR_ID, 723, 476, 462, 172, 430, TypedValues.MotionType.TYPE_POLAR_RELATIVETO, 858, 822, 543, APPToDevS.xMP2P_CMD_GET_CAMERA_LIST, FrameMetricsAggregator.EVERY_DURATION, 400, 672, 762, 283, Opcodes.INVOKESTATIC, 440, 35, 519, 31, 460, 594, 225, 535, 517, APPToDevS.xMP2P_CMD_GET_ALARMSOUNDSTATUS, TypedValues.MotionType.TYPE_ANIMATE_RELATIVE_TO, Opcodes.IFLE, 651, 201, 488, 502, 648, 733, 717, 83, 404, 97, 280, 771, 840, 629, 4, APPToDevS.XMP2P_CMD_SET_DINGTONE_MODEL, 843, 623, 264, 543}, new int[]{PopupParams.TRIANGLE_RIGHT_CENTER, 310, 864, 547, 858, 580, 296, APPToDevS.xMP2P_CMD_QUICK_REPLY_UPDATE, 53, 779, 897, 444, 400, 925, 749, 415, 822, 93, 217, 208, PDF417Common.MAX_CODEWORDS_IN_BARCODE, 244, 583, 620, 246, Opcodes.LCMP, 447, 631, 292, 908, 490, TypedValues.TransitionType.TYPE_AUTO_TRANSITION, 516, 258, 457, 907, 594, 723, 674, 292, 272, 96, 684, 432, 686, TypedValues.MotionType.TYPE_ANIMATE_CIRCLEANGLE_TO, 860, 569, Opcodes.INSTANCEOF, 219, APPToDevS.xMP2P_CMD_SET_VOICE_CODE, 186, 236, 287, Opcodes.CHECKCAST, 775, 278, 173, 40, APPToDevS.xMP2P_CMD_QUICK_REPLY_UPDATE, 712, 463, 646, 776, 171, 491, 297, 763, 156, 732, 95, 270, 447, 90, TypedValues.PositionType.TYPE_PERCENT_Y, 48, 228, 821, 808, 898, 784, 663, 627, APPToDevS.xMP2P_CMD_SET_DEVICE_SHAKING, APPToDevS.XMP2P_CMD_SET_DINGTONE_VOICE_TYPE, 262, APPToDevS.xMP2P_CMD_QUICK_REPLY_PLAY, TypedValues.MotionType.TYPE_QUANTIZE_MOTION_PHASE, 754, APPToDevS.xMP2P_CMD_GET_SADTHR, 89, 614, 87, 432, 670, 616, 157, APPToDevS.xMP2P_CMD_SET_QUICK_VOICE, 242, 726, 600, 269, APPToDevS.xMP2P_CMD_SET_CONNECT_WIFI_STATUS, 898, 845, 454, 354, APPToDevS.xMP2P_CMD_GET_DSP_STATUS, 814, 587, 804, 34, 211, APPToDevS.xMP2P_CMD_GET_ALARMTIME, 539, 297, 827, 865, 37, 517, 834, 315, 550, 86, 801, 4, 108, 539}, new int[]{524, 894, 75, 766, 882, 857, 74, 204, 82, 586, 708, 250, TypedValues.Custom.TYPE_DIMENSION, 786, 138, 720, 858, 194, 311, 913, 275, 190, APPToDevS.xMP2P_CMD_SET_CONNECT_WIFI_STATUS, 850, 438, 733, 194, 280, 201, 280, 828, 757, 710, 814, 919, 89, 68, 569, 11, 204, 796, TypedValues.MotionType.TYPE_ANIMATE_RELATIVE_TO, 540, 913, 801, TypedValues.TransitionType.TYPE_DURATION, 799, 137, 439, 418, 592, 668, 353, 859, APPToDevS.xMP2P_CMD_SET_AI_FILTER, 694, APPToDevS.xMP2P_CMD_SET_AUDIOVOL, 240, 216, 257, 284, 549, 209, 884, 315, 70, APPToDevS.xMP2P_CMD_SET_LEDCTRL, 793, 490, 274, 877, Opcodes.IF_ICMPGE, 749, 812, 684, 461, APPToDevS.xMP2P_CMD_GET_CIRCFLAG, APPToDevS.xMP2P_CMD_GET_CAMERA_LIST, 849, PopupParams.TRIANGLE_RIGHT_CENTER, 307, 291, 803, 712, 19, APPToDevS.xMP2P_CMD_SET_PRES_BUTTON_LED, 399, 908, 103, FrameMetricsAggregator.EVERY_DURATION, 51, 8, 517, 225, 289, 470, 637, 731, 66, 255, 917, 269, 463, 830, 730, 433, 848, PopupParams.TRIANGLE_RIGHT_BOTTOM, 136, 538, TypedValues.Custom.TYPE_REFERENCE, 90, 2, 290, 743, Opcodes.IFNONNULL, 655, TypedValues.Custom.TYPE_STRING, APPToDevS.xMP2P_CMD_SET_LEDCTRL, 49, 802, 580, APPToDevS.xMP2P_CMD_SET_VIDEO_FRAME_RATE, 588, Opcodes.NEWARRAY, 462, 10, 134, 628, APPToDevS.xMP2P_CMD_GET_VIDEOMODE, 479, APPToDevS.xMP2P_CMD_GET_DSP_STATUS, 739, 71, 263, 318, APPToDevS.xMP2P_CMD_SET_QUICK_VOICE, 601, Opcodes.CHECKCAST, TypedValues.MotionType.TYPE_ANIMATE_RELATIVE_TO, 142, 673, 687, 234, 722, APPToDevS.XMP2P_CMD_SET_DINGTONE_BELL_REFRESH, Opcodes.RETURN, 752, TypedValues.MotionType.TYPE_PATHMOTION_ARC, 640, 455, Opcodes.INSTANCEOF, 689, TypedValues.TransitionType.TYPE_TRANSITION_FLAGS, 805, 641, 48, 60, 732, 621, 895, 544, 261, 852, 655, 309, 697, 755, 756, 60, 231, 773, 434, 421, 726, 528, 503, 118, 49, 795, 32, 144, 500, 238, 836, 394, 280, 566, APPToDevS.xMP2P_CMD_SET_VIDEOMODE, 9, 647, 550, 73, 914, APPToDevS.xMP2P_CMD_GET_RECMODE, 126, 32, 681, APPToDevS.xMP2P_CMD_SET_ALARMTIME, 792, 620, 60, TypedValues.MotionType.TYPE_POLAR_RELATIVETO, 441, Opcodes.GETFIELD, 791, 893, 754, TypedValues.MotionType.TYPE_ANIMATE_RELATIVE_TO, APPToDevS.XMP2P_CMD_SET_DINGTONE_VOLUME, 228, 749, 760, 213, 54, 297, 134, 54, 834, 299, 922, 191, 910, 532, TypedValues.MotionType.TYPE_POLAR_RELATIVETO, 829, 189, 20, Opcodes.GOTO, 29, 872, 449, 83, 402, 41, 656, TypedValues.PositionType.TYPE_SIZE_PERCENT, 579, 481, 173, 404, 251, 688, 95, 497, 555, 642, 543, 307, Opcodes.IF_ICMPEQ, 924, 558, 648, 55, 497, 10}, new int[]{APPToDevS.xMP2P_CMD_GET_ALARMSOUNDSTATUS, 77, APPToDevS.xMP2P_CMD_SYNC_DOOR_VOICE, TypedValues.PositionType.TYPE_PERCENT_HEIGHT, 35, 599, 428, 207, 409, 574, 118, 498, 285, APPToDevS.xMP2P_CMD_QUICK_REPLY_PLAY, APPToDevS.xMP2P_CMD_CTR_LIGHT, 492, 197, 265, 920, 155, 914, 299, 229, 643, 294, 871, 306, 88, 87, Opcodes.INSTANCEOF, APPToDevS.xMP2P_CMD_GET_ALARMSOUNDSTATUS, 781, 846, 75, 327, 520, 435, 543, Constants.Config.ADD_FRAGMENT_TO_DEVICEINFO_ACTIVITY_RESULT_CODE_203, 666, 249, APPToDevS.xMP2P_CMD_GET_IFOSDDISPLAY, 781, 621, 640, 268, 794, 534, 539, 781, 408, 390, 644, 102, 476, 499, 290, 632, 545, 37, 858, 916, 552, 41, 542, 289, 122, 272, APPToDevS.XMP2P_CMD_SET_DINGTONE_VOLUME, 800, 485, 98, 752, 472, 761, 107, 784, 860, 658, 741, 290, 204, 681, 407, 855, 85, 99, 62, 482, Opcodes.GETFIELD, 20, 297, 451, 593, 913, 142, 808, 684, 287, 536, 561, 76, 653, 899, 729, 567, 744, 390, InputDeviceCompat.SOURCE_DPAD, Opcodes.CHECKCAST, 516, 258, 240, 518, 794, 395, ViewUtils.EDGE_TO_EDGE_FLAGS, 848, 51, TypedValues.MotionType.TYPE_QUANTIZE_MOTIONSTEPS, APPToDevS.XMP2P_CMD_SET_DINGTONE_BELL_REFRESH, 168, 190, 826, APPToDevS.xMP2P_CMD_GET_LEDCTRL, 596, 786, 303, 570, APPToDevS.XMP2P_CMD_SET_DINGTONE_MODEL, 415, 641, 156, 237, 151, 429, 531, 207, 676, 710, 89, 168, 304, 402, 40, 708, 575, Opcodes.IF_ICMPGE, 864, 229, 65, 861, 841, 512, 164, 477, 221, 92, APPToDevS.xMP2P_CMD_SET_PRES_BUTTON_LED, 785, 288, APPToDevS.xMP2P_CMD_GET_PRES_BUTTON_LED, 850, 836, 827, 736, TypedValues.TransitionType.TYPE_TRANSITION_FLAGS, 94, 8, 494, 114, PopupParams.TRIANGLE_RIGHT_CENTER, 2, 499, 851, 543, 152, 729, 771, 95, 248, APPToDevS.xMP2P_CMD_GET_DEVICE_SOUND_STATUS, 578, APPToDevS.xMP2P_CMD_SET_VIDEOAREAPTZ, 856, 797, 289, 51, 684, 466, 533, 820, 669, 45, TypedValues.Custom.TYPE_COLOR, 452, Opcodes.GOTO, APPToDevS.xMP2P_CMD_GET_RECMODE, 244, 173, 35, 463, 651, 51, 699, 591, 452, 578, 37, 124, 298, APPToDevS.xMP2P_CMD_GET_RECAIFLAG, 552, 43, 427, 119, 662, 777, 475, 850, 764, APPToDevS.xMP2P_CMD_GET_AUTO_ANSWER, 578, 911, 283, 711, 472, TypedValues.CycleType.TYPE_EASING, 245, 288, 594, 394, FrameMetricsAggregator.EVERY_DURATION, 327, 589, 777, 699, 688, 43, 408, 842, APPToDevS.XMP2P_CMD_SET_DINGTONE_VOLUME, 721, PopupParams.TRIANGLE_RIGHT_CENTER, 560, 644, 714, 559, 62, 145, 873, 663, 713, Opcodes.IF_ICMPEQ, 672, 729, 624, 59, Opcodes.INSTANCEOF, 417, Opcodes.IFLE, 209, 563, 564, APPToDevS.xMP2P_CMD_SET_RECMODE, 693, 109, TypedValues.MotionType.TYPE_DRAW_PATH, 563, APPToDevS.xMP2P_CMD_GET_CAMERA_SOUND_STATUS, Opcodes.PUTFIELD, 772, 677, 310, 248, 353, 708, 410, 579, 870, 617, 841, 632, 860, 289, 536, 35, 777, 618, 586, TypedValues.CycleType.TYPE_WAVE_OFFSET, 833, 77, 597, APPToDevS.xMP2P_CMD_GET_IFOSDDISPLAY, 269, 757, 632, 695, 751, APPToDevS.xMP2P_CMD_SET_ALARMTIME, 247, Opcodes.INVOKESTATIC, 45, 787, 680, 18, 66, 407, APPToDevS.xMP2P_CMD_GET_AI_FILTER, 54, 492, 228, 613, 830, 922, 437, 519, 644, TypedValues.Custom.TYPE_DIMENSION, 789, TypedValues.CycleType.TYPE_EASING, 305, 441, 207, 300, 892, 827, 141, 537, APPToDevS.XMP2P_CMD_SET_DINGTONE_MODEL, 662, InputDeviceCompat.SOURCE_DPAD, 56, 252, APPToDevS.xMP2P_CMD_SET_VIDEOCSCATTR, 242, 797, 838, 837, 720, 224, 307, 631, 61, 87, 560, 310, 756, 665, 397, 808, 851, 309, 473, 795, APPToDevS.xMP2P_CMD_SET_DEVICE_SHAKING, 31, 647, 915, 459, 806, 590, 731, TypedValues.CycleType.TYPE_WAVE_PHASE, 216, 548, 249, APPToDevS.xMP2P_CMD_SET_VIDEORATE, 881, 699, 535, 673, 782, 210, 815, TypedValues.Custom.TYPE_DIMENSION, 303, 843, 922, 281, 73, 469, 791, 660, Opcodes.IF_ICMPGE, 498, 308, 155, TypedValues.CycleType.TYPE_CUSTOM_WAVE_SHAPE, 907, 817, Opcodes.NEW, 62, 16, TypedValues.CycleType.TYPE_WAVE_PHASE, 535, APPToDevS.xMP2P_CMD_GET_SADTHR, 286, 437, APPToDevS.xMP2P_CMD_SET_CONNECT_WIFI_STATUS, BaseQuickAdapter.HEADER_VIEW, TypedValues.MotionType.TYPE_QUANTIZE_MOTIONSTEPS, 296, 183, 923, 116, 667, 751, 353, 62, APPToDevS.xMP2P_CMD_SET_CAMERA_SOUND_STATUS, 691, APPToDevS.xMP2P_CMD_QUICK_REPLY_UPDATE, 687, 842, 37, APPToDevS.xMP2P_CMD_GET_PRES_BUTTON_LED, 720, 742, APPToDevS.xMP2P_CMD_GET_ALARMTIME, 5, 39, 923, 311, TypedValues.CycleType.TYPE_WAVE_OFFSET, 242, 749, APPToDevS.xMP2P_CMD_SET_VIDEORATE, 54, 669, 316, APPToDevS.xMP2P_CMD_GET_RECMODE, 299, 534, 105, 667, 488, 640, 672, 576, 540, 316, 486, 721, TypedValues.MotionType.TYPE_QUANTIZE_MOTIONSTEPS, 46, 656, 447, 171, 616, 464, 190, 531, 297, APPToDevS.xMP2P_CMD_SET_VIDEORATE, 762, 752, 533, 175, 134, 14, APPToDevS.XMP2P_CMD_SET_DINGTONE_MODEL, 433, 717, 45, 111, 20, 596, 284, 736, 138, 646, 411, 877, 669, 141, 919, 45, 780, 407, 164, APPToDevS.xMP2P_CMD_GET_RECAIFLAG, 899, Opcodes.IF_ACMPEQ, 726, 600, APPToDevS.xMP2P_CMD_SET_AUDIOVOL, 498, 655, APPToDevS.xMP2P_CMD_GET_PRES_BUTTON_LED, 752, ViewUtils.EDGE_TO_EDGE_FLAGS, 223, 849, 647, 63, 310, 863, 251, APPToDevS.xMP2P_CMD_SET_CAMERA_SOUND_STATUS, 304, 282, 738, 675, 410, 389, 244, 31, 121, 303, 263}};

    private PDF417ErrorCorrection() {
    }

    static int getErrorCorrectionCodewordCount(int i) {
        if (i < 0 || i > 8) {
            throw new IllegalArgumentException("Error correction level must be between 0 and 8!");
        }
        return 1 << (i + 1);
    }

    static int getRecommendedMinimumErrorCorrectionLevel(int i) throws WriterException {
        if (i <= 0) {
            throw new IllegalArgumentException("n must be > 0");
        }
        if (i <= 40) {
            return 2;
        }
        if (i <= 160) {
            return 3;
        }
        if (i <= 320) {
            return 4;
        }
        if (i <= 863) {
            return 5;
        }
        throw new WriterException("No recommendation possible");
    }

    static String generateErrorCorrection(CharSequence charSequence, int i) {
        int errorCorrectionCodewordCount = getErrorCorrectionCodewordCount(i);
        char[] cArr = new char[errorCorrectionCodewordCount];
        int length = charSequence.length();
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = errorCorrectionCodewordCount - 1;
            int iCharAt = (charSequence.charAt(i2) + cArr[i3]) % PDF417Common.NUMBER_OF_CODEWORDS;
            while (i3 >= 1) {
                cArr[i3] = (char) ((cArr[i3 - 1] + (929 - ((EC_COEFFICIENTS[i][i3] * iCharAt) % PDF417Common.NUMBER_OF_CODEWORDS))) % PDF417Common.NUMBER_OF_CODEWORDS);
                i3--;
            }
            cArr[0] = (char) ((929 - ((iCharAt * EC_COEFFICIENTS[i][0]) % PDF417Common.NUMBER_OF_CODEWORDS)) % PDF417Common.NUMBER_OF_CODEWORDS);
        }
        StringBuilder sb = new StringBuilder(errorCorrectionCodewordCount);
        for (int i4 = errorCorrectionCodewordCount - 1; i4 >= 0; i4--) {
            char c = cArr[i4];
            if (c != 0) {
                cArr[i4] = (char) (929 - c);
            }
            sb.append(cArr[i4]);
        }
        return sb.toString();
    }
}
