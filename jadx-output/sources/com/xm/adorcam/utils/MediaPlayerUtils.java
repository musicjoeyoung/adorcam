package com.xm.adorcam.utils;

import android.content.Context;
import android.media.MediaPlayer;
import com.xm.adorcam.R;
import com.xm.sdk.log.XMLog;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class MediaPlayerUtils {
    MediaPlayer mPlayer;

    private static class SingletonHolder {
        private static MediaPlayerUtils instance = new MediaPlayerUtils();

        private SingletonHolder() {
        }
    }

    public static MediaPlayerUtils getInstance() {
        return SingletonHolder.instance;
    }

    public void stopPlayer() {
        MediaPlayer mediaPlayer = this.mPlayer;
        if (mediaPlayer != null) {
            if (mediaPlayer.isPlaying()) {
                XMLog.log("MediaPlayerUtils------>pause");
                this.mPlayer.pause();
            }
            XMLog.log("MediaPlayerUtils------>stop");
            this.mPlayer.stop();
            this.mPlayer.release();
            this.mPlayer = null;
        }
    }

    public void startPlay(Context context, int i) {
        stopPlayer();
        if (context != null) {
            XMLog.log("MediaPlayerUtils------>");
            this.mPlayer = MediaPlayer.create(context, i);
            XMLog.log("MediaPlayerUtils------>create");
            this.mPlayer.start();
            XMLog.log("MediaPlayerUtils------>start");
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:106:0x0159  */
    /* JADX WARN: Code duplicated, block: B:156:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:206:0x0277  */
    /* JADX WARN: Code duplicated, block: B:256:0x0306  */
    /* JADX WARN: Code duplicated, block: B:306:0x0395  */
    /* JADX WARN: Code duplicated, block: B:356:0x0424  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:93:0x0124  */
    /* JADX WARN: Code duplicated, block: B:9:0x003f  */
    public void startPlayHomeGuide(Context context, int i, String str) {
        int i2;
        int i3;
        if (Locale.getDefault().getLanguage() != null) {
            String strTrim = Locale.getDefault().getLanguage().trim();
            if (strTrim != null) {
                strTrim = strTrim.toLowerCase();
            }
            XMLog.log("语言--》" + strTrim);
            strTrim.hashCode();
            switch (strTrim) {
                case "de":
                    i2 = 49;
                    break;
                case "es":
                    i2 = 34;
                    break;
                case "fr":
                    i2 = 33;
                    break;
                case "it":
                    i2 = 39;
                    break;
                case "ja":
                    i2 = 81;
                    break;
                case "zh":
                    i2 = 86;
                    break;
                default:
                    i2 = 1;
                    break;
            }
        } else {
            i2 = i;
        }
        if (i2 == 33) {
            str.hashCode();
            switch (str) {
                case "camera_setting":
                    i3 = R.raw.fr_guide_home_setting;
                    break;
                case "camera_alarm":
                    i3 = R.raw.fr_pause_push;
                    break;
                case "wifi":
                    i3 = R.raw.fr_guide_home_wifi;
                    break;
                case "power":
                    i3 = R.raw.fr_guide_home_power;
                    break;
                case "here_to_contact_us":
                    i3 = R.raw.fr_here_to_contact_us;
                    break;
                case "share_your_family":
                    i3 = R.raw.fr_share_your_family;
                    break;
                case "contact_us_online":
                    i3 = R.raw.fr_contact_us_online;
                    break;
                case "playback_video":
                    i3 = R.raw.fr_playback_video;
                    break;
                case "time_playback_sd_card":
                    i3 = R.raw.fr_time_playback_sd_card;
                    break;
                default:
                    i3 = 0;
                    break;
            }
        } else if (i2 == 34) {
            str.hashCode();
            switch (str) {
                case "camera_setting":
                    i3 = R.raw.es_guide_home_setting;
                    break;
                case "camera_alarm":
                    i3 = R.raw.es_pause_push;
                    break;
                case "wifi":
                    i3 = R.raw.es_guide_home_wifi;
                    break;
                case "power":
                    i3 = R.raw.es_guide_home_power;
                    break;
                case "here_to_contact_us":
                    i3 = R.raw.es_here_to_contact_us;
                    break;
                case "share_your_family":
                    i3 = R.raw.es_share_your_family;
                    break;
                case "contact_us_online":
                    i3 = R.raw.es_contact_us_online;
                    break;
                case "playback_video":
                    i3 = R.raw.es_playback_video;
                    break;
                case "time_playback_sd_card":
                    i3 = R.raw.es_time_playback_sd_card;
                    break;
                default:
                    i3 = 0;
                    break;
            }
        } else if (i2 == 39) {
            str.hashCode();
            switch (str) {
                case "camera_setting":
                    i3 = R.raw.it_guide_home_setting;
                    break;
                case "camera_alarm":
                    i3 = R.raw.it_pause_push;
                    break;
                case "wifi":
                    i3 = R.raw.it_guide_home_wifi;
                    break;
                case "power":
                    i3 = R.raw.it_guide_home_power;
                    break;
                case "here_to_contact_us":
                    i3 = R.raw.it_here_to_contact_us;
                    break;
                case "share_your_family":
                    i3 = R.raw.it_share_your_family;
                    break;
                case "contact_us_online":
                    i3 = R.raw.it_contact_us_online;
                    break;
                case "playback_video":
                    i3 = R.raw.it_playback_video;
                    break;
                case "time_playback_sd_card":
                    i3 = R.raw.it_time_playback_sd_card;
                    break;
                default:
                    i3 = 0;
                    break;
            }
        } else if (i2 == 49) {
            str.hashCode();
            switch (str) {
                case "camera_setting":
                    i3 = R.raw.de_guide_home_setting;
                    break;
                case "camera_alarm":
                    i3 = R.raw.de_pause_push;
                    break;
                case "wifi":
                    i3 = R.raw.de_guide_home_wifi;
                    break;
                case "power":
                    i3 = R.raw.de_guide_home_power;
                    break;
                case "here_to_contact_us":
                    i3 = R.raw.de_here_to_contact_us;
                    break;
                case "share_your_family":
                    i3 = R.raw.de_share_your_family;
                    break;
                case "contact_us_online":
                    i3 = R.raw.de_contact_us_online;
                    break;
                case "playback_video":
                    i3 = R.raw.de_playback_video;
                    break;
                case "time_playback_sd_card":
                    i3 = R.raw.de_time_playback_sd_card;
                    break;
                default:
                    i3 = 0;
                    break;
            }
        } else if (i2 == 81) {
            str.hashCode();
            switch (str) {
                case "camera_setting":
                    i3 = R.raw.jp_guide_home_setting;
                    break;
                case "camera_alarm":
                    i3 = R.raw.jp_pause_push;
                    break;
                case "wifi":
                    i3 = R.raw.jp_guide_home_wifi;
                    break;
                case "power":
                    i3 = R.raw.jp_guide_home_power;
                    break;
                case "here_to_contact_us":
                    i3 = R.raw.jp_here_to_contact_us;
                    break;
                case "share_your_family":
                    i3 = R.raw.jp_share_your_family;
                    break;
                case "contact_us_online":
                    i3 = R.raw.jp_contact_us_online;
                    break;
                case "playback_video":
                    i3 = R.raw.jp_playback_video;
                    break;
                case "time_playback_sd_card":
                    i3 = R.raw.jp_time_playback_sd_card;
                    break;
                default:
                    i3 = 0;
                    break;
            }
        } else if (i2 == 86) {
            str.hashCode();
            switch (str) {
                case "camera_setting":
                    i3 = R.raw.cn_guide_home_setting;
                    break;
                case "camera_alarm":
                    i3 = R.raw.cn_pause_push;
                    break;
                case "wifi":
                    i3 = R.raw.cn_guide_home_wifi;
                    break;
                case "power":
                    i3 = R.raw.cn_guide_home_power;
                    break;
                case "here_to_contact_us":
                    i3 = R.raw.cn_here_to_contact_us;
                    break;
                case "share_your_family":
                    i3 = R.raw.cn_share_your_family;
                    break;
                case "contact_us_online":
                    i3 = R.raw.cn_contact_us_online;
                    break;
                case "playback_video":
                    i3 = R.raw.cn_playback_video;
                    break;
                case "time_playback_sd_card":
                    i3 = R.raw.cn_time_playback_sd_card;
                    break;
                default:
                    i3 = 0;
                    break;
            }
        } else {
            str.hashCode();
            switch (str) {
                case "camera_setting":
                    i3 = R.raw.us_guide_home_setting;
                    break;
                case "camera_alarm":
                    i3 = R.raw.us_pause_push;
                    break;
                case "wifi":
                    i3 = R.raw.us_guide_home_wifi;
                    break;
                case "power":
                    i3 = R.raw.us_guide_home_power;
                    break;
                case "here_to_contact_us":
                    i3 = R.raw.here_to_contact_us;
                    break;
                case "share_your_family":
                    i3 = R.raw.share_your_family;
                    break;
                case "contact_us_online":
                    i3 = R.raw.contact_us_online;
                    break;
                case "playback_video":
                    i3 = R.raw.playback_video;
                    break;
                case "time_playback_sd_card":
                    i3 = R.raw.time_playback_sd_card;
                    break;
                default:
                    i3 = 0;
                    break;
            }
        }
        startPlay(context, i3);
    }

    public void startPlayUpdatePassword(Context context) {
        int i;
        if (Locale.getDefault().getLanguage() != null) {
            String strTrim = Locale.getDefault().getLanguage().trim();
            if (strTrim != null) {
                strTrim = strTrim.toLowerCase();
            }
            strTrim.hashCode();
            switch (strTrim) {
                case "de":
                    i = R.raw.de_play_update_password;
                    break;
                case "es":
                    i = R.raw.es_play_update_password;
                    break;
                case "fr":
                    i = R.raw.fr_play_update_password;
                    break;
                case "it":
                    i = R.raw.it_play_update_password;
                    break;
                case "ja":
                    i = R.raw.jp_play_update_password;
                    break;
                case "zh":
                    i = R.raw.cn_play_update_password;
                    break;
                default:
                    i = R.raw.us_play_update_password;
                    break;
            }
            startPlay(context, i);
        }
    }

    public void startPlayGuide(Context context, int i, int i2) {
        int i3;
        int i4 = 0;
        if (Locale.getDefault().getLanguage() != null) {
            String strTrim = Locale.getDefault().getLanguage().trim();
            if (strTrim != null) {
                strTrim = strTrim.toLowerCase();
            }
            XMLog.log("语言--》" + strTrim);
            strTrim.hashCode();
            switch (strTrim) {
                case "de":
                    i3 = 49;
                    break;
                case "es":
                    i3 = 34;
                    break;
                case "fr":
                    i3 = 33;
                    break;
                case "it":
                    i3 = 39;
                    break;
                case "ja":
                    i3 = 81;
                    break;
                case "zh":
                    i3 = 86;
                    break;
                default:
                    i3 = 1;
                    break;
            }
        } else {
            i3 = i;
        }
        if (i3 != 33) {
            if (i3 != 34) {
                if (i3 != 39) {
                    if (i3 != 49) {
                        if (i3 != 81) {
                            if (i3 != 86) {
                                if (i2 == 1) {
                                    i4 = R.raw.guide_camera_red;
                                } else if (i2 == 2) {
                                    i4 = R.raw.guide_wifi_password;
                                } else if (i2 == 3) {
                                    i4 = R.raw.guide_operation_example;
                                } else if (i2 == 4) {
                                    i4 = R.raw.guide_scan_qr_code;
                                } else if (i2 == 5) {
                                    i4 = R.raw.guide_connect;
                                }
                            } else if (i2 == 1) {
                                i4 = R.raw.cn_add_guide_01;
                            } else if (i2 == 2) {
                                i4 = R.raw.cn_add_guide_02;
                            } else if (i2 == 3) {
                                i4 = R.raw.cn_add_guide_03;
                            } else if (i2 == 4) {
                                i4 = R.raw.cn_add_guide_04;
                            } else if (i2 == 5) {
                                i4 = R.raw.cn_add_guide_05;
                            }
                        } else if (i2 == 1) {
                            i4 = R.raw.jp_add_guide_01;
                        } else if (i2 == 2) {
                            i4 = R.raw.jp_add_guide_02;
                        } else if (i2 == 3) {
                            i4 = R.raw.jp_add_guide_03;
                        } else if (i2 == 4) {
                            i4 = R.raw.jp_add_guide_04;
                        } else if (i2 == 5) {
                            i4 = R.raw.jp_add_guide_05;
                        }
                    } else if (i2 == 1) {
                        i4 = R.raw.de_add_guide_01;
                    } else if (i2 == 2) {
                        i4 = R.raw.de_add_guide_02;
                    } else if (i2 == 3) {
                        i4 = R.raw.de_add_guide_03;
                    } else if (i2 == 4) {
                        i4 = R.raw.de_add_guide_04;
                    } else if (i2 == 5) {
                        i4 = R.raw.de_add_guide_05;
                    }
                } else if (i2 == 1) {
                    i4 = R.raw.it_add_guide_01;
                } else if (i2 == 2) {
                    i4 = R.raw.it_add_guide_02;
                } else if (i2 == 3) {
                    i4 = R.raw.it_add_guide_03;
                } else if (i2 == 4) {
                    i4 = R.raw.it_add_guide_04;
                } else if (i2 == 5) {
                    i4 = R.raw.it_add_guide_05;
                }
            } else if (i2 == 1) {
                i4 = R.raw.es_add_guide_01;
            } else if (i2 == 2) {
                i4 = R.raw.es_add_guide_02;
            } else if (i2 == 3) {
                i4 = R.raw.es_add_guide_03;
            } else if (i2 == 4) {
                i4 = R.raw.es_add_guide_04;
            } else if (i2 == 5) {
                i4 = R.raw.es_add_guide_05;
            }
        } else if (i2 == 1) {
            i4 = R.raw.fr_add_guide_01;
        } else if (i2 == 2) {
            i4 = R.raw.fr_add_guide_02;
        } else if (i2 == 3) {
            i4 = R.raw.fr_add_guide_03;
        } else if (i2 == 4) {
            i4 = R.raw.fr_add_guide_04;
        } else if (i2 == 5) {
            i4 = R.raw.fr_add_guide_05;
        }
        startPlay(context, i4);
    }
}
