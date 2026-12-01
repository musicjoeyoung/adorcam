package com.xm.adorcam.utils;

import android.content.Context;
import com.xm.adorcam.R;
import com.xm.adorcam.entity.DialogInfo;

/* JADX INFO: loaded from: classes2.dex */
public class CameraUtils {
    public static int getWiFiSignalPerc(int i, Context context) {
        if (i == -1) {
            return -1;
        }
        if (i >= -40) {
            return 100;
        }
        return (i + 90) * 2;
    }

    public static int getBattery(int i, Context context) {
        if (i > 80) {
            return context.getResources().getIdentifier("icon_battery_5", "drawable", context.getPackageName());
        }
        if (i > 60) {
            return context.getResources().getIdentifier("icon_battery_4", "drawable", context.getPackageName());
        }
        if (i > 40) {
            return context.getResources().getIdentifier("icon_battery_3", "drawable", context.getPackageName());
        }
        if (i > 20) {
            return context.getResources().getIdentifier("icon_battery_2", "drawable", context.getPackageName());
        }
        return i > 1 ? context.getResources().getIdentifier("icon_battery_1", "drawable", context.getPackageName()) : context.getResources().getIdentifier("icon_battery_1", "drawable", context.getPackageName());
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0027 A[PHI: r1
      0x0027: PHI (r1v9 java.lang.String) = 
      (r1v0 java.lang.String)
      (r1v2 java.lang.String)
      (r1v3 java.lang.String)
      (r1v4 java.lang.String)
      (r1v10 java.lang.String)
      (r1v10 java.lang.String)
     binds: [B:34:0x0065, B:31:0x005c, B:27:0x0051, B:23:0x0046, B:11:0x001d, B:13:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:15:0x0029  */
    /* JADX WARN: Code duplicated, block: B:21:0x003e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0040  */
    /* JADX WARN: Code duplicated, block: B:25:0x0049 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x004b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    /* JADX WARN: Code duplicated, block: B:33:0x005f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0068  */
    public static int getModeImage(String str, Context context) {
        String str2;
        String str3 = "A3";
        if (str == null || (!str.equals("A3-B") && !str.equals("A4Pro"))) {
            if (str != null) {
                str2 = "B1";
                if (str.equals("B1") || str.equals("camera")) {
                    str3 = str2;
                } else if (str == null && (str.equals("gateway") || str.equals("J1"))) {
                    str3 = "base";
                } else if (str != null) {
                    str2 = "C1";
                    if (str.equals("C1")) {
                        str3 = str2;
                    } else if (str != null) {
                        str2 = "A3R";
                        if (str.equals("A3R")) {
                            str3 = str2;
                        } else if (str != null) {
                            str2 = "C2";
                            if (str.equals("C2")) {
                                str3 = str2;
                            } else {
                                str2 = "D1";
                                if ("D1".equals(str)) {
                                    str3 = str2;
                                } else {
                                    "A3-4M".equals(str);
                                }
                            }
                        } else {
                            str2 = "D1";
                            if ("D1".equals(str)) {
                                str3 = str2;
                            } else {
                                "A3-4M".equals(str);
                            }
                        }
                    } else if (str != null) {
                        str2 = "C2";
                        if (str.equals("C2")) {
                            str3 = str2;
                        } else {
                            str2 = "D1";
                            if ("D1".equals(str)) {
                                str3 = str2;
                            } else {
                                "A3-4M".equals(str);
                            }
                        }
                    } else {
                        str2 = "D1";
                        if ("D1".equals(str)) {
                            str3 = str2;
                        } else {
                            "A3-4M".equals(str);
                        }
                    }
                } else if (str != null) {
                    str2 = "A3R";
                    if (str.equals("A3R")) {
                        str3 = str2;
                    } else if (str != null) {
                        str2 = "C2";
                        if (str.equals("C2")) {
                            str3 = str2;
                        } else {
                            str2 = "D1";
                            if ("D1".equals(str)) {
                                str3 = str2;
                            } else {
                                "A3-4M".equals(str);
                            }
                        }
                    } else {
                        str2 = "D1";
                        if ("D1".equals(str)) {
                            str3 = str2;
                        } else {
                            "A3-4M".equals(str);
                        }
                    }
                } else if (str != null) {
                    str2 = "C2";
                    if (str.equals("C2")) {
                        str3 = str2;
                    } else {
                        str2 = "D1";
                        if ("D1".equals(str)) {
                            str3 = str2;
                        } else {
                            "A3-4M".equals(str);
                        }
                    }
                } else {
                    str2 = "D1";
                    if ("D1".equals(str)) {
                        str3 = str2;
                    } else {
                        "A3-4M".equals(str);
                    }
                }
            } else if (str == null) {
                if (str != null) {
                    str2 = "C1";
                    if (str.equals("C1")) {
                        str3 = str2;
                    } else if (str != null) {
                        str2 = "A3R";
                        if (str.equals("A3R")) {
                            str3 = str2;
                        } else if (str != null) {
                            str2 = "C2";
                            if (str.equals("C2")) {
                                str3 = str2;
                            } else {
                                str2 = "D1";
                                if ("D1".equals(str)) {
                                    str3 = str2;
                                } else {
                                    "A3-4M".equals(str);
                                }
                            }
                        } else {
                            str2 = "D1";
                            if ("D1".equals(str)) {
                                str3 = str2;
                            } else {
                                "A3-4M".equals(str);
                            }
                        }
                    } else if (str != null) {
                        str2 = "C2";
                        if (str.equals("C2")) {
                            str3 = str2;
                        } else {
                            str2 = "D1";
                            if ("D1".equals(str)) {
                                str3 = str2;
                            } else {
                                "A3-4M".equals(str);
                            }
                        }
                    } else {
                        str2 = "D1";
                        if ("D1".equals(str)) {
                            str3 = str2;
                        } else {
                            "A3-4M".equals(str);
                        }
                    }
                } else if (str != null) {
                    str2 = "A3R";
                    if (str.equals("A3R")) {
                        str3 = str2;
                    } else if (str != null) {
                        str2 = "C2";
                        if (str.equals("C2")) {
                            str3 = str2;
                        } else {
                            str2 = "D1";
                            if ("D1".equals(str)) {
                                str3 = str2;
                            } else {
                                "A3-4M".equals(str);
                            }
                        }
                    } else {
                        str2 = "D1";
                        if ("D1".equals(str)) {
                            str3 = str2;
                        } else {
                            "A3-4M".equals(str);
                        }
                    }
                } else if (str != null) {
                    str2 = "C2";
                    if (str.equals("C2")) {
                        str3 = str2;
                    } else {
                        str2 = "D1";
                        if ("D1".equals(str)) {
                            str3 = str2;
                        } else {
                            "A3-4M".equals(str);
                        }
                    }
                } else {
                    str2 = "D1";
                    if ("D1".equals(str)) {
                        str3 = str2;
                    } else {
                        "A3-4M".equals(str);
                    }
                }
            } else if (str != null) {
                str2 = "C1";
                if (str.equals("C1")) {
                    str3 = str2;
                } else if (str != null) {
                    str2 = "A3R";
                    if (str.equals("A3R")) {
                        str3 = str2;
                    } else if (str != null) {
                        str2 = "C2";
                        if (str.equals("C2")) {
                            str3 = str2;
                        } else {
                            str2 = "D1";
                            if ("D1".equals(str)) {
                                str3 = str2;
                            } else {
                                "A3-4M".equals(str);
                            }
                        }
                    } else {
                        str2 = "D1";
                        if ("D1".equals(str)) {
                            str3 = str2;
                        } else {
                            "A3-4M".equals(str);
                        }
                    }
                } else if (str != null) {
                    str2 = "C2";
                    if (str.equals("C2")) {
                        str3 = str2;
                    } else {
                        str2 = "D1";
                        if ("D1".equals(str)) {
                            str3 = str2;
                        } else {
                            "A3-4M".equals(str);
                        }
                    }
                } else {
                    str2 = "D1";
                    if ("D1".equals(str)) {
                        str3 = str2;
                    } else {
                        "A3-4M".equals(str);
                    }
                }
            } else if (str != null) {
                str2 = "A3R";
                if (str.equals("A3R")) {
                    str3 = str2;
                } else if (str != null) {
                    str2 = "C2";
                    if (str.equals("C2")) {
                        str3 = str2;
                    } else {
                        str2 = "D1";
                        if ("D1".equals(str)) {
                            str3 = str2;
                        } else {
                            "A3-4M".equals(str);
                        }
                    }
                } else {
                    str2 = "D1";
                    if ("D1".equals(str)) {
                        str3 = str2;
                    } else {
                        "A3-4M".equals(str);
                    }
                }
            } else if (str != null) {
                str2 = "C2";
                if (str.equals("C2")) {
                    str3 = str2;
                } else {
                    str2 = "D1";
                    if ("D1".equals(str)) {
                        str3 = str2;
                    } else {
                        "A3-4M".equals(str);
                    }
                }
            } else {
                str2 = "D1";
                if ("D1".equals(str)) {
                    str3 = str2;
                } else {
                    "A3-4M".equals(str);
                }
            }
        }
        return context.getResources().getIdentifier("add_type_item_home_" + str3.toLowerCase(), "drawable", context.getPackageName());
    }

    public static int getWiFiSignal(int i, Context context) {
        int i2;
        if (i > -50) {
            i2 = 4;
        } else if (i > -60) {
            i2 = 3;
        } else {
            i2 = i > -75 ? 2 : 1;
        }
        return context.getResources().getIdentifier("icon_wifi_" + i2, "drawable", context.getPackageName());
    }

    public static int getGuideWiFiSignal(int i, Context context) {
        int i2;
        if (i > -55) {
            i2 = 4;
        } else if (i > -70) {
            i2 = 3;
        } else {
            i2 = i > -85 ? 2 : 1;
        }
        return context.getResources().getIdentifier("wifi_strength_" + i2, "drawable", context.getPackageName());
    }

    public static DialogInfo getErrorConnectInfo(int i, Context context) {
        if (context == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        if (i == -13 || i == -12) {
            DialogInfo dialogInfo = new DialogInfo();
            dialogInfo.setTitle(context.getString(R.string.live_video_unable_to_play));
            sb.append("1.");
            sb.append(context.getString(R.string.live_video_un_play_1));
            sb.append("\n\n2.");
            sb.append(context.getString(R.string.live_video_un_play_2));
            sb.append("\n\n3.");
            sb.append(context.getString(R.string.live_video_un_play_3));
            dialogInfo.setMessage(sb.toString());
            dialogInfo.setPositive(context.getString(R.string.dialog_Retry));
            dialogInfo.setNegative(context.getString(R.string.dialog_exit));
            return dialogInfo;
        }
        if (i != -6) {
            if (i != -3) {
                return null;
            }
            DialogInfo dialogInfo2 = new DialogInfo();
            dialogInfo2.setTitle(context.getString(R.string.live_video_unable_to_play));
            sb.append("1.");
            sb.append(context.getString(R.string.live_video_unable_time_out));
            dialogInfo2.setMessage(sb.toString());
            dialogInfo2.setPositive(context.getString(R.string.dialog_Retry));
            dialogInfo2.setNegative(context.getString(R.string.dialog_exit));
            return dialogInfo2;
        }
        DialogInfo dialogInfo3 = new DialogInfo();
        dialogInfo3.setTitle(context.getString(R.string.live_video_unable_to_play));
        sb.append("1.");
        sb.append(context.getString(R.string.live_video_un_play_1));
        sb.append("\n\n2.");
        sb.append(context.getString(R.string.live_video_un_play_2));
        sb.append("\n\n3.");
        sb.append(context.getString(R.string.live_video_un_play_3));
        dialogInfo3.setMessage(sb.toString());
        dialogInfo3.setPositive(context.getString(R.string.dialog_Retry));
        dialogInfo3.setNegative(context.getString(R.string.dialog_exit));
        dialogInfo3.setErrorCode(-6);
        return dialogInfo3;
    }

    public static DialogInfo getErrorOther(int i, Context context) {
        if (context == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder("1.");
        if (i != 1) {
            return null;
        }
        DialogInfo dialogInfo = new DialogInfo();
        dialogInfo.setTitle(context.getString(R.string.dialog_hint));
        sb.append(context.getString(R.string.dialog_event_play_view_time_out));
        dialogInfo.setMessage(sb.toString());
        dialogInfo.setPositive(context.getString(R.string.dialog_Retry));
        dialogInfo.setNegative(context.getString(R.string.dialog_exit));
        return dialogInfo;
    }

    public static DialogInfo getErrorMessage(int i, Context context, String str) {
        if (context == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder("1.");
        if (i != 114) {
            return null;
        }
        DialogInfo dialogInfo = new DialogInfo();
        dialogInfo.setTitle(context.getString(R.string.live_video_unable_to_play));
        sb.append(context.getString(R.string.live_video_unable_out_connect));
        sb.append("\n");
        dialogInfo.setMessage(sb.toString());
        dialogInfo.setPositive(context.getString(R.string.dialog_Retry));
        dialogInfo.setNegative(context.getString(R.string.dialog_exit));
        return dialogInfo;
    }

    private static String getEmail(String str) {
        return str.replaceAll("(\\w?)(\\w+)(\\w)(@\\w+\\.[a-z]+(\\.[a-z]+)?)", "$1****$3$4");
    }
}
